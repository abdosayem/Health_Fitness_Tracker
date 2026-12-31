package com.fitness.backend.goal;

import com.fitness.backend.user.AppUser;
import com.fitness.backend.user.AppUserRepository;
import java.time.LocalDate;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class FitnessGoalServiceTests {
    private final FitnessGoalRepository goals = mock(FitnessGoalRepository.class);
    private final AppUserRepository users = mock(AppUserRepository.class);
    private final FitnessGoalService service = new FitnessGoalService(goals, users);

    @Test
    void rejectsMatchingGoal() {
        AppUser user = mock(AppUser.class);
        when(user.getId()).thenReturn(2L);
        when(users.findByIdForUpdate(2L)).thenReturn(Optional.of(user));
        LocalDate date = LocalDate.of(2027, 6, 1);
        when(goals.countMatchingGoals(2L, "Running", 5, "km", date)).thenReturn(1L);

        ResponseStatusException error = assertThrows(ResponseStatusException.class,
                () -> service.createGoal(new FitnessGoalRequest(" Running ", 5, 0, "km", date), user));

        assertEquals(HttpStatus.CONFLICT, error.getStatusCode());
        verify(goals, never()).save(any());
    }

    @Test
    void savesWhenNoMatchingGoalExists() {
        AppUser user = mock(AppUser.class);
        when(user.getId()).thenReturn(2L);
        when(users.findByIdForUpdate(2L)).thenReturn(Optional.of(user));
        when(goals.save(any())).thenAnswer(invocation -> invocation.getArgument(0));

        FitnessGoalResponse response = service.createGoal(new FitnessGoalRequest(
                "Running", 10, 0, "km", LocalDate.of(2027, 6, 1)), user);

        assertEquals("Running", response.title());
        assertEquals(10, response.targetValue());
        verify(goals).save(any());
    }
}
