import { Injectable } from '@angular/core';
import { HttpErrorResponse } from '@angular/common/http';
import { DataService } from '../../data.service';
export const SET_CONTROLLING_RATING_LIST = 'SET_CONTROLLING_RATING_LIST';
export const RESET_TIMER = 'RESET_TIMER';
export const RE_INITIALIZE = 'RE_INITIALIZE';
import * as ActionTypeConst from 'app/appstore/common/common.const';
import { CommonActions } from 'app/appstore/common/common.actions';
import { LoginActions } from 'app/appstore/login/login.actions';
import { Router } from '@angular/router';
import notify from 'devextreme/ui/notify';

@Injectable({
  providedIn: 'root'
})
export class RatingActions {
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

  // loadedList(listData) {
  //   return { type: SET_CONTROLLING_RATING_LIST, payload: listData };
  // }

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

  associateRecord(id: any) {
    ////commentRemoved>>>>>>>');
    return (dispatch, getState) => {
      dispatch(this.resetTimer());
      const { currentUrl } = getState().menu;
      const { sysSeq, listUrl } = getState().common.inputData;

      return this.dataservice
        .multiassociateData(currentUrl, sysSeq, listUrl, id)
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

  // loadRatingList(data) {

  //   //commentRemoved(">>>>>>>>>>"+data)
  //   //commentRemoved(">>>>>>>>>>"+SET_CONTROLLING_RATING_LIST)
  //   return { type: SET_CONTROLLING_RATING_LIST, payload: data };
  // }

  setUcrLookupParamData(data) {
    //commentRemoved(data);
    return { type: SET_CONTROLLING_RATING_LIST, payload: data };
  }
  reInitializeData() {
    // export const RE_INITIALIZE = 'RE_INITIALIZE'
    return { type: RE_INITIALIZE, payload: null };
  }
}
