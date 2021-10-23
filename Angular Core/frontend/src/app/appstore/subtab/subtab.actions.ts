import { Injectable } from '@angular/core';
import { DataService } from '../data.service';
import { LoginActions } from '../login/login.actions';
import { Router } from '@angular/router';
import { HttpErrorResponse } from '@angular/common/http';
import notify from 'devextreme/ui/notify';
import { CommonActions } from '../common/common.actions';
import { sys } from 'typescript';
export const ERROR_MSG = 'ERROR_MSG';
import * as ActionTypeConst from '../common/common.const';

export const SET_SUBMIT_STATUS = 'SET_SUBMIT_STATUS';
export const SUB_TAB_LOADED_DETAIL = 'SUB_TAB_LOADED_DETAIL';
export const SUB_TAB_ADDED_RECORD = 'SUB_TAB_ADDED_RECORD';
export const SUB_TAB_LODED_LIST = 'SUB_TAB_LOADED_LIST';
export const SUB_TAB_SHARE_LODED_LIST = 'SUB_TAB_SHARE_LODED_LIST';
export const LOADED_DETAIL_GRID = 'LOADED_DETAIL_GRID';
export const DATA_GRID = 'DATA_GRID';
export const RE_INITIALIZE = 'RE_INITIALIZE';
import { NgRedux } from '@angular-redux/store';
@Injectable({
  providedIn: 'root'
})
export class SubtabActions {
  detailGridDS: any;
  constructor(
    private dataService: DataService,
    private loginActions: LoginActions,
    private router: Router,
    public store: NgRedux<any>,
    public commonActions: CommonActions
  ) {}

