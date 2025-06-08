import { Component, OnInit } from '@angular/core';
import { MoviesService } from '../../../services/controllers/movies.service';
import { NgIcon } from '@ng-icons/core';
import { MovieOneModel } from '../../../models/movie/movie.model';
import { CommonModule } from '@angular/common';
import {
  NavigationEnd,
  Router,
  RouterLink,
  RouterModule,
} from '@angular/router';
import { MovieOneDetailsComponent } from './details/movie.one.details.component';
import { filter } from 'rxjs';
import { MovieOneEditComponent } from './edit/movie.one.edit.component';

@Component({
  selector: 'app-movies-one-component',
  templateUrl: './movies.one.component.html',
  styleUrls: ['./movies.one.component.css'],
  imports: [
    NgIcon,
    CommonModule,
    RouterLink,
    MovieOneDetailsComponent,
    RouterModule,
    MovieOneEditComponent,
  ],
  standalone: true,
})
export class MoviesOneComponent implements OnInit {
  tabsContent: { [key: string]: boolean } = {
    details: true,
    edit: false,
  };
  movie: MovieOneModel = {} as MovieOneModel;
  movieId: number | null = null;
  isLoaded = false;
  /**
   * Constructor of MoviesOneComponent
   */
  constructor(private moviesService: MoviesService, private router: Router) {
    this.router.events
      .pipe(filter((event) => event instanceof NavigationEnd))
      .subscribe((event: NavigationEnd) => {
        const id = event.urlAfterRedirects.split('/')[3];
        console.log(id);

        this.movieId = Number(id);
      });
  }

  ngOnInit(): void {
    if (this.movieId) {
      this.fetchMovie(this.movieId);
    }
  }

  fetchMovie(id: number) {
    this.moviesService.getMovie(id).subscribe((res) => {
      this.movie = res.data;
      this.isLoaded = true;
    });
  }

  changeTab(tab: string) {
    this.tabsContent = {
      details: false,
      edit: false,
    };

    Object.keys(this.tabsContent).forEach((key) => {
      if (key === tab) {
        this.tabsContent[key] = true;
      } else {
        this.tabsContent[key] = false;
      }
    });
  }

  deleteMovie() {
    // this.moviesService.deleteMovie(this.movie.id).subscribe((res) => {
    //   if (res.code === 200) {
    //     this.router.navigate(['/movies']);
    //   }
    // });
  }
}
