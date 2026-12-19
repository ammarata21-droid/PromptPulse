package com.novastack.promptpulse.service;
import java.time.LocalDateTime;
import java.time.YearMonth;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.novastack.promptpulse.dto.QuotaResponse;
import com.novastack.promptpulse.model.Engineer;
import com.novastack.promptpulse.model.LlmModel;
import com.novastack.promptpulse.model.UsageLog;
import com.novastack.promptpulse.repository.EngineerRepository;
import com.novastack.promptpulse.repository.LlmModelRepository;
import com.novastack.promptpulse.repository.UsageLogRepository;

@Service
public class UsageService {

    private final EngineerRepository engineerRepository;
    private final LlmModelRepository llmModelRepository;
    private final UsageLogRepository usageLogRepository;

    public UsageService(
            EngineerRepository engineerRepository,
            LlmModelRepository llmModelRepository,
            UsageLogRepository usageLogRepository) {

        this.engineerRepository = engineerRepository;
        this.llmModelRepository = llmModelRepository;
        this.usageLogRepository = usageLogRepository;
    }

    @Transactional
    public UsageLog recordUsage(
            Long engineerId,
            Long modelId,
            Integer inputTokens,
            Integer outputTokens,
            String purpose) {

        Engineer engineer = engineerRepository.findById(engineerId)
                .orElseThrow(() -> new RuntimeException("Engineer not found"));

        LlmModel model = llmModelRepository.findById(modelId)
                .orElseThrow(() -> new RuntimeException("Model not found"));

        if (!Boolean.TRUE.equals(engineer.getActive())) {
            throw new RuntimeException("Engineer is inactive");
        }

        if (!Boolean.TRUE.equals(model.getActive())) {
            throw new RuntimeException("Model is inactive");
        }

        if (inputTokens == null || inputTokens < 0
                || outputTokens == null || outputTokens < 0) {
            throw new IllegalArgumentException(
                    "Token values must be non-negative");
        }

        UsageLog usage = new UsageLog(
                engineer,
                model,
                inputTokens,
                outputTokens,
                purpose,
                LocalDateTime.now()
        );

        return usageLogRepository.save(usage);
    }

    @Transactional(readOnly = true)
    public QuotaResponse getEngineerQuota(Long engineerId) {

        Engineer engineer = engineerRepository.findById(engineerId)
                .orElseThrow(() -> new RuntimeException("Engineer not found"));

        YearMonth currentMonth = YearMonth.now();

        LocalDateTime startDate = currentMonth
                .atDay(1).atStartOfDay();

        LocalDateTime endDate = currentMonth
                .plusMonths(1).atDay(1).atStartOfDay();

        Long total = usageLogRepository.getMonthlyUsage(
                engineerId, startDate, endDate);

        int usedTokens = total == null ? 0 : total.intValue();

        int monthlyLimit = engineer.getMonthlyTokenLimit();

        int remainingTokens = Math.max(0, monthlyLimit - usedTokens);

        double percentage = monthlyLimit > 0
                ? (usedTokens * 100.0) / monthlyLimit
                : 0.0;

        String status;

        if (percentage >= 100) {
            status = "Quota reached";
        } else if (percentage >= 80) {
            status = "Near limit";
        } else {
            status = "Normal";
        }

        return new QuotaResponse(
                engineer.getId(),
                engineer.getFullName(),
                monthlyLimit,
                usedTokens,
                remainingTokens,
                percentage,
                status
        );
    }
}
