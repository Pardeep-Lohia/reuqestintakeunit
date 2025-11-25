package com.apoa.reuqestintakeunit.controller;

import com.apoa.reuqestintakeunit.dto.AcceptanceResponse;
import com.apoa.reuqestintakeunit.dto.IncomingRequestDTO;
import com.apoa.reuqestintakeunit.pipeline.IntakePipeline;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/intake")
public class IntakeController {

    private final IntakePipeline intakePipeline;

    public IntakeController(IntakePipeline intakePipeline) {
        this.intakePipeline = intakePipeline;
    }

    @PostMapping("/request")
    public Mono<AcceptanceResponse> receiveRequest(@Valid @RequestBody IncomingRequestDTO request) {
        return intakePipeline.process(request);
    }
}
