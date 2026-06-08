package com.grades.sgms.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import java.time.LocalDateTime;

@Entity
@Table(name = "grades")
public class Grade {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "enrollment_id", nullable = false)
    private Enrollment enrollment;

    @DecimalMin("0.0") @DecimalMax("100.0")
    @Column(nullable = false)
    private Double score;

    @Column(name = "letter_grade")
    private String letterGrade;

    @Column(name = "graded_at")
    private LocalDateTime gradedAt;

    @PrePersist
    @PreUpdate
    protected void onSave() {
        gradedAt = LocalDateTime.now();
        letterGrade = calculateLetterGrade(score);
    }

    public static String calculateLetterGrade(double score) {
        if (score >= 90) return "A";
        if (score >= 80) return "B";
        if (score >= 70) return "C";
        if (score >= 60) return "D";
        return "F";
    }

    public static double gradeToGpaPoints(String letterGrade) {
        return switch (letterGrade) {
            case "A" -> 4.0;
            case "B" -> 3.0;
            case "C" -> 2.0;
            case "D" -> 1.0;
            default  -> 0.0;
        };
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Enrollment getEnrollment() { return enrollment; }
    public void setEnrollment(Enrollment enrollment) { this.enrollment = enrollment; }
    public Double getScore() { return score; }
    public void setScore(Double score) { this.score = score; }
    public String getLetterGrade() { return letterGrade; }
    public void setLetterGrade(String letterGrade) { this.letterGrade = letterGrade; }
    public LocalDateTime getGradedAt() { return gradedAt; }
}
