package com.fitness.backend.workout;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WorkoutRepository extends JpaRepository<Workout, Long> {
    List<Workout> findByUser_Id(Long userId);
}
