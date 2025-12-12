package com.example.candidates.mapper;

import com.example.candidates.dto.CandidateRequest;
import com.example.candidates.dto.CandidateResponse;
import com.example.candidates.entity.Candidate;
import com.example.candidates.util.LifeExpectancyCalculator;

public class CandidateMapper {

    public static Candidate toEntity(CandidateRequest req) {
        Candidate c = new Candidate();
        c.setFirstName(req.getFirstName());
        c.setLastName(req.getLastName());
        c.setAge(req.getAge());
        c.setBirthDate(req.getBirthDate());
        return c;
    }

    public static CandidateResponse toResponse(Candidate entity) {
        CandidateResponse r = new CandidateResponse();
        r.setId(entity.getId());
        r.setFirstName(entity.getFirstName());
        r.setLastName(entity.getLastName());
        r.setAge(entity.getAge());
        r.setBirthDate(entity.getBirthDate());
        //r.setEstimatedLifeEventDate(LifeExpectancyCalculator.estimateEventDate(entity.getBirthDate(), entity.getAge()));
        r.setEstimatedLifeEventDate(null);
        return r;
    }
}
