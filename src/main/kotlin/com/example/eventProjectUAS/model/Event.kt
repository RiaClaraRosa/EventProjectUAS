package com.example.eventProjectUAS.model

import jakarta.persistence.*
import java.sql.Date
import java.sql.Time

@Entity
@Table(name = "events")
data class Event(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,
    val title: String = "",
    val date: java.sql.Date = java.sql.Date(System.currentTimeMillis()),
    val time: java.sql.Time = java.sql.Time(System.currentTimeMillis()),
    val location: String = "",
    val description: String? = null,
    val capacity: Int? = null,
    @Enumerated(EnumType.STRING)
    val status: EventStatus = EventStatus.UPCOMING
)


enum class EventStatus {
    UPCOMING,
    ONGOING,
    COMPLETED,
    CANCELLED;

    companion object {
        fun fromString(value: String) = values().firstOrNull {
            it.name.equals(value, ignoreCase = true)
        } ?: throw RuntimeException("Status event tidak valid: $value")
    }
}