package com.example.candidates.service;

import com.example.candidates.dto.CandidateRequest;
import com.example.candidates.dto.CandidateResponse;
import com.example.candidates.dto.MetricsResponse;
import com.example.candidates.entity.Candidate;
import com.example.candidates.mapper.CandidateMapper;
import com.example.candidates.repository.CandidateRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class CandidateServiceImpl implements CandidateService {

    private final CandidateRepository repository;

    public CandidateServiceImpl(CandidateRepository repository) {
        this.repository = repository;
    }

    @Override
    public CandidateResponse create(CandidateRequest request) {
        Candidate entity = CandidateMapper.toEntity(request);
        Candidate saved = repository.save(entity);
        return CandidateMapper.toResponse(saved);
    }

    @Override
    public List<CandidateResponse> listAll() {
        return repository.findAll()
                .stream()
                .map(CandidateMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public MetricsResponse getMetrics() {
        Double avg = repository.findAverageAge();
        Double stddev = repository.findAgeStdDevNative();
        MetricsResponse m = new MetricsResponse();
        m.setAverageAge(avg == null ? 0.0 : avg);
        m.setStddevAge(stddev == null ? 0.0 : stddev);
        m.setCount(repository.count());
        return m;
    }
}
