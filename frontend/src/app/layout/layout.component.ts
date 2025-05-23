import { Component, OnInit } from '@angular/core';
import { NavbarComponent } from '../components/navbar/navbar.component';
import { SidebarComponent } from '../components/sidebar/sidebar.component';
import { RouterOutlet } from '@angular/router';

@Component({
  selector: 'app-layout',
  templateUrl: './layout.component.html',
  styleUrls: ['./layout.component.scss'],
  imports: [NavbarComponent, SidebarComponent, RouterOutlet],
  standalone: true,
})
export class LayoutComponent implements OnInit {
  /**
   * Constructor of LayoutComponentComponent
   */
  constructor() {}

  ngOnInit(): void {}
}
