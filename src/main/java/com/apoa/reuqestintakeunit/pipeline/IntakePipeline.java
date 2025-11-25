package com.apoa.reuqestintakeunit.pipeline;

import java.util.List;

import org.springframework.stereotype.Component;

import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

import com.apoa.reuqestintakeunit.dto.AcceptanceResponse;
import com.apoa.reuqestintakeunit.dto.IncomingRequestDTO;
import com.apoa.reuqestintakeunit.services.ComplexityAnalyzerService;
import com.apoa.reuqestintakeunit.services.LanguageDetectioService;
import com.apoa.reuqestintakeunit.services.MetadataService;
import com.apoa.reuqestintakeunit.services.NormalizationService;
import com.apoa.reuqestintakeunit.services.SanitizationService;

import jakarta.validation.ValidationException;

@Component
public class IntakePipeline {

    private final NormalizationService normalizationService;
    private final LanguageDetectioService languageService;
    private final SanitizationService sanitizationService;
    private final ComplexityAnalyzerService complexityService;
    private final MetadataService metadataService;

    public IntakePipeline(
            NormalizationService normalizationService,
            LanguageDetectioService languageService,
            SanitizationService sanitizationService,
            ComplexityAnalyzerService complexityService,
            MetadataService metadataService) {

        this.normalizationService = normalizationService;
        this.languageService = languageService;
        this.sanitizationService = sanitizationService;
        this.complexityService = complexityService;
        this.metadataService = metadataService;
    }

public Mono<AcceptanceResponse> process(IncomingRequestDTO request) {
    return Mono.just(request)
            .map(req -> req.getCommand().getRawPrompt())

            // STEP 1: Validation
            .flatMap(prompt -> validate(prompt).thenReturn(prompt))

            // STEP 2: Normalization
            .flatMap(normalizationService::normalize)

            // STEP 3: Language Detection (convert LanguageResult → ProcessingContext)
            .flatMap(normalized -> languageService.detectLanguage(normalized)
                    .map(langResult -> new ProcessingContext(
                            langResult.normalizedPrompt(),  // normalized prompt
                            langResult.language()           // String
                    ))
            )

            // STEP 4 & 5: Cleaning, sanitization & security scan combined
            .flatMap(context -> sanitizationService.sanitizeAndValidate(context.cleanedPrompt())
                    .map(cleaned -> new ProcessingContext(
                            cleaned,                        // cleaned prompt
                            context.language()              // keep language
                    ))
            )

            // STEP 6: NLP Prep + Metadata Build
            .map(context -> {
                String cleaned = context.cleanedPrompt();
                String language = context.language();

                String[] tokens = cleaned.split("\\s+");
                List<String> keywords = complexityService.extractKeywords(cleaned);

                metadataService.audit(request.getMeta().getRequestId(), cleaned);

                return buildResponse(request, cleaned, language, tokens, keywords);
            })
            .subscribeOn(Schedulers.boundedElastic());
}




    /* ---------------- VALIDATION ---------------- */

    private Mono<Void> validate(String prompt) {

        return Mono.fromRunnable(() -> {

            if (prompt == null)
                throw new ValidationException("Prompt is null");

            String normalized = prompt.trim();

            if (normalized.isEmpty())
                throw new ValidationException("Prompt is blank");

            if (normalized.length() > 5000)
                throw new ValidationException("Prompt exceeds 5000 characters");

            if (normalized.matches(".*(rm -rf|shutdown|format c:|<script>|powershell -Command).*"))
                throw new ValidationException("Unsafe command detected");

        });
    }

    /* ---------------- RESPONSE BUILDER ---------------- */

    private AcceptanceResponse buildResponse(
            IncomingRequestDTO request,
            String cleaned,
            String language,
            String[] tokens,
            List<String> keywords) {

        return new AcceptanceResponse(
                request.getMeta().getRequestId(),
                request.getMeta().getSessionId(),
                request.getMeta().getUserId(),

                new com.apoa.reuqestintakeunit.dto.Prompt(
                        request.getCommand().getRawPrompt(),
                        cleaned,
                        language,
                        request.getCommand().getInputMode(),
                        request.getCommand().getContentType()),

                new com.apoa.reuqestintakeunit.dto.AnalysisHints(
                        false,
                        false,
                        false,
                        complexityService.calculateRiskLevel(cleaned),
                        complexityService.calculateComplexity(cleaned),
                        false),

                new com.apoa.reuqestintakeunit.dto.NLPReady(
                        tokens,
                        keywords,
                        true),

                new com.apoa.reuqestintakeunit.dto.SystemContext(
                        request.getContext().getOs(),
                        request.getContext().getDevice() != null ? request.getContext().getDevice() : "Unknown Device",
                        request.getContext().getTimezone() != null ? request.getContext().getTimezone() : "UTC",
                        request.getContext().getLocale() != null ? request.getContext().getLocale() : "en-US"),

                new com.apoa.reuqestintakeunit.dto.RoutingMeta(
                        request.getMeta().getPriority(),
                        request.getControlFlags().isAsyncAllowed(),
                        request.getControlFlags().isRequiresConfirmation(),
                        request.getControlFlags().isAllowSystemExecution()),

                new com.apoa.reuqestintakeunit.dto.Trace(
                        request.getTrace().getCorrelationId(),
                        request.getTrace().getOrigin(),
                        request.getTrace().getTimestamp()));
    }

    /* ---------------- CONTEXT HOLDER ---------------- */

    private record ProcessingContext(
            String cleanedPrompt,
            String language) {
    }
}
