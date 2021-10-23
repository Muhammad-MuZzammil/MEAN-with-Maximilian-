import { Injectable } from '@angular/core';
import { HttpErrorResponse } from '@angular/common/http';
import { Router } from '@angular/router';

import notify from 'devextreme/ui/notify';

import { DataService } from '../../data.service';
import { CommonActions } from '../../common/common.actions';
import { LoginActions } from '../../login/login.actions';
import * as ActionTypeConst from '../../../appstore/common/common.const';
export const SET_CONTROLLING_ROUTINE_LIST = 'SET_CONTROLLING_ROUTINE_LIST';
export const RE_INITIALIZE = 'RE_INITIALIZE';
@Injectable({
  providedIn: 'root'
})
export class RoutineActions {
  constructor(
    public dataservice: DataService,
    public commonActions: CommonActions,
    private loginActions: LoginActions,
    private router: Router
  ) {}

  /*=========== RESET TIMER =========================================================*/

  resetTimer() {
    return { type: ActionTypeConst.RESET_TIMER, payload: {} };
  }

  unauthorizedAccess() {
    this.router.navigate(['/']);
    return dispatch => {
      return dispatch(this.loginActions.authLogout());
    };
  }

  getList(plistUrl: string) {
    return (dispatch, getState) => {
      const { currentUrl } = getState().menu;
      const { sysSeq, listUrl } = getState().common.inputData;

      return this.dataservice
        .getList(currentUrl + '/' + sysSeq + listUrl)
        .toPromise()
        .then(
          (data: any) => {
            dispatch(this.setUcrLookupParamData(data.corrdata));
          },
          (err: HttpErrorResponse) => {
            if (err.error instanceof Error) {
              ////commentRemoved
            } else {
              if (err.status === 401) {
                dispatch(this.unauthorizedAccess());
              }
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

  associateRecord(rowObj: any) {
    ////commentRemoved>>>>>>>', rowObj.sysSeq);
    ////commentRemoved>>>>>>>', rowObj);
    return (dispatch, getState) => {
      dispatch(this.resetTimer());
      const { currentUrl } = getState().menu;
      const { sysSeq, listUrl } = getState().common.inputData;

      return this.dataservice
        .multiassociateData(currentUrl, sysSeq, listUrl, rowObj)
        .subscribe(
          (data: any) => {
            // dispatch(this.associatedRecord(data.corrdata));
            ////commentRemoved
            dispatch(this.getList(listUrl));
          },
          (err: HttpErrorResponse) => {
            if (err.error instanceof Error) {
              ////commentRemoved
            } else {
              if (err.status === 401) {
                dispatch(this.unauthorizedAccess());
              }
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

  setUcrLookupParamData(data) {
    //commentRemoved(data);
    return { type: SET_CONTROLLING_ROUTINE_LIST, payload: data };
  }
  reInitializeData() {
    // export const RE_INITIALIZE = 'RE_INITIALIZE'
    return { type: RE_INITIALIZE, payload: null };
  }
}
