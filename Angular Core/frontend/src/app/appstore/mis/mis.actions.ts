import { MisService } from './mis.service';
import { Router } from '@angular/router';
import { Injectable } from '@angular/core';
import { CommonActions } from '../common/common.actions';
import { HttpErrorResponse } from '@angular/common/http';
import { LoginActions } from '../login/login.actions';
import notify from 'devextreme/ui/notify';

import { dispatch } from 'rxjs/internal/observable/pairs';

export const ERROR_MSG = 'ERROR_MSG';
export const GENERATE_REPORT_URL = 'GENERATE_REPORT_URL';

@Injectable({
  providedIn: 'root'
})
export class MISActions {
  constructor(
    private misService: MisService,
    private router: Router,
    public commonActions: CommonActions,
    private loginActions: LoginActions
  ) {}

  unauthorizedAccess() {
    this.router.navigate(['/']);
    return dispatch => {
      return dispatch(this.loginActions.authLogout());
    };
  }

  generateReport(filterrecord) {
    // debugger;
    return (dispatch, getState) => {
      // debugger;

      const { reportURL } = getState().mis;
      return this.misService.generateReport(reportURL, filterrecord).subscribe(
        (data: any) => {
          dispatch(this.errormsg('true'));
        },
        (err: HttpErrorResponse) => {
          if (err.error instanceof Error) {
            // dispatch(this.errormsg('Client-side error occured.'));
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

  errormsg(data) {
    return { type: ERROR_MSG, payload: data };
  }
  generateReportUrl(data) {
    // debugger;
    return { type: GENERATE_REPORT_URL, payload: data };
  }
}
