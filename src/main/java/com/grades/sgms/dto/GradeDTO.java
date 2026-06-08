package com.grades.sgms.dto;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

public class GradeDTO {
    private Long id;

    @NotNull
    private Long enrollmentId;

    @DecimalMin("0.0") @DecimalMax("100.0")
    @NotNull(message = "Score is required")
    private Double score;

    private String letterGrade;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getEnrollmentId() { return enrollmentId; }
    public void setEnrollmentId(Long enrollmentId) { this.enrollmentId = enrollmentId; }
    public Double getScore() { return score; }
    public void setScore(Double score) { this.score = score; }
    public String getLetterGrade() { return letterGrade; }
    public void setLetterGrade(String letterGrade) { this.letterGrade = letterGrade; }
}
