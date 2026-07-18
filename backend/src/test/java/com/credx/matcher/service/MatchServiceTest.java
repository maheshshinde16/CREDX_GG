package com.credx.matcher.service;

import com.credx.matcher.api.MatchResponse;
import com.credx.matcher.model.JobListing;
import com.credx.matcher.model.StudentProfile;
import org.junit.jupiter.api.Test;

import java.util.Optional;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

class MatchServiceTest {
    @Test
    void scoreRewardsSkillGpaAuthorizationAndPreferenceMatches() {
        StudentProfile profile = new StudentProfile();
        profile.setGpa(3.8);
        profile.setWorkAuthorization("F1");
        profile.setNeedsVisaSponsorship(true);
        profile.setSkills(Set.of("Angular", "Java", "REST"));
        profile.setPreferredRoles(Set.of("Frontend"));

        JobListing listing = new JobListing(
                "UI Intern",
                "Northstar",
                "Frontend",
                "New York",
                false,
                3.2,
                "F1",
                true,
                "Build dashboards",
                Set.of("Angular", "TypeScript", "REST")
        );

        MatchService service = new MatchService(null, null);
        MatchResponse match = service.score(profile, listing, Optional.empty());

        assertThat(match.score()).isEqualTo(80);
        assertThat(match.matchedSkills()).containsExactlyInAnyOrder("angular", "rest");
        assertThat(match.applicationStatus()).isEqualTo("Not applied");
    }
}
