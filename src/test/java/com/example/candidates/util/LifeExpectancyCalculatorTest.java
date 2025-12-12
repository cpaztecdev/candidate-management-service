package com.example.candidates.util;

import org.junit.jupiter.api.Test;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class LifeExpectancyCalculatorTest {

    @Test
    void testEstimateEventDate() {
        LocalDate birth = LocalDate.of(1990, 1, 1);

        LocalDate estimated = LifeExpectancyCalculator.estimateEventDate(birth, 34);

        assertNotNull(estimated);
        assertTrue(estimated.isAfter(birth));
    }
}
