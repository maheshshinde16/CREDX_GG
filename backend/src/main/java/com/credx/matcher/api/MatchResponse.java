package com.credx.matcher.api;

import com.credx.matcher.model.JobListing;

import java.util.List;
import java.util.Set;

public record MatchResponse(
        JobListing listing,
        int score,
        Set<String> matchedSkills,
        List<String> explanation,
        String applicationStatus
) {
}
