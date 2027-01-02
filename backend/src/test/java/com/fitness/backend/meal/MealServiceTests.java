package com.fitness.backend.meal;

import com.fitness.backend.user.AppUser;
import java.math.BigDecimal;
import java.time.LocalDate;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class MealServiceTests {
    private final MealRepository repository = mock(MealRepository.class);
    private final MealService service = new MealService(repository);

    @Test
    void mapsValidMealToResponse() {
        when(repository.save(any())).thenAnswer(call -> call.getArgument(0));
        MealRequest request = new MealRequest("Oatmeal", MealType.BREAKFAST, 250,
                new BigDecimal("10"), new BigDecimal("35"), new BigDecimal("6"),
                LocalDate.of(2027, 1, 2), null);

        MealResponse response = service.createMeal(request, mock(AppUser.class));

        assertEquals("Oatmeal", response.mealName());
        assertEquals(MealType.BREAKFAST, response.mealType());
        verify(repository).save(any());
    }

    @Test
    void rejectsNegativeNutritionValue() {
        MealRequest request = new MealRequest("Lunch", MealType.LUNCH, 250,
                new BigDecimal("-1"), BigDecimal.ZERO, BigDecimal.ZERO,
                LocalDate.of(2027, 1, 2), null);
        ResponseStatusException error = assertThrows(ResponseStatusException.class,
                () -> service.createMeal(request, mock(AppUser.class)));
        assertEquals(HttpStatus.BAD_REQUEST, error.getStatusCode());
        verify(repository, never()).save(any());
    }
}
