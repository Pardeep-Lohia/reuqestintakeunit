# Request Intake Unit

## Project Overview
The Request Intake Unit is a reactive Java Spring Boot service designed to accept, process, and respond to incoming requests with complex sanitization, normalization, language detection, and analysis. This project exposes a REST API for receiving requests, performs a series of validation and processing steps on incoming prompts, and returns detailed structured responses including analysis hints, NLP-ready tokens, metadata, and traceability information.

## Project Structure and File Significance

### Main Application
- `ReuqestintakeunitApplication.java`: The Spring Boot application entry point that boots up the service.

### Controller
- `controller/IntakeController.java`: Exposes REST API endpoint `/api/intake/request` to accept incoming requests as JSON, validate, and forward them for processing in the pipeline. Uses reactive programming (Reactor Mono) for asynchronous processing.

### Pipeline
- `pipeline/IntakePipeline.java`: Core processing pipeline orchestrating request validation, normalization, language detection, sanitization, complexity analysis, metadata auditing, and constructing the response. Uses various service components for each step and returns a reactive `Mono<AcceptanceResponse>`.

### DTO (Data Transfer Objects)
This package contains the models representing input and output data structures transmitted over the API.
- `IncomingRequestDTO.java`: Represents the incoming request structure with nested components for meta, context, command, control flags, and trace information.
- `AcceptanceResponse.java`: Represents the processed response containing request metadata, prompt details, NLP analysis hints, system context, routing metadata, and trace information.
- `Prompt.java`: DTO for storing original and normalized prompt data, language, input mode, and content type.
- `AnalysisHints.java`: Provides safety and complexity hints like risk levels, presence of file operations, or multi-step workflow requirements.
- `NLPReady.java`: Contains NLP tokens, lemmatized tokens, and flag indicating if stopwords are removed.
- `SystemContext.java`: Holds system-related metadata such as OS, device, timezone, and locale.
- `RoutingMeta.java`: Metadata related to routing priority, asynchronous allowance, confirmation, and execution permissions.
- `Trace.java`: Traceability information like correlation ID, origin, and timestamp.
- Other DTOs such as `Meta.java`, `Context.java`, `ControlFlags.java`, `Command.java` define nested request components.

### Security
This package provides security configurations and mechanisms.
- `SecurityConfig.java`: Configures Spring Security rules. Disables CSRF and allows unauthenticated access to `/api/intake/**` endpoints.
- `ReplayProtectionService.java`: Provides replay attack protection by hashing incoming requests and detecting duplicates to prevent replayed inputs.
- `SecurityAuditLogger.java`: Wraps an SLF4J logger to log security violation warnings.
- `JwtFilter.java` (file listed but not analyzed): Likely handles JWT authentication filtering.

### Services
These services encapsulate specific business logic and processing steps.
- `NormalizationService.java`: Normalizes input prompts by trimming, collapsing multiple spaces, and normalizing line breaks and tabs.
- `LanguageDetectioService.java`: Detects input language (supports Hindi, French, and defaults to English) using pattern matching and returns reactive Mono.
- `SanitizationService.java`: Sanitizes input by validating length, detecting malicious patterns, enforcing replay protection, normalizing Unicode, and escaping HTML. Logs security issues.
- `ComplexityAnalyzerService.java`: Analyzes prompt complexity, calculates risk levels based on length, extracts keywords, and categorizes complexity.
- `MetadataService.java`: Audits requests by logging request ID and input hash.
- Other classes like `LanguageResult.java` represent simple result records.

## Possible Enhancements
- Extend language detection for broader language support using advanced NLP libraries.
- Improve sanitization with more robust injection and XSS pattern detection.
- Add rate limiting and authentication/authorization to secure the intake endpoint.
- Enhance ReplayProtectionService by persisting hashes or using TTL caches to handle restarts and memory usage.
- Add better logging and monitoring for pipeline stages.
- Add unit and integration tests for robustness.
- Implement async processing with feedback mechanisms for long-running requests.
- Improve DTOs with builder patterns and immutability for thread safety.
- Integrate with downstream systems for further processing or routing of accepted requests.

## Summary
This service provides a modular, reactive, and secure pipeline for intake and processing of requests with a strong focus on input validation, normalization, sanitization, linguistic analysis, and traceability. Its layered design allows easy extension and integration with other components in a larger system.

---
