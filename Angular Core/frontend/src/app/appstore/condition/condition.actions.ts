import { Injectable } from '@angular/core';
import { Router } from '@angular/router';
import { HttpErrorResponse } from '@angular/common/http';

import { NgRedux } from '@angular-redux/store';

import notify from 'devextreme/ui/notify';
export const CONDITION_SET_GRID = 'CONDITION_SET_GRID';
export const CONDITION_SET_DETAIL = 'CONDITION_SET_DETAIL';
export const CONDITION_GRID = 'CONDITION_GRID';
export const ERROR_MSG = 'ERROR_MSG';
export const RE_INITIALIZE = 'RE_INITIALIZE';
import { DataService } from '../data.service';
import { CommonActions } from '../common/common.actions';
import * as ActionTypeConst from '../common/common.const';
import { LoginActions } from '../login/login.actions';

@Injectable({
  providedIn: 'root'
})
export class ConditionActions {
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
  // *==========For Condition Set==========* //

  getConditionSetGrid() {
    return (dispatch, getState) => {
      const { actionUrl, sysSeq } = getState().common.inputData;
      let actUrl = actionUrl + 'set' + '/' + sysSeq + '/grid';
      if (actionUrl === '/externallimit') {
        actUrl = '/contingentcondition' + 'set' + '/' + sysSeq + '/0' + '/grid';
      }
      return this.dataService.getList(actUrl).subscribe(
        (data: any) => {
          dispatch(this.conditionSetGrid(data.corrdata));
          this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        },
        (err: HttpErrorResponse) => {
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

  getConditionSetDetail(sysSeq) {
    return (dispatch, getState) => {
      const { actionUrl } = getState().common.inputData;
      let actUrl = actionUrl + 'set';
      if (actionUrl === '/externallimit') {
        actUrl = '/contingentcondition' + 'set';
      }
      return this.dataService
        .getDetail(actUrl, sysSeq)
        .subscribe((data: any) => {
          dispatch(this.conditionSetDetail(data.corrdata));

          dispatch(this.getConditionGrid(data.corrdata.sysSeq));
          this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        });
    };
  }

  conditionSetAdd(record) {
    return (dispatch, getState) => {
      const { actionUrl } = getState().common.inputData;

      let actUrl = actionUrl + 'set';
      //commentRemoved(actionUrl);
      if (actionUrl === '/externallimit') {
        actUrl = '/contingentcondition' + 'set';
      }
      return this.dataService.addData(actUrl, record).subscribe(
        (data: any) => {
          notify(data.msg, 'success', 3000);
          dispatch(this.errormsg(data.msg));

          //   dispatch(this.conditionSetDetail(data.corrdata));

          dispatch(this.getConditionSetGrid());
          dispatch(this.getConditionSetDetail(data.sysSeq));
          this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        },
        (err: HttpErrorResponse) => {
          this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
          if (err.error instanceof Error) {
            ////commentRemoved
          } else {
            if (err.status === 500) {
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
              // dispatch(this.unauthorizedAccess());
              // dispatch(this.errormsg(err.error.message));
            }
          }
        }
      );
    };
  }

  conditionSetUpdate(record) {
    return (dispatch, getState) => {
      const { actionUrl } = getState().common.inputData;
      let actUrl = actionUrl + 'set';
      if (actionUrl === '/externallimit') {
        actUrl = '/contingentcondition' + 'set';
      }
      return this.dataService
        .updateData(actUrl, record)
        .subscribe((data: any) => {
          notify(data.msg, 'success', 3000);
          dispatch(this.errormsg(data.msg));

          // dispatch(this.conditionSetDetail(data.corrdata));
          dispatch(this.getConditionSetDetail(data.sysSeq));
          dispatch(this.getConditionSetGrid());
          //  dispatch(this.getConditionSetDetail(data.sysSeq));
          this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        });
    };
  }

  consitionSetVerify(sysSeq) {
    return (dispatch, getState) => {
      const { actionUrl } = getState().common.inputData;
      let actUrl = actionUrl + 'set';
      if (actionUrl === '/externallimit') {
        actUrl = '/contingentcondition' + 'set';
      }
      return this.dataService
        .verifyData(actUrl, { sysSeq: sysSeq, versionNo: 0 })
        .subscribe((data: any) => {
          notify(data.msg, 'success', 3000);
          dispatch(this.errormsg(data.msg));

          dispatch(this.getConditionSetGrid());
          dispatch(this.getConditionSetDetail(sysSeq));
          this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        });
    };
  }

  conditionSetRevert(sysSeq) {
    return (dispatch, getState) => {
      const { actionUrl } = getState().common.inputData;
      let actUrl = actionUrl + 'set';

      if (actionUrl === '/externallimit') {
        actUrl = '/contingentcondition' + 'set';
      }
      return this.dataService
        .revertData(actUrl, {
          sysSeq: sysSeq,
          versionNo: 0
        })
        .subscribe((data: any) => {
          notify(data.msg, 'success', 3000);
          dispatch(this.errormsg(data.msg));

          dispatch(this.getConditionSetGrid());
          dispatch(this.getConditionSetDetail(sysSeq));
          this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        });
    };
  }

  conditionSetDelete(sysSeq) {
    return (dispatch, getState) => {
      const { actionUrl, versionNo } = getState().common.inputData;
      let actUrl = actionUrl + 'set';
      if (actionUrl === '/externallimit') {
        actUrl = '/contingentcondition' + 'set';
      }
      return this.dataService
        .deleteData(actUrl, {
          sysSeq: sysSeq || 0,
          versionNo: versionNo || 0
        })
        .subscribe((data: any) => {
          notify(data.msg, 'success', 3000);
          dispatch(this.errormsg(data.msg));

          dispatch(this.getConditionSetGrid());
          dispatch(this.getConditionGrid(sysSeq));
          this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        });
    };
  }

  // *==========For Condition==========* //

  getConditionGrid(sysSeq) {
    return (dispatch, getState) => {
      const { actionUrl } = getState().common.inputData;
      let actUrl = actionUrl + '/' + sysSeq + '/grid';

      if (actionUrl === '/externallimit') {
        actUrl = '/contingentcondition' + '/' + sysSeq + '/grid';
      }
      return this.dataService.getList(actUrl).subscribe((data: any) => {
        dispatch(this.conditionGrid(data.corrdata));

        this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
      });
    };
  }

  conditionAdd(record) {
    return (dispatch, getState) => {
      const { actionUrl } = getState().common.inputData;
      let actUrl = actionUrl;
      if (actionUrl === '/externallimit') {
        actUrl = '/contingentcondition';
      }
      return this.dataService.addData(actUrl, record).subscribe((data: any) => {
        notify(data.msg, 'success', 3000);
        dispatch(this.errormsg(data.msg));

        dispatch(this.getConditionGrid(record.condSetSysSeq));
        dispatch(this.getConditionSetDetail(record.condSetSysSeq));
        dispatch(this.getConditionSetGrid());
        this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
      });
    };
  }

  conditionDelete(sysSeq, condSetSysSeq) {
    return (dispatch, getState) => {
      const { actionUrl, versionNo } = getState().common.inputData;
      let actUrl = actionUrl;
      //commentRemoved(actionUrl, 'act');
      if (actionUrl === '/externallimit') {
        actUrl = '/contingentcondition';
      }
      return this.dataService
        .deleteData(actUrl, {
          sysSeq: sysSeq || 0,
          versionNo: versionNo || 0
        })
        .subscribe((data: any) => {
          notify(data.msg, 'success', 3000);
          dispatch(this.errormsg(data.msg));

          dispatch(this.getConditionGrid(condSetSysSeq));
          dispatch(this.getConditionSetDetail(condSetSysSeq));
          dispatch(this.getConditionSetGrid());
          this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        });
    };
  }
  // ----------------------------------ActionsEnd------------------------------- //

  conditionSetGrid(record) {
    return { type: CONDITION_SET_GRID, payload: record };
  }

  conditionSetDetail(record) {
    return { type: CONDITION_SET_DETAIL, payload: record };
  }

  conditionGrid(record) {
    return { type: CONDITION_GRID, payload: record };
  }
  errormsg(data) {
    return { type: ERROR_MSG, payload: data };
  }
  reInitializeData() {
    // export const RE_INITIALIZE = 'RE_INITIALIZE'
    return { type: RE_INITIALIZE, payload: null };
  }
}
