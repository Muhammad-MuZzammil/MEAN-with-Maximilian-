import { Injectable } from '@angular/core';
import { Http, ResponseContentType } from '@angular/http';
import { AppLinks } from '../../modules/common/enums-constants/app-links.const';
import {
  HttpClient,
  HttpHeaders,
  HttpParams,
  HttpRequest
} from '@angular/common/http';
import { Observable } from 'rxjs';

const baseUrl = AppLinks.BASE_API_URL;
const lang = 'en';
const _headers = new HttpHeaders({
  'Content-Type': 'application/json; charset=UTF-8',
  locale: lang
});

@Injectable({
  providedIn: 'root'
})
export class MisService {
  constructor(private httpclient: HttpClient, private http: Http) {}

  generateReport(actionUrl: any, params: any): Observable<any> {
    // debugger;
    return this.httpclient.post(baseUrl + actionUrl, params, {
      headers: _headers
    });
  }
}
