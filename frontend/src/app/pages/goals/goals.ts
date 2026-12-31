import { Component, signal } from '@angular/core';
import type { FitnessGoalRequest } from '../../models/fitness-goal';
import { inject } from '@angular/core';
import { FitnessGoal } from '../../services/fitness-goal';
@Component({
  imports: [],
  selector: 'app-goals',
  styleUrl: './goals.css',
  templateUrl: './goals.html',
})
export class Goals {
  protected readonly selectedUnit = signal('km');

  protected readonly goalName = signal('');
  protected readonly targetValue = signal<number | null>(null);
  protected readonly targetDate = signal('');

  private readonly goalService = inject(FitnessGoal);

  protected readonly message = signal('');

  protected saveGoal(): void {
    const request = this.buildGoalRequest();

    if (!request) {
      this.message.set('Please complete all goal fields.');
      return;
    }

    this.goalService.createGoal(request, 2).subscribe({
      next: () => {
        this.message.set('Goal saved successfully.');
      },
      error: (error) => {
        this.message.set(error.status === 409
          ? 'A goal with the same details already exists.'
          : 'Could not save the goal. Please try again.');
      }
    });
  }

  protected previewGoal(): void {
    const request = this.buildGoalRequest();

    if (!request) {
      this.message.set('Please complete all goal fields.');
      return;
    }

    this.goalService.previewGoal(request).subscribe({
      next: () => {
        this.message.set('Preview received successfully.');
      },
      error: () => {
        this.message.set('Could not send the goal. Please try again.');
      }
    });
  }

  protected onGoalChange(value: string): void {
    const units: Record<string, string> = {
      running: 'km',
      walking: 'km',
      cycling: 'km',
      'strength training': 'reps',
      stretching: 'minutes'
    };


    const unit = units[value.trim().toLowerCase()];

    if (unit) {
      this.selectedUnit.set(unit);
    }
  }
  protected buildGoalRequest(): FitnessGoalRequest | null {
    const title = this.goalName().trim();
    const value = this.targetValue();
    const date = this.targetDate();

    if (!title || value === null || !Number.isFinite(value)
      || value <= 0 || !date) {
      return null;
    }

    return {
      title: title,
      targetValue: value,
      currentValue: 0,
      unit: this.selectedUnit(),
      targetDate: date
    };
  }
}
