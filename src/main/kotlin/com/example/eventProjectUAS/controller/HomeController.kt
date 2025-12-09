package com.example.eventProjectUAS.controller

import org.springframework.stereotype.Controller
import org.springframework.web.bind.annotation.GetMapping

@Controller
class HomeController {
    @GetMapping("/")
    fun index(): String {
        return "index" // Spring Boot akan mencari index.html di resources/templates/
    }
}