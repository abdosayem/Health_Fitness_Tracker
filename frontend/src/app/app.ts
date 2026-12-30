import { Component, signal, inject } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { toSignal } from '@angular/core/rxjs-interop';
import { Hello } from './services/hello';

@Component({
  imports: [RouterOutlet],
  selector: 'app-root',
  styleUrl: './app.css',
  templateUrl: './app.html',
})
export class App {
  protected readonly title = signal('frontend');

  protected readonly helloMessage = toSignal(
    inject(Hello).getHello(),
    { initialValue: '' }
  );
}
