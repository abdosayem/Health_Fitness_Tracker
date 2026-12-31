package com.fitness.backend.goal;

import java.time.LocalDate;

public record FitnessGoalResponse(
    Long id,
    String title,
    double targetValue,
    double currentValue,
    String unit,
    LocalDate targetDate
) {
}