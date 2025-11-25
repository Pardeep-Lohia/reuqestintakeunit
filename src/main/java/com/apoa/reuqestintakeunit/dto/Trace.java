package com.apoa.reuqestintakeunit.dto;

public class Trace {
    private String correlationId;
    private String origin;
    private String timestamp;

    public Trace(String correlationId, String origin, String timestamp) {
        this.correlationId = correlationId;
        this.origin = origin;
        this.timestamp = timestamp;
    }
    // getters and setters
    public String getCorrelationId() {
        return correlationId;
    }
    public void setCorrelationId(String correlationId) {
        this.correlationId = correlationId;
    }
    public String getOrigin() {
        return origin;
    }
    public void setOrigin(String origin) {
        this.origin = origin;
    }
    public String getTimestamp() {
        return timestamp;
    }
    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }
    
    
}
