package com.example.coursecatalog

import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class CourseService(
    private val courseRepository: CourseRepository,
    private val enrollmentRepository: EnrollmentRepository
) {
    @Transactional(readOnly = true)
    fun listCourses(): List<CourseSummaryResponse> {
        return courseRepository.findAllSummaries().map { dto ->
            CourseSummaryResponse(
                id = dto.id,
                title = dto.title,
                category = dto.category,
                instructor = dto.instructor,
                lessonCount = dto.lessonCount.toInt(),
                enrollmentCount = dto.enrollmentCount.toInt()
            )
        }
    }

    @Transactional(readOnly = true)
    fun getCourseDetail(id: Long): CourseDetailResponse {
        val course = courseRepository.findById(id).orElseThrow { CourseNotFoundException(id) }
        val enrollmentCount = courseRepository.countEnrollments(id)
        return CourseDetailResponse(
            id = course.id,
            title = course.title,
            description = course.description,
            category = course.category,
            instructor = course.instructor,
            lessons = course.lessons.sortedBy { it.orderIndex }.map { lesson ->
                LessonResponse(
                    id = lesson.id,
                    title = lesson.title,
                    durationMinutes = lesson.durationMinutes,
                    orderIndex = lesson.orderIndex
                )
            },
            enrollmentCount = enrollmentCount.toInt()
        )
    }

    @Transactional(readOnly = true)
    fun getStudents(courseId: Long, pageable: Pageable): Page<StudentResponse> {
        if (!courseRepository.existsById(courseId)) throw CourseNotFoundException(courseId)
        return enrollmentRepository.findByCourseId(courseId, pageable).map { enrollment ->
            StudentResponse(
                id = enrollment.id,
                studentName = enrollment.studentName,
                enrolledAt = enrollment.enrolledAt
            )
        }
    }
}

class CourseNotFoundException(id: Long) : RuntimeException("Course not found: $id")
