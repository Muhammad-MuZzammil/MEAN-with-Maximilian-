import { Injectable } from '@angular/core';
import { DataService } from '../data.service';
import { HttpErrorResponse } from '@angular/common/http';
import { LoginActions } from '../login/login.actions';
import { Router } from '@angular/router';
import notify from 'devextreme/ui/notify';
import * as ActionTypeConst from '../common/common.const';
export const GET_DEAL_INFO = 'GET_DEAL_INFO';
export const SET_CP_VIEW_MORE = 'SET_CP_VIEW_MORE';
export const ERROR_MSG = 'ERROR_MSG';

export const SET_BRANCH_SYS_SEQ_AND_CP_SYS_SEQ =
  'SET_BRANCH_SYS_SEQ_AND_CP_SYS_SEQ';
export const GET_DIST_DETAIL_GRID = 'GET_DIST_DETAIL_GRID';
export const GET_DEAL_EXPOSURE_GRID = 'GET_DEAL_EXPOSURE_GRID';
export const GET_AMND_DEAL_EXPOSURE_GRID = 'GET_AMND_DEAL_EXPOSURE_GRID';
export const GET_DIST_EXPOSURE_GRID = 'GET_DIST_EXPOSURE_GRID';
export const IS_DEAL_TYPE = 'IS_DEAL_TYPE';
export const GET_VIEW_COMMENTS = 'GET_VIEW_COMMENTS';
export const IS_BACK_LOOKUP = 'IS_BACK_LOOKUP';
import { NgRedux } from '@angular-redux/store';
import { CommonActions } from '../common/common.actions';
export const TRANS_DETAIL_LOOKUP_DATA = 'TRANS_DETAIL_LOOKUP_DATA ';
export const IS_NEW_DIST_RECORD = 'IS_NEW_DIST_RECORD';
export const DEAL_DIST_REQ_DATA = 'DEAL_DIST_REQ_DATA';
export const SET_PAYMENT_EFFECT_LOOKUP_DATA = 'SET_PAYMENT_EFFECT_LOOKUP_DATA';
export const UNDERWRITER_GRID_DATA = 'UNDERWRITER_GRID_DATA';
export const LOAD_APPROVAL_DETAIL = 'LOAD_APPROVAL_DETAIL';
export const LOAD_APPROVAL_DETAIL_FOR_DIST = 'LOAD_APPROVAL_DETAIL_FOR_DIST';
export const GET_DEAL_SCREEN_COUNTS = 'GET_DEAL_SCREEN_COUNTS';
export const RE_INITIALIZE = 'RE_INITIALIZE';
export const TAB_CHANGE = 'TAB_CHANGE';
@Injectable({
  providedIn: 'root'
})
export class TransactionActions {
  constructor(
    private dataservice: DataService,
    private router: Router,
    private loginActions: LoginActions,
    public store: NgRedux<any>,
    public commonActions: CommonActions
  ) {}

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

  setPaymentEffectLookup(url, pymntSysSeq) {
    return (dispatch, getState) => {
      console.log('CALL INITIATED');
      return this.dataservice
        .getPaymentEffectLookup(url, pymntSysSeq)
        .subscribe(
          data => {
            if (data) {
              console.log('ON DATA');
              dispatch(this.setPaymentEffectLookupData(data));
              this.store.dispatch<any>(
                this.commonActions.setLoadVisible(false)
              );
              return;
            }
          },
          (err: HttpErrorResponse) => {
            ////commentRemoved
            this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
            return;
          }
        );
    };
  }