  unauthorizedAccess() {
    this.router.navigate(['/']);
    return dispatch => {
      return dispatch(this.loginActions.authLogout());
    };
  }
  setSubmitStatus(msg) {
    return { type: SET_SUBMIT_STATUS, payload: msg };
  }
  getDetail(subtabSysSeq) {
    this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
    return (dispatch, getState) => {
      // const { actionUrl, sysSeq } = getState().common.inputData;
      //   const sysparamUrl = '/sysparams';
      //   const sysparamsysSeq = 1;

      //   //commentRemoved(sysparamsysSeq);
      //   //commentRemoved(sysparamUrl);
      let { actionUrl, sysSeq } = getState().common.inputData;
      console.log('LOAD STARTED');
      this.store.dispatch<any>(this.commonActions.setLoadVisibleTemp(true));
      if (actionUrl === '/emailRecipient') {
        actionUrl = '/messageworkflow/' + sysSeq + actionUrl;
      }

      // if (url !== '')
      //   actionUrl = url + sysSeq + '/' + actionUrl.replace('/', '');

      return this.dataService.getDetail(actionUrl, subtabSysSeq).subscribe(
        (data: any) => {
          this.store.dispatch<any>(
            this.commonActions.setLoadVisibleTemp(false)
          );
          console.log('LOAD ENDED');
          this.commonActions.setInputData('subtabversionNo', data.versionNo);
          dispatch(this.subtabloadedDetail(data.corrdata));
          this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        },
        (err: HttpErrorResponse) => {
          this.store.dispatch<any>(
            this.commonActions.setLoadVisibleTemp(false)
          );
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

  addRecord(record: any) {
    return (dispatch, getState) => {
      let {
        actionUrl,
        sysSeq,
        TransactionData,
        versionNo
      } = getState().common.inputData;

      // if (parentUrl !== '') actionUrl = parentUrl + sysSeq + actionUrl;
      // if (TransactionData !== undefined) {
      //   if (TransactionData.versionNo === '')
      //     TransactionData.versionNo = versionNo;

      //   actionUrl +=
      //     '?versionNo=' +
      //     TransactionData.versionNo +
      //     '&sysSeq=' +
      //     TransactionData.sysSeq +
      //     '&type=' +
      //     TransactionData.trxType;
      //   //commentRemoved(actionUrl, 'yuhuuuuuuuuuuuuuuuuuuuuuuuuuuu');
      // }
      // //commentRemoved(actionUrl, parentUrl);
      //   //commentRemoved(getState().common.inputData);
      return this.dataService.addData(actionUrl, record).subscribe(
        (data: any) => {
          //    //commentRemoved(data);
          notify('Add successfully', 'success', 3000);
          dispatch(this.setSubmitStatus('success'));
          this.commonActions.setInputData('subtabversionNo', data.versionNo);

          /*If Server sends data with add request then use below line*/
          dispatch(this.subtabaddedRecord(data.corrdata));

          dispatch(this.getList());
          this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        },
        (err: HttpErrorResponse) => {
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

  // addsharingRecord(record: any) {
  //   return (dispatch, getState) => {
  //     const { actionUrl } = getState().common.inputData;
  //     //commentRemoved(getState().common.inputData);
  //     getState().common.inputData
  //     return this.dataService.addData(actionUrl, record).subscribe(
  //       (data: any) => {
  //         notify('Add successfully', 'success', 3000);
  //         dispatch(this.getList());
  //         /*If Server sends data with add request then use below line*/
  //         dispatch(this.subtabaddedRecord(data.corrdata));
  //       },
  //       (err: HttpErrorResponse) => {
  //         if (err.error instanceof Error) {
  //           ////commentRemoved
  //         } else {
  //           if (err.status === 401) {
  //             dispatch(this.unauthorizedAccess());
  //           }
  // dispatch(
  //   this.errormsg(
  //
  //       (err.error.apierror !== undefined
  //         ? err.error.apierror.message
  //         : err.error.message)
  //   )
  // );
  //           notify(
  //
  //               (err.error.apierror !== undefined
  //                 ? err.error.apierror.message
  //                 : err.error.message)
  //           );
  //         }
  //       }
  //     );
  //   };
  // }

  getDetailGrid(cblimitDetailGridUrl) {
    this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
    ///
    return (dispatch, getState) => {
      const { sysSeq } = getState().common.inputData;
      return this.dataService
        .getGridDetail(cblimitDetailGridUrl, sysSeq)
        .subscribe(
          (data: any) => {
            //     //commentRemoved(data.corrdata);
            dispatch(this.loadedDetailGrid(data.corrdata));
            // this.detailGridDS=data.corrdata;
            this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
          },
          (err: HttpErrorResponse) => {
            this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
            if (err.error instanceof Error) {
              //        ////commentRemoved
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
  getGrid() {
    this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
    return (dispatch, getState) => {
      const { actionUrl, sysSeq } = getState().common.inputData;

      return this.dataService.getDetail(actionUrl, sysSeq).subscribe(
        (data: any) => {
          dispatch(this.subtabloadedList(data.corrdata));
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
  getList() {
    this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
    return (dispatch, getState) => {
      //debugger;
      const { actionUrl, sysSeq } = getState().common.inputData;
      const { listsysSeq } = getState().common.inputData;
      let currentlistUrl = actionUrl + '/' + sysSeq + '/grid';
      if (listsysSeq !== '' && listsysSeq !== undefined) {
        currentlistUrl = actionUrl + '/' + listsysSeq + '/grid';
      }
      if (actionUrl === '/emailRecipient') {
        currentlistUrl = '/messageworkflow/' + sysSeq + actionUrl;
      }
      return this.dataService
        .getList(currentlistUrl)
        .toPromise()
        .then(
          (data: any) => {
            if (listsysSeq !== '' && listsysSeq !== undefined) {
              dispatch(this.subtabShareloadedList(data.corrdata));
            } else {
              dispatch(this.subtabloadedList(data.corrdata));
            }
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
              if (err.status === 404 && err.error) {
                dispatch(
                  this.errormsg(
                    err.error.apierror !== undefined
                      ? err.error.apierror.message
                      : err.error.message
                  )
                );
              } else if (err.error) {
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
          }
        );
    };
  }

  // getList() {
  //   return (dispatch, getState) => {
  //     const { actionUrl, sysSeq } = getState().common.inputData;
  //     //commentRemoved({ actionUrl, sysSeq }, 'testtttt');
  //     const { listsysSeq } = getState().common.inputData;
  //     let currentlistUrl = actionUrl + '/' + sysSeq + '/grid';
  //     if (listsysSeq !== '' && listsysSeq !== undefined) {
  //       currentlistUrl = actionUrl + '/' + listsysSeq;
  //     }
  //     return this.dataService
  //       .getList(currentlistUrl)
  //       .toPromise()
  //       .then(
  //         (data: any) => {
  //           if (listsysSeq !== '' && listsysSeq !== undefined) {
  //             dispatch(this.subtabShareloadedList(data.corrdata));
  //           } else {
  //             dispatch(this.subtabloadedList(data.corrdata));
  //           }
  //         },
  //         (err: HttpErrorResponse) => {
  //           if (err.error instanceof Error) {
  //             //      ////commentRemoved
  //           } else {
  //             if (err.status === 401) {
  //               dispatch(this.unauthorizedAccess());
  //             }
  // dispatch(
  //   this.errormsg(
  //
  //       (err.error.apierror !== undefined
  //         ? err.error.apierror.message
  //         : err.error.message)
  //   )
  // );
  //             notify(
  //
  //                 (err.error.apierror !== undefined
  //                   ? err.error.apierror.message
  //                   : err.error.message)
  //             );
  //           }
  //         }
  //       );
  //   };
  // }
  updateRecord(record: any) {
    return (dispatch, getState) => {
      //  dispatch(this.resetTimer());
      let { actionUrl, sysSeq, TransactionData } = getState().common.inputData;
      if (actionUrl === '/emailRecipient') {
        actionUrl = '/messageworkflow/updateEmailRecipient';
      }
      // if (parentUrl !== '') actionUrl = parentUrl + sysSeq + actionUrl;

      // if (TransactionData !== undefined) {
      //   actionUrl +=
      //     '?versionNo=' +
      //     TransactionData.versionNo +
      //     '&sysSeq=' +
      //     TransactionData.sysSeq +
      //     '&type=' +
      //     TransactionData.trxType;
      //   //commentRemoved(actionUrl, 'yuhuuuuuuuuuuuuuuuuuuuuuuuuuuu');
      // }

      return this.dataService.updateData(actionUrl, record).subscribe(
        (data: any) => {
          notify(data.msg, 'success', 3000);
          dispatch(this.errormsg(data.msg));
          dispatch(this.setSubmitStatus('success'));
          const subtabSysSeq = data.sysSeq;
          /*If Server does NOT send data with add request then use below line*/
          //  dispatch(this.getDetail(subtabSysSeq));

          dispatch(this.getList());
          this.store.dispatch<any>(this.commonActions.setLoadVisible(false));

          /*If Server sends data with add request then use below line*/
          // dispatch(this.updatedRecord(data.corrdata))
        },
        (err: HttpErrorResponse) => {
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

  deleteRecord(subtabsysSeq, prntLmtVersionNo) {
    return (dispatch, getState) => {
      // dispatch(this.resetTimer());
      // dispatch(this.isActionError(false));
      const {
        actionUrl,
        subtabversionNo,
        sysSeq
      } = getState().common.inputData;
      return this.dataService
        .deletesubtabData(actionUrl + '/' + subtabsysSeq, {
          // versionNo: subtabversionNo,
          // prntLmtVersionNo: prntLmtVersionNo,
          sysSeq: subtabsysSeq,
          prntLmtSysSeq: sysSeq,
          versionNo: subtabversionNo,
          prntLmtVersionNo: prntLmtVersionNo
        })
        .subscribe(
          (data: any) => {
            notify(data.msg, 'success', 3000);
            dispatch(this.errormsg(data.msg));
            dispatch(this.setSubmitStatus('success'));
            //   ////commentRemoved
            // dispatch(this.getGrid());
            // NO CHANGE
            dispatch(this.getList());

            this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
            // dispatch(this.deletedRecord(data));
          },
          (err: HttpErrorResponse) => {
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

  verifyRecord(subtabsysSeq, prntLmtVersionNo) {
    return (dispatch, getState) => {
      // dispatch(this.resetTimer());
      const {
        actionUrl,
        subtabversionNo,
        sysSeq
      } = getState().common.inputData;

      return this.dataService
        .verifysubtabData(actionUrl + '/' + sysSeq, {
          sysSeq: subtabsysSeq,
          prntLmtSysSeq: sysSeq,
          versionNo: subtabversionNo,
          prntLmtVersionNo: prntLmtVersionNo
        })
        .subscribe(
          (data: any) => {
            notify(data.msg, 'success', 3000);
            dispatch(this.errormsg(data.msg));
            /*If Server does NOT send data with add request then use below line*/
            // dispatch(this.getDetail(sysSeq));
            dispatch(this.getList());

            this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
            /*If Server sends data with add request then use below line*/
            // dispatch(this.verifiedRecord(data.corrdata))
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

  revertChanges(sysSeq, prntLmtVersionNo) {
    return (dispatch, getState) => {
      // dispatch(this.resetTimer());
      const { actionUrl, subtabversionNo } = getState().common.inputData;
      return this.dataService
        .revertChangessubtabData(actionUrl + '/' + sysSeq, {
          sysSeq: sysSeq,
          versionNo: subtabversionNo,
          prntLmtVersionNo: prntLmtVersionNo
        })
        .subscribe(
          (data: any) => {
            notify(data.msg, 'success', 3000);
            dispatch(this.errormsg(data.msg));
            /*If Server does NOT send data with add request then use below line*/
            //  dispatch(this.getDetail(sysSeq));

            dispatch(this.getList());

            this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
            /*If Server sends data with add request then use below line*/
            // dispatch(this.verifiedRecord(data.corrdata))
          },
          (err: HttpErrorResponse) => {
            this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
            if (err.error instanceof Error) {
              //   ////commentRemoved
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

  addEmailRecipientRecord(record: any) {
    return (dispatch, getState) => {
      let { actionUrl, sysSeq, versionNo } = getState().common.inputData;

      return this.dataService
        .AddEmailRecipient(actionUrl, sysSeq, record)
        .subscribe(
          (data: any) => {
            //    //commentRemoved(data);
            notify('Add successfully', 'success', 3000);
            dispatch(this.setSubmitStatus('success'));
            this.commonActions.setInputData('subtabversionNo', data.versionNo);

            /*If Server sends data with add request then use below line*/
            dispatch(this.subtabaddedRecord(data.corrdata));

            dispatch(this.getList());
            this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
          },
          (err: HttpErrorResponse) => {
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

  deleteDissociateRecord(subtabsysSeq) {
    return (dispatch, getState) => {
      // dispatch(this.resetTimer());
      // dispatch(this.isActionError(false));
      const { actionUrl, sysSeq } = getState().common.inputData;

      let currentUrl;

      if (actionUrl === '/emailRecipient') {
        currentUrl = '/messageworkflow';
      }

      return this.dataService
        .dissociateData(currentUrl, sysSeq, actionUrl, subtabsysSeq)
        .subscribe(
          (data: any) => {
            notify(data.msg, 'success', 3000);
            dispatch(this.errormsg(data.msg));
            dispatch(this.setSubmitStatus('success'));
            //   ////commentRemoved
            // dispatch(this.getGrid());
            // NO CHANGE
            dispatch(this.getList());

            this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
            // dispatch(this.deletedRecord(data));
          },
          (err: HttpErrorResponse) => {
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
