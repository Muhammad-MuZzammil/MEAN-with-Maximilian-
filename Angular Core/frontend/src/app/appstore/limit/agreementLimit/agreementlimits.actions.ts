import { Injectable } from '@angular/core';

import { HttpErrorResponse } from '@angular/common/http';
import { CorrLocaleService } from 'app/modules/common/services/corr-locale.service';
import * as _ from 'lodash';
import { DataService } from 'app/appstore/data.service';
import { LoginActions } from 'app/appstore/login/login.actions';
import { Router } from '@angular/router';
import notify from 'devextreme/ui/notify';
import { NgRedux } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';

export const SHOW_LMT_FOR_LOOKUP = 'SHOW_LMT_FOR_LOOKUP';
export const EXTERNAL_LMTALC_GRID_DATA = 'EXTERNAL_LMTALC_GRID_DATA';
export const EXTERNAL_LMTALC_DETAIL_DATA = 'EXTERNAL_LMTALC_DETAIL_DATA';
export const INTERNAL_LMTALC_DETAIL_DATA = 'INTERNAL_LMTALC_DETAIL_DATA';
export const ERROR_MSG = 'ERROR_MSG';
export const RE_INITIALIZE = 'RE_INITIALIZE';

@Injectable({
  providedIn: 'root'
})
export class AgreementLimitsActions {
  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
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

  showLimitForLookup() {
    return { type: SHOW_LMT_FOR_LOOKUP, payload: true };
  }

  hideLimitForLookup() {
    return { type: SHOW_LMT_FOR_LOOKUP, payload: false };
  }

  errormsg(data) {
    return { type: ERROR_MSG, payload: data };
  }

