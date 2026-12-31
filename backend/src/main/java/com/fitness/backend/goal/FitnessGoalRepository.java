package com.fitness.backend.goal;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.time.LocalDate;
import java.util.List;

public interface FitnessGoalRepository
        extends JpaRepository<FitnessGoal, Long> {

    List<FitnessGoal> findByUser_Id(Long userId);

    @Query("""
            select count(g) from FitnessGoal g
            where g.user.id = :userId
              and lower(trim(g.title)) = lower(trim(:title))
              and g.targetValue = :targetValue
              and lower(trim(g.unit)) = lower(trim(:unit))
              and g.targetDate = :targetDate
            """)
    long countMatchingGoals(@Param("userId") Long userId,
                            @Param("title") String title,
                            @Param("targetValue") double targetValue,
                            @Param("unit") String unit,
                            @Param("targetDate") LocalDate targetDate);
}
