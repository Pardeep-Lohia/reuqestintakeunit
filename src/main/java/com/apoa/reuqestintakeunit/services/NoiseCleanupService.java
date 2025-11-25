package com.apoa.reuqestintakeunit.services;

import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.text.Normalizer;
import java.util.regex.Pattern;

@Service
public class NoiseCleanupService {

    // Regex to remove emojis, repeated characters, junk symbols, invisible unicode
    private static final Pattern EMOJI_PATTERN = Pattern.compile("[\\p{So}\\p{C}]");
    private static final Pattern REPEATED_CHARS_PATTERN = Pattern.compile("(.)\\1{2,}");
    private static final Pattern JUNK_SYMBOLS_PATTERN = Pattern.compile("[^\\p{L}\\p{N}\\p{P}\\p{Z}]");

    public Mono<String> cleanNoise(String input) {
        return Mono.fromSupplier(() -> {
            if (input == null) return "";

            // Normalize Unicode to NFKC
            String normalized = Normalizer.normalize(input, Normalizer.Form.NFKC);

            // Remove emoji and invisible control characters
            String noEmoji = EMOJI_PATTERN.matcher(normalized).replaceAll("");

            // Remove junk symbols
            String noJunk = JUNK_SYMBOLS_PATTERN.matcher(noEmoji).replaceAll("");

            // Remove repeated characters (3 or more)
            String cleaned = REPEATED_CHARS_PATTERN.matcher(noJunk).replaceAll("$1");

            return cleaned.trim();
        });
    }

}
