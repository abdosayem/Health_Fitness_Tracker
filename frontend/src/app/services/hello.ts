import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';

@Injectable({
  providedIn: 'root'
})
export class Hello {
  private readonly http = inject(HttpClient);

  getHello() {
    return this.http.get('http://localhost:8080/api/hello', {
      responseType: 'text'
    });
  }
}