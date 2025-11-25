package com.apoa.reuqestintakeunit.dto;

public class SystemContext {
    private String os;
    private String device;
    private String timezone;
    private String locale;

    public SystemContext(String os, String device, String timezone, String locale) {
        this.os = os;
        this.device = device;
        this.timezone = timezone;
        this.locale = locale;
    }
    // Getters and setters can be added here if needed
    public String getOs() {
        return os;
    }
    public String getDevice() {
        return device;
    }
    public String getTimezone() {
        return timezone;
    }
    public String getLocale() {
        return locale;
    }
}
