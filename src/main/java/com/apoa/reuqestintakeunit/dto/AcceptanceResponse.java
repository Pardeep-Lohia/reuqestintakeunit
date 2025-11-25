package com.apoa.reuqestintakeunit.dto;

public class AcceptanceResponse {

    private String requestId;
    private String sessionId;
    private String userId;
    private Prompt prompt;
    private AnalysisHints analysisHints;
    private NLPReady nlpReady;
    private SystemContext systemContext;
    private RoutingMeta routingMeta;
    private Trace trace;

    public AcceptanceResponse(
        String requestId,
        String sessionId,
        String userId,
        Prompt prompt,
        AnalysisHints analysisHints,
        NLPReady nlpReady,
        SystemContext systemContext,
        RoutingMeta routingMeta,
        Trace trace
    ) {
        this.requestId = requestId;
        this.sessionId = sessionId;
        this.userId = userId;
        this.prompt = prompt;
        this.analysisHints = analysisHints;
        this.nlpReady = nlpReady;
        this.systemContext = systemContext;
        this.routingMeta = routingMeta;
        this.trace = trace;
    }
    public String getRequestId() {
        return requestId;
    }
    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }
    public String getSessionId() {
        return sessionId;
    }
    public void setSessionId(String sessionId) {
        this.sessionId = sessionId;
    }
    public String getUserId() {
        return userId;
    }
    public void setUserId(String userId) {
        this.userId = userId;
    }
    public Prompt getPrompt() {
        return prompt;
    }
    public void setPrompt(Prompt prompt) {
        this.prompt = prompt;
    }
    public AnalysisHints getAnalysisHints() {
        return analysisHints;
    }
    public void setAnalysisHints(AnalysisHints analysisHints) {
        this.analysisHints = analysisHints;
    }
    public NLPReady getNlpReady() {
        return nlpReady;
    }
    public void setNlpReady(NLPReady nlpReady) {
        this.nlpReady = nlpReady;
    }
    public SystemContext getSystemContext() {
        return systemContext;
    }
    public void setSystemContext(SystemContext systemContext) {
        this.systemContext = systemContext;
    }
    public RoutingMeta getRoutingMeta() {
        return routingMeta;
    }
    public void setRoutingMeta(RoutingMeta routingMeta) {
        this.routingMeta = routingMeta;
    }
    public Trace getTrace() {
        return trace;
    }
    public void setTrace(Trace trace) {
        this.trace = trace;
    }
    
}



