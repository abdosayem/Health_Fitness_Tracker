package com.fitness.backend.workout;

import java.time.LocalDate;

public record WorkoutResponse(
        Long id,
        String workoutName,
        String workoutType,
        Integer durationMinutes,
        Integer caloriesBurned,
        LocalDate workoutDate,
        String notes
) {
}
