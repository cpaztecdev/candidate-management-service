package com.example.candidates.service;

import com.example.candidates.dto.CandidateRequest;
import com.example.candidates.dto.CandidateResponse;
import com.example.candidates.dto.MetricsResponse;
import com.example.candidates.entity.Candidate;
import com.example.candidates.mapper.CandidateMapper;
import com.example.candidates.repository.CandidateRepository;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import java.time.LocalDate;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CandidateServiceImplTest {

    CandidateRepository repository = Mockito.mock(CandidateRepository.class);
    CandidateServiceImpl service = new CandidateServiceImpl(repository);

    @Test
    void testCreate() {
        CandidateRequest req = new CandidateRequest();
        req.setFirstName("Luis");
        req.setLastName("Gomez");
        req.setAge(40);
        req.setBirthDate(LocalDate.of(1984, 5, 5));

        Candidate saved = CandidateMapper.toEntity(req);
        saved.setId(10L);

        when(repository.save(any(Candidate.class))).thenReturn(saved);

        CandidateResponse resp = service.create(req);

        assertEquals(10L, resp.getId());
        assertEquals("Luis", resp.getFirstName());
    }

    @Test
    void testGetMetrics() {
        when(repository.findAverageAge()).thenReturn(35.0);
        when(repository.findAgeStdDevNative()).thenReturn(5.0);
        when(repository.count()).thenReturn(10L);

        MetricsResponse m = service.getMetrics();

        assertEquals(35.0, m.getAverageAge());
        assertEquals(5.0, m.getStddevAge());
        assertEquals(10, m.getCount());
    }
}
