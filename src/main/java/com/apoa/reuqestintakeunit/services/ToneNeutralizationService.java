package com.apoa.reuqestintakeunit.services;

import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.util.HashMap;
import java.util.Map;

/**
 * ToneNeutralizationService converts aggressive or offensive phrases
 * into neutral or polite equivalents using rule-based transformations.
 */
@Service
public class ToneNeutralizationService {

    private final Map<String, String> transformationMap;

    public ToneNeutralizationService() {
        transformationMap = new HashMap<>();
        transformationMap.put("shut up", "please be quiet");
        transformationMap.put("stupid", "not very smart");
        transformationMap.put("idiot", "person");
        transformationMap.put("hate you", "dislike you");
        transformationMap.put("dumb", "unwise");
        transformationMap.put("shut down", "turn off");
        transformationMap.put("kill yourself", "please take care");
        // Add more phrases as needed
    }

    public Mono<String> neutralizeTone(String input) {
        return Mono.fromSupplier(() -> {
            if (input == null || input.isEmpty()) {
                return "";
            }
            String output = input.toLowerCase();
            for (Map.Entry<String, String> entry : transformationMap.entrySet()) {
                output = output.replace(entry.getKey(), entry.getValue());
            }
            return output;
        });
    }
}
