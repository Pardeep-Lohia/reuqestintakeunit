package com.apoa.reuqestintakeunit.pipeline;


import java.util.List;

import org.springframework.stereotype.Component;

import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

import com.apoa.reuqestintakeunit.dto.AcceptanceResponse;
import com.apoa.reuqestintakeunit.dto.IncomingRequestDTO;
import com.apoa.reuqestintakeunit.dto.AnalysisHints;
import com.apoa.reuqestintakeunit.services.ComplexityAnalyzerService;
import com.apoa.reuqestintakeunit.services.LanguageDetectioService;
import com.apoa.reuqestintakeunit.services.MetadataService;
import com.apoa.reuqestintakeunit.services.NoiseCleanupService;
import com.apoa.reuqestintakeunit.services.SanitizationService;
import com.apoa.reuqestintakeunit.services.SafetyPreFilterService;
import com.apoa.reuqestintakeunit.services.SlangExpansionService;
import com.apoa.reuqestintakeunit.services.SpellCorrectionService;
import com.apoa.reuqestintakeunit.services.ToneNeutralizationService;
import com.apoa.reuqestintakeunit.services.MinimizedPromptService;
import com.apoa.reuqestintakeunit.services.NormalizationService;

import jakarta.validation.ValidationException;

@Component
public class IntakePipeline {

    private final NormalizationService normalizationService;
    private final LanguageDetectioService languageService;
    private final SanitizationService sanitizationService;
    private final ComplexityAnalyzerService complexityService;
    private final MetadataService metadataService;

    private final NoiseCleanupService noiseCleanupService;
    private final SpellCorrectionService spellCorrectionService;
    private final SlangExpansionService slangExpansionService;
    private final ToneNeutralizationService toneNeutralizationService;
    private final SafetyPreFilterService safetyPreFilterService;
    private final MinimizedPromptService minimizedPromptService;

    public IntakePipeline(
            NormalizationService normalizationService,
            LanguageDetectioService languageService,
            SanitizationService sanitizationService,
            ComplexityAnalyzerService complexityService,
            MetadataService metadataService,
            NoiseCleanupService noiseCleanupService,
            SpellCorrectionService spellCorrectionService,
            SlangExpansionService slangExpansionService,
            ToneNeutralizationService toneNeutralizationService,
            SafetyPreFilterService safetyPreFilterService,
            MinimizedPromptService minimizedPromptService) {
        this.normalizationService = normalizationService;
        this.languageService = languageService;
        this.sanitizationService = sanitizationService;
        this.complexityService = complexityService;
        this.metadataService = metadataService;
        this.noiseCleanupService = noiseCleanupService;
        this.spellCorrectionService = spellCorrectionService;
        this.slangExpansionService = slangExpansionService;
        this.toneNeutralizationService = toneNeutralizationService;
        this.safetyPreFilterService = safetyPreFilterService;
        this.minimizedPromptService = minimizedPromptService;
    }

    public Mono<AcceptanceResponse> process(IncomingRequestDTO request) {
        return Mono.just(request)
                .map(req -> req.getCommand().getRawPrompt())

                // STEP 1: Validation
                .flatMap(prompt -> validate(prompt).thenReturn(prompt))

                // STEP 2: Normalization
                .flatMap(normalizationService::normalize)

                // STEP 3: Noise cleanup
                .flatMap(noiseCleanupService::cleanNoise)

                // STEP 4: Spell Correction
                .flatMap(spellCorrectionService::correctSpelling)

                // STEP 5: Slang Expansion
                .flatMap(slangExpansionService::expandSlang)

                // STEP 6: Tone Neutralization
                .flatMap(toneNeutralizationService::neutralizeTone)

                // STEP 7: Safety Pre-filtering (unsafe content check)
                .flatMap(toneNeutralized -> safetyPreFilterService.containsUnsafeContent(toneNeutralized)
                        .flatMap(unsafeContentDetected -> sanitizationService.sanitizeAndValidate(toneNeutralized)
                                .map(sanitized -> new ContextWithFlags(sanitized, unsafeContentDetected))
                        ))

                // STEP 8: Language Detection (convert LanguageResult → ProcessingContext)
                .flatMap(context -> languageService.detectLanguage(context.cleanedPrompt)
                        .map(langResult -> new FinalProcessingContext(
                                context.cleanedPrompt,         // cleaned prompt
                                langResult.language(),          // String
                                context.unsafeContentDetected
                        ))
                )

                // STEP 9: NLP Prep + Metadata Build + Minimized Prompt Generation
                .flatMap(context -> {
                    String cleaned = context.cleanedPrompt();
                    String language = context.language();

                    String[] tokens = cleaned.split("\\s+");
                    List<String> keywords = complexityService.extractKeywords(cleaned);

                    return minimizedPromptService
                    .minimize(cleaned, keywords)
                    .map(minimizedPrompt -> new ProcessingContextWithMinimizedPrompt(
                                minimizedPrompt,
                                cleaned,
                                language,
                                tokens,
                                keywords,
                                context.unsafeContentDetected()
                        ));
                })

                // STEP 10: Build final AcceptanceResponse with minimized prompt
                .map(minimizedContext -> {
                    metadataService.audit(request.getMeta().getRequestId(), minimizedContext.cleanedPrompt);

                    // For flags aggressive and slangDetected, use simple heuristics for demonstration:
                    boolean aggressiveFlag = !minimizedContext.cleanedPrompt.equals(request.getCommand().getRawPrompt());
                    boolean slangDetectedFlag = !minimizedContext.cleanedPrompt.equals(request.getCommand().getRawPrompt());

                    AnalysisHints.Flags flags = new AnalysisHints.Flags(
                            aggressiveFlag,
                            slangDetectedFlag,
                            minimizedContext.unsafeContentDetected()
                    );

                    AnalysisHints analysisHints = new AnalysisHints(
                            false,
                            false,
                            false,
                            complexityService.calculateRiskLevel(minimizedContext.cleanedPrompt),
                            complexityService.calculateComplexity(minimizedContext.cleanedPrompt),
                            false,
                            flags
                    );

                    return buildResponse(request,
                        minimizedContext.minimizedPrompt,
                        minimizedContext.language,
                        minimizedContext.tokens,
                        minimizedContext.keywords,
                        analysisHints);
                })
                .subscribeOn(Schedulers.boundedElastic());
    }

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

    private AcceptanceResponse buildResponse(
            IncomingRequestDTO request,
            String minimizedPrompt,
            String language,
            String[] tokens,
            List<String> keywords,
            AnalysisHints analysisHints) {

        return new AcceptanceResponse(
                request.getMeta().getRequestId(),
                request.getMeta().getSessionId(),
                request.getMeta().getUserId(),

                new com.apoa.reuqestintakeunit.dto.Prompt(
                        request.getCommand().getRawPrompt(),
                        minimizedPrompt,
                        language,
                        request.getCommand().getInputMode(),
                        request.getCommand().getContentType()),

                analysisHints,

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

    private record ContextWithFlags(String cleanedPrompt, boolean unsafeContentDetected) {}

    private record FinalProcessingContext(String cleanedPrompt, String language, boolean unsafeContentDetected) {}

    private record ProcessingContextWithMinimizedPrompt(
        String minimizedPrompt,
        String cleanedPrompt,
        String language,
        String[] tokens,
        List<String> keywords,
        boolean unsafeContentDetected
    ) {}
}
