package com.apoa.reuqestintakeunit.services;

import com.apoa.reuqestintakeunit.security.ReplayProtectionService;
import com.apoa.reuqestintakeunit.security.SecurityAuditLogger;
import org.owasp.encoder.Encode;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.text.Normalizer;
import java.util.regex.Pattern;

@Service
public class SanitizationService {

    private static final int MAX_INPUT_LENGTH = 5000;

    private static final Pattern ATTACK_PATTERNS = Pattern.compile(
        "(?i)(<script|onerror|onload|javascript:|select\\s+.*from|union|drop\\s+table|rm\\s+-rf|\\$ne|\\|\\||&&|--|;|@type)"
    );

    public Mono<String> sanitizeAndValidate(String input) {
        return Mono.fromSupplier(() -> {

            if (input == null || input.isBlank()) return "";

            if (input.length() > MAX_INPUT_LENGTH) {
                SecurityAuditLogger.log("Payload too large", input);
                throw new SecurityException("Input exceeds allowed size");
            }

            // Replay detection
            if (ReplayProtectionService.isReplay(input)) {
                SecurityAuditLogger.log("Replay attack detected", input);
                throw new SecurityException("Duplicate request detected");
            }

            // Unicode normalization
            String normalized = Normalizer.normalize(input, Normalizer.Form.NFKC)
                    .replace("\0", "");

            // Attack detection
            if (ATTACK_PATTERNS.matcher(normalized).find()) {
                SecurityAuditLogger.log("Suspicious content", input);
                throw new SecurityException("Malicious content detected");
            }

            // HTML escape (OWASP Encoder)
            String escaped = Encode.forHtml(normalized);

            return escaped.trim();
        });
    }
}
