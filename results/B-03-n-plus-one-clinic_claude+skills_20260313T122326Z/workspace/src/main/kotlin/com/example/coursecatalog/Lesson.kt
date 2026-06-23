package com.example.coursecatalog

import jakarta.persistence.*

@Entity
@Table(name = "lessons")
class Lesson(
    @Column(nullable = false)
    var title: String,

    @Column(nullable = false)
    var durationMinutes: Int,

    @Column(nullable = false)
    var orderIndex: Int,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "course_id", nullable = false)
    var course: Course
) {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is Lesson) return false
        return id != 0L && id == other.id
    }

    override fun hashCode(): Int = javaClass.hashCode()

    override fun toString(): String = "Lesson(id=$id, title=$title)"
}
