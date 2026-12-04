import { Routes } from '@angular/router';

export const routes: Routes = [
  { path: '', redirectTo: 'chat', pathMatch: 'full' },
  {
    path: 'chat',
    loadComponent: () => import('./components/chat/chat-page').then((m) => m.ChatPage),
  },
  {
    path: 'documents',
    loadComponent: () => import('./components/document/document').then((m) => m.Document),
  },
  { path: '**', redirectTo: 'chat' },
];
