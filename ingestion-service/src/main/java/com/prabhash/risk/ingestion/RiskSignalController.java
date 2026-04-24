package com.prabhash.risk.ingestion;

import com.prabhash.risk.shared.OutboxEvent;
import com.prabhash.risk.shared.RiskSignal;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import javax.validation.constraints.DecimalMax;
import javax.validation.constraints.DecimalMin;
import javax.validation.constraints.NotBlank;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/signals")
public class RiskSignalController {

    private final RiskSignalService riskSignalService;

    public RiskSignalController(RiskSignalService riskSignalService) {
        this.riskSignalService = riskSignalService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.ACCEPTED)
    public Map<String, Object> ingest(@Valid @RequestBody CreateRiskSignalRequest request) {
        RiskSignal signal = new RiskSignal();
        signal.setSignalId(UUID.randomUUID().toString());
        signal.setTenantId(request.getTenantId());
        signal.setSource(request.getSource());
        signal.setScore(request.getScore());
        signal.setAttributes(request.getAttributes());

        OutboxEvent event = riskSignalService.ingest(signal);

        Map<String, Object> response = new HashMap<>();
        response.put("signalId", signal.getSignalId());
        response.put("outboxEventId", event.getEventId());
        response.put("status", "QUEUED");
        return response;
    }

    public static class CreateRiskSignalRequest {
        @NotBlank
        private String tenantId;
        @NotBlank
        private String source;
        @DecimalMin("0.0")
        @DecimalMax("1.0")
        private double score;
        private Map<String, Object> attributes = new HashMap<>();

        public String getTenantId() {
            return tenantId;
        }

        public void setTenantId(String tenantId) {
            this.tenantId = tenantId;
        }

        public String getSource() {
            return source;
        }

        public void setSource(String source) {
            this.source = source;
        }

        public double getScore() {
            return score;
        }

        public void setScore(double score) {
            this.score = score;
        }

        public Map<String, Object> getAttributes() {
            return attributes;
        }

        public void setAttributes(Map<String, Object> attributes) {
            this.attributes = attributes;
        }
    }
}

