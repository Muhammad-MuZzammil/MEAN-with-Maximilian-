import { Injectable } from '@angular/core';
import * as ActionTypeConst from '../../common/common.const';
import { DataService } from 'app/appstore/data.service';
import { HttpErrorResponse } from '@angular/common/http';
import { LoginActions } from 'app/appstore/login/login.actions';
import { Router } from '@angular/router';
import notify from 'devextreme/ui/notify';

export const SET_SUBMIT_STATUS = 'SET_SUBMIT_STATUS';
export const SUB_TAB_LOADED_DETAIL = 'SUB_TAB_LOADED_DETAIL';
export const SUB_TAB_ADDED_RECORD = 'SUB_TAB_ADDED_RECORD';
export const SUB_TAB_LODED_LIST = 'SUB_TAB_LOADED_LIST';
export const SUB_TAB_SHARE_LODED_LIST = 'SUB_TAB_SHARE_LODED_LIST';
export const LOADED_DETAIL_GRID = 'LOADED_DETAIL_GRID';
export const DATA_GRID = 'DATA_GRID';
export const ERROR_MSG = 'ERROR_MSG';
export const RE_INITIALIZE = 'RE_INITIALIZE';
import { NgRedux } from '@angular-redux/store';
import { CommonActions } from '../../common/common.actions';

@Injectable({
  providedIn: 'root'
})
export class TransCollateralActions {
  detailGridDS: any;
  constructor(
    private dataService: DataService,
    private loginActions: LoginActions,
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    private router: Router
  ) {}

  getDetail(subtabSysSeq, url = '', actnUrl?, transSysSeq?) {
    this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
    return (dispatch, getState) => {
      dispatch(this.commonActions.setLoadVisibleTemp(true));
      let actionUrl = '';
      let sysSeq = '';
      if (actnUrl == undefined) {
        actionUrl = getState().transcollateral.inputData.actionUrl;
        sysSeq = getState().transcollateral.inputData.sysSeq;
      } else {
        actionUrl = actnUrl;
        sysSeq = transSysSeq;
      }

      if (url !== '') {
        actionUrl = url + sysSeq + '/' + actionUrl.replace('/', '');
      }

      return this.dataService.getDetail(actionUrl, subtabSysSeq).subscribe(
        (data: any) => {
          this.setInputData('subtabversionNo', data.versionNo);
          dispatch(this.subtabloadedDetail(data.corrdata));
          dispatch(this.commonActions.setLoadVisibleTemp(false));
          this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        },
        (err: HttpErrorResponse) => {
          dispatch(this.commonActions.setLoadVisibleTemp(false));
          this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
          if (err.error instanceof Error) {
            // ////commentRemoved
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

  addRecord(record: any, parentUrl) {
    return (dispatch, getState) => {
      dispatch(this.commonActions.setLoadVisibleTemp(true));

      let {
        actionUrl,
        sysSeq,

        versionNo
      } = getState().transcollateral.inputData;
      let TransactionData = getState().transaction.inputData.TransactionData;
      if (parentUrl !== '') actionUrl = parentUrl + sysSeq + actionUrl;
      if (TransactionData !== undefined) {
        if (TransactionData.versionNo === '')
          TransactionData.versionNo = versionNo;

        actionUrl +=
          '?versionNo=' +
          TransactionData.versionNo +
          '&sysSeq=' +
          TransactionData.sysSeq +
          '&type=' +
          TransactionData.trxType;
        //commentRemoved(actionUrl, 'yuhuuuuuuuuuuuuuuuuuuuuuuuuuuu');
      }
      //commentRemoved(actionUrl, parentUrl);
      //   //commentRemoved(getState().transcollateral.inputData);
      return this.dataService.addData(actionUrl, record).subscribe(
        (data: any) => {
          //    //commentRemoved(data);
          notify(data.msg, 'success', 3000);
          dispatch(this.errormsg(data.msg));
          dispatch(this.commonActions.setLoadVisibleTemp(false));
          dispatch(this.setSubmitStatus('successColl'));
          this.setInputData('subtabversionNo', data.versionNo);

          /*If Server sends data with add request then use below line*/
          dispatch(this.subtabaddedRecord(data.corrdata));

          dispatch(this.getList(parentUrl));
          this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        },
        (err: HttpErrorResponse) => {
          dispatch(this.commonActions.setLoadVisibleTemp(false));
          this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
          if (err.error instanceof Error) {
            //  ////commentRemoved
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

  getList(sublink = '', actnUrl?, tranSysSeq?) {
    return (dispatch, getState) => {
      let actionUrl = '';
      let sysSeq = '';
      if (actnUrl == undefined && tranSysSeq == undefined) {
        actionUrl = getState().transcollateral.inputData.actionUrl;
        sysSeq = getState().transcollateral.inputData.sysSeq;
        // const { actionUrl, sysSeq } = getState().transcollateral.inputData;
      } else {
        actionUrl = actnUrl;
        sysSeq = tranSysSeq;
      }
      if (sysSeq == undefined) sysSeq = tranSysSeq;
      ////commentRemoved
      const { listsysSeq } = getState().transcollateral.inputData;
      let currentlistUrl =
        sublink === ''
          ? actionUrl + '/' + sysSeq + '/grid'
          : sublink + sysSeq + actionUrl;
      if (listsysSeq !== '' && listsysSeq !== undefined) {
        currentlistUrl = actionUrl + '/' + listsysSeq;
      }
      //commentRemoved(currentlistUrl, '-url formed-', actionUrl, sublink);
      return this.dataService
        .getList(currentlistUrl)
        .toPromise()
        .then(
          (data: any) => {
            if (listsysSeq !== '' && listsysSeq !== undefined) {
              dispatch(this.subtabShareloadedList(data.corrdata));
            } else {
              dispatch(this.subtabloadedList(data.corrdata));
              this.store.dispatch<any>(
                this.commonActions.setLoadVisible(false)
              );
            }
          },
          (err: HttpErrorResponse) => {
            this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
            if (err.error instanceof Error) {
              //      ////commentRemoved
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

  updateRecord(record: any, parentUrl = '') {
    return (dispatch, getState) => {
      dispatch(this.commonActions.setLoadVisibleTemp(true));
      //  dispatch(this.resetTimer());
      let { actionUrl, sysSeq } = getState().transcollateral.inputData;
      let TransactionData = getState().transaction.inputData.TransactionData;
      if (parentUrl !== '') actionUrl = parentUrl + sysSeq + actionUrl;
      ////commentRemoved
      if (TransactionData !== undefined) {
        actionUrl +=
          '?versionNo=' +
          TransactionData.versionNo +
          '&sysSeq=' +
          TransactionData.sysSeq +
          '&type=' +
          TransactionData.trxType;
        //commentRemoved(actionUrl, 'yuhuuuuuuuuuuuuuuuuuuuuuuuuuuu');
      }

      return this.dataService.updateData(actionUrl, record).subscribe(
        (data: any) => {
          notify(data.msg, 'success', 3000);
          dispatch(this.errormsg(data.msg));
          dispatch(this.commonActions.setLoadVisibleTemp(false));
          dispatch(this.setSubmitStatus('successColl'));
          const subtabSysSeq = data.sysSeq;
          /*If Server does NOT send data with add request then use below line*/
          //  dispatch(this.getDetail(subtabSysSeq));

          dispatch(this.getList(parentUrl));
          this.store.dispatch<any>(this.commonActions.setLoadVisible(false));

          /*If Server sends data with add request then use below line*/
          // dispatch(this.updatedRecord(data.corrdata))
        },
        (err: HttpErrorResponse) => {
          dispatch(this.commonActions.setLoadVisibleTemp(false));
          this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
          if (err.error instanceof Error) {
            //     ////commentRemoved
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

  deleteRecord(subtabsysSeq, prntLmtVersionNo, parentUrl) {
    return (dispatch, getState) => {
      // dispatch(this.resetTimer());
      // dispatch(this.isActionError(false));
      let {
        actionUrl,
        subtabversionNo,
        sysSeq
      } = getState().transcollateral.inputData;
      let TransactionData = getState().transaction.inputData.TransactionData;
      actionUrl =
        '/transaction/' +
        TransactionData.sysSeq +
        '/' +
        'collateral' +
        '/' +
        subtabsysSeq;
      //commentRemoved(actionUrl);
      //commentRemoved(parentUrl, TransactionData, actionUrl, subtabsysSeq);
      // //commentRemoved(
      //   'transaction/' +
      //     TransactionData.sysSeq +
      //     '/' +
      //     'collateral' +
      //     '/' +
      //     subtabsysSeq,
      //   'DELETE CALLED'
      // );
      return this.dataService
        .deleteData(actionUrl, {
          // versionNo: subtabversionNo,
          // prntLmtVersionNo: prntLmtVersionNo,
          sysSeq: 'delete',
          versionNo: TransactionData.versionNo || 0,
          type: TransactionData === undefined ? 'T' : TransactionData.trxType
        })
        .subscribe(
          (data: any) => {
            ////commentRemoved
            notify(data.msg, 'success', 3000);
            dispatch(this.errormsg(data.msg));
            dispatch(this.setSubmitStatus('successColl'));
            //   ////commentRemoved
            // dispatch(this.getGrid());
            // NO CHANGE
            dispatch(
              this.getList(
                '/transaction/',
                '/collateral/grid',
                TransactionData.sysSeq
              )
            );
            this.store.dispatch<any>(this.commonActions.setLoadVisible(false));

            // dispatch(this.deletedRecord(data));
          },
          (err: HttpErrorResponse) => {
            ////commentRemoved
            ////commentRemoved
            this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
            if (err.error instanceof Error) {
              //    ////commentRemoved
            } else {
              if (err.status === 401) {
                dispatch(this.unauthorizedAccess());
              } else {
                // dispatch(this.isActionError(true));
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

  unauthorizedAccess() {
    this.router.navigate(['/']);
    return dispatch => {
      return dispatch(this.loginActions.authLogout());
    };
  }

  setInputData(_key: any, _value: any) {
    return {
      type: ActionTypeConst.SET_INPUT_DATA,
      payload: { key: _key, value: _value }
    };
  }

  setSubmitStatus(msg) {
    return { type: ActionTypeConst.SET_SUBMIT_STATUS, payload: msg };
  }

  subtabloadedDetail(record) {
    return { type: SUB_TAB_LOADED_DETAIL, payload: record };
  }
  loadedDetailGrid(record) {
    return { type: LOADED_DETAIL_GRID, payload: record };
  }
  subtabaddedRecord(record) {
    return { type: SUB_TAB_ADDED_RECORD, payload: record };
  }

  subtabloadedList(listData) {
    return { type: SUB_TAB_LODED_LIST, payload: listData };
  }

  subtabShareloadedList(listData) {
    return { type: SUB_TAB_SHARE_LODED_LIST, payload: listData };
  }
  loadDataGrid(pdataGrid) {
    return { type: DATA_GRID, payload: pdataGrid };
  }
  errormsg(data) {
    return { type: ERROR_MSG, payload: data };
  }
  reInitializeData() {
    // export const RE_INITIALIZE = 'RE_INITIALIZE'
    return { type: RE_INITIALIZE, payload: null };
  }
}
