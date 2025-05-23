import { Component } from '@angular/core';
import { LayoutComponent } from "../../layout/layout.component";

@Component({
  selector: 'app-genres',
  imports: [LayoutComponent],
  templateUrl: './genres.component.html',
  styleUrl: './genres.component.css',
  standalone: true,
})
export class GenresComponent {}
