import { Component, ViewChild, ElementRef, OnInit } from '@angular/core';
import { CommonModule, Location } from '@angular/common';
import { NgIcon, provideIcons } from '@ng-icons/core';
import { heroBars3BottomLeft } from '@ng-icons/heroicons/outline';
import { heroHomeSolid } from '@ng-icons/heroicons/solid';
import {
  faSolidAddressCard,
  faSolidFilm,
  faSolidTv,
  faSolidUsers,
} from '@ng-icons/font-awesome/solid';
import {
  NavigationEnd,
  Router,
  RouterLink,
  RouterModule,
} from '@angular/router';
import { filter } from 'rxjs';

@Component({
  selector: 'app-sidebar',
  imports: [NgIcon, CommonModule, RouterLink, RouterModule],
  providers: [],
  viewProviders: [
    provideIcons({
      heroBars3BottomLeft,
      heroHomeSolid,
      faSolidFilm,
      faSolidTv,
      faSolidUsers,
      faSolidAddressCard,
    }),
  ],
  templateUrl: './sidebar.component.html',
  styleUrl: './sidebar.component.css',
  standalone: true,
})
export class SidebarComponent implements OnInit {
  navigation = [
    {
      name: 'Home',
      icon: 'heroHomeSolid',
      route: '',
      isActive: false,
    },
    {
      name: 'Films',
      icon: 'faSolidFilm',
      route: 'movies',
      isActive: false,
    },
    {
      name: 'Series TV',
      icon: 'faSolidTv',
      route: 'shows',
      isActive: false,
    },
    {
      name: 'Membres',
      icon: 'faSolidUsers',
      route: 'members',
      isActive: false,
    },
    {
      name: 'Abonnés',
      icon: 'faSolidAddressCard',
      route: 'subscribers',
      isActive: false,
    },
  ];

  constructor(private router: Router) {}

  ngOnInit(): void {
    this.router.events
      .pipe(filter((event) => event instanceof NavigationEnd))
      .subscribe((event: NavigationEnd) => {
        const route = event.urlAfterRedirects.split('/')[1];

        this.navigation.forEach((item) => {
          item.isActive = route === item.route;
        });
      });
  }
}
