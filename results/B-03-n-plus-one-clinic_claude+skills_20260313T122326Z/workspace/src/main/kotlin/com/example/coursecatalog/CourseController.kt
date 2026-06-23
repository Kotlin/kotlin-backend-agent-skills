package com.example.coursecatalog

import org.springframework.data.domain.Page
import org.springframework.data.domain.PageRequest
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/courses")
class CourseController(private val courseService: CourseService) {

    @GetMapping
    fun listCourses(): List<CourseSummaryResponse> = courseService.listCourses()

    @GetMapping("/{id}")
    fun getCourse(@PathVariable id: Long): CourseDetailResponse = courseService.getCourseDetail(id)

    @GetMapping("/{id}/students")
    fun getStudents(
        @PathVariable id: Long,
        @RequestParam(defaultValue = "0") page: Int,
        @RequestParam(defaultValue = "20") size: Int
    ): Page<StudentResponse> = courseService.getStudents(id, PageRequest.of(page, size))
}

@RestControllerAdvice
class GlobalExceptionHandler {
    @ExceptionHandler(CourseNotFoundException::class)
    fun handleNotFound(ex: CourseNotFoundException): ResponseEntity<Map<String, String>> =
        ResponseEntity.status(404).body(mapOf("error" to (ex.message ?: "Not found")))
}
