import { Component, OnInit } from '@angular/core';
import { MoviesService } from '../../services/controllers/movies.service';

@Component({
  selector: 'app-movies',
  imports: [],
  providers: [MoviesService],
  templateUrl: './movies.component.html',
  styleUrl: './movies.component.css',
  standalone: true,
})
export class MoviesComponent implements OnInit {
  constructor(private moviesService: MoviesService) {}

  ngOnInit(): void {
    this.moviesService.getMovies();
  }
}
