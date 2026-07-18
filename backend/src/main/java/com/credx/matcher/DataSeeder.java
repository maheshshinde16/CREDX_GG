package com.credx.matcher;

import com.credx.matcher.model.JobListing;
import com.credx.matcher.model.StudentProfile;
import com.credx.matcher.repository.JobListingRepository;
import com.credx.matcher.repository.StudentProfileRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Set;

@Component
public class DataSeeder implements CommandLineRunner {
    private final StudentProfileRepository profiles;
    private final JobListingRepository listings;

    public DataSeeder(StudentProfileRepository profiles, JobListingRepository listings) {
        this.profiles = profiles;
        this.listings = listings;
    }

    @Override
    public void run(String... args) {
        if (profiles.count() == 0) {
            StudentProfile profile = new StudentProfile();
            profile.setName("Avery Johnson");
            profile.setEmail("avery@university.edu");
            profile.setGpa(3.7);
            profile.setWorkAuthorization("F1");
            profile.setNeedsVisaSponsorship(true);
            profile.setSkills(Set.of("Angular", "Java", "Spring Boot", "SQL", "REST"));
            profile.setPreferredRoles(Set.of("Frontend", "Backend"));
            profile.setPreferredLocations(Set.of("New York", "Remote"));
            profiles.save(profile);
        }

        if (listings.count() == 0) {
            listings.save(new JobListing(
                    "Angular Engineering Intern",
                    "Northstar Labs",
                    "Frontend",
                    "New York",
                    false,
                    3.2,
                    "F1",
                    true,
                    "Build recruiter-facing dashboards and reusable UI components.",
                    Set.of("Angular", "TypeScript", "REST", "CSS")
            ));
            listings.save(new JobListing(
                    "Spring Boot API Developer",
                    "CredAxis",
                    "Backend",
                    "Remote",
                    true,
                    3.4,
                    "F1",
                    true,
                    "Own matching APIs, persistence, and explainable scoring services.",
                    Set.of("Java", "Spring Boot", "SQL", "REST")
            ));
            listings.save(new JobListing(
                    "Data Analyst Co-op",
                    "FinSight",
                    "Data",
                    "Chicago",
                    false,
                    3.5,
                    "US Citizen",
                    false,
                    "Analyze hiring funnel metrics and produce actionable reports.",
                    Set.of("SQL", "Python", "Tableau", "Statistics")
            ));
            listings.save(new JobListing(
                    "Full Stack Associate Engineer",
                    "BrightHire",
                    "Full Stack",
                    "Remote",
                    true,
                    3.0,
                    "F1",
                    true,
                    "Ship profile, application tracking, and candidate matching features.",
                    Set.of("Angular", "Java", "Spring Boot", "PostgreSQL")
            ));
        }
    }
}
