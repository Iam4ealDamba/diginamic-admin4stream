import { Routes } from '@angular/router';

export const routes: Routes = [
  {
    path: '',
    loadComponent: () =>
      import('../pages/home/home.component').then((m) => m.HomeComponent),
  },
  {
    path: 'movies',
    loadComponent: () =>
      import('../pages/movies/movies.component').then((m) => m.MoviesComponent),
  },
  {
    path: 'movies/details/:id',
    loadComponent: () =>
      import('../pages/movies/one/movies.one.component').then(
        (m) => m.MoviesOneComponent
      ),
  },
  {
    path: 'movies/add',
    loadComponent: () =>
      import('../pages/movies/add/movies.add.component').then(
        (m) => m.MoviesAddComponent
      ),
  },
  {
    path: 'shows',
    loadComponent: () =>
      import('../pages/shows/shows.component').then((m) => m.ShowsComponent),
  },
  {
    path: 'members',
    loadComponent: () =>
      import('../pages/members/members.component').then(
        (m) => m.MembersComponent
      ),
  },
  {
    path: 'subscribers',
    loadComponent: () =>
      import('../pages/subscribers/subscribers.component').then(
        (m) => m.SubscribersComponent
      ),
  },
];
