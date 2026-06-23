package com.example.jackson

import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonValue

enum class Severity(@JsonValue val value: String) {
    LOW("low"),
    WARNING("warning"),
    CRITICAL("critical");

    companion object {
        @JsonCreator
        @JvmStatic
        fun fromValue(value: String): Severity = values().first { it.value == value }
    }
}
