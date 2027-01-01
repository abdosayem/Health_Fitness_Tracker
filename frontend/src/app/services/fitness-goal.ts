
import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import type {
    FitnessGoalRequest,
    FitnessGoalResponse
} from '../models/fitness-goal';

@Injectable({
    providedIn: 'root'
})
export class FitnessGoal {
    private readonly http = inject(HttpClient);

    previewGoal(request: FitnessGoalRequest) {
        return this.http.post<FitnessGoalRequest>(
            'http://localhost:8080/api/goals/preview',
            request
        );
    }

    createGoal(request: FitnessGoalRequest) {
        return this.http.post<FitnessGoalResponse>(
            'http://localhost:8080/api/goals',
            request
        );
    }

    getGoals() {
        return this.http.get<FitnessGoalResponse[]>(
            'http://localhost:8080/api/goals'
        );
    }
}
