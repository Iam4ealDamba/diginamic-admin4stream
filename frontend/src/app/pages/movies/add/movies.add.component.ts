import { CommonModule } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import {
  FormControl,
  FormGroup,
  FormsModule,
  ReactiveFormsModule,
} from '@angular/forms';
import { RouterLink } from '@angular/router';
import { NgIcon } from '@ng-icons/core';

@Component({
  selector: 'app-movie-add-component',
  templateUrl: './movies.add.component.html',
  styleUrls: ['./movies.add.component.css'],
  imports: [NgIcon, CommonModule, RouterLink, ReactiveFormsModule, FormsModule],
  standalone: true,
})
export class MoviesAddComponent implements OnInit {
  title = 'Add Movie';
  searchGenreinput: string = '';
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
  form: FormGroup = new FormGroup({
    title: new FormControl(''),
    description: new FormControl(''),
    image: new FormControl(''),
    year: new FormControl(''),
    duration: new FormControl(''),
    rating: new FormControl(''),
    genres: new FormControl<string[]>([]),
  });

  /**
   * Constructor of movieaddcomponent
   */
  constructor() {}

  ngOnInit(): void {}

  addMovie() {}

  removeGenreFromList(genre: string) {
    this.form.controls['genres'].value.splice(
      this.form.controls['genres'].value.indexOf(genre),
      1
    );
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
    this.form.controls['genres'].value.push(genre);
  }

  getCurrentYear() {
    return new Date().getFullYear();
  }
}
