import { Component, OnInit, inject, signal } from '@angular/core';
import { FormsModule } from '@angular/forms';
import type { WorkoutRequest, WorkoutResponse } from '../../models/workout';
import { WorkoutService } from '../../services/workout';

@Component({
  selector: 'app-workouts',
  imports: [FormsModule],
  templateUrl: './workouts.html',
  styleUrl: './workouts.css'
})
export class Workouts implements OnInit {
  private readonly service = inject(WorkoutService);
  protected readonly items = signal<WorkoutResponse[]>([]);
  protected readonly loadError = signal('');
  protected readonly message = signal('');
  protected readonly loading = signal(false);
  protected readonly saving = signal(false);
  protected form: WorkoutRequest = this.emptyForm();

  ngOnInit(): void {
    this.load();
  }

  private emptyForm(): WorkoutRequest {
    return {
      workoutName: '',
      workoutType: '',
      durationMinutes: 0,
      caloriesBurned: 0,
      workoutDate: '',
      notes: ''
    };
  }

  private load(): void {
    this.loading.set(true);
    this.loadError.set('');
    this.service.getAll().subscribe({
      next: items => {
        this.items.set(items);
        this.loading.set(false);
      },
      error: () => {
        this.loadError.set('Workouts could not be loaded yet.');
        this.loading.set(false);
      }
    });
  }

  protected save(): void {
    if (this.saving()) return;
    this.saving.set(true);
    this.message.set('');
    this.service.create(this.form).subscribe({
      next: () => {
        this.message.set('Workout saved successfully.');
        this.form = this.emptyForm();
        this.saving.set(false);
        this.load();
      },
      error: () => {
        this.message.set('Workout could not be saved yet.');
        this.saving.set(false);
      }
    });
  }
}
