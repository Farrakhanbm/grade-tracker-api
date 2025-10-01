package com.gradetracker.service;

import com.gradetracker.dto.Dto;
import com.gradetracker.exception.ApiException;
import com.gradetracker.model.Course;
import com.gradetracker.model.Grade;
import com.gradetracker.model.User;
import com.gradetracker.repository.CourseRepository;
import com.gradetracker.repository.GradeRepository;
import com.gradetracker.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class GradeService {

    private final GradeRepository gradeRepository;
    private final UserRepository userRepository;
    private final CourseRepository courseRepository;

    public Dto.GradeResponse addGrade(Dto.GradeRequest req) {
        User student = userRepository.findById(req.getStudentId())
                .orElseThrow(() -> new ApiException("Student not found", HttpStatus.NOT_FOUND));
        Course course = courseRepository.findById(req.getCourseId())
                .orElseThrow(() -> new ApiException("Course not found", HttpStatus.NOT_FOUND));

        Grade grade = Grade.builder()
                .student(student)
                .course(course)
                .assignment(req.getAssignment())
                .score(req.getScore())
                .maxScore(req.getMaxScore())
                .type(req.getType())
                .notes(req.getNotes())
                .gradedAt(LocalDateTime.now())
                .build();

        return toResponse(gradeRepository.save(grade));
    }

    public Dto.GradeResponse updateGrade(Long id, Dto.GradeRequest req) {
        Grade grade = gradeRepository.findById(id)
                .orElseThrow(() -> new ApiException("Grade not found", HttpStatus.NOT_FOUND));

        grade.setAssignment(req.getAssignment());
        grade.setScore(req.getScore());
        grade.setMaxScore(req.getMaxScore());
        grade.setType(req.getType());
        grade.setNotes(req.getNotes());
        grade.setGradedAt(LocalDateTime.now());

        return toResponse(gradeRepository.save(grade));
    }

    public void deleteGrade(Long id) {
        if (!gradeRepository.existsById(id))
            throw new ApiException("Grade not found", HttpStatus.NOT_FOUND);
        gradeRepository.deleteById(id);
    }

    public List<Dto.GradeResponse> getGradesByStudent(Long studentId) {
        return gradeRepository.findByStudentId(studentId)
                .stream().map(this::toResponse).collect(Collectors.toList());
    }

    public List<Dto.GradeResponse> getGradesByCourse(Long courseId) {
        return gradeRepository.findByCourseId(courseId)
                .stream().map(this::toResponse).collect(Collectors.toList());
    }

    public Dto.StudentStats getStudentStats(Long studentId) {
        User student = userRepository.findById(studentId)
                .orElseThrow(() -> new ApiException("Student not found", HttpStatus.NOT_FOUND));

        Double avg = gradeRepository.findAverageScoreByStudentId(studentId);
        List<Grade> grades = gradeRepository.findByStudentId(studentId);

        double average = avg != null ? avg : 0.0;
        String letterGrade = avg != null ? letterGrade(average) : "N/A";

        return Dto.StudentStats.builder()
                .studentId(studentId)
                .studentName(student.getName())
                .overallAverage(Math.round(average * 100.0) / 100.0)
                .totalGrades(grades.size())
                .overallLetterGrade(letterGrade)
                .build();
    }

    private String letterGrade(double pct) {
        if (pct >= 90) return "A";
        if (pct >= 80) return "B";
        if (pct >= 70) return "C";
        if (pct >= 60) return "D";
        return "F";
    }

    private Dto.GradeResponse toResponse(Grade g) {
        return Dto.GradeResponse.builder()
                .id(g.getId())
                .studentName(g.getStudent().getName())
                .courseName(g.getCourse().getName())
                .courseCode(g.getCourse().getCode())
                .assignment(g.getAssignment())
                .score(g.getScore())
                .maxScore(g.getMaxScore())
                .percentage(Math.round(g.getPercentage() * 100.0) / 100.0)
                .letterGrade(g.getLetterGrade())
                .type(g.getType())
                .notes(g.getNotes())
                .submittedAt(g.getSubmittedAt())
                .build();
    }
}
