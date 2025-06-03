import { Component, Input, OnInit } from '@angular/core';
import { MovieOneModel } from '../../../../models/movie/movie.model';
import { CommonModule } from '@angular/common';
import { NgIcon } from '@ng-icons/core';

@Component({
  selector: 'app-movie-one-details-component',
  templateUrl: './movie.one.details.component.html',
  styleUrls: ['./movie.one.details.component.scss'],
  imports: [CommonModule, NgIcon],
  standalone: true,
})
export class MovieOneDetailsComponent implements OnInit {
  @Input() movie: MovieOneModel = {
    id: 0,
    title: '',
    description: '',
    year: 0,
    duration: 0,
    rating: 0,
    relatedGenres: [],
    image: '',
    trailer: '',
  } as MovieOneModel;

  /**
   * Constructor of MovieOneDetailsComponent
   */
  constructor() {}

  ngOnInit(): void {}

  getRating() {
    if (this.movie.rating) {
      const rateBy5 = Math.floor(this.movie.rating / 2);
      let starsNum = Array.from({ length: rateBy5 });
      let empty = Array.from({ length: 5 - rateBy5 });
      return {
        stars: starsNum,
        empty: empty,
      };
    } else {
      return {
        stars: [],
        empty: [],
      };
    }
  }
}
