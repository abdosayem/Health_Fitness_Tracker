
package com.fitness.backend.workout;

import com.fitness.backend.user.AppUser;
import com.fitness.backend.user.AppUserRepository;
import java.security.Principal;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/workouts")
public class WorkoutController {

    private final WorkoutService service;
    private final AppUserRepository userRepository;

    public WorkoutController(
            WorkoutService service,
            AppUserRepository userRepository) {
        this.service = service;
        this.userRepository = userRepository;
    }

    @PostMapping
    public WorkoutResponse createWorkout(
            @RequestBody WorkoutRequest request,
            Principal principal) {

        AppUser user = getCurrentUser(principal);

        return service.createWorkout(request, user);
    }

    @GetMapping
    public List<WorkoutResponse> getWorkouts(Principal principal) {

        AppUser user = getCurrentUser(principal);

        return service.getWorkoutsForUser(user);
    }

    private AppUser getCurrentUser(Principal principal) {
        return userRepository.findByEmail(principal.getName())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "User not found"));
    }
}
