
import { Component, signal, inject } from '@angular/core';
import { RouterLink, RouterOutlet, Router } from '@angular/router';
import { toSignal } from '@angular/core/rxjs-interop';
import { Hello } from './services/hello';

@Component({
  imports: [RouterOutlet, RouterLink],
  selector: 'app-root',
  styleUrl: './app.css',
  templateUrl: './app.html',
})
export class App {
  protected readonly title = signal('frontend');

  private readonly router = inject(Router);

  protected get showLayout(): boolean {
    return !['/register', '/login'].includes(this.router.url);
  }

  protected readonly helloMessage = toSignal(
    inject(Hello).getHello(),
    { initialValue: '' }
  );

  protected logout(): void {
    sessionStorage.removeItem('token');
    this.router.navigate(['/login']);
  }
}
