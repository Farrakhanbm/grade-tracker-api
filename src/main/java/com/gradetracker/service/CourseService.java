package com.gradetracker.service;

import com.gradetracker.dto.Dto;
import com.gradetracker.exception.ApiException;
import com.gradetracker.model.Course;
import com.gradetracker.repository.CourseRepository;
import com.gradetracker.repository.GradeRepository;
import com.gradetracker.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CourseService {

    private final CourseRepository courseRepository;
    private final UserRepository userRepository;
    private final GradeRepository gradeRepository;

    public Dto.CourseResponse createCourse(Dto.CourseRequest req, Long instructorId) {
        if (courseRepository.existsByCode(req.getCode()))
            throw new ApiException("Course code already exists", HttpStatus.CONFLICT);

        var instructor = userRepository.findById(instructorId)
                .orElseThrow(() -> new ApiException("Instructor not found", HttpStatus.NOT_FOUND));

        Course course = Course.builder()
                .name(req.getName())
                .code(req.getCode().toUpperCase())
                .description(req.getDescription())
                .creditHours(req.getCreditHours())
                .instructor(instructor)
                .build();

        return toResponse(courseRepository.save(course));
    }

    public List<Dto.CourseResponse> getAllCourses() {
        return courseRepository.findAll().stream()
                .map(this::toResponse).collect(Collectors.toList());
    }

    public Dto.CourseResponse getCourseById(Long id) {
        return courseRepository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new ApiException("Course not found", HttpStatus.NOT_FOUND));
    }

    public Dto.CourseResponse updateCourse(Long id, Dto.CourseRequest req) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new ApiException("Course not found", HttpStatus.NOT_FOUND));

        course.setName(req.getName());
        course.setDescription(req.getDescription());
        course.setCreditHours(req.getCreditHours());

        return toResponse(courseRepository.save(course));
    }

    public void deleteCourse(Long id) {
        if (!courseRepository.existsById(id))
            throw new ApiException("Course not found", HttpStatus.NOT_FOUND);
        courseRepository.deleteById(id);
    }

    private Dto.CourseResponse toResponse(Course c) {
        Double avg = gradeRepository.findAverageScoreByCourseId(c.getId());
        return Dto.CourseResponse.builder()
                .id(c.getId())
                .name(c.getName())
                .code(c.getCode())
                .description(c.getDescription())
                .creditHours(c.getCreditHours())
                .instructorName(c.getInstructor() != null ? c.getInstructor().getName() : null)
                .averageScore(avg != null ? Math.round(avg * 100.0) / 100.0 : null)
                .build();
    }
}
