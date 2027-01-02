package com.fitness.backend.workout;

import com.fitness.backend.user.AppUser;
import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "WORKOUTS")
public class Workout {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "workout_seq")
    @SequenceGenerator(name = "workout_seq", sequenceName = "WORKOUT_SEQ", allocationSize = 1)
    private Long id;

    @Column(name = "WORKOUT_NAME", length = 120, nullable = false)
    private String workoutName;

    @Column(name = "WORKOUT_TYPE", length = 40, nullable = false)
    private String workoutType;

    @Column(name = "DURATION_MINUTES", nullable = false)
    private Integer durationMinutes;

    @Column(name = "CALORIES_BURNED", nullable = false)
    private Integer caloriesBurned;

    @Column(name = "WORKOUT_DATE", nullable = false)
    private LocalDate workoutDate;

    @Column(name = "NOTES", length = 1000)
    private String notes;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "USER_ID", nullable = false)
    private AppUser user;

    protected Workout() {
    }

    public Workout(String workoutName, String workoutType, Integer durationMinutes, Integer caloriesBurned, LocalDate workoutDate, String notes, AppUser user) {
        this.workoutName = workoutName;
        this.workoutType = workoutType;
        this.durationMinutes = durationMinutes;
        this.caloriesBurned = caloriesBurned;
        this.workoutDate = workoutDate;
        this.notes = notes;
        this.user = user;
    }

    public Long getId() {
        return id;
    }

    public String getWorkoutName() {
        return workoutName;
    }

    public String getWorkoutType() {
        return workoutType;
    }

    public Integer getDurationMinutes() {
        return durationMinutes;
    }

    public Integer getCaloriesBurned() {
        return caloriesBurned;
    }

    public LocalDate getWorkoutDate() {
        return workoutDate;
    }

    public String getNotes() {
        return notes;
    }
}
