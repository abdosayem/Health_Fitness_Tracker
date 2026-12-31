import { Routes } from '@angular/router';
import { Dashboard } from './pages/dashboard/dashboard';
import { Goals } from './pages/goals/goals';

export const routes: Routes = [
  {
    path: 'dashboard',
    component: Dashboard
  },
  {
    path: 'goals',
    component: Goals
  },
  {
    path: '',
    redirectTo: 'dashboard',
    pathMatch: 'full'
  }
];