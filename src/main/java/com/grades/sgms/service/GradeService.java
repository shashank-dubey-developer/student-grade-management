package com.grades.sgms.service;

import com.grades.sgms.dto.GradeDTO;
import com.grades.sgms.dto.GpaReportDTO;
import com.grades.sgms.exception.ResourceNotFoundException;
import com.grades.sgms.model.Enrollment;
import com.grades.sgms.model.Grade;
import com.grades.sgms.model.Student;
import com.grades.sgms.repository.EnrollmentRepository;
import com.grades.sgms.repository.GradeRepository;
import com.grades.sgms.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class GradeService {

    private final GradeRepository gradeRepository;
    private final EnrollmentRepository enrollmentRepository;
    private final StudentRepository studentRepository;

    public GradeService(GradeRepository gradeRepository,
                        EnrollmentRepository enrollmentRepository,
                        StudentRepository studentRepository) {
        this.gradeRepository = gradeRepository;
        this.enrollmentRepository = enrollmentRepository;
        this.studentRepository = studentRepository;
    }

    public GradeDTO addGrade(GradeDTO dto) {
        Enrollment enrollment = enrollmentRepository.findById(dto.getEnrollmentId())
                .orElseThrow(() -> new ResourceNotFoundException("Enrollment not found: " + dto.getEnrollmentId()));
        Grade grade = new Grade();
        grade.setEnrollment(enrollment);
        grade.setScore(dto.getScore());
        return toDTO(gradeRepository.save(grade));
    }

    public GradeDTO updateGrade(Long gradeId, GradeDTO dto) {
        Grade grade = gradeRepository.findById(gradeId)
                .orElseThrow(() -> new ResourceNotFoundException("Grade not found: " + gradeId));
        grade.setScore(dto.getScore());
        return toDTO(gradeRepository.save(grade));
    }

    public List<GradeDTO> getGradesByEnrollment(Long enrollmentId) {
        return gradeRepository.findByEnrollmentId(enrollmentId)
                .stream().map(this::toDTO).collect(Collectors.toList());
    }

    public GpaReportDTO getGpaReport(Long studentId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found: " + studentId));

        List<Enrollment> enrollments = enrollmentRepository.findByStudentId(studentId);
        List<GpaReportDTO.CourseGradeDTO> courseGrades = new ArrayList<>();
        double totalWeightedPoints = 0;
        int totalCredits = 0;

        for (Enrollment enrollment : enrollments) {
            var latestGrade = gradeRepository
                    .findTopByEnrollmentIdOrderByGradedAtDesc(enrollment.getId());

            if (latestGrade.isPresent()) {
                Grade g = latestGrade.get();
                int credits = enrollment.getCourse().getCredits();
                double gpaPoints = Grade.gradeToGpaPoints(g.getLetterGrade());

                totalWeightedPoints += gpaPoints * credits;
                totalCredits += credits;

                courseGrades.add(new GpaReportDTO.CourseGradeDTO(
                        enrollment.getCourse().getName(),
                        enrollment.getCourse().getCourseCode(),
                        credits,
                        g.getScore(),
                        g.getLetterGrade(),
                        gpaPoints
                ));
            }
        }

        double gpa = totalCredits > 0
                ? Math.round((totalWeightedPoints / totalCredits) * 100.0) / 100.0
                : 0.0;

        return new GpaReportDTO(
                studentId,
                student.getFirstName() + " " + student.getLastName(),
                student.getEmail(),
                gpa,
                totalCredits,
                courseGrades
        );
    }

    private GradeDTO toDTO(Grade g) {
        GradeDTO dto = new GradeDTO();
        dto.setId(g.getId());
        dto.setEnrollmentId(g.getEnrollment().getId());
        dto.setScore(g.getScore());
        dto.setLetterGrade(g.getLetterGrade());
        return dto;
    }
}
