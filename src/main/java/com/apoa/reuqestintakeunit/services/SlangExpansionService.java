package com.apoa.reuqestintakeunit.services;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.annotation.PostConstruct;

import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.io.IOException;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
public class SlangExpansionService {

    private Map<String, String> slangDictionary;
    private Pattern slangPattern;

    @PostConstruct
    public void init() {
        try {
            ClassPathResource resource = new ClassPathResource("slang.json");
            ObjectMapper mapper = new ObjectMapper();
            slangDictionary = mapper.readValue(resource.getInputStream(), new TypeReference<Map<String, String>>() {});
            String patternString = "\\b(" + String.join("|", slangDictionary.keySet()) + ")\\b";
            slangPattern = Pattern.compile(patternString, Pattern.CASE_INSENSITIVE);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load slang dictionary", e);
        }
    }

    public Mono<String> expandSlang(String input) {
        return Mono.fromSupplier(() -> {
            if (input == null || input.isEmpty()) {
                return "";
            }
            Matcher matcher = slangPattern.matcher(input);
            StringBuffer sb = new StringBuffer();
            boolean foundSlang = false;
            while (matcher.find()) {
                String slangWord = matcher.group(1).toLowerCase();
                String expansion = slangDictionary.get(slangWord);
                if (expansion != null) {
                    foundSlang = true;
                    matcher.appendReplacement(sb, expansion);
                }
            }
            matcher.appendTail(sb);
            // For flagging slang detected, flag can be returned via a wrapper DTO if needed.
            return sb.toString();
        });
    }
}
