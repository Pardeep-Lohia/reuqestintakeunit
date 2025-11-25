package com.apoa.reuqestintakeunit.services;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Service;
@Service
public class ComplexityAnalyzerService {

    public List<String> extractKeywords(String cleaned) {
        return Arrays.stream(cleaned.split(" "))
                .filter(word -> word.length() > 4)
                .toList();
    }

    public String calculateRiskLevel(String cleaned) {
        int length = cleaned.length();
        if (length < 50) return "LOW";
        if (length < 150) return "MEDIUM";
        return "HIGH";
    }

    public String calculateComplexity(String cleaned) {
        int wordCount = cleaned.split(" ").length;
        if (wordCount < 20) return "SIMPLE";
        if (wordCount < 50) return "MODERATE";
        return "COMPLEX";
    }
    
}
