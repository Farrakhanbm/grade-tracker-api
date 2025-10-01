package com.gradetracker.dto;

import com.gradetracker.model.Grade;
import com.gradetracker.model.User;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

public class Dto {

    // ── Auth ──────────────────────────────────────────
    @Data @Builder @NoArgsConstructor @AllArgsConstructor
    public static class RegisterRequest {
        @NotBlank private String name;
        @Email @NotBlank private String email;
        @NotBlank @Size(min = 6) private String password;
        private User.Role role;
    }

    @Data @Builder @NoArgsConstructor @AllArgsConstructor
    public static class LoginRequest {
        @Email @NotBlank private String email;
        @NotBlank private String password;
    }

    @Data @Builder @NoArgsConstructor @AllArgsConstructor
    public static class AuthResponse {
        private String token;
        private String type;
        private Long id;
        private String name;
        private String email;
        private User.Role role;
    }

    // ── Course ────────────────────────────────────────
    @Data @Builder @NoArgsConstructor @AllArgsConstructor
    public static class CourseRequest {
        @NotBlank private String name;
        @NotBlank private String code;
        private String description;
        @Min(1) @Max(6) private Integer creditHours;
    }

    @Data @Builder @NoArgsConstructor @AllArgsConstructor
    public static class CourseResponse {
        private Long id;
        private String name;
        private String code;
        private String description;
        private Integer creditHours;
        private String instructorName;
        private Double averageScore;
    }

    // ── Grade ─────────────────────────────────────────
    @Data @Builder @NoArgsConstructor @AllArgsConstructor
    public static class GradeRequest {
        @NotNull private Long studentId;
        @NotNull private Long courseId;
        @NotBlank private String assignment;
        @DecimalMin("0.0") @DecimalMax("100.0") @NotNull private Double score;
        @DecimalMin("1.0") @NotNull private Double maxScore;
        private Grade.GradeType type;
        private String notes;
    }

    @Data @Builder @NoArgsConstructor @AllArgsConstructor
    public static class GradeResponse {
        private Long id;
        private String studentName;
        private String courseName;
        private String courseCode;
        private String assignment;
        private Double score;
        private Double maxScore;
        private Double percentage;
        private String letterGrade;
        private Grade.GradeType type;
        private String notes;
        private LocalDateTime submittedAt;
    }

    // ── Stats ─────────────────────────────────────────
    @Data @Builder @NoArgsConstructor @AllArgsConstructor
    public static class StudentStats {
        private Long studentId;
        private String studentName;
        private Double overallAverage;
        private int totalGrades;
        private String overallLetterGrade;
    }
}
