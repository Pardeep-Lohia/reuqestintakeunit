package com.apoa.reuqestintakeunit.services;

import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public class NormalizationService {

    public Mono<String> normalize(String rawPrompt) {

        return Mono.fromSupplier(() -> {
            if (rawPrompt == null) return "";

            return rawPrompt
                    .trim()
                    .replaceAll("\\s+", " ")     // collapse multi-spaces
                    .replace("\r\n", "\n")      // normalize line breaks
                    .replace("\t", " ");        // unify tabs
        });
    }
}
