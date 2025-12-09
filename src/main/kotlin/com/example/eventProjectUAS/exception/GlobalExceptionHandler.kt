package com.example.eventProjectUAS.exception

import com.example.eventProjectUAS.dto.ApiResponse
import jakarta.servlet.http.HttpServletRequest
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.MethodArgumentNotValidException
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice

@RestControllerAdvice
class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException::class)
    fun handleValidationException(
        e: MethodArgumentNotValidException,
        request: HttpServletRequest
    ): ResponseEntity<ApiResponse<String>> {
        val errorMsg = e.bindingResult.fieldErrors.joinToString(", ") { "${it.field}: ${it.defaultMessage}" }
        val response = ApiResponse(false, errorMsg, path = request.requestURI)
        return ResponseEntity(response, HttpStatus.BAD_REQUEST)
    }

    @ExceptionHandler(RuntimeException::class)
    fun handleRuntime(
        e: RuntimeException,
        request: HttpServletRequest
    ): ResponseEntity<ApiResponse<String>> {
        val status = if (e.message?.contains("tidak ditemukan", true) == true) HttpStatus.NOT_FOUND else HttpStatus.BAD_REQUEST
        val response = ApiResponse(false, e.message ?: "Unknown error", path = request.requestURI)
        return ResponseEntity(response, status)
    }

    @ExceptionHandler(Exception::class)
    fun handleGeneral(
        e: Exception,
        request: HttpServletRequest
    ): ResponseEntity<ApiResponse<String>> {
        val response = ApiResponse(false, e.message ?: "Error occurred", path = request.requestURI)
        return ResponseEntity(response, HttpStatus.INTERNAL_SERVER_ERROR)
    }
}