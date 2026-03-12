package com.prelude.dbpartition.repository;

import com.prelude.dbpartition.entity.LogHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Repository
public interface LogHistoryRepository extends JpaRepository<LogHistory, UUID> {
    List<LogHistory> findLogHistoryByCreatedDate(Instant createdDate);
}
