package com.example.candidates.controller;

import com.example.candidates.dto.*;
import com.example.candidates.service.CandidateService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/candidates")
public class CandidateController {

    private final CandidateService service;

    public CandidateController(CandidateService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<CandidateResponse> create(@Valid @RequestBody CandidateRequest request) {
        CandidateResponse response = service.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<CandidateResponse>> listAll() {
        return ResponseEntity.ok(service.listAll());
    }

    @GetMapping("/metrics")
    public ResponseEntity<MetricsResponse> metrics() {
        return ResponseEntity.ok(service.getMetrics());
    }
}
