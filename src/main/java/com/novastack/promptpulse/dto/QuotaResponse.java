package com.novastack.promptpulse.dto;
public class QuotaResponse {
    private Long engineerId;
    private String engineerName;
    private Integer monthlyLimit;
    private Integer usedTokens;
    private Integer remainingTokens;
    private Double usagePercentage;
    private String status;
    public QuotaResponse(Long engineerId, String engineerName,
            Integer monthlyLimit, Integer usedTokens,
            Integer remainingTokens, Double usagePercentage,
            String status) {
        this.engineerId = engineerId;
        this.engineerName = engineerName;
        this.monthlyLimit = monthlyLimit;
        this.usedTokens = usedTokens;
        this.remainingTokens = remainingTokens;
        this.usagePercentage = usagePercentage;
        this.status = status;
    }
    public Long getEngineerId() { return engineerId; }
    public String getEngineerName() { return engineerName; }
    public Integer getMonthlyLimit() { return monthlyLimit; }
    public Integer getUsedTokens() { return usedTokens; }
    public Integer getRemainingTokens() { return remainingTokens; }
    public Double getUsagePercentage() { return usagePercentage; }
    public String getStatus() { return status; }
}

