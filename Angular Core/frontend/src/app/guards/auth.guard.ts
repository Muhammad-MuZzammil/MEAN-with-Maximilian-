import { Injectable } from '@angular/core';
import {
  CanActivate,
  ActivatedRouteSnapshot,
  RouterStateSnapshot,
  CanActivateChild,
  Router
} from '@angular/router';
import { Observable, of } from 'rxjs';

import { select } from '@angular-redux/store';

@Injectable({
  providedIn: 'root'
})
export class AuthGuard implements CanActivate, CanActivateChild {
  authStatus: any;
  authToken: any;
  @select(['login']) login$;
  constructor(private router: Router) {}

  canActivate(
    next: ActivatedRouteSnapshot,
    state: RouterStateSnapshot
  ): Observable<boolean> {
    this.login$.subscribe(data => {
      this.authStatus = data.isAuthenticated;
      this.authToken = data.token;
    });

    if (this.authStatus && this.authToken !== '') {
      return this.authStatus;
    }
    this.router.navigate(['/']);
    return this.authStatus;
  }

  canActivateChild(
    childRoute: ActivatedRouteSnapshot,
    state: RouterStateSnapshot
  ): Observable<boolean> {
    return this.canActivate(childRoute, state);
  }
}
