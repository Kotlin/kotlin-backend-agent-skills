package com.example.coursecatalog

import org.hibernate.resource.jdbc.spi.StatementInspector
import java.util.concurrent.atomic.AtomicInteger

/**
 * Hibernate StatementInspector that counts every SQL statement sent to the database.
 * Registered via: spring.jpa.properties.hibernate.session_factory.statement_inspector
 *
 * ## N+1 Diagnosis: GET /api/courses
 *
 * ### Which relationships cause N+1?
 * - Course.lessons  — @OneToMany(fetch = LAZY)
 * - Course.enrollments — @OneToMany(fetch = LAZY)
 *
 * ### Why does it happen?
 * Both collections default to FetchType.LAZY. Accessing `.size` (or iterating) on a
 * lazy collection after the initial SELECT triggers Hibernate to issue one additional
 * SELECT per course per collection. This happens during count computation in the
 * service layer or during JSON serialization if the collections are exposed directly.
 *
 * ### Naive implementation (would trigger N+1 — DO NOT USE):
 * ```kotlin
 * courseRepository.findAll().map { course ->
 *     CourseSummaryResponse(
 *         lessonCount     = course.lessons.size,      // fires SELECT … WHERE course_id=? per course
 *         enrollmentCount = course.enrollments.size   // fires SELECT … WHERE course_id=? per course
 *     )
 * }
 * ```
 * With 50 courses this produces:
 *   1  query : SELECT * FROM courses
 *  50  queries: SELECT * FROM lessons WHERE course_id = ?   (one per course)
 *  50  queries: SELECT * FROM enrollments WHERE course_id = ? (one per course)
 *  ─────────────────────────────────────────────────────────
 *  101 queries total — classic N+1 on two @OneToMany collections
 *
 * ### Fix Approach 1 — Single aggregation JPQL query (SELECTED, current implementation)
 *
 * ```kotlin
 * @Query("""
 *     SELECT c.id as id, c.title as title, c.category as category, c.instructor as instructor,
 *            COUNT(DISTINCT l.id) as lessonCount, COUNT(DISTINCT e.id) as enrollmentCount
 *     FROM Course c
 *     LEFT JOIN c.lessons l
 *     LEFT JOIN c.enrollments e
 *     GROUP BY c.id, c.title, c.category, c.instructor
 * """)
 * fun findAllSummaries(): List<CourseSummaryProjection>
 * ```
 * Result: **1 SQL query** regardless of course count. The interface projection
 * (CourseSummaryProjection) holds only scalar values, so Hibernate never touches
 * the lazy collections.
 *
 * Trade-off: The LEFT JOIN between two @OneToMany collections produces a Cartesian
 * product per course (10 lessons × 20 enrollments = 200 intermediate rows per course,
 * 10,000 total for 50 courses). COUNT(DISTINCT) corrects for duplicate counting.
 * This is acceptable at typical catalogue scale; for very large lesson/enrollment
 * counts per course, Approach 2 avoids the cross-product.
 *
 * ### Fix Approach 2 — Three separate batch aggregate queries
 *
 * ```kotlin
 * // Repository additions:
 * @Query("SELECT l.course.id as courseId, COUNT(l) as cnt FROM Lesson l GROUP BY l.course.id")
 * fun countLessonsGroupedByCourse(): List<CountByCourse>
 *
 * @Query("SELECT e.course.id as courseId, COUNT(e) as cnt FROM Enrollment e GROUP BY e.course.id")
 * fun countEnrollmentsGroupedByCourse(): List<CountByCourse>
 *
 * // Service:
 * val courses    = courseRepository.findAll()                                  // query 1
 * val lessons    = courseRepository.countLessonsGroupedByCourse()              // query 2
 * val enrollments = courseRepository.countEnrollmentsGroupedByCourse()         // query 3
 * val lessonMap  = lessons.associate { it.courseId to it.cnt }
 * val enrollMap  = enrollments.associate { it.courseId to it.cnt }
 * ```
 * Result: **3 SQL queries** — no Cartesian product, clean separation of concerns,
 * easier to extend or paginate. Trade-off: 3 queries instead of 1; loads full
 * Course entities (title, description, category, instructor columns all fetched).
 *
 * ### Decision
 * Approach 1 is selected: fewer queries, no entity instantiation overhead,
 * and the intermediate Cartesian product is bounded and acceptable for this domain.
 */
class SqlStatementCounter : StatementInspector {

    companion object {
        private val _count = AtomicInteger(0)

        /** Reset to zero before each test to get a clean measurement. */
        fun reset() = _count.set(0)

        /** Returns the number of SQL statements counted since the last reset(). */
        fun count(): Int = _count.get()
    }

    override fun inspect(sql: String): String {
        _count.incrementAndGet()
        return sql
    }
}
