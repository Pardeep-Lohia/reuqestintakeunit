package com.apoa.reuqestintakeunit.services;

import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * MinimizedPromptService compresses the cleaned prompt into a concise
 * representation preserving key information by focusing on keywords.
 */
@Service
public class MinimizedPromptService {

    private static final Set<String> STOP_WORDS = Set.of(
        "the", "is", "and", "or", "but", "in", "on", "at", "to", "for", "of", "with", "by", "an", "a"
    );

    /**
     * Simple lemmatization using basic suffix removal for common cases.
     * @param word the word to lemmatize
     * @return lemmatized word
     */
    private String lemmatize(String word) {
        if (word == null || word.isEmpty()) return word;
        String lower = word.toLowerCase();
        if (lower.endsWith("ing")) {
            return lower.substring(0, lower.length() - 3);
        } else if (lower.endsWith("ed")) {
            return lower.substring(0, lower.length() - 2);
        } else if (lower.endsWith("s") && !lower.endsWith("ss")) {
            return lower.substring(0, lower.length() - 1);
        }
        return word; // Return original if no rule applies
    }

    /**
     * Minimizes the prompt by concatenating important keywords with minimal context.
     * This reduces tokens sent to LLM while preserving essential meaning.
     *
     * @param cleanedPrompt fully cleaned and normalized prompt text
     * @param keywords      list of extracted keywords from the prompt
     * @return minimized prompt string suitable for LLM input
     */
    public Mono<String> minimize(String cleanedPrompt, List<String> keywords) {
        return Mono.fromSupplier(() -> {
            if (cleanedPrompt == null || cleanedPrompt.isEmpty()) {
                return "";
            }
            if (keywords == null || keywords.isEmpty()) {
                // Fallback: truncate cleanedPrompt to first 50 words as minimal form
                String[] words = cleanedPrompt.split("\\s+");
                return String.join(" ", 
                        java.util.Arrays.copyOfRange(words, 0, Math.min(50, words.length)));
            }
            // Filter stop words, lemmatize, remove duplicates, and limit to 50
            List<String> processedKeywords = keywords.stream()
                    .filter(word -> !STOP_WORDS.contains(word.toLowerCase()))
                    .map(this::lemmatize)
                    .distinct()
                    .limit(50)
                    .collect(Collectors.toList());
            return String.join(" ", processedKeywords);
        });
    }
}
