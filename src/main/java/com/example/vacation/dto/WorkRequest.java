package com.example.vacation.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record WorkRequest(
    @NotNull(message = "Days worked cannot be null")
    @Min(value = 0, message = "Days worked must be >= 0")
    @Max(value = 260, message = "Days worked must be <= 260")
    Integer daysWorked
) {}
