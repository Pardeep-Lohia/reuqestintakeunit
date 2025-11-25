package com.apoa.reuqestintakeunit.dto;

public class Prompt {
    private String original;
    private String normalized;
    private String language;
    private String inputMode;
    private String contentType;

    public Prompt(String original, String normalized, String language,
                  String inputMode, String contentType) {
        this.original = original;
        this.normalized = normalized;
        this.language = language;
        this.inputMode = inputMode;
        this.contentType = contentType;
    }
    // getters and setters
    public String getOriginal() {
        return original;
    }
    public void setOriginal(String original) {
        this.original = original;
    }
    public String getNormalized() {
        return normalized;
    }
    public void setNormalized(String normalized) {
        normalized = "NOrmalized Prompt";
        this.normalized = normalized;
    }
    public String getLanguage() {
        return language;
    }
    public void setLanguage(String language) {
        this.language = language;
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
