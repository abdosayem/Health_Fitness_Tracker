export type MealType = 'BREAKFAST' | 'LUNCH' | 'DINNER' | 'SNACK';

export interface MealRequest {
  mealName: string;
  mealType: MealType;
  calories: number;
  protein: number;
  carbohydrates: number;
  fats: number;
  mealDate: string;
  notes: string;
}

export interface MealResponse extends MealRequest {
  id: number;
}
