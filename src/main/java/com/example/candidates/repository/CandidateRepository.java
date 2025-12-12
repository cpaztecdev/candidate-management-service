package com.example.candidates.repository;

import com.example.candidates.entity.Candidate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface CandidateRepository extends JpaRepository<Candidate, Long> {

    @Query("SELECT AVG(c.age) FROM Candidate c")
    Double findAverageAge();

    // for std dev, we can calculate in Java after fetching ages,
    // or use native SQL if MySQL supports STDDEV_POP
    @Query(value = "SELECT STDDEV_POP(age) FROM candidates", nativeQuery = true)
    Double findAgeStdDevNative();
}
