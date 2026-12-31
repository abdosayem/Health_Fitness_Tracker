package com.fitness.backend.goal;

import com.fitness.backend.user.AppUser;
import com.fitness.backend.user.AppUserRepository;
import java.time.LocalDate;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class FitnessGoalPersistenceTests {

    @Autowired
    private AppUserRepository userRepository;

    @Autowired
    private FitnessGoalService goalService;

    @Test
    void shouldSaveGoalForUser() {
        AppUser user = userRepository.save(
                new AppUser("Demo User", "demo@test.com", "test-hash"));

        FitnessGoalRequest request = new FitnessGoalRequest(
                "Running", 5, 2, "km", LocalDate.now().plusMonths(1));

        FitnessGoalResponse goal = goalService.createGoal(request, user);

        assertNotNull(goal.id());
        assertEquals("Running", goal.title());
        assertEquals(1, goalService.getGoalsForUser(user).size());
    }

    @Test
    void shouldRejectDuplicateButAllowDifferentDetails() {
        AppUser user = userRepository.save(
                new AppUser("Duplicate Test", "duplicate@test.com", "test-hash"));
        LocalDate date = LocalDate.now().plusMonths(1);
        FitnessGoalRequest original = new FitnessGoalRequest("Running", 5, 0, "km", date);
        goalService.createGoal(original, user);

        FitnessGoalRequest duplicate = new FitnessGoalRequest(" running ", 5, 1, "KM", date);
        ResponseStatusException error = assertThrows(ResponseStatusException.class,
                () -> goalService.createGoal(duplicate, user));
        assertEquals(HttpStatus.CONFLICT, error.getStatusCode());
        assertEquals(1, goalService.getGoalsForUser(user).size());

        goalService.createGoal(new FitnessGoalRequest("Running", 10, 0, "km", date), user);
        assertEquals(2, goalService.getGoalsForUser(user).size());
    }
}
