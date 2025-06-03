import { inject, Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';

@Injectable({
  providedIn: 'root',
})
export class NetworkService {
  private http = inject(HttpClient);

  executeGetRequest(url: string, params?: any) {
    return this.http.get(url, { params });
  }

  executePostRequest(url: string, body: any, params?: any) {
    return this.http.post(url, body, { params });
  }

  executePutRequest(url: string, body: any, params?: any) {
    return this.http.put(url, body, { params });
  }

  executeDeleteRequest(url: string, params?: any) {
    return this.http.delete(url, { params });
  }
}
