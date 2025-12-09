package com.example.eventProjectUAS.controller

import com.example.eventProjectUAS.dto.CreateEventDTO
import com.example.eventProjectUAS.dto.UpdateEventDTO
import com.example.eventProjectUAS.model.Event
import com.example.eventProjectUAS.service.EventService
import jakarta.validation.Valid
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/events")
class EventController(private val service: EventService) {

    @GetMapping
    fun getAll(): List<Event> = service.getAll()

    @GetMapping("/{id}")
    fun getById(@PathVariable id: Long): Event = service.getById(id)

    @PostMapping
    fun create(@Valid @RequestBody dto: CreateEventDTO): Event = service.create(dto)

    @PutMapping("/{id}")
    fun update(@PathVariable id: Long, @Valid @RequestBody dto: UpdateEventDTO): Event =
        service.update(id, dto)

    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: Long): Map<String, String> {
        service.delete(id)
        return mapOf("message" to "Event dengan ID $id berhasil dihapus")
    }
}