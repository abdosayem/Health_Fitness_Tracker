package com.fitness.backend.goal;

import jakarta.persistence.*;
import java.time.LocalDate;
import com.fitness.backend.user.AppUser;

@Entity
@Table(name = "FITNESS_GOALS")
public class FitnessGoal {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "goal_seq")
    @SequenceGenerator(name = "goal_seq", sequenceName = "FITNESS_GOAL_SEQ", allocationSize = 1)
    private Long id;

    private String title;

    private double targetValue;

    private double currentValue;

    private String unit;

    private LocalDate targetDate;

    @ManyToOne
    @JoinColumn(name = "USER_ID")
    private AppUser user;

    protected FitnessGoal() {
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getTargetValue() {
        return targetValue;
    }

    public void setTargetValue(double targetValue) {
        this.targetValue = targetValue;
    }

    public double getCurrentValue() {
        return currentValue;
    }

    public void setCurrentValue(double currentValue) {
        this.currentValue = currentValue;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public LocalDate getTargetDate() {
        return targetDate;
    }

    public void setTargetDate(LocalDate targetDate) {
        this.targetDate = targetDate;
    }

    public AppUser getUser() {
        return user;
    }

    public void setUser(AppUser user) {
        this.user = user;
    }
}
