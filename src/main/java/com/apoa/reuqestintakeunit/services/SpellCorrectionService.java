package com.apoa.reuqestintakeunit.services;

import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/**
 * Lightweight spell correction service focusing only on high-frequency words.
 * Uses a simple dictionary and edit distance 1 check for corrections.
 */
@Service
public class SpellCorrectionService {

    // A simple dictionary of common high frequency words (can be extended)
    private static final Set<String> DICTIONARY = new HashSet<>(Arrays.asList(
            "please", "generate", "summary", "latest", "quarterly", "report", "this", "is", "a", "test", "message", "process"
    ));

    public Mono<String> correctSpelling(String input) {
        return Mono.fromSupplier(() -> {
            if (input == null || input.isBlank()) {
                return "";
            }
            StringBuilder corrected = new StringBuilder();
            String[] words = input.split("\\s+");
            for (String word : words) {
                String lower = word.toLowerCase();
                if (DICTIONARY.contains(lower)) {
                    corrected.append(word).append(" ");
                } else {
                    // Try to find a dictionary word with edit distance 1 (simple)
                    String suggestion = findClosestWord(lower);
                    if (suggestion != null) {
                        corrected.append(suggestion).append(" ");
                    } else {
                        corrected.append(word).append(" ");
                    }
                }
            }
            return corrected.toString().trim();
        });
    }

    private String findClosestWord(String word) {
        for (String dictWord: DICTIONARY) {
            if (isEditDistanceOne(word, dictWord)) {
                return dictWord;
            }
        }
        return null;
    }

    private boolean isEditDistanceOne(String s1, String s2) {
        int m = s1.length();
        int n = s2.length();

        // If length difference more than 1, can't be edit distance 1
        if (Math.abs(m - n) > 1) {
            return false;
        }

        int count = 0; // Count of edits
        int i = 0, j = 0;

        while (i < m && j < n) {
            if (s1.charAt(i) != s2.charAt(j)) {
                if (count == 1)
                    return false;

                if (m > n)
                    i++;
                else if (m < n)
                    j++;
                else {
                    i++;
                    j++;
                }

                count++;
            } else {
                i++;
                j++;
            }
        }

        if (i < m || j < n)
            count++;

        return count == 1;
    }
}
