package com.example.ayush.project.MirrorAndMuse.common.exceptions;

import com.example.ayush.project.MirrorAndMuse.common.responses.ApiErrorResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiErrorResponse<Map<String, String>>> handleValidation(
            MethodArgumentNotValidException e, HttpServletRequest request) {

        Map<String, String> errors = new HashMap<>();
        e.getBindingResult().getFieldErrors()
                .forEach(fe -> errors.putIfAbsent(fe.getField(), fe.getDefaultMessage()));

        return build(HttpStatus.UNPROCESSABLE_CONTENT, "Validation failed", errors, request);
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiErrorResponse<String>> handleNotFound(
            ResourceNotFoundException e, HttpServletRequest request) {
        return build(HttpStatus.NOT_FOUND, "Resource not found", e.getMessage(), request);
    }

    @ExceptionHandler(ApiException.class)
    public ResponseEntity<ApiErrorResponse<String>> handleApi(
            ApiException e, HttpServletRequest request) {
        return build(HttpStatus.BAD_REQUEST, "Request failed", e.getMessage(), request);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ApiErrorResponse<String>> handleUnreadable(
            HttpMessageNotReadableException e, HttpServletRequest request) {
        return build(HttpStatus.BAD_REQUEST, "Malformed request",
                "Request body is missing or invalid", request);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiErrorResponse<String>> handleAny(
            Exception e, HttpServletRequest request) {
        System.out.println(e.getMessage());

        return build(HttpStatus.INTERNAL_SERVER_ERROR, "Internal server error",
                e.getMessage(), request);
    }

    private <E> ResponseEntity<ApiErrorResponse<E>> build(
            HttpStatus status, String message, E error, HttpServletRequest request) {

        ApiErrorResponse<E> body = new ApiErrorResponse<>();
        body.setRequestId(UUID.randomUUID().toString());
        body.setMethod(request.getMethod());
        body.setMessage(message);
        body.setStatusCode(status.value());
        body.setError(error);

        return ResponseEntity.status(status).body(body);
    }
}