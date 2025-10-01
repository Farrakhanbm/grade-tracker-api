package com.gradetracker.controller;

import com.gradetracker.dto.Dto;
import com.gradetracker.service.GradeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/grades")
@RequiredArgsConstructor
public class GradeController {

    private final GradeService gradeService;

    @PostMapping
    public ResponseEntity<Dto.GradeResponse> addGrade(@Valid @RequestBody Dto.GradeRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(gradeService.addGrade(req));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Dto.GradeResponse> updateGrade(
            @PathVariable Long id,
            @Valid @RequestBody Dto.GradeRequest req) {
        return ResponseEntity.ok(gradeService.updateGrade(id, req));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteGrade(@PathVariable Long id) {
        gradeService.deleteGrade(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/student/{studentId}")
    public ResponseEntity<List<Dto.GradeResponse>> getByStudent(@PathVariable Long studentId) {
        return ResponseEntity.ok(gradeService.getGradesByStudent(studentId));
    }

    @GetMapping("/course/{courseId}")
    public ResponseEntity<List<Dto.GradeResponse>> getByCourse(@PathVariable Long courseId) {
        return ResponseEntity.ok(gradeService.getGradesByCourse(courseId));
    }

    @GetMapping("/student/{studentId}/stats")
    public ResponseEntity<Dto.StudentStats> getStudentStats(@PathVariable Long studentId) {
        return ResponseEntity.ok(gradeService.getStudentStats(studentId));
    }
}
