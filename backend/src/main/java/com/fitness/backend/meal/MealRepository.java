package com.fitness.backend.meal;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MealRepository extends JpaRepository<Meal, Long> {
    List<Meal> findByUser_Id(Long userId);
}
