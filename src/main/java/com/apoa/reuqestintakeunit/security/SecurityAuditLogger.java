package com.apoa.reuqestintakeunit.security;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SecurityAuditLogger {

    private static final Logger logger = LoggerFactory.getLogger("SECURITY_AUDIT");

    public static void log(String reason, String payload) {
        logger.warn("SECURITY VIOLATION :: Reason={} :: Payload={}", reason, payload);
    }
}
