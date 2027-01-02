package com.fitness.backend.workout;

import com.fitness.backend.user.AppUser;
import java.time.LocalDate;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class WorkoutServiceTests {
    private final WorkoutRepository repository = mock(WorkoutRepository.class);
    private final WorkoutService service = new WorkoutService(repository);

    @Test
    void mapsValidWorkoutToResponse() {
        AppUser user = mock(AppUser.class);
        when(repository.save(any())).thenAnswer(call -> call.getArgument(0));
        WorkoutRequest request = new WorkoutRequest(
                "Morning run", "Cardio", 30, 200, LocalDate.of(2027, 1, 2), null);

        WorkoutResponse response = service.createWorkout(request, user);

        assertEquals("Morning run", response.workoutName());
        assertEquals(30, response.durationMinutes());
        verify(repository).save(any());
    }

    @Test
    void rejectsInvalidDuration() {
        WorkoutRequest request = new WorkoutRequest(
                "Run", "Cardio", 0, 100, LocalDate.of(2027, 1, 2), null);
        ResponseStatusException error = assertThrows(ResponseStatusException.class,
                () -> service.createWorkout(request, mock(AppUser.class)));
        assertEquals(HttpStatus.BAD_REQUEST, error.getStatusCode());
        verify(repository, never()).save(any());
    }
}
