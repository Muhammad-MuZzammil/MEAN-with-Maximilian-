import { Injectable } from '@angular/core';
import { DataService } from '../data.service';
import { LoginActions } from '../login/login.actions';
import { Router } from '@angular/router';
import { HttpErrorResponse } from '@angular/common/http';
import notify from 'devextreme/ui/notify';

export const ERROR_MSG = 'ERROR_MSG';
export const USER_LOADED_DETAIL = 'USER_LOADED_DETAIL';
export const LOAD_LOCALE = 'LOAD_LOCALE';
@Injectable({
  providedIn: 'root'
})
export class UserdataActions {
  constructor(
    private dataService: DataService,
    private loginActions: LoginActions,
    private router: Router
  ) {}

  unauthorizedAccess() {
    this.router.navigate(['/']);
    return dispatch => {
      return dispatch(this.loginActions.authLogout());
    };
  }

  setLocale(value) {
    return (dispatch, getState) => {
      ////commentRemoved!!', value);
      if (value) {
        return () => {
          dispatch(this.loadLocale(value));
        };
      }
      return () => {
        dispatch(this.loadLocale(window.navigator.languages[0]));
      };
    };
  }

  getDetail() {
    return (dispatch, getState) => {
      // const { actionUrl, sysSeq } = getState().common.inputData;
      const username = getState().common.inputData.loginUsername;
      const userDetailUrl = '/user/' + username + '/usercustomdetail';
      //commentRemoved(userDetailUrl);
      // http://localhost:8088/user/TAB/usercustomdetail

      return this.dataService.getuserDetail(userDetailUrl).subscribe(
        (data: any) => {
          dispatch(this.loadedDetail(data.corrdata));
          dispatch(this.loadLocale(window.navigator.languages[0]));
        },
        (err: HttpErrorResponse) => {
          if (err.error instanceof Error) {
            ////commentRemoved
          } else {
            if (err.status === 401) {
              dispatch(this.unauthorizedAccess());
            }
            dispatch(
              this.errormsg(
                err.error.apierror !== undefined
                  ? err.error.apierror.message
                  : err.error.message
              )
            );
            notify(
              err.error.apierror !== undefined
                ? err.error.apierror.message
                : err.error.message
            );
          }
        }
      );
    };
  }

  loadLocale(locale) {
    ////commentRemoved

    return { type: LOAD_LOCALE, payload: locale };
  }

  loadedDetail(record) {
    return { type: USER_LOADED_DETAIL, payload: record };
  }
  errormsg(data) {
    return { type: ERROR_MSG, payload: data };
  }
}
