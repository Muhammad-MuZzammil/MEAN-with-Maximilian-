import { Injectable } from '@angular/core';
import * as ActionTypeConst from '../../common/common.const';
import { DataService } from '../..//data.service';
import { HttpErrorResponse } from '@angular/common/http';
import { LoginActions } from '../../login/login.actions';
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
export const GUARANTER_DETAIL_DATA = 'GUARANTER_DETAIL_DATA';
export const RE_INITIALIZE = 'RE_INITIALIZE';
import { NgRedux } from '@angular-redux/store';
import { CommonActions } from '../../common/common.actions';

@Injectable({
  providedIn: 'root'
})
export class TransGuarantorActions {
  detailGridDS: any;
  constructor(
    private dataService: DataService,
    private loginActions: LoginActions,
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    private router: Router
  ) {}

  addRecord(record: any, args?) {
    return (dispatch, getState) => {
      dispatch(this.commonActions.setLoadVisibleTemp(true));
      dispatch(this.resetTimer());
      let { actionUrl, parentUrl, sysSeq } = getState().common.inputData;
      let TransactionData = getState().transaction.inputData.TransactionData;
      if (parentUrl !== undefined && parentUrl !== null && parentUrl !== '')
        actionUrl = parentUrl + sysSeq + actionUrl;
      if (TransactionData !== undefined) {
        if (TransactionData.versionNo !== '')
          actionUrl +=
            '?versionNo=' +
            TransactionData.versionNo +
            '&sysSeq=' +
            TransactionData.sysSeq +
            '&type=' +
            TransactionData.trxType;
        //commentRemoved(actionUrl, 'yuhuuuuuuuuuuuuuuuuuuuuuuuuuuu');
      }
      ////commentRemoved
      return this.dataService.addData(actionUrl, record).subscribe(
        (data: any) => {
          notify(data.msg, 'success', 3000);
          dispatch(this.errormsg(data.msg));
          dispatch(this.setSubmitStatus('successGuar'));
          /*If Server does NOT send data with add request then use these lines*/
          ////commentRemoved
          if (parentUrl === '' || parentUrl === undefined)
            dispatch(this.setInputData('sysSeq', data.sysSeq));
          //////commentRemoved
          // ////commentRemoved
          dispatch(this.getDetail(args, parentUrl));
          dispatch(this.isNewRecord(false));
          /*If Server sends data with add request then use below line*/
          dispatch(this.addedRecord(data.corrdata));
          this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        },
        (err: HttpErrorResponse) => {
          dispatch(this.commonActions.setLoadVisibleTemp(false));
          this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
          dispatch(this.setSubmitStatus('error'));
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

  getDetail(args?, parentUrl = '') {
    this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
    return (dispatch, getState) => {
      dispatch(this.resetTimer());
      dispatch(this.commonActions.setLoadVisibleTemp(true));
      let actionUrl = getState().common.inputData.actionUrl;
      let sysSeq = getState().common.inputData.sysSeq;
      ////commentRemoved>' + actionUrl + sysSeq);

      if (
        getState().common.inputData.newWindowGuaranterUrl != '' &&
        getState().common.inputData.newWindowGuaranterUrl != undefined &&
        getState().common.inputData.newWindowSysSeq != '' &&
        getState().common.inputData.newWindowSysSeq != undefined
      ) {
        actionUrl = getState().common.inputData.newWindowGuaranterUrl;
        sysSeq = getState().common.inputData.newWindowSysSeq;
        parentUrl = '';
      }

      if (sysSeq === 0) {
        return;
      }
      //commentRemoved(parentUrl, '---url--');
      if (parentUrl !== '' && parentUrl !== undefined) {
        actionUrl = parentUrl + sysSeq + actionUrl;
      }
      dispatch(this.loadGuaranterDetailData({}));
      //commentRemoved(sysSeq);
      //commentRemoved(actionUrl);

      return this.dataService.getDetail(actionUrl, sysSeq).subscribe(
        (data: any) => {
          dispatch(this.isUnlimited(false));
          dispatch(this.commonActions.setLoadVisibleTemp(false));
          //     debugger;
          if (args && args.sampleFn) {
            ////commentRemoved
            args.sampleFn(data.corrdata.isUnlmtd, dispatch, this.isUnlimited);
          }
          // if (data.corrdata.isUnlmtd !== undefined) {
          //   this.forUnlimited(data.corrdata.isUnlmtd, dispatch);
          // } else {
          //   dispatch(this.isUnlimited(false));
          // }

          if (
            getState().common.inputData.newWindowGuaranterUrl != '' &&
            getState().common.inputData.newWindowGuaranterUrl != undefined &&
            getState().common.inputData.newWindowSysSeq != '' &&
            getState().common.inputData.newWindowSysSeq != undefined
          ) {
            dispatch(this.loadGuaranterDetailData(data.corrdata));
            this.setInputData('newWindowGuaranterUrl', '');
            this.setInputData('newWindowSysSeq', '');
          } else {
            dispatch(this.loadGuaranterDetailData(data.corrdata));
            dispatch(this.setInputData('amendmentGuarExists', true));
          }

          this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        },
        (err: HttpErrorResponse) => {
          dispatch(this.setInputData('amendmentGuarExists', false));
          dispatch(this.commonActions.setLoadVisibleTemp(false));
          this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
          if (err.error instanceof Error) {
            ////commentRemoved
          } else {
            if (err.status === 401) {
              dispatch(this.unauthorizedAccess());
            }
            if (parentUrl === '')
              dispatch(
                this.errormsg(
                  err.error.apierror !== undefined
                    ? err.error.apierror.message
                    : err.error.message
                )
              );
            // notify(
            //   err.error.apierror !== undefined
            //     ? err.error.apierror.message
            //     : err.error.message
            // );
          }
        }
      );
    };
  }

  updateRecord(record: any, args?) {
    return (dispatch, getState) => {
      dispatch(this.commonActions.setLoadVisibleTemp(true));
      dispatch(this.resetTimer());
      let { actionUrl, parentUrl, sysSeq } = getState().common.inputData;
      let TransactionData = getState().transaction.inputData.TransactionData;
      ////commentRemoved
      if (parentUrl !== undefined && parentUrl !== null && parentUrl !== '')
        actionUrl = parentUrl + sysSeq + actionUrl;
      if (TransactionData !== undefined) {
        if (TransactionData.versionNo !== '')
          actionUrl +=
            '?versionNo=' +
            TransactionData.versionNo +
            '&sysSeq=' +
            TransactionData.sysSeq +
            '&type=' +
            TransactionData.trxType;
        //commentRemoved(actionUrl, 'yuhuuuuuuuuuuuuuuuuuuuuuuuuuuu');
      }
      ////commentRemoved
      return this.dataService.updateData(actionUrl, record).subscribe(
        (data: any) => {
          notify(data.msg, 'success', 3000);
          dispatch(this.errormsg(data.msg));
          dispatch(this.setSubmitStatus('successGuar'));
          /*If Server does NOT send data with add request then use below line*/
          dispatch(this.getDetail(args, parentUrl));

          /*If Server sends data with add request then use below line*/
          // dispatch(this.updatedRecord(data.corrdata))
          this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        },
        (err: HttpErrorResponse) => {
          dispatch(this.commonActions.setLoadVisibleTemp(false));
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

  deleteRecord() {
    return (dispatch, getState) => {
      this.store.dispatch<any>(this.commonActions.setLoadVisibleTemp(true));
      dispatch(this.resetTimer());
      dispatch(this.isActionError(false));
      let {
        actionUrl,
        sysSeq,
        versionNo,
        parentUrl
      } = getState().common.inputData;
      let TransactionData = getState().transaction.inputData.TransactionData;
      if (parentUrl !== undefined && parentUrl !== null && parentUrl !== '')
        actionUrl = parentUrl + sysSeq + actionUrl;
      if (TransactionData !== undefined && TransactionData.versionNo !== '') {
        versionNo = TransactionData.versionNo;
        sysSeq = TransactionData.sysSeq;
        //commentRemoved(TransactionData, versionNo, sysSeq, 'yuuuuuu');
      }
      return this.dataService
        .deleteData(actionUrl, {
          sysSeq: sysSeq || 0,
          versionNo: versionNo || 0,
          type: TransactionData === undefined ? 'T' : TransactionData.trxType
        })
        .subscribe(
          (data: any) => {
            notify(data.msg, 'success', 3000);
            dispatch(this.errormsg(data.msg));
            dispatch(this.setSubmitStatus('successGuar'));
            this.store.dispatch<any>(
              this.commonActions.setLoadVisibleTemp(false)
            );
            this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
            ////commentRemoved
            // dispatch(this.getGrid());
            // NO CHANGE

            // dispatch(this.deletedRecord(data));
          },
          (err: HttpErrorResponse) => {
            this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
            this.store.dispatch<any>(
              this.commonActions.setLoadVisibleTemp(false)
            );
            if (err.error instanceof Error) {
              ////commentRemoved
            } else {
              if (err.status === 401) {
                dispatch(this.unauthorizedAccess());
              } else {
                dispatch(this.isActionError(true));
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

  getParentSysSeq() {
    return (dispatch, getState) => {
      const { sysSeq } = getState().common.inputData;
      //commentRemoved(sysSeq);

      //commentRemoved(getState().common.csDetailData);
    };
  }

  getList(plistUrl: string) {
    return (dispatch, getState) => {
      const { currentUrl } = getState().menu;
      const { sysSeq, listUrl } = getState().common.inputData;

      return this.dataService
        .getList(currentUrl + '/' + sysSeq + listUrl)
        .toPromise()
        .then(
          (data: any) => {
            dispatch(this.loadedList(data.corrdata));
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

  unauthorizedAccess() {
    this.router.navigate(['/']);
    return dispatch => {
      return dispatch(this.loginActions.authLogout());
    };
  }

  isUnlimited(val: boolean) {
    return { type: ActionTypeConst.IS_UNLMTD, payload: val };
  }

  isNewRecord(val: boolean) {
    return { type: ActionTypeConst.IS_NEW_RECORD, payload: val };
  }

  isActionError(val: boolean) {
    return { type: ActionTypeConst.IS_ACTION_ERROR, payload: val };
  }

  resetTimer() {
    return { type: ActionTypeConst.RESET_TIMER, payload: {} };
  }

  setInputData(_key: any, _value: any) {
    return {
      type: ActionTypeConst.SET_INPUT_DATA,
      payload: { key: _key, value: _value }
    };
  }

  loadedList(listData) {
    return { type: ActionTypeConst.LOADED_LIST, payload: listData };
  }

  loadedGrid(gridData) {
    return { type: ActionTypeConst.LOADED_GRID, payload: gridData };
  }

  loadedDetail(record) {
    return { type: ActionTypeConst.LOADED_DETAIL, payload: record };
  }

  loadedChildDetail(record) {
    return { type: ActionTypeConst.LOADED_CHILD_DETAIL, payload: record };
  }

  unloadedChildDetail(record) {
    return { type: ActionTypeConst.UNLOADED_CHILD_DETAIL, payload: record };
  }

  addedRecord(record) {
    return { type: ActionTypeConst.ADDED_RECORD, payload: record };
  }

  addedChildRecord(record) {
    return { type: ActionTypeConst.ADDED_CHILD_RECORD, payload: record };
  }

  updatedRecord(record) {
    return { type: ActionTypeConst.UPDATED_RECORD, payload: record };
  }

  verifiedRecord(id) {
    return { type: ActionTypeConst.VERIFIED_RECORD, payload: id };
  }

  activatedRecord(id) {
    return { type: ActionTypeConst.ACTIVATED_RECORD, payload: id };
  }

  deactivatedRecord(id) {
    return { type: ActionTypeConst.DEACTIVATED_RECORD, payload: id };
  }

  deletedRecord(id) {
    return { type: ActionTypeConst.DELETED_RECORD, payload: id };
  }

  deletedChildRecord(id) {
    return { type: ActionTypeConst.DELETED_CHILD_RECORD, payload: id };
  }

  associatedRecord(data) {
    return { type: ActionTypeConst.ASSOCIATED_RECORD, payload: data };
  }

  dissociatedRecord(data) {
    return { type: ActionTypeConst.DISSOCIATED_RECORD, payload: data };
  }

  setSubmitStatus(msg) {
    return { type: ActionTypeConst.SET_SUBMIT_STATUS, payload: msg };
  }
  errormsg(data) {
    return { type: ERROR_MSG, payload: data };
  }
  loadGuaranterDetailData(data) {
    return { type: GUARANTER_DETAIL_DATA, payload: data };
  }
  reInitializeData() {
    // export const RE_INITIALIZE = 'RE_INITIALIZE'
    return { type: RE_INITIALIZE, payload: null };
  }
}
