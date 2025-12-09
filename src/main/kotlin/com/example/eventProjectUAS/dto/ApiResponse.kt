package com.example.eventProjectUAS.dto

import java.time.LocalDateTime

data class ApiResponse<T>(
    val success: Boolean,
    val message: T,
    val timestamp: LocalDateTime = LocalDateTime.now(),
    val path: String? = null
)