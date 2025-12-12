package com.example.candidates.mapper;

import com.example.candidates.dto.CandidateRequest;
import com.example.candidates.dto.CandidateResponse;
import com.example.candidates.entity.Candidate;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class CandidateMapperTest {

    @Test
    void testToEntity() {
        CandidateRequest req = new CandidateRequest();
        req.setFirstName("John");
        req.setLastName("Doe");
        req.setAge(30);
        req.setBirthDate(LocalDate.of(1994, 1, 1));

        Candidate c = CandidateMapper.toEntity(req);

        assertEquals("John", c.getFirstName());
        assertEquals("Doe", c.getLastName());
        assertEquals(30, c.getAge());
        assertEquals(LocalDate.of(1994,1,1), c.getBirthDate());
    }

    @Test
    void testToResponse() {
        Candidate entity = new Candidate();
        entity.setId(1L);
        entity.setFirstName("Ana");
        entity.setLastName("Perez");
        entity.setAge(25);
        entity.setBirthDate(LocalDate.of(1999, 3, 3));

        CandidateResponse resp = CandidateMapper.toResponse(entity);

        assertEquals(1L, resp.getId());
        assertEquals("Ana", resp.getFirstName());
        assertNotNull(resp.getEstimatedLifeEventDate());
    }
}
