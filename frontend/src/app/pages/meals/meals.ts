import { Component, OnInit, inject, signal } from '@angular/core';
import { FormsModule } from '@angular/forms';
import type { MealRequest, MealResponse } from '../../models/meal';
import { MealService } from '../../services/meal';

@Component({
  selector: 'app-meals',
  imports: [FormsModule],
  templateUrl: './meals.html',
  styleUrl: './meals.css'
})
export class Meals implements OnInit {
  private readonly service = inject(MealService);
  protected readonly items = signal<MealResponse[]>([]);
  protected readonly loadError = signal('');
  protected readonly message = signal('');
  protected readonly loading = signal(false);
  protected readonly saving = signal(false);
  protected form: MealRequest = this.emptyForm();

  ngOnInit(): void {
    this.load();
  }

  private emptyForm(): MealRequest {
    return {
      mealName: '',
      mealType: 'BREAKFAST',
      calories: 0,
      protein: 0,
      carbohydrates: 0,
      fats: 0,
      mealDate: '',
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
        this.loadError.set('Meals could not be loaded yet.');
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
        this.message.set('Meal saved successfully.');
        this.form = this.emptyForm();
        this.saving.set(false);
        this.load();
      },
      error: () => {
        this.message.set('Meal could not be saved yet.');
        this.saving.set(false);
      }
    });
  }
}
