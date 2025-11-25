package com.apoa.reuqestintakeunit.dto;

public class Command {
    private String rawPrompt;
    private String inputMode;
    private String contentType;
    // getters and setters
    public String getRawPrompt() {
        return rawPrompt;
    }
    public void setRawPrompt(String rawPrompt) {
        this.rawPrompt = rawPrompt;
    }
    public String getInputMode() {
        return inputMode;
    }
    public void setInputMode(String inputMode) {
        this.inputMode = inputMode;
    }
    public String getContentType() {
        return contentType;
    }
    public void setContentType(String contentType) {
        this.contentType = contentType;
    }
    
}