  setCpViewMoreData(url, branchSysSeq, cpSysSeq, seller?) {
    return (dispatch, getState) => {
      if (branchSysSeq === '') {
        branchSysSeq = getState().transaction.branchSysSeq;
        cpSysSeq = getState().transaction.cpSysSeq;
      }
      this.dataservice
        .getCpViewMoreDetail(url, cpSysSeq, branchSysSeq)
        .subscribe(
          data => {
            if (seller) {
              this.store.dispatch<any>(
                this.commonActions.setInputData('SELLERDATA', data.corrdata)
              );
            } else {
              this.store.dispatch<any>(
                this.commonActions.setInputData('CPDATA', data.corrdata)
              );
            }
            //commentRemoved(data, 'ACTIONS');
            dispatch(this.loadViewMoreData(data));
            this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
          },
          (err: HttpErrorResponse) => {
            this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
            ////commentRemoved
            let data = {
              corrdata: {
                icrName: 'N/A',
                dcrName: 'N/A'
              }
            };
            dispatch(this.loadViewMoreData(data));
            ////commentRemoved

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

  setCpAndBranchId(branchSysSeq, cpSysSeq) {
    const Ids = [branchSysSeq, cpSysSeq];

    return dispatch => {
      dispatch(this.loadCpAndBranchSysSeq(Ids));
    };
  }

  getViewComments(url, sysSeq) {
    return (dispatch, getState) => {
      const { csGridParams } = getState().common;
      ////commentRemoved
      csGridParams.size = 7;
      csGridParams.page = 0;
      csGridParams.requireTotalCount = true;
      csGridParams.requireGroupCount = false;

      return this.dataservice.getGrid(url + sysSeq, csGridParams).subscribe(
        (data: any) => {
          dispatch(this.loadViewComments(data.corrdata));
          this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        },
        (err: HttpErrorResponse) => {
          this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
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
  getDealInfo(url, transSysSeq) {
    return (dispatch, getState) => {
      return this.dataservice.getDetail(url, transSysSeq).subscribe(
        (data: any) => {
          dispatch(this.loadDealInfoData(data.corrdata));
          this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        },
        (err: HttpErrorResponse) => {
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

  getDealDistReq(url, dealSysSeq) {
    return (dispatch, getState) => {
      return this.dataservice.getDetail(url, dealSysSeq).subscribe(
        (data: any) => {
          dispatch(this.loadDealDistReqData(data.corrdata));
          this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        },
        (err: HttpErrorResponse) => {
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

  getTransDetailLookup(url, transSysSeq) {
    return (dispatch, getState) => {
      return this.dataservice.getTransDetailLookup(url, transSysSeq).subscribe(
        (data: any) => {
          dispatch(this.loadTransDetailLookupData(data.corrdata));
        },
        (err: HttpErrorResponse) => {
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

  //get Detail Distribution Grid
  getDistDetailGrid(url, transSysSeq) {
    return (dispatch, getState) => {
      return this.dataservice.getGridDetail(url, transSysSeq).subscribe(
        (data: any) => {
          dispatch(this.loadDetailGrid(data.corrdata));
          this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        },
        (err: HttpErrorResponse) => {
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

  /**
   * Action for getting Amendment Deal Exposure Grid for Deals.
   *
   */
  getAmndDealExposureGrid(dealAmndExposureGrid, dealSysSeq) {
    // debugger
    return (dispatch, getState) => {
      let sysSeq: number;
      if (dealSysSeq === null) {
        sysSeq = getState().common.inputData.sysSeq;
      } else {
        sysSeq = dealSysSeq;
      }
      return this.dataservice
        .getAmndDealExposureGrid(dealAmndExposureGrid, sysSeq)
        .subscribe(
          (data: any) => {
            dispatch(this.loadAmndDealExposureGrid(data.corrdata));
            this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
          },
          (err: HttpErrorResponse) => {
            this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
            if (err.error instanceof Error) {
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

  /**
   * Action for getting Deal Exposure Grid for Deals.
   *
   */
  getDealExposureGrid(dealExposureGrid, dealSysSeq) {
    return (dispatch, getState) => {
      let sysSeq: number;
      if (dealSysSeq === null) {
        sysSeq = getState().common.inputData.sysSeq;
      } else {
        sysSeq = dealSysSeq;
      }
      return this.dataservice
        .getDealExposureGrid(dealExposureGrid, sysSeq)
        .subscribe(
          (data: any) => {
            dispatch(this.loadDealExposureGrid(data.corrdata));
            this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
          },
          (err: HttpErrorResponse) => {
            this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
            if (err.error instanceof Error) {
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

  /**
   * Action for getting Deal Exposure Grid for Deals.
   *
   */
  getDetailScreenCounts(dealScreenCounts, dealSysSeq) {
    return (dispatch, getState) => {
      let sysSeq: number;
      if (dealSysSeq === null) {
        sysSeq = getState().common.inputData.sysSeq;
      } else {
        sysSeq = dealSysSeq;
      }
      return this.dataservice
        .getDetailScreenCounts(dealScreenCounts, sysSeq)
        .subscribe(
          (data: any) => {
            dispatch(this.loadDealScreenCounts(data.corrdata));
            this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
          },
          (err: HttpErrorResponse) => {
            this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
            if (err.error instanceof Error) {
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

  /**
   * Action for getting Deal Exposure Grid for Deals.
   *
   */
  getApprovalDetails(approvalDetail, dealSysSeq) {
    return (dispatch, getState) => {
      let sysSeq: number;
      if (dealSysSeq === null) {
        sysSeq = getState().common.inputData.sysSeq;
      } else {
        sysSeq = dealSysSeq;
      }
      return this.dataservice
        .getApprovalDetail(approvalDetail, sysSeq)
        .subscribe(
          (data: any) => {
            dispatch(this.loadApprovalDetail(data.corrdata));
            this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
          },
          (err: HttpErrorResponse) => {
            this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
            if (err.error instanceof Error) {
            } else {
              if (err.status === 401) {
                dispatch(this.unauthorizedAccess());
              }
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

  /**
   * Action for getting Deal Exposure Grid for Deals.
   *
   */
  getApprovalDetailsForDist(approvalDetail, dealSysSeq) {
    return (dispatch, getState) => {
      let sysSeq: number;
      if (dealSysSeq === null) {
        sysSeq = getState().common.inputData.sysSeq;
      } else {
        sysSeq = dealSysSeq;
      }
      return this.dataservice
        .getApprovalDetail(approvalDetail, sysSeq)
        .subscribe(
          (data: any) => {
            dispatch(this.loadApprovalDetailForDist(data.corrdata));
            this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
          },
          (err: HttpErrorResponse) => {
            this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
            if (err.error instanceof Error) {
            } else {
              if (err.status === 401) {
                dispatch(this.unauthorizedAccess());
              }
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

  /**
   * Action for getting Deal Exposure Grid for Deals.
   *
   */
  getDistributionExposureGrid(DistExposuredGrid, dealSysSeq, cpSysSeq) {
    return (dispatch, getState) => {
      let sysSeq: number;
      if (dealSysSeq === null) {
        sysSeq = getState().common.inputData.sysSeq;
      } else {
        sysSeq = dealSysSeq;
      }
      //commentRemoved(sysSeq, 'getDistributionExposureGrid Action...');
      return this.dataservice
        .getDistExposureGrid(DistExposuredGrid, sysSeq, cpSysSeq)
        .subscribe(
          (data: any) => {
            dispatch(this.loadDistExposureGrid(data.corrdata));
            this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
          },
          (err: HttpErrorResponse) => {
            this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
            if (err.error instanceof Error) {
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
  /**
   * GET Distribution UW Grid
   */

  // getDistUWGrid(url, facilitySysSeq) {
  getDistUWGrid(url, params) {
    return (dispatch, getState) => {
      // debugger;
      return this.dataservice.getDistUWGrid(url, params).subscribe(
        (data: any) => {
          // debugger;
          // console.log(getState().transaction.distUWGridData, data);
          dispatch(this.setDistUWGridData(data));
        },
        (err: HttpErrorResponse) => {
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

  loadDealExposureGrid(data) {
    return { type: GET_DEAL_EXPOSURE_GRID, payload: data };
  }

  loadAmndDealExposureGrid(data) {
    return { type: GET_AMND_DEAL_EXPOSURE_GRID, payload: data };
  }

  loadDealScreenCounts(data) {
    return { type: GET_DEAL_SCREEN_COUNTS, payload: data };
  }

  loadDistExposureGrid(data) {
    return { type: GET_DIST_EXPOSURE_GRID, payload: data };
  }

  loadApprovalDetail(data) {
    return { type: LOAD_APPROVAL_DETAIL, payload: data };
  }

  loadApprovalDetailForDist(data) {
    return { type: LOAD_APPROVAL_DETAIL_FOR_DIST, payload: data };
  }

  loadDetailGrid(data) {
    return { type: GET_DIST_DETAIL_GRID, payload: data };
  }

  loadDealInfoData(data) {
    return { type: GET_DEAL_INFO, payload: data };
  }

  loadCpAndBranchSysSeq(sysSeq: any) {
    return { type: SET_BRANCH_SYS_SEQ_AND_CP_SYS_SEQ, payload: sysSeq };
  }

  loadViewMoreData(data) {
    return { type: SET_CP_VIEW_MORE, payload: data };
  }

  isDealType(dlType) {
    debugger;
    return { type: IS_DEAL_TYPE, payload: dlType };
  }
  isBackLookup(val: boolean) {
    return { type: IS_BACK_LOOKUP, payload: val };
  }
  loadViewComments(data) {
    return { type: GET_VIEW_COMMENTS, payload: data };
  }
  loadTransDetailLookupData(data) {
    return { type: TRANS_DETAIL_LOOKUP_DATA, payload: data };
  }
  loadDealDistReqData(data) {
    return { type: DEAL_DIST_REQ_DATA, payload: data };
  }
  errormsg(data) {
    return { type: ERROR_MSG, payload: data };
  }
  setIsNewDistRecord(data) {
    return { type: IS_NEW_DIST_RECORD, payload: data };
  }
  setPaymentEffectLookupData(data) {
    return { type: SET_PAYMENT_EFFECT_LOOKUP_DATA, payload: data };
  }
  setDistUWGridData(data) {
    return { type: UNDERWRITER_GRID_DATA, payload: data };
  }
  reInitializeData() {
    // export const RE_INITIALIZE = 'RE_INITIALIZE'
    return { type: RE_INITIALIZE, payload: null };
  }
  switchTab(toTab: number) {
    return { type: TAB_CHANGE, payload: toTab };
  }
}
