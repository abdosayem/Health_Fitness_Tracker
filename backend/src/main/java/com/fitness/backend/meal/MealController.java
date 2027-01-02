
package com.fitness.backend.meal;

import com.fitness.backend.user.AppUser;
import com.fitness.backend.user.AppUserRepository;
import java.security.Principal;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/meals")
public class MealController {

    private final MealService service;
    private final AppUserRepository userRepository;

    public MealController(
            MealService service,
            AppUserRepository userRepository) {
        this.service = service;
        this.userRepository = userRepository;
    }

    @PostMapping
    public MealResponse createMeal(
            @RequestBody MealRequest request,
            Principal principal) {

        AppUser user = getCurrentUser(principal);

        return service.createMeal(request, user);
    }

    @GetMapping
    public List<MealResponse> getMeals(Principal principal) {

        AppUser user = getCurrentUser(principal);

        return service.getMealsForUser(user);
    }

    private AppUser getCurrentUser(Principal principal) {
        return userRepository.findByEmail(principal.getName())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "User not found"));
    }
}
