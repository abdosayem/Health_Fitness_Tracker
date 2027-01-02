
import { Component, signal, inject, computed } from '@angular/core';
import { RouterLink, RouterOutlet, Router, NavigationEnd } from '@angular/router';
import { toSignal } from '@angular/core/rxjs-interop';
import { filter, map } from 'rxjs';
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

  private readonly currentUrl = toSignal(
    this.router.events.pipe(
      filter((event) => event instanceof NavigationEnd),
      map((event) => (event as NavigationEnd).urlAfterRedirects)
    ),
    { initialValue: this.router.url }
  );

  protected readonly showLayout = computed(() => {
    const url = this.currentUrl();

    return !url.startsWith('/login') &&
           !url.startsWith('/register');
  });

  protected readonly helloMessage = toSignal(
    inject(Hello).getHello(),
    { initialValue: '' }
  );

  protected logout(): void {
    sessionStorage.removeItem('token');
    this.router.navigate(['/login']);
  }
}
