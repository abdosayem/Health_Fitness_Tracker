package com.fitness.backend.workout;

import com.fitness.backend.user.AppUser;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class WorkoutService {
    private final WorkoutRepository repository;

    public WorkoutService(WorkoutRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public WorkoutResponse createWorkout(WorkoutRequest request, AppUser user) {
        if (request.workoutName() == null || request.workoutName().isBlank()
                || request.workoutType() == null || request.workoutType().isBlank()
                || request.durationMinutes() == null || request.durationMinutes() <= 0
                || request.caloriesBurned() == null || request.caloriesBurned() < 0
                || request.workoutDate() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Name, type, positive duration, nonnegative calories and date are required.");
        }
        Workout saved = repository.save(new Workout(request.workoutName(), request.workoutType(), request.durationMinutes(), request.caloriesBurned(), request.workoutDate(), request.notes(), user));
        return toResponse(saved);
    }

    @Transactional(readOnly = true)
    public List<WorkoutResponse> getWorkoutsForUser(AppUser user) {
        return repository.findByUser_Id(user.getId()).stream()
                .map(this::toResponse)
                .toList();
    }

    private WorkoutResponse toResponse(Workout goal) {
        return new WorkoutResponse(goal.getId(), goal.getWorkoutName(), goal.getWorkoutType(), goal.getDurationMinutes(), goal.getCaloriesBurned(), goal.getWorkoutDate(), goal.getNotes());
    }
}
