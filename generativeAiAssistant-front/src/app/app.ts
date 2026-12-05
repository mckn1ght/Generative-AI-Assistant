import { Component, signal } from '@angular/core';
import { RouterLink, RouterLinkActive, RouterOutlet } from '@angular/router';
import { NavItem } from './models/NavItem';

@Component({
  selector: 'app-root',
  imports: [RouterOutlet, RouterLink, RouterLinkActive],
  templateUrl: './app.html',
  styleUrl: './app.css',
  host: {
    '(window:scroll)': 'onWindowScroll()',
  },
})
export class App {
  protected readonly mainNavigation: NavItem[] = [
    { label: 'Acasă', path: '/' },
    { label: 'Cauta', path: '/chat' },
    { label: 'Documente', path: '/documents' },
  ];

  protected readonly isScrolled = signal(false);

  protected onWindowScroll(): void {
    this.isScrolled.set(window.scrollY > 10);
  }

  /** On narrow screens the nav scrolls sideways: keep the keyboard-focused link visible. */
  protected revealFocusedLink(event: FocusEvent): void {
    if (event.target instanceof HTMLElement) {
      event.target.scrollIntoView({ block: 'nearest', inline: 'nearest' });
    }
  }
}
