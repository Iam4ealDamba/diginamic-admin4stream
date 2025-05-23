import { Component, ViewChild, ElementRef, OnInit } from '@angular/core';
import { CommonModule, Location } from '@angular/common';
import { NgIcon, provideIcons } from '@ng-icons/core';
import { heroBars3BottomLeft } from '@ng-icons/heroicons/outline';
import { heroHomeSolid } from '@ng-icons/heroicons/solid';
import {
  ActivatedRoute,
  ActivatedRouteSnapshot,
  NavigationEnd,
  Router,
  RouterLink,
  RouterModule,
  RouterStateSnapshot,
} from '@angular/router';
import { filter } from 'rxjs';

@Component({
  selector: 'app-sidebar',
  imports: [NgIcon, CommonModule, RouterLink, RouterModule],
  providers: [],
  viewProviders: [provideIcons({ heroBars3BottomLeft, heroHomeSolid })],
  templateUrl: './sidebar.component.html',
  styleUrl: './sidebar.component.css',
  standalone: true,
})
export class SidebarComponent implements OnInit {
  navigation = [
    {
      name: 'Home',
      icon: 'heroHomeSolid',
      route: '/',
      isActive: false,
    },
    {
      name: 'Films',
      icon: 'heroHomeSolid',
      route: '/movies',
      isActive: false,
    },
    {
      name: 'Series TV',
      icon: 'heroHomeSolid',
      route: '/shows',
      isActive: false,
    },
    {
      name: 'Membres',
      icon: 'heroHomeSolid',
      route: '/members',
      isActive: false,
    },
    {
      name: 'Abonnés',
      icon: 'heroHomeSolid',
      route: '/subscribers',
      isActive: false,
    },
  ];

  constructor(private router: Router) {}

  ngOnInit(): void {
    this.router.events
      .pipe(filter((event) => event instanceof NavigationEnd))
      .subscribe((event: NavigationEnd) => {
        this.navigation.forEach((item) => {
          item.isActive = event.url === item.route;
        });
      });
  }
}
