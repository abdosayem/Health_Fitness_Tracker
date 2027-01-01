
import { Component, inject, OnInit, signal } from '@angular/core';
import { FitnessGoal } from '../../services/fitness-goal';

@Component({
  imports: [],
  selector: 'app-dashboard',
  styleUrl: './dashboard.css',
  templateUrl: './dashboard.html',
})
export class Dashboard implements OnInit {

  private readonly goalService = inject(FitnessGoal);

  protected readonly goalsCount = signal(0);
  protected readonly workoutsCount = signal(0);
  protected readonly mealsCount = signal(0);

  ngOnInit(): void {
    this.loadGoalsCount();
  }

  private loadGoalsCount(): void {
    this.goalService.getGoals().subscribe({
      next: (goals) => {
        this.goalsCount.set(goals.length);
      },
      error: () => {
        console.error('Could not load goals count.');
      }
    });
  }
}
