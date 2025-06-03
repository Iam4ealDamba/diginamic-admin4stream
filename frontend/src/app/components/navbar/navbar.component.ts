import { Component, ElementRef, OnInit, ViewChild } from '@angular/core';
import { NgIcon, provideIcons } from '@ng-icons/core';
import { heroUserCircleSolid } from '@ng-icons/heroicons/solid';
import { heroBars3BottomLeft } from '@ng-icons/heroicons/outline';

@Component({
  selector: 'app-navbar',
  templateUrl: './navbar.component.html',
  styleUrls: ['./navbar.component.scss'],
  imports: [NgIcon],
  viewProviders: [provideIcons({ heroUserCircleSolid, heroBars3BottomLeft })],
  standalone: true,
})
export class NavbarComponent implements OnInit {
  @ViewChild('icon') icon!: ElementRef<HTMLDivElement>;

  // -------------------------
  // BREADCRUMBS
  // -------------------------
  paths: string[] = [];

  /**
   * Constructor of navbar.componentComponent
   */
  constructor() {}

  ngOnInit(): void {}

  toggleSidebar() {
    const sidebar = document.getElementById('sidebar') as HTMLDivElement;
    const content = document.getElementById(
      'sidebar-content'
    ) as HTMLDivElement;
    let size = 15;
    let opacity = 1;

    sidebar?.classList.toggle('reduce');
    if (sidebar?.classList.contains('reduce')) {
      size = 0;
      opacity = 0;
    } else {
      size = 15;
      opacity = 1;
    }
    sidebar.style.width = `${size}rem`;
    content.style.opacity = opacity.toString();
  }
}
