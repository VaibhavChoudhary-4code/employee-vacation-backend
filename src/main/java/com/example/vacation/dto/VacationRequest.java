package com.example.vacation.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

public record VacationRequest(
    @NotNull(message = "Days cannot be null")
    @DecimalMin(value = "0.0", message = "Vacation days must be non-negative")
    Float days
) {}
