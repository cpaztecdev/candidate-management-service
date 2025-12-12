package com.example.candidates.service;

import com.example.candidates.dto.CandidateRequest;
import com.example.candidates.dto.CandidateResponse;
import com.example.candidates.dto.MetricsResponse;

import java.util.List;

public interface CandidateService {

    CandidateResponse create(CandidateRequest request);

    List<CandidateResponse> listAll();

    MetricsResponse getMetrics();  // <-- método agregado aquí
}
