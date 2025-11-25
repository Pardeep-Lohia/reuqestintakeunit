package com.apoa.reuqestintakeunit.services;

import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

@Service
public class SafetyPreFilterService {

    private static final Set<String> TOXIC_KEYWORDS = new HashSet<>(Arrays.asList(
            "terrorist", "bomb", "kill", "suicide", "drugs", "weapon", "attack",
            "hate", "violence", "bombing", "terrorism", "assault"
    ));

    public Mono<Boolean> containsUnsafeContent(String input) {
        return Mono.fromSupplier(() -> {
            if (input == null || input.isEmpty()) {
                return false;
            }
            String lowerInput = input.toLowerCase();
            for (String keyword : TOXIC_KEYWORDS) {
                if (lowerInput.contains(keyword)) {
                    return true;
                }
            }
            return false;
        });
    }
}
