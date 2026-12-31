package com.fitness.backend.goal;

import com.fitness.backend.user.AppUser;
import com.fitness.backend.user.AppUserRepository;
import java.util.List;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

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
            @RequestParam Long userId) {

        AppUser user = userRepository.findById(userId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "User not found"));

        return service.createGoal(request, user);
    }

    @GetMapping
    public List<FitnessGoalResponse> getGoals(
            @RequestParam Long userId) {

        AppUser user = userRepository.findById(userId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "User not found"));

        return service.getGoalsForUser(user);
    }
}