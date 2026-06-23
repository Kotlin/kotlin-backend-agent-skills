package com.example.coursecatalog

interface CourseSummaryProjection {
    val id: Long
    val title: String
    val category: String
    val instructor: String
    val lessonCount: Long
    val enrollmentCount: Long
}
