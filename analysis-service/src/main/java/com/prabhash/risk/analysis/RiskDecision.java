package com.prabhash.risk.analysis;

public class RiskDecision {
    private final String signalId;
    private final String riskLevel;
    private final String action;

    public RiskDecision(String signalId, String riskLevel, String action) {
        this.signalId = signalId;
        this.riskLevel = riskLevel;
        this.action = action;
    }

    public String getSignalId() {
        return signalId;
    }

    public String getRiskLevel() {
        return riskLevel;
    }

    public String getAction() {
        return action;
    }
}

