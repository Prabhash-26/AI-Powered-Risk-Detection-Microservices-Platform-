package com.prabhash.risk.analysis;

import com.prabhash.risk.shared.RiskSignal;
import org.springframework.stereotype.Component;

@Component
public class VelocityRiskStrategy implements RiskScoringStrategy {
    @Override
    public boolean supports(RiskSignal signal) {
        return "velocity".equalsIgnoreCase(signal.getSource());
    }

    @Override
    public RiskDecision evaluate(RiskSignal signal) {
        if (signal.getScore() > 0.85) {
            return new RiskDecision(signal.getSignalId(), "HIGH", "BLOCK_AND_REVIEW");
        }
        return new RiskDecision(signal.getSignalId(), "MEDIUM", "STEP_UP_AUTH");
    }
}

