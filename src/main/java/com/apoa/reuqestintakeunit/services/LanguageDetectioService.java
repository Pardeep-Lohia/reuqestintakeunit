package com.apoa.reuqestintakeunit.services;

import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public class LanguageDetectioService {

    public Mono<LanguageResult> detectLanguage(String normalized) {
        return Mono.fromSupplier(() -> {
            String language;

            if (normalized.matches(".*[अ-ह].*")) {
                language = "hi"; // Hindi
            } else if (normalized.matches(".*[éèà].*")) {
                language = "fr"; // French
            } else {
                language = "en"; // Default English
            }

            return new LanguageResult(normalized, language);
        });
    }

    public record LanguageResult(String normalizedPrompt, String language) {}
}
