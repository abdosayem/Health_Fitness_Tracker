package com.fitness.backend.goal;

import java.time.LocalDate;

public record FitnessGoalRequest(
    String title,
    double targetValue,
    double currentValue,
    String unit,
    LocalDate targetDate
) {
}