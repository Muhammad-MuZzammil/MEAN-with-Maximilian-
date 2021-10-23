import { Injectable } from '@angular/core';
import { HttpErrorResponse } from '@angular/common/http';
import { CorrLocaleService } from 'app/modules/common/services/corr-locale.service';
import * as _ from 'lodash';
import { DataService } from '../../data.service';
import { LoginActions } from '../../login/login.actions';
import { Router } from '@angular/router';
import notify from 'devextreme/ui/notify';
import { CommonActions } from '../../common/common.actions';
import { sys } from 'typescript';
export const LOAD_DETAIL_GRID = 'LOAD_DETAIL_GRID';
export const RE_INITIALIZE = 'RE_INITIALIZE';
@Injectable({
  providedIn: 'root'
})
export class PortfoliocapsActions {
  constructor(
    private dataService: DataService,
    private loginActions: LoginActions,
    private router: Router,
    public commonActions: CommonActions
  ) {}

  unauthorizedAccess() {
    this.router.navigate(['/']);
    return dispatch => {
      return dispatch(this.loginActions.authLogout());
    };
  }
  getPortfolioDetailGrid(cblimitDetailGridUrl) {
    return (dispatch, getState) => {
      const { sysSeq } = getState().common.inputData;
      return this.dataService
        .getGridDetail(cblimitDetailGridUrl, sysSeq)
        .subscribe(
          (data: any) => {
            //     //commentRemoved(data.corrdata);
            dispatch(this.loadedDetailGrid(data.corrdata));
            // this.detailGridDS=data.corrdata;
          },
          (err: HttpErrorResponse) => {
            if (err.error instanceof Error) {
              //        ////commentRemoved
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
  loadedDetailGrid(record) {
    return { type: LOAD_DETAIL_GRID, payload: record };
  }
  reInitializeData() {
    // export const RE_INITIALIZE = 'RE_INITIALIZE'
    return { type: RE_INITIALIZE, payload: null };
  }
}
