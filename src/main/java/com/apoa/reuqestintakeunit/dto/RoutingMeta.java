package com.apoa.reuqestintakeunit.dto;

public class RoutingMeta {
    private String priority;
    private boolean asyncAllowed;
    private boolean requiresConfirmation;
    private boolean executionAllowed;

    public RoutingMeta(String priority,
                       boolean asyncAllowed,
                       boolean requiresConfirmation,
                       boolean executionAllowed) {

        this.priority = priority;
        this.asyncAllowed = asyncAllowed;
        this.requiresConfirmation = requiresConfirmation;
        this.executionAllowed = executionAllowed;
    }
    // getters and setters
    public String getPriority() {
        return priority;
    }
    public void setPriority(String priority) {
        this.priority = priority;
    }
    public boolean isAsyncAllowed() {
        return asyncAllowed;
    }
    public void setAsyncAllowed(boolean asyncAllowed) {
        this.asyncAllowed = asyncAllowed;
    }
    public boolean isRequiresConfirmation() {
        return requiresConfirmation;
    }
    public void setRequiresConfirmation(boolean requiresConfirmation) {
        this.requiresConfirmation = requiresConfirmation;
    }
    public boolean isExecutionAllowed() {
        return executionAllowed;
    }
    public void setExecutionAllowed(boolean executionAllowed) {
        this.executionAllowed = executionAllowed;
    }
}
