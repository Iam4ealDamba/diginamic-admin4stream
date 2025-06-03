import { PaginationInstance, NgxPaginationModule } from 'ngx-pagination';
import { Component, OnInit } from '@angular/core';
import { MoviesService } from '../../services/controllers/movies.service';
import { NgIcon, provideIcons } from '@ng-icons/core';
import { faSolidFilm } from '@ng-icons/font-awesome/solid';
import { heroChevronLeft, heroChevronRight } from '@ng-icons/heroicons/outline';
import { CommonModule } from '@angular/common';
import { MovieOneModel } from '../../models/movie/movie.model';
import { RouterLink } from '@angular/router';

type FiltersToSendInterface = {
  query?: string;
  genreToFilter?: string;
  limit?: number;
  offset?: number;
};

@Component({
  selector: 'app-movies',
  imports: [NgIcon, NgxPaginationModule, CommonModule, RouterLink],
  providers: [MoviesService],
  viewProviders: [
    provideIcons({ faSolidFilm, heroChevronLeft, heroChevronRight }),
  ],
  templateUrl: './movies.component.html',
  styleUrl: './movies.component.css',
  standalone: true,
})
export class MoviesComponent implements OnInit {
  /**
   * Page title
   */
  title = 'Films';
  /**
   * Movies
   */
  movies: MovieOneModel[] = [];
  selectedMovies: number[] = [];

  /**
   * Search filters
   */
  filters = {
    query: '',
    genreToFilter: '',
    limit: 10,
    offset: 0,
    total: 0,
  };

  pagniationConfig = {
    id: 'custom-pagination',
    itemsPerPage: 10,
    currentPage: 1,
  };

  constructor(private moviesService: MoviesService) {}

  ngOnInit(): void {
    this.fetchData();
  }

  fetchData(filtersToSendInterface?: FiltersToSendInterface) {
    let fil: FiltersToSendInterface = {};

    if (!filtersToSendInterface) {
      fil = this.filters;
    } else {
      fil = {
        query: filtersToSendInterface.query || this.filters.query,
        genreToFilter:
          filtersToSendInterface.genreToFilter || this.filters.genreToFilter,
        limit: filtersToSendInterface.limit || this.filters.limit,
        offset: filtersToSendInterface.offset || this.filters.offset,
      };
    }

    this.moviesService
      .getMovies({
        query: fil.query!,
        genreToFilter: fil.genreToFilter!,
        limit: fil.limit!,
        offset: fil.offset!,
      })
      .subscribe((res) => {
        if (res.code === 200) {
          this.initializeMovies(res.data.hits);
          this.filters.total = res.data.total;
        }
      });
  }

  initializeMovies(movies: MovieOneModel[]) {
    this.movies = movies;
    console.log(this.movies);
  }

  pageChanged(event: number) {
    this.filters.offset = (event - 1) * this.filters.limit;

    this.fetchData({
      query: this.filters.query,
      genreToFilter: this.filters.genreToFilter,
      limit: this.filters.limit,
      offset: this.filters.offset,
    });

    this.pagniationConfig.currentPage = event;
  }

  selectAll() {
    if (this.selectedMovies.length === this.movies.length) {
      this.selectedMovies = [];
    } else {
      this.selectedMovies = this.movies.map((movie) => movie.id);
    }
  }

  selectMovie(id: number) {
    if (this.selectedMovies.indexOf(id) !== -1) {
      this.selectedMovies = this.selectedMovies.filter((movie) => movie !== id);
    } else {
      this.selectedMovies.push(id);
    }

    console.log(this.selectedMovies);
  }

  deleteMovies() {}
}
