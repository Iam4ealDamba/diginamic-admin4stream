import { Injectable } from '@angular/core';
import { NetworkService } from '../network/network.service';

@Injectable({
  providedIn: 'root',
})
export class MoviesService {
  constructor(private network: NetworkService) {}

  getMovies() {
    this.network.executeGetRequest('http://localhost:3000/api/movies');
  }
}
