import { inject, Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';

@Injectable({
  providedIn: 'root',
})
export class NetworkService {
  private http = inject(HttpClient);

  executeGetRequest(url: string) {
    this.http.get(url).subscribe((data: any) => {
      console.log(data);
    });
  }
}
