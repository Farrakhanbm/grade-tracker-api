package com.gradetracker.repository;

import com.gradetracker.model.Grade;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GradeRepository extends JpaRepository<Grade, Long> {

    List<Grade> findByStudentId(Long studentId);

    List<Grade> findByCourseId(Long courseId);

    List<Grade> findByStudentIdAndCourseId(Long studentId, Long courseId);

    @Query("SELECT AVG(g.score / g.maxScore * 100) FROM Grade g WHERE g.student.id = :studentId")
    Double findAverageScoreByStudentId(@Param("studentId") Long studentId);

    @Query("SELECT AVG(g.score / g.maxScore * 100) FROM Grade g WHERE g.course.id = :courseId")
    Double findAverageScoreByCourseId(@Param("courseId") Long courseId);

    @Query("SELECT AVG(g.score / g.maxScore * 100) FROM Grade g " +
           "WHERE g.student.id = :studentId AND g.course.id = :courseId")
    Double findAverageScoreByStudentAndCourse(@Param("studentId") Long studentId,
                                              @Param("courseId") Long courseId);
}
