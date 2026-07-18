package com.credx.matcher.api;

import com.credx.matcher.model.ApplicationRecord;
import com.credx.matcher.model.StudentProfile;
import com.credx.matcher.repository.ApplicationRecordRepository;
import com.credx.matcher.repository.StudentProfileRepository;
import com.credx.matcher.service.MatchService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.util.List;

@RestController
public class DashboardController {
    private final StudentProfileRepository profiles;
    private final ApplicationRecordRepository applications;
    private final MatchService matches;

    public DashboardController(StudentProfileRepository profiles, ApplicationRecordRepository applications,
                               MatchService matches) {
        this.profiles = profiles;
        this.applications = applications;
        this.matches = matches;
    }

    @GetMapping("/api/profile")
    public StudentProfile profile() {
        return profiles.findById(1L).orElseGet(StudentProfile::new);
    }

    @PutMapping("/api/profile")
    public StudentProfile saveProfile(@RequestBody StudentProfile profile) {
        profile.setId(1L);
        return profiles.save(profile);
    }

    @GetMapping("/api/matches")
    public List<MatchResponse> matches(@RequestParam(required = false) String role,
                                       @RequestParam(required = false) String location,
                                       @RequestParam(required = false) Boolean remote,
                                       @RequestParam(required = false) Boolean visaSponsorship) {
        return matches.findMatches(profile(), role, location, remote, visaSponsorship);
    }

    @GetMapping("/api/applications")
    public List<ApplicationRecord> applications() {
        return applications.findAll();
    }

    @PostMapping("/api/applications")
    public ApplicationRecord apply(@RequestBody ApplicationRequest request) {
        ApplicationRecord record = applications.findByListingId(request.listingId()).orElseGet(ApplicationRecord::new);
        record.setListingId(request.listingId());
        record.setStatus(request.status() == null || request.status().isBlank() ? "Applied" : request.status());
        record.setAppliedAt(Instant.now());
        return applications.save(record);
    }
}
