package com.fitness.backend.meal;

import java.math.BigDecimal;
import java.time.LocalDate;

public record MealRequest(
        String mealName,
        MealType mealType,
        Integer calories,
        BigDecimal protein,
        BigDecimal carbohydrates,
        BigDecimal fats,
        LocalDate mealDate,
        String notes
) {
}
