import { HttpErrorResponse } from '@angular/common/http';
import { DataService } from '../data.service';
import { Injectable } from '@angular/core';
import { Router } from '@angular/router';
import { JwtStorageService } from 'app/modules/security/components/jwt/JwtStorage.service';
import { AppLinks } from 'app/modules/common/enums-constants/app-links.const';
import notify from 'devextreme/ui/notify';

export const AUTH_STATUS = 'AUTH_STATUS';
export const AUTH_LOGOUT = 'AUTH_LOGOUT';

@Injectable({
  providedIn: 'root'
})
export class LoginActions {
  flag: string;

  constructor(
    private dataService: DataService,
    private jwtSessionStorage: JwtStorageService,
    private router: Router
  ) {
    this.flag = 'STORE';
  }

  authAttempt(cred: any) {
    return (dispatch, getState) => {
      return this.dataService.post(AppLinks.LOGIN_URL, cred).subscribe(
        (data: any) => {
          // ;
          if (data.corrdata.accessToken) {
            // Encode accessToken
            if (this.flag === 'STORE') {
              dispatch(
                this.authStatus({
                  token: data.corrdata.accessToken,
                  refreshToken: data.corrdata.refreshToken,
                  isAuthenticated: true,
                  sysTableTask: data.corrdata.sysTableTaskModels
                })
              );
            } else if (this.flag === 'SESSION_STORAGE') {
              // ;
              this.jwtSessionStorage.saveToken(data.corrdata.accessToken);
              this.jwtSessionStorage.saveRefreshToken(
                data.corrdata.refreshToken
              );
              this.jwtSessionStorage.saveAuthorities(
                data.corrdata.sysTableTaskModels
              );
              dispatch(
                this.authStatus({
                  token: '',
                  refreshToken: '',
                  isAuthenticated: true,
                  sysTableTask: {}
                })
              );
            }

            this.router.navigate(['/corrrisk']);
          } else if (data.isErr === true) {
            notify(data.msg);
          }
        },
        (err: HttpErrorResponse) => {
          if (err.error instanceof Error) {
            ////commentRemoved
          } else {
            //commentRemoved(err.error);
          }
        }
      );
    };
  }

  authStatus(loginData: any) {
    return { type: AUTH_STATUS, payload: loginData };
  }

  authLogout() {
    return { type: AUTH_LOGOUT };
  }
}
