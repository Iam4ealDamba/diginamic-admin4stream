import { Injectable } from '@angular/core';
import { NetworkService } from '../network/network.service';
import { APIRoutes } from '../../models/api/api.route';
import { MovieOneModel } from '../../models/movie/movie.model';
import { ResponseApiModel } from '../../models/response/response.model';
import { map, Observable } from 'rxjs';

type paramsGetMovies = {
  query: string;
  genreToFilter: string;
  limit: number;
  offset: number;
};

@Injectable({
  providedIn: 'root',
})
export class MoviesService {
  constructor(private network: NetworkService) {}

  getMovies(
    paramsGetMovies: paramsGetMovies
  ): Observable<ResponseApiModel<any>> {
    return this.network
      .executePostRequest(APIRoutes.movies.search, {
        query: paramsGetMovies.query || '',
        genreToFilter: paramsGetMovies.genreToFilter || '',
        limit: paramsGetMovies.limit || 10,
        offset: paramsGetMovies.offset || 0,
      })
      .pipe(
        map((response: any) => {
          return response as ResponseApiModel<any>;
        })
      );
  }

  getMovie(id: number): Observable<ResponseApiModel<any>> {
    return this.network
      .executeGetRequest(`${APIRoutes.movies.default}/${id}`)
      .pipe(
        map((response: any) => {
          return response as ResponseApiModel<any>;
        })
      );
  }

  addMovie(movie: MovieOneModel) {}

  editMovie(id: number, movie: MovieOneModel) {}

  deleteMovie(id: number) {
    return this.network
      .executeDeleteRequest(`${APIRoutes.movies.default}/${id}`)
      .pipe(
        map((response: any) => {
          return response as ResponseApiModel<any>;
        })
      );
  }
}
