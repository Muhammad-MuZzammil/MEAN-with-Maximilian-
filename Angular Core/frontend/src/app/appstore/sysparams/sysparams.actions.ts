import { Injectable } from '@angular/core';
import { DataService } from '../data.service';
import { LoginActions } from '../login/login.actions';
import { Router } from '@angular/router';
import { HttpErrorResponse } from '@angular/common/http';
import notify from 'devextreme/ui/notify';
export const ERROR_MSG = 'ERROR_MSG';
import { CommonActions } from '../common/common.actions';
export const SYS_PARAM_LOADED_DETAIL = 'SYS_PARAM_LOADED_DETAIL';

@Injectable({
  providedIn: 'root'
})
export class SysparamsActions {
  constructor(
    private dataService: DataService,
    private loginActions: LoginActions,
    private CommonActions: CommonActions,
    private router: Router
  ) {}

  unauthorizedAccess() {
    this.router.navigate(['/']);
    return dispatch => {
      return dispatch(this.loginActions.authLogout());
    };
  }

  getDetail() {
    return (dispatch, getState) => {
      const sysparamUrl = '/sysparams';
      const sysparamsysSeq = 1;

      return this.dataService.getDetail(sysparamUrl, sysparamsysSeq).subscribe(
        (data: any) => {
          dispatch(this.loadedDetail(data.corrdata));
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

  updateSysParam(record: any, args?) {
    // debugger;
    return (dispatch, getState) => {
      dispatch(this.CommonActions.setLoadVisibleTemp(true));
      const { actionUrl, sysSeq } = getState().common.inputData;

      return this.dataService.updateData(actionUrl, record).subscribe(
        (data: any) => {
          dispatch(this.CommonActions.setLoadVisibleTemp(false));

          /*If Server sends data with add request then use below line*/
          dispatch(this.getDetail());
        },
        (err: HttpErrorResponse) => {
          dispatch(this.CommonActions.setLoadVisibleTemp(false));

          if (err.error instanceof Error) {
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

  loadedDetail(record) {
    return { type: SYS_PARAM_LOADED_DETAIL, payload: record };
  }
  errormsg(data) {
    return { type: ERROR_MSG, payload: data };
  }
}
