package com.grades.sgms.service;

import com.grades.sgms.dto.StudentDTO;
import com.grades.sgms.exception.ResourceNotFoundException;
import com.grades.sgms.exception.DuplicateResourceException;
import com.grades.sgms.model.Student;
import com.grades.sgms.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public List<StudentDTO> getAllStudents() {
        return studentRepository.findAll()
                .stream().map(this::toDTO).collect(Collectors.toList());
    }

    public StudentDTO getStudentById(Long id) {
        return toDTO(findOrThrow(id));
    }

    public StudentDTO createStudent(StudentDTO dto) {
        if (studentRepository.existsByEmail(dto.getEmail())) {
            throw new DuplicateResourceException("Student with email " + dto.getEmail() + " already exists");
        }
        Student student = new Student();
        student.setFirstName(dto.getFirstName());
        student.setLastName(dto.getLastName());
        student.setEmail(dto.getEmail());
        return toDTO(studentRepository.save(student));
    }

    public StudentDTO updateStudent(Long id, StudentDTO dto) {
        Student student = findOrThrow(id);
        student.setFirstName(dto.getFirstName());
        student.setLastName(dto.getLastName());
        if (!student.getEmail().equals(dto.getEmail())) {
            if (studentRepository.existsByEmail(dto.getEmail())) {
                throw new DuplicateResourceException("Email already in use");
            }
            student.setEmail(dto.getEmail());
        }
        return toDTO(studentRepository.save(student));
    }

    public void deleteStudent(Long id) {
        findOrThrow(id);
        studentRepository.deleteById(id);
    }

    private Student findOrThrow(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));
    }

    private StudentDTO toDTO(Student s) {
        StudentDTO dto = new StudentDTO();
        dto.setId(s.getId());
        dto.setFirstName(s.getFirstName());
        dto.setLastName(s.getLastName());
        dto.setEmail(s.getEmail());
        return dto;
    }
}
