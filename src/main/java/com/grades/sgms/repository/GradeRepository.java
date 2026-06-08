package com.grades.sgms.repository;

import com.grades.sgms.model.Grade;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface GradeRepository extends JpaRepository<Grade, Long> {
    List<Grade> findByEnrollmentId(Long enrollmentId);
    Optional<Grade> findTopByEnrollmentIdOrderByGradedAtDesc(Long enrollmentId);

    @Query("SELECT g FROM Grade g WHERE g.enrollment.student.id = :studentId")
    List<Grade> findAllByStudentId(Long studentId);
}
