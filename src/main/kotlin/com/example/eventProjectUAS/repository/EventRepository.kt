package com.example.eventProjectUAS.repository

import com.example.eventProjectUAS.model.Event
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface EventRepository : JpaRepository<Event, Long>