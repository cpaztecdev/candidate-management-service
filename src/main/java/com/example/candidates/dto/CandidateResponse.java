// CandidateResponse.java
package com.example.candidates.dto;

import java.time.LocalDate;

public class CandidateResponse {
    private Long id;
    private String firstName;
    private String lastName;
    private Integer age;
    private LocalDate birthDate;
    private LocalDate estimatedLifeEventDate;

    // getters y setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }

    public LocalDate getBirthDate() { return birthDate; }
    public void setBirthDate(LocalDate birthDate) { this.birthDate = birthDate; }

    public LocalDate getEstimatedLifeEventDate() { return estimatedLifeEventDate; }
    public void setEstimatedLifeEventDate(LocalDate estimatedLifeEventDate) { this.estimatedLifeEventDate = estimatedLifeEventDate; }
}
