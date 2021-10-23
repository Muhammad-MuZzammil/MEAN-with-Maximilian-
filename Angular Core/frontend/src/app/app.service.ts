import { Injectable } from '@angular/core';
// import { Headers, Http } from '@angular/http';
import { HttpClient, HttpHeaders } from '@angular/common/http';

// import { Observable, Subject, pipe } from 'rxjs';
// import {map} from 'rxjs/operators';

// const baseUrl = 'http://localhost:8088/';
// const baseUrl = 'http://ct16:8080/demo/;
@Injectable({
  providedIn: 'root'
})
export class AppService {
  constructor(private httpClient: HttpClient) {}

  getMenu() {
    // return this.httpClient.get<Menu[]>(baseUrl + 'main/menu');
  }
}
