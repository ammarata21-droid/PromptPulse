package com.novastack.promptpulse.repository;

import java.time.LocalDateTime;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.novastack.promptpulse.model.UsageLog;

public interface UsageLogRepository extends JpaRepository<UsageLog, Long> {

    @Query("""
        SELECT COALESCE(SUM(u.inputTokens + u.outputTokens), 0)
        FROM UsageLog u
        WHERE u.engineer.id = :engineerId
        AND u.usedAt >= :startDate
        AND u.usedAt < :endDate
    """)
    Long getMonthlyUsage(
            @Param("engineerId") Long engineerId,
            @Param("startDate") LocalDateTime startDate,
            @Param("endDate") LocalDateTime endDate
    );
}
