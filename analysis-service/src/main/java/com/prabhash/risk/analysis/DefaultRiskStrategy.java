package com.prabhash.risk.analysis;

import com.prabhash.risk.shared.RiskSignal;
import org.springframework.stereotype.Component;

@Component
public class DefaultRiskStrategy implements RiskScoringStrategy {
    @Override
    public boolean supports(RiskSignal signal) {
        return true;
    }

    @Override
    public RiskDecision evaluate(RiskSignal signal) {
        if (signal.getScore() > 0.7) {
            return new RiskDecision(signal.getSignalId(), "HIGH", "ESCALATE");
        }
        if (signal.getScore() > 0.4) {
            return new RiskDecision(signal.getSignalId(), "MEDIUM", "MONITOR");
        }
        return new RiskDecision(signal.getSignalId(), "LOW", "ALLOW");
    }
}

