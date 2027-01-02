import { Component, OnInit, inject, signal } from '@angular/core';
import { FitnessGoal } from '../../services/fitness-goal';
import { WorkoutService } from '../../services/workout';
import { MealService } from '../../services/meal';

@Component({
  selector: 'app-dashboard',
  imports: [],
  templateUrl: './dashboard.html',
  styleUrl: './dashboard.css',
})
export class Dashboard implements OnInit {

  private readonly goalService = inject(FitnessGoal);
  private readonly workoutService = inject(WorkoutService);
  private readonly mealService = inject(MealService);

  protected readonly goalsCount = signal(0);
  protected readonly workoutsCount = signal(0);
  protected readonly mealsCount = signal(0);

  ngOnInit(): void {
    this.loadGoalsCount();
    this.loadWorkoutsCount();
    this.loadMealsCount();
  }

  private loadGoalsCount(): void {
    this.goalService.getGoals().subscribe({
      next: goals => this.goalsCount.set(goals.length),
      error: () => console.error('Could not load goals count.')
    });
  }

  private loadWorkoutsCount(): void {
    this.workoutService.getAll().subscribe({
      next: workouts => this.workoutsCount.set(workouts.length),
      error: () => console.error('Could not load workouts count.')
    });
  }

  private loadMealsCount(): void {
    this.mealService.getAll().subscribe({
      next: meals => this.mealsCount.set(meals.length),
      error: () => console.error('Could not load meals count.')
    });
  }
}