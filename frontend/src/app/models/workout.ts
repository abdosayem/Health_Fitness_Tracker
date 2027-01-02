export interface WorkoutRequest {
  workoutName: string;
  workoutType: string;
  durationMinutes: number;
  caloriesBurned: number;
  workoutDate: string;
  notes: string;
}

export interface WorkoutResponse extends WorkoutRequest {
  id: number;
}
