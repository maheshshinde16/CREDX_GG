package com.credx.matcher.service;

import com.credx.matcher.api.MatchResponse;
import com.credx.matcher.model.ApplicationRecord;
import com.credx.matcher.model.JobListing;
import com.credx.matcher.model.StudentProfile;
import com.credx.matcher.repository.ApplicationRecordRepository;
import com.credx.matcher.repository.JobListingRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class MatchService {
    private final JobListingRepository listings;
    private final ApplicationRecordRepository applications;

    public MatchService(JobListingRepository listings, ApplicationRecordRepository applications) {
        this.listings = listings;
        this.applications = applications;
    }

    public List<MatchResponse> findMatches(StudentProfile profile, String role, String location, Boolean remote,
                                           Boolean visaSponsorship) {
        Map<Long, ApplicationRecord> applied = applications.findAll().stream()
                .collect(Collectors.toMap(ApplicationRecord::getListingId, Function.identity()));

        return listings.findAll().stream()
                .filter(listing -> textMatches(listing.getRole(), role))
                .filter(listing -> textMatches(listing.getLocation(), location))
                .filter(listing -> remote == null || listing.isRemote() == remote)
                .filter(listing -> visaSponsorship == null || listing.isVisaSponsorship() == visaSponsorship)
                .map(listing -> score(profile, listing, Optional.ofNullable(applied.get(listing.getId()))))
                .sorted(Comparator.comparingInt(MatchResponse::score).reversed())
                .toList();
    }

    public MatchResponse score(StudentProfile profile, JobListing listing, Optional<ApplicationRecord> application) {
        Set<String> profileSkills = normalized(profile.getSkills());
        Set<String> requiredSkills = normalized(listing.getRequiredSkills());
        Set<String> matchedSkills = requiredSkills.stream()
                .filter(profileSkills::contains)
                .collect(Collectors.toCollection(LinkedHashSet::new));

        int skillScore = requiredSkills.isEmpty() ? 60 : (matchedSkills.size() * 60 / requiredSkills.size());
        int gpaScore = profile.getGpa() >= listing.getRequiredGpa() ? 15 : 0;
        int authScore = authorizationFits(profile, listing) ? 15 : 0;
        int preferenceScore = preferenceFits(profile, listing) ? 10 : 0;
        int total = skillScore + gpaScore + authScore + preferenceScore;

        List<String> explanation = new ArrayList<>();
        explanation.add(matchedSkills.size() + " of " + requiredSkills.size() + " required skills matched");
        explanation.add(gpaScore > 0 ? "GPA meets the threshold" : "GPA is below the threshold");
        explanation.add(authScore > 0 ? "Work authorization fits" : "Work authorization may need review");
        if (preferenceScore > 0) {
            explanation.add("Matches a preferred role or location");
        }

        return new MatchResponse(listing, total, matchedSkills, explanation,
                application.map(ApplicationRecord::getStatus).orElse("Not applied"));
    }

    private boolean authorizationFits(StudentProfile profile, JobListing listing) {
        boolean sponsorshipOk = !profile.isNeedsVisaSponsorship() || listing.isVisaSponsorship();
        boolean authOk = listing.getWorkAuthorization() == null
                || listing.getWorkAuthorization().isBlank()
                || listing.getWorkAuthorization().equalsIgnoreCase(profile.getWorkAuthorization());
        return sponsorshipOk && authOk;
    }

    private boolean preferenceFits(StudentProfile profile, JobListing listing) {
        Set<String> roles = normalized(profile.getPreferredRoles());
        Set<String> locations = normalized(profile.getPreferredLocations());
        return roles.contains(clean(listing.getRole())) || locations.contains(clean(listing.getLocation()));
    }

    private boolean textMatches(String value, String filter) {
        return filter == null || filter.isBlank() || clean(value).contains(clean(filter));
    }

    private Set<String> normalized(Set<String> values) {
        if (values == null) {
            return Set.of();
        }
        return values.stream()
                .map(this::clean)
                .filter(value -> !value.isBlank())
                .collect(Collectors.toCollection(LinkedHashSet::new));
    }

    private String clean(String value) {
        return value == null ? "" : value.trim().toLowerCase(Locale.ROOT);
    }
}
