package com.prabhash.risk.ingestion;

import com.prabhash.risk.shared.OutboxEvent;
import com.prabhash.risk.shared.RiskSignal;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class RiskSignalService {

    private final List<RiskSignal> signals = new ArrayList<>();
    private final List<OutboxEvent> outbox = new ArrayList<>();

    public OutboxEvent ingest(RiskSignal signal) {
        signals.add(signal);

        OutboxEvent event = new OutboxEvent();
        event.setEventId(UUID.randomUUID().toString());
        event.setAggregateId(signal.getSignalId());
        event.setEventType("RISK_SIGNAL_RECEIVED");
        event.setPayload("{\"signalId\":\"" + signal.getSignalId() + "\",\"score\":" + signal.getScore() + "}");

        outbox.add(event);
        return event;
    }

    public List<OutboxEvent> pendingOutboxEvents() {
        return outbox;
    }
}

