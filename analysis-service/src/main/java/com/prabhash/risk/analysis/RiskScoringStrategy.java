package com.prabhash.risk.analysis;

import com.prabhash.risk.shared.RiskSignal;

public interface RiskScoringStrategy {
    boolean supports(RiskSignal signal);
    RiskDecision evaluate(RiskSignal signal);
}

