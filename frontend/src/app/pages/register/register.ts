
import { Component, inject } from '@angular/core';
import {
  FormBuilder,
  ReactiveFormsModule,
  Validators
} from '@angular/forms';

import { Auth } from '../../services/auth';

import { Router } from '@angular/router';

@Component({
  imports: [ReactiveFormsModule],
  selector: 'app-register',
  styleUrl: './register.css',
  templateUrl: './register.html',
})
export class Register {

  private fb = inject(FormBuilder);
  private authService = inject(Auth);
  private router = inject(Router);

  successMessage = '';
  errorMessage = '';

  registerForm = this.fb.group({
    displayName: ['', [
      Validators.required,
      Validators.minLength(2),
      Validators.maxLength(50)
    ]],

    email: ['', [
      Validators.required,
      Validators.email
    ]],

    password: ['', [
      Validators.required,
      Validators.minLength(8)
    ]]
  });

  onRegister() {

    this.successMessage = '';
    this.errorMessage = '';

    if (this.registerForm.invalid) {
      this.registerForm.markAllAsTouched();
      return;
    }

    const request = this.registerForm.getRawValue();

    this.authService.register({
      displayName: request.displayName!,
      email: request.email!,
      password: request.password!
    }).subscribe({

      next: () => {
        this.successMessage = 'Account created successfully!';

        this.registerForm.reset();

        this.router.navigate(['/login']);
      },

      error: (error) => {
        if (error.status === 409) {
          this.errorMessage = 'This email is already registered.';
        } else if (error.status === 400) {
          this.errorMessage = 'Please check your registration data.';
        } else {
          this.errorMessage = 'Registration failed. Please try again.';
        }
      }

    });
  }
}
