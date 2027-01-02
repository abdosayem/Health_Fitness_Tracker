package com.fitness.backend.workout;

import java.time.LocalDate;

public record WorkoutRequest(
        String workoutName,
        String workoutType,
        Integer durationMinutes,
        Integer caloriesBurned,
        LocalDate workoutDate,
        String notes
) {
}
