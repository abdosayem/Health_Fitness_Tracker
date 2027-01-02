import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import type { WorkoutRequest, WorkoutResponse } from '../models/workout';

@Injectable({ providedIn: 'root' })
export class WorkoutService {
  private readonly http = inject(HttpClient);
  private readonly url = 'http://localhost:8080/api/workouts';

  getAll() {
    return this.http.get<WorkoutResponse[]>(this.url);
  }

  create(request: WorkoutRequest) {
    return this.http.post<WorkoutResponse>(this.url, request);
  }
}
