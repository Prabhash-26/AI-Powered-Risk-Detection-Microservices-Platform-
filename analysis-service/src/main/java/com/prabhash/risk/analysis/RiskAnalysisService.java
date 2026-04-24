package com.prabhash.risk.analysis;

import com.prabhash.risk.shared.RiskSignal;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RiskAnalysisService {

    private final List<RiskScoringStrategy> strategies;

    public RiskAnalysisService(List<RiskScoringStrategy> strategies) {
        this.strategies = strategies;
    }

    public RiskDecision analyze(RiskSignal signal) {
        return strategies.stream()
                .filter(strategy -> strategy.supports(signal))
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("No strategy found"))
                .evaluate(signal);
    }
}
