
package com.fitness.backend.goal;

import com.fitness.backend.user.AppUser;
import com.fitness.backend.user.AppUserRepository;
import java.security.Principal;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/goals")
public class FitnessGoalController {

    private final FitnessGoalService service;
    private final AppUserRepository userRepository;

    public FitnessGoalController(
            FitnessGoalService service,
            AppUserRepository userRepository) {
        this.service = service;
        this.userRepository = userRepository;
    }

    @GetMapping("/units")
    public List<String> getUnits() {
        return List.of("km", "minutes", "reps", "kg");
    }

    @PostMapping("/preview")
    public FitnessGoalRequest previewGoal(
            @RequestBody FitnessGoalRequest request) {
        return request;
    }

    @PostMapping
    public FitnessGoalResponse createGoal(
            @RequestBody FitnessGoalRequest request,
            Principal principal) {

        AppUser user = getCurrentUser(principal);

        return service.createGoal(request, user);
    }

    @GetMapping
    public List<FitnessGoalResponse> getGoals(
            Principal principal) {

        AppUser user = getCurrentUser(principal);

        return service.getGoalsForUser(user);
    }

    private AppUser getCurrentUser(Principal principal) {
        return userRepository.findByEmail(principal.getName())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "User not found"));
    }
}
