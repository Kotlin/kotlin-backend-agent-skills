package com.example.coursecatalog

import jakarta.persistence.*
import java.time.Instant

@Entity
@Table(name = "enrollments")
class Enrollment(
    @Column(nullable = false)
    var studentName: String,

    @Column(nullable = false)
    var enrolledAt: Instant,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "course_id", nullable = false)
    var course: Course
) {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is Enrollment) return false
        return id != 0L && id == other.id
    }

    override fun hashCode(): Int = javaClass.hashCode()

    override fun toString(): String = "Enrollment(id=$id, studentName=$studentName)"
}
