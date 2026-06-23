package com.example.userprofile.entity

import jakarta.persistence.*
import java.time.Instant

// ────────────────────────────────────────────────────────────────────────────
// COLUMN RENAME MIGRATION: email_address → email
//
// Phase 1 — Dual-write entity (deployed between V2 and V3 migrations).
// During the rolling-deployment window both columns exist in the database.
// Old instances write only to email_address; new instances write to BOTH.
// This keeps both columns in sync so a rollback is safe at any time.
//
//   class UserProfile(
//       @Column(name = "user_name", nullable = false, unique = true)
//       var userName: String,
//
//       /** Primary column — new app instances read from here */
//       @Column(name = "email", nullable = false)
//       var email: String,
//
//       /** Legacy column — kept in sync for old instances still in the fleet */
//       @Column(name = "email_address")          // nullable after V2
//       var emailAddress: String = email,
//
//       @Column(name = "bio") var bio: String? = null,
//       @Column(name = "created_at", nullable = false, updatable = false)
//       val createdAt: Instant = Instant.now()
//   ) {
//       @PrePersist @PreUpdate
//       fun syncLegacyEmailColumn() { emailAddress = email }
//       ...
//   }
//
// Phase 2 — Final entity (deployed after V3 drops email_address).
// The dual-write and the legacy field are removed; only 'email' remains.
// This is the version that is compiled and shipped.
// ────────────────────────────────────────────────────────────────────────────

@Entity
@Table(
    name = "user_profiles",
    uniqueConstraints = [UniqueConstraint(columnNames = ["user_name"])]
)
class UserProfile(
    @Column(name = "user_name", nullable = false, unique = true)
    var userName: String,

    @Column(name = "email", nullable = false)
    var email: String,

    @Column(name = "bio")
    var bio: String? = null,

    @Column(name = "created_at", nullable = false, updatable = false)
    val createdAt: Instant = Instant.now()
) {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is UserProfile) return false
        return id != 0L && id == other.id
    }

    override fun hashCode(): Int = javaClass.hashCode()

    override fun toString(): String = "UserProfile(id=$id, userName=$userName)"
}
