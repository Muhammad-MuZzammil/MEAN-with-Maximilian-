import { Injectable } from '@angular/core';
import { DataService } from '../data.service';
import { LoginActions } from '../login/login.actions';
import { Router } from '@angular/router';
import { HttpErrorResponse, HttpResponse } from '@angular/common/http';
import notify from 'devextreme/ui/notify';
// import { CommonActions } from '../common/common.actions';
export const DOWNLOAD_DOCUMENT = 'DOWNLOAD_DOCUMENT';
export const GRID_DOCUMENT = 'GRID_DOCUMENT';
export const UPDATE_DOCUMENT = 'UPDATE_DOCUMENT';
export const DELETE_DOCUMENT = 'DELETE_DOCUMENT';
export const ADD_DOCUMENT = 'ADD_DOCUMENT';
export const ERROR_MSG = 'ERROR_MSG';
export const RE_INITIALIZE = 'RE_INITIALIZE';
import * as ActionTypeConst from '../common/common.const';
import { NgRedux } from '@angular-redux/store';
import { CommonActions } from '../common/common.actions';

@Injectable({
  providedIn: 'root'
})
export class DocumentActions {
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
  setSubmitStatus(msg) {
    return { type: ActionTypeConst.SET_SUBMIT_STATUS, payload: msg };
  }

  getAllFiles(linkedDealSysSeq) {
    return dispatch => {
      return this.dataService
        .getFiles('/getallfiles', linkedDealSysSeq)
        .subscribe(
          (data: any) => {
            dispatch(this.getFiles(data));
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

  addFile(
    linkedDealSysSeq,
    linkedDealType,
    fileDescription,
    fileRaw,
    versionNo
  ) {
    return dispatch => {
      const _params: FormData = new FormData();
      _params.append('linkedDealSysSeq', linkedDealSysSeq);
      _params.append('linkedDealType', linkedDealType);
      _params.append('fileDescription', fileDescription);
      _params.append('fileRaw', fileRaw);
      _params.append('versionNo', versionNo);
      return this.dataService
        .addFile('/uploadfile', _params)
        .subscribe(data => {
          ////commentRemoved
          if (data instanceof HttpResponse) {
            if (data.status === 401) {
              dispatch(this.unauthorizedAccess());
            } else {
              if (data.body.isErr === true) {
                notify(data.body.msg);
              } else {
                notify(data.body.msg, 'success', 3000);
                dispatch(this.errormsg(data.body.msg));
                dispatch(this.setSubmitStatus('success'));
                this.store.dispatch(
                  this.commonActions.setInputData(
                    'versionNo',
                    this.store.getState().common.inputData.versionNo + 1
                  )
                );
                dispatch(this.getAllFiles(linkedDealSysSeq));
              }
            }
          }
        });
    };
  }

  downloadFile(sysSeq) {
    return dispatch => {
      return this.dataService.downloadFile('/downloadfile', sysSeq).subscribe(
        (data: any) => {
          dispatch(this.downloadDataFile(data));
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

  updateFile(record: any, linkedDealSysSeq, linkedDealType, versionNo) {
    return (dispatch, getState) => {
      return this.dataService
        .updateFile('/updateFile', record, {
          linkedDealSysSeq,
          linkedDealType,
          versionNo
        })
        .subscribe(
          (data: any) => {
            notify(data.msg, 'success', 3000);
            dispatch(this.errormsg(data.msg));
            dispatch(this.setSubmitStatus('success'));
            const subtabSysSeq = data.sysSeq;
            this.store.dispatch(
              this.commonActions.setInputData(
                'versionNo',
                this.store.getState().common.inputData.versionNo + 1
              )
            );
            dispatch(this.getAllFiles(linkedDealSysSeq));
          },
          (err: HttpErrorResponse) => {
            if (err.error instanceof Error) {
              ////commentRemoved
            } else {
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

  deleteFile(sysSeq, linkedDealSysSeq, linkedDealType, versionNo) {
    return dispatch => {
      return this.dataService
        .deleteFile('/deleteFile', sysSeq, {
          linkedDealSysSeq,
          linkedDealType,
          versionNo
        })
        .subscribe(
          (data: any) => {
            notify(data.msg, 'success', 3000);
            dispatch(this.errormsg(data.msg));
            // this.store.dispatch(
            //   this.commonActions.setInputData(
            //     'versionNo',
            //     this.store.getState().common.inputData.versionNo + 1)
            // );
            dispatch(this.getAllFiles(linkedDealSysSeq));
          },
          (err: HttpErrorResponse) => {
            if (err.error instanceof Error) {
              ////commentRemoved
            } else {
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

  getFiles(data) {
    return { type: GRID_DOCUMENT, payload: data };
  }

  downloadDataFile(data) {
    return { type: DOWNLOAD_DOCUMENT, payload: data };
  }

  updateDataFile(data) {
    return { type: UPDATE_DOCUMENT, payload: data };
  }

  deleteDataFile(data) {
    return { type: DELETE_DOCUMENT, payload: data };
  }

  addDataFile(data) {
    return { type: ADD_DOCUMENT, payload: data };
  }

  errormsg(data) {
    return { type: ERROR_MSG, payload: data };
  }
  reInitializeData() {
    // export const RE_INITIALIZE = 'RE_INITIALIZE'
    return { type: RE_INITIALIZE, payload: null };
  }
}
