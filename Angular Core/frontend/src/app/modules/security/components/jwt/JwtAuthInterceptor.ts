import { HTTP_INTERCEPTORS } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { HttpInterceptor, HttpHandler, HttpRequest } from '@angular/common/http';
import { NgRedux } from '@angular-redux/store';
 
 
const TOKEN_HEADER_KEY = 'Authorization';
 
@Injectable()
export class JwtAuthInterceptor implements HttpInterceptor {
 
    constructor(private store: NgRedux<any>) { 
        
    }
 
    intercept(req: HttpRequest<any>, next: HttpHandler) {
        let authReq = req;
        const token = this.store.getState().login.token;
        if (token != null && token !== '') {
            authReq = req.clone({ headers: req.headers.set(TOKEN_HEADER_KEY, 'Bearer ' + token) });
        }
        return next.handle(authReq);
    }
}
 
export const httpInterceptorProviders = [
    { provide: HTTP_INTERCEPTORS, useClass: JwtAuthInterceptor, multi: true }
];