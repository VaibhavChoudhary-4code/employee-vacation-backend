package com.example.vacation.dto;

public record ErrorResponse(
    int status,
    String error,
    String message
) {}
