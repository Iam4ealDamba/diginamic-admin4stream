import { Component, Input, OnInit } from '@angular/core';
import { MovieOneModel } from '../../../../models/movie/movie.model';
import {
  FormControl,
  FormGroup,
  FormsModule,
  ReactiveFormsModule,
} from '@angular/forms';
import { NgIcon } from '@ng-icons/core';
import { CommonModule } from '@angular/common';
import { MoviesService } from '../../../../services/controllers/movies.service';

@Component({
  selector: 'app-movie-one-edit-component',
  templateUrl: './movie.one.edit.component.html',
  styleUrls: ['./movie.one.edit.component.css'],
  imports: [FormsModule, NgIcon, CommonModule, ReactiveFormsModule],
  providers: [MoviesService],
  standalone: true,
})
export class MovieOneEditComponent implements OnInit {
  @Input() movie: MovieOneModel = {} as MovieOneModel;
  form: FormGroup = new FormGroup({
    title: new FormControl(''),
    description: new FormControl(''),
    image: new FormControl(''),
    year: new FormControl(''),
    duration: new FormControl(''),
    rating: new FormControl(''),
    genres: new FormControl<string[]>([]),
  });
  genresList: string[] = [
    'Action',
    'Adventure',
    'Comedy',
    'Drama',
    'Fantasy',
    'Horror',
    'Mystery',
    'Romance',
    'Thriller',
    'Western',
  ];
  searchGenreinput: string = '';

  /**
   * Constructor of MovieOneEditComponent
   */
  constructor(private movieService: MoviesService) {}

  ngOnInit(): void {
    this.initializeForm();
  }

  initializeForm() {
    // Set form values
    this.form.controls['title'].setValue(this.movie.title);
    this.form.controls['description'].setValue(this.movie.description);
    this.form.controls['image'].setValue(this.movie.image);
    this.form.controls['year'].setValue(this.movie.year);
    this.form.controls['duration'].setValue(this.movie.duration);
    this.form.controls['rating'].setValue(this.movie.rating);
    this.form.controls['genres'].setValue(this.movie.relatedGenres);

    for (let selected of this.form.controls['genres'].value) {
      this.genresList.splice(this.genresList.indexOf(selected), 1);
    }
  }

  setSearch(event: any) {
    this.searchGenreinput = event.target.value;
  }

  searchGenresByTitle() {
    return this.genresList.filter((genre) =>
      genre?.toLowerCase().includes(this.searchGenreinput.toLowerCase())
    );
  }

  addGenreToList(genre: string) {
    if (this.form.controls['genres'].value.indexOf(genre) === -1) {
      this.form.controls['genres'].value.push(genre);
      this.genresList.splice(this.genresList.indexOf(genre), 1);
      this.searchGenreinput = '';
    }
  }

  removeGenreFromList(genre: string) {
    (this.form.controls['genres'].value as string[]).splice(
      this.form.controls['genres'].value.indexOf(genre),
      1
    );

    let index = this.genresList.find((_g) => _g === genre);

    if (index == undefined) {
      this.genresList.push(genre);
    }
  }

  updateMovie() {}

  getCurrentYear() {
    return new Date().getFullYear();
  }
}
