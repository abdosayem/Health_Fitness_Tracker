
import { Component, inject } from '@angular/core';
import {
  FormBuilder,
  ReactiveFormsModule,
  Validators
} from '@angular/forms';
import { Router, RouterLink } from '@angular/router';
import { Auth } from '../../services/auth';

@Component({
  imports: [ReactiveFormsModule, RouterLink],
  selector: 'app-login',
  styleUrl: './login.css',
  templateUrl: './login.html',
})
export class Login {

  private fb = inject(FormBuilder);
  private authService = inject(Auth);
  private router = inject(Router);

  errorMessage = '';
  successMessage = '';

  loginForm = this.fb.group({
    email: ['', [
      Validators.required,
      Validators.email
    ]],

    password: ['', [
      Validators.required,
      Validators.minLength(8)
    ]]
  });

  onLogin() {

    this.errorMessage = '';
    this.successMessage = '';

    if (this.loginForm.invalid) {
      this.loginForm.markAllAsTouched();
      return;
    }

    const request = this.loginForm.getRawValue();

    this.authService.login({
      email: request.email!,
      password: request.password!
    }).subscribe({

      next: (response) => {

        sessionStorage.setItem('token', response.token);

        this.successMessage = response.message;

        console.log('Login Response:', response);

        this.router.navigate(['/dashboard']);

      },

      error: (error) => {

        if (error.status === 401) {
          this.errorMessage = 'Invalid email or password.';
        }
        else {
          this.errorMessage = 'Login failed. Please try again.';
        }

      }

    });

  }

}
