package com.example.eventProjectUAS.service

import com.example.eventProjectUAS.dto.CreateEventDTO
import com.example.eventProjectUAS.dto.UpdateEventDTO
import com.example.eventProjectUAS.model.Event
import com.example.eventProjectUAS.model.EventStatus
import com.example.eventProjectUAS.repository.EventRepository
import org.springframework.stereotype.Service
import java.sql.Date
import java.sql.Time

@Service
class EventService(private val repo: EventRepository) {

    fun getAll(): List<Event> = repo.findAll()

    fun getById(id: Long): Event =
        repo.findById(id).orElseThrow { RuntimeException("Event dengan ID $id tidak ditemukan") }

    fun create(dto: CreateEventDTO): Event {
        val date = java.sql.Date.valueOf(dto.date)
        val time = if (dto.time.length == 5) java.sql.Time.valueOf("${dto.time}:00") else java.sql.Time.valueOf(dto.time)

        val event = Event(
            title = dto.title,
            date = date,
            time = time,
            location = dto.location,
            description = dto.description,
            capacity = dto.capacity,   // bisa null
            status = EventStatus.fromString(dto.status)
        )

        return repo.save(event)
    }


    fun update(id: Long, dto: UpdateEventDTO): Event {
        val event = getById(id)

        val updated = event.copy(
            title = dto.title ?: event.title,
            date = dto.date?.let { Date.valueOf(it) } ?: event.date,
            time = dto.time?.let { if (it.length == 5) Time.valueOf("${it}:00") else Time.valueOf(it) } ?: event.time,
            location = dto.location ?: event.location,
            description = dto.description ?: event.description,
            capacity = dto.capacity ?: event.capacity,
            status = dto.status?.let { EventStatus.fromString(it) } ?: event.status
        )

        return repo.save(updated)
    }

    fun delete(id: Long) {
        val event = repo.findById(id)
        if (event.isEmpty) throw RuntimeException("Event dengan ID $id tidak ditemukan")
        repo.deleteById(id)
    }
}