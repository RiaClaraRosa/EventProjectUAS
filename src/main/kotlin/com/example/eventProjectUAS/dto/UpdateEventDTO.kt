package com.example.eventProjectUAS.dto

data class UpdateEventDTO(
    val title: String?,
    val date: String?,
    val time: String?,
    val location: String?,
    val description: String?,
    val capacity: Int?,
    val status: String?
)