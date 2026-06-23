package com.example.coursecatalog

import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.data.jpa.repository.EntityGraph
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import java.util.Optional

interface CourseRepository : JpaRepository<Course, Long> {
    @Query("""
        SELECT new com.example.coursecatalog.CourseSummaryDto(
            c.id, c.title, c.category, c.instructor,
            (SELECT COUNT(l) FROM Lesson l WHERE l.course = c),
            (SELECT COUNT(e) FROM Enrollment e WHERE e.course = c)
        ) FROM Course c
    """)
    fun findAllSummaries(): List<CourseSummaryDto>

    @EntityGraph(attributePaths = ["lessons"])
    override fun findById(id: Long): Optional<Course>

    @Query("SELECT COUNT(e) FROM Enrollment e WHERE e.course.id = :courseId")
    fun countEnrollments(courseId: Long): Long
}

interface LessonRepository : JpaRepository<Lesson, Long>

interface EnrollmentRepository : JpaRepository<Enrollment, Long> {
    @Query("SELECT e FROM Enrollment e WHERE e.course.id = :courseId ORDER BY e.enrolledAt ASC")
    fun findByCourseId(courseId: Long, pageable: Pageable): Page<Enrollment>
}
