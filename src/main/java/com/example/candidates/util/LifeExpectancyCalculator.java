package com.example.candidates.util;

import java.time.LocalDate;

public class LifeExpectancyCalculator {

    public static LocalDate estimateEventDate(LocalDate birthDate, Integer age) {
        if (birthDate == null || age == null) {
            return null;
        }
        int expectedLifeYears = 80; // por ejemplo, esperanza de vida
        int yearsLeft = expectedLifeYears - age;
        return birthDate.plusYears(expectedLifeYears);
    }
}
