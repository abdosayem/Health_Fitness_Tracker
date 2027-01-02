package com.fitness.backend.meal;

import com.fitness.backend.user.AppUser;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "MEALS")
public class Meal {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "meal_seq")
    @SequenceGenerator(name = "meal_seq", sequenceName = "MEAL_SEQ", allocationSize = 1)
    private Long id;

    @Column(name = "MEAL_NAME", length = 120, nullable = false)
    private String mealName;

    @Enumerated(EnumType.STRING)
    @Column(name = "MEAL_TYPE", length = 20, nullable = false)
    private MealType mealType;

    @Column(name = "CALORIES", nullable = false)
    private Integer calories;

    @Column(name = "PROTEIN", precision = 10, scale = 2, nullable = false)
    private BigDecimal protein;

    @Column(name = "CARBOHYDRATES", precision = 10, scale = 2, nullable = false)
    private BigDecimal carbohydrates;

    @Column(name = "FATS", precision = 10, scale = 2, nullable = false)
    private BigDecimal fats;

    @Column(name = "MEAL_DATE", nullable = false)
    private LocalDate mealDate;

    @Column(name = "NOTES", length = 1000)
    private String notes;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "USER_ID", nullable = false)
    private AppUser user;

    protected Meal() {
    }

    public Meal(String mealName, MealType mealType, Integer calories, BigDecimal protein, BigDecimal carbohydrates, BigDecimal fats, LocalDate mealDate, String notes, AppUser user) {
        this.mealName = mealName;
        this.mealType = mealType;
        this.calories = calories;
        this.protein = protein;
        this.carbohydrates = carbohydrates;
        this.fats = fats;
        this.mealDate = mealDate;
        this.notes = notes;
        this.user = user;
    }

    public Long getId() {
        return id;
    }

    public String getMealName() {
        return mealName;
    }

    public MealType getMealType() {
        return mealType;
    }

    public Integer getCalories() {
        return calories;
    }

    public BigDecimal getProtein() {
        return protein;
    }

    public BigDecimal getCarbohydrates() {
        return carbohydrates;
    }

    public BigDecimal getFats() {
        return fats;
    }

    public LocalDate getMealDate() {
        return mealDate;
    }

    public String getNotes() {
        return notes;
    }
}
