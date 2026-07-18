package com.credx.matcher.repository;

import com.credx.matcher.model.ApplicationRecord;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ApplicationRecordRepository extends JpaRepository<ApplicationRecord, Long> {
    Optional<ApplicationRecord> findByListingId(Long listingId);
}
