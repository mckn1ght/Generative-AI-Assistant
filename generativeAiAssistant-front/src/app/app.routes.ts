import { Routes } from '@angular/router';

export const routes: Routes = [
  { path: '', redirectTo: 'chat', pathMatch: 'full' },
  {
    path: 'chat',
    loadComponent: () => import('./component/chat/chat-page/chat-page').then((m) => m.ChatPage),
  },
  {
    path: 'documents',
    loadComponent: () => import('./component/document/document/document').then((m) => m.Document),
  },
  { path: '**', redirectTo: 'chat' },
];
