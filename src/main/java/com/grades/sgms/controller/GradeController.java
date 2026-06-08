package com.grades.sgms.controller;

import com.grades.sgms.dto.GradeDTO;
import com.grades.sgms.dto.GpaReportDTO;
import com.grades.sgms.service.GradeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/grades")
public class GradeController {

    private final GradeService gradeService;

    public GradeController(GradeService gradeService) {
        this.gradeService = gradeService;
    }

    @PostMapping
    public ResponseEntity<GradeDTO> addGrade(@Valid @RequestBody GradeDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(gradeService.addGrade(dto));
    }

    @PutMapping("/{gradeId}")
    public ResponseEntity<GradeDTO> updateGrade(@PathVariable Long gradeId, @Valid @RequestBody GradeDTO dto) {
        return ResponseEntity.ok(gradeService.updateGrade(gradeId, dto));
    }

    @GetMapping("/enrollment/{enrollmentId}")
    public ResponseEntity<List<GradeDTO>> getByEnrollment(@PathVariable Long enrollmentId) {
        return ResponseEntity.ok(gradeService.getGradesByEnrollment(enrollmentId));
    }

    @GetMapping("/report/student/{studentId}")
    public ResponseEntity<GpaReportDTO> getGpaReport(@PathVariable Long studentId) {
        return ResponseEntity.ok(gradeService.getGpaReport(studentId));
    }
}
