package com.apoa.reuqestintakeunit.dto;

public class ControlFlags {
    private boolean asyncAllowed;
    private boolean requiresConfirmation;
    private boolean allowSystemExecution;
    // getters and setters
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
    public boolean isAllowSystemExecution() {
        return allowSystemExecution;
    }
    public void setAllowSystemExecution(boolean allowSystemExecution) {
        this.allowSystemExecution = allowSystemExecution;
    }
}
