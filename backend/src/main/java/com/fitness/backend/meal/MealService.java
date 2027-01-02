package com.fitness.backend.meal;

import com.fitness.backend.user.AppUser;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class MealService {
    private final MealRepository repository;

    public MealService(MealRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public MealResponse createMeal(MealRequest request, AppUser user) {
        if (request.mealName() == null || request.mealName().isBlank()
                || request.mealType() == null || request.calories() == null || request.calories() < 0
                || request.protein() == null || request.protein().signum() < 0
                || request.carbohydrates() == null || request.carbohydrates().signum() < 0
                || request.fats() == null || request.fats().signum() < 0
                || request.mealDate() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Name, type, date and nonnegative nutrition values are required.");
        }
        Meal saved = repository.save(new Meal(request.mealName(), request.mealType(), request.calories(), request.protein(), request.carbohydrates(), request.fats(), request.mealDate(), request.notes(), user));
        return toResponse(saved);
    }

    @Transactional(readOnly = true)
    public List<MealResponse> getMealsForUser(AppUser user) {
        return repository.findByUser_Id(user.getId()).stream()
                .map(this::toResponse)
                .toList();
    }

    private MealResponse toResponse(Meal goal) {
        return new MealResponse(goal.getId(), goal.getMealName(), goal.getMealType(), goal.getCalories(), goal.getProtein(), goal.getCarbohydrates(), goal.getFats(), goal.getMealDate(), goal.getNotes());
    }
}
