package com.grades.sgms.service;

import com.grades.sgms.dto.CourseDTO;
import com.grades.sgms.exception.DuplicateResourceException;
import com.grades.sgms.exception.ResourceNotFoundException;
import com.grades.sgms.model.Course;
import com.grades.sgms.repository.CourseRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CourseService {

    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public List<CourseDTO> getAllCourses() {
        return courseRepository.findAll()
                .stream().map(this::toDTO).collect(Collectors.toList());
    }

    public CourseDTO getCourseById(Long id) {
        return toDTO(findOrThrow(id));
    }

    public CourseDTO createCourse(CourseDTO dto) {
        if (courseRepository.existsByCourseCode(dto.getCourseCode())) {
            throw new DuplicateResourceException("Course code " + dto.getCourseCode() + " already exists");
        }
        Course course = new Course();
        course.setName(dto.getName());
        course.setCourseCode(dto.getCourseCode());
        course.setDescription(dto.getDescription());
        course.setCredits(dto.getCredits());
        return toDTO(courseRepository.save(course));
    }

    public CourseDTO updateCourse(Long id, CourseDTO dto) {
        Course course = findOrThrow(id);
        course.setName(dto.getName());
        course.setDescription(dto.getDescription());
        course.setCredits(dto.getCredits());
        return toDTO(courseRepository.save(course));
    }

    public void deleteCourse(Long id) {
        findOrThrow(id);
        courseRepository.deleteById(id);
    }

    private Course findOrThrow(Long id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found with id: " + id));
    }

    private CourseDTO toDTO(Course c) {
        CourseDTO dto = new CourseDTO();
        dto.setId(c.getId());
        dto.setName(c.getName());
        dto.setCourseCode(c.getCourseCode());
        dto.setDescription(c.getDescription());
        dto.setCredits(c.getCredits());
        return dto;
    }
}
