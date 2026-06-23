package com.example.coursecatalog

import java.time.Instant

data class CourseSummaryDto(
    val id: Long,
    val title: String,
    val category: String,
    val instructor: String,
    val lessonCount: Long,
    val enrollmentCount: Long
)

data class CourseSummaryResponse(
    val id: Long,
    val title: String,
    val category: String,
    val instructor: String,
    val lessonCount: Int,
    val enrollmentCount: Int
)

data class LessonResponse(
    val id: Long,
    val title: String,
    val durationMinutes: Int,
    val orderIndex: Int
)

data class CourseDetailResponse(
    val id: Long,
    val title: String,
    val description: String,
    val category: String,
    val instructor: String,
    val lessons: List<LessonResponse>,
    val enrollmentCount: Int
)

data class StudentResponse(
    val id: Long,
    val studentName: String,
    val enrolledAt: Instant
)