  getexternalLimitAllocationGrid() {
    return (dispatch, getState) => {
      //  dispatch(this.resetTimer());
      const { actionUrl, sysSeq, versionNo } = getState().common.inputData;
      return this.dataService.getGridDetail(actionUrl, sysSeq).subscribe(
        (data: any) => {
          //notify(data.msg, 'success', 3000);
          dispatch(this.externalLimitAllocationGrid(data.corrdata));
          // notify('Verify successfully', 'success', 3000);
          /*If Server does NOT send data with add request then use below line*/

          //  dispatch(this.errormsg(data.msg));
          //    ////dispatch(this.setLoadVisible(false));
          this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
          /*If Server sends data with add request then use below line*/
        },
        (err: HttpErrorResponse) => {
          this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
          //    ////dispatch(this.setLoadVisible(false));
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

  externalLimitAllocationGrid(data) {
    return { type: EXTERNAL_LMTALC_GRID_DATA, payload: data };
  }

  getexternalLimitAllocationDetail(recordSysseq) {
    return (dispatch, getState) => {
      //  dispatch(this.resetTimer());
      const { actionUrl, sysSeq, versionNo } = getState().common.inputData;
      return this.dataService.getDetail(actionUrl, recordSysseq).subscribe(
        (data: any) => {
          //notify(data.msg, 'success', 3000);

          if (getState().common.inputData.actionUrl === '/externallimit') {
            dispatch(this.externalLimitAllocationDetail(data.corrdata));
          }
          if (getState().common.inputData.actionUrl === '/internallimit') {
            dispatch(this.internalLimitAllocationDetail(data.corrdata));
          }

          // notify('Verify successfully', 'success', 3000);
          /*If Server does NOT send data with add request then use below line*/

          //  dispatch(this.errormsg(data.msg));
          this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
          //    ////dispatch(this.setLoadVisible(false));
          /*If Server sends data with add request then use below line*/
        },
        (err: HttpErrorResponse) => {
          //    ////dispatch(this.setLoadVisible(false));
          this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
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

  externalLimitAllocationDetail(data) {
    return { type: EXTERNAL_LMTALC_DETAIL_DATA, payload: data };
  }
  internalLimitAllocationDetail(data) {
    return { type: INTERNAL_LMTALC_DETAIL_DATA, payload: data };
  }
  reInitializeData() {
    // export const RE_INITIALIZE = 'RE_INITIALIZE'
    return { type: RE_INITIALIZE, payload: null };
  }

  getexternalLimitAllocationAdd(data) {
    return (dispatch, getState) => {
      //  dispatch(this.resetTimer());
      const { actionUrl, sysSeq, versionNo } = getState().common.inputData;
      return this.dataService.addData(actionUrl, data).subscribe(
        (data: any) => {
          notify(data.msg, 'success', 3000);

          if (actionUrl === '/externallimit') {
            dispatch(this.getexternalLimitAllocationDetail(data.sysSeq));
          }

          dispatch(this.getexternalLimitAllocationGrid());
          // notify('Verify successfully', 'success', 3000);
          /*If Server does NOT send data with add request then use below line*/

          dispatch(this.errormsg(data.msg));
          this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
          /*If Server sends data with add request then use below line*/
        },
        (err: HttpErrorResponse) => {
          //    ////dispatch(this.setLoadVisible(false));
          if (err.error instanceof Error) {
            ////commentRemoved
          } else {
            if (err.status === 401) {
              dispatch(this.unauthorizedAccess());
            }
            dispatch(
              // this.errormsg(
              err.error.apierror !== undefined
                ? err.error.apierror.message
                : err.error.message
              // )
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

  getexternalLimitAllocationUpdate(data) {
    return (dispatch, getState) => {
      //  dispatch(this.resetTimer());
      const { actionUrl, sysSeq, versionNo } = getState().common.inputData;
      return this.dataService.updateData(actionUrl, data).subscribe(
        (data: any) => {
          notify(data.msg, 'success', 3000);
          dispatch(this.getexternalLimitAllocationDetail(data.sysSeq));
          dispatch(this.getexternalLimitAllocationGrid());
          // notify('Verify successfully', 'success', 3000);
          /*If Server does NOT send data with add request then use below line*/

          dispatch(this.errormsg(data.msg));
          this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
          //    ////dispatch(this.setLoadVisible(false));
          /*If Server sends data with add request then use below line*/
        },
        (err: HttpErrorResponse) => {
          this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
          //    ////dispatch(this.setLoadVisible(false));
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

  getexternalLimitAllocationDelete(datasysseq, dataversionno) {
    return (dispatch, getState) => {
      //  dispatch(this.resetTimer());
      const { actionUrl } = getState().common.inputData;
      return this.dataService
        .deleteData(actionUrl, {
          sysSeq: datasysseq || 0,
          versionNo: dataversionno || 0
        })
        .subscribe(
          (data: any) => {
            notify(data.msg, 'success', 3000);

            dispatch(this.getexternalLimitAllocationGrid());
            // notify('Verify successfully', 'success', 3000);
            /*If Server does NOT send data with add request then use below line*/

            dispatch(this.errormsg(data.msg));
            this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
            //    ////dispatch(this.setLoadVisible(false));
            /*If Server sends data with add request then use below line*/
          },
          (err: HttpErrorResponse) => {
            this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
            //    ////dispatch(this.setLoadVisible(false));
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

  getexternalLimitAllocationRevert(datasysseq, dataversionno) {
    return (dispatch, getState) => {
      //  dispatch(this.resetTimer());
      const { actionUrl, sysSeq, versionNo } = getState().common.inputData;
      return this.dataService
        .revertData(actionUrl, { sysSeq: datasysseq, versionNo: dataversionno })
        .subscribe(
          (data: any) => {
            notify(data.msg, 'success', 3000);
            dispatch(this.getexternalLimitAllocationDetail(data.sysSeq));
            dispatch(this.getexternalLimitAllocationGrid());
            // notify('Verify successfully', 'success', 3000);
            /*If Server does NOT send data with add request then use below line*/

            dispatch(this.errormsg(data.msg));
            this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
            //    ////dispatch(this.setLoadVisible(false));
            /*If Server sends data with add request then use below line*/
          },
          (err: HttpErrorResponse) => {
            this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
            //    ////dispatch(this.setLoadVisible(false));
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

  getexternalLimitAllocationVerify(datasysseq, dataversionno) {
    return (dispatch, getState) => {
      //  dispatch(this.resetTimer());
      const { actionUrl, sysSeq, versionNo } = getState().common.inputData;
      return this.dataService
        .verifyData(actionUrl, { sysSeq: datasysseq, versionNo: dataversionno })
        .subscribe(
          (data: any) => {
            notify(data.msg, 'success', 3000);
            dispatch(this.getexternalLimitAllocationDetail(data.sysSeq));
            dispatch(this.getexternalLimitAllocationGrid());
            // notify('Verify successfully', 'success', 3000);
            /*If Server does NOT send data with add request then use below line*/

            dispatch(this.errormsg(data.msg));
            this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
            //    ////dispatch(this.setLoadVisible(false));
            /*If Server sends data with add request then use below line*/
          },
          (err: HttpErrorResponse) => {
            this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
            //    ////dispatch(this.setLoadVisible(false));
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
}
