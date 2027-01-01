import { Routes } from '@angular/router';

import { Dashboard } from './pages/dashboard/dashboard';
import { Goals } from './pages/goals/goals';
import { Register } from './pages/register/register';
import { Login } from './pages/login/login';

import { authGuard } from './services/auth-guard';

export const routes: Routes = [
  {
    path: 'register',
    component: Register
  },
  {
    path: 'login',
    component: Login
  },
  {
    path: 'dashboard',
    component: Dashboard,
    canActivate: [authGuard]
  },
  {
    path: 'goals',
    component: Goals,
    canActivate: [authGuard]
  },
  {
    path: '',
    redirectTo: 'dashboard',
    pathMatch: 'full'
  }
];