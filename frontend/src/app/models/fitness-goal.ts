export interface FitnessGoalRequest {
  title: string;
  targetValue: number;
  currentValue: number;
  unit: string;
  targetDate: string;
}

export interface FitnessGoalResponse extends FitnessGoalRequest {
  id: number;
}