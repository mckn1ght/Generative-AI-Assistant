import { Component, signal } from '@angular/core';
import { RouterLink, RouterLinkActive, RouterOutlet } from '@angular/router';

@Component({
  selector: 'app-root',
  imports: [RouterOutlet, RouterLink, RouterLinkActive],
  template: `
    <header>
      <span class="logo">Paginar</span>
      <nav>
        <a routerLink="/chat" routerLinkActive="active">Search for information</a>
        <a routerLink="/documents" routerLinkActive="active">Documents</a>
      </nav>
    </header>
    <main>
      <router-outlet />
    </main>
  `,
})
export class App {
  protected readonly title = signal('generativeAiAssistant-front');
}
