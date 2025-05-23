import { Component, OnInit } from '@angular/core';
import { LayoutComponent } from '../../layout/layout.component';

@Component({
  selector: 'app-home',
  templateUrl: './home.component.html',
  styleUrls: ['./home.component.css'],
  standalone: true,
  imports: [LayoutComponent],
})
export class HomeComponent implements OnInit {
  /**
   * Constructor of home.pageComponent
   */
  constructor() {}

  ngOnInit(): void {}
}
