import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import type { MealRequest, MealResponse } from '../models/meal';

@Injectable({ providedIn: 'root' })
export class MealService {
  private readonly http = inject(HttpClient);
  private readonly url = 'http://localhost:8080/api/meals';

  getAll() {
    return this.http.get<MealResponse[]>(this.url);
  }

  create(request: MealRequest) {
    return this.http.post<MealResponse>(this.url, request);
  }
}
