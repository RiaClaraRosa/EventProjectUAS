package com.example.eventProjectUAS.dto

import jakarta.validation.constraints.NotBlank

data class CreateEventDTO(
    @field:NotBlank(message = "Title wajib diisi")
    val title: String,

    @field:NotBlank(message = "Date wajib diisi (yyyy-MM-dd)")
    val date: String,

    @field:NotBlank(message = "Time wajib diisi (HH:mm)")
    val time: String,

    @field:NotBlank(message = "Location wajib diisi")
    val location: String,

    val description: String? = null,

    val capacity: Int? = null,   // nullable tanpa validasi

    @field:NotBlank(message = "Status wajib diisi")
    val status: String
)