import { Injectable } from '@angular/core';
import { HttpErrorResponse } from '@angular/common/http';
import { Router } from '@angular/router';

import { TableEnums } from 'app/modules/common/enums-constants/table-enum.enum';

import notify from 'devextreme/ui/notify';

import { RatingActions } from 'app/appstore/setup/Rating/rating.actions';

import { of } from 'rxjs';
import { dispatch } from 'rxjs/internal/observable/pairs';

import { OperationCommonEnums } from 'app/modules/common/enums-constants/operation-common.enums';
import { AppLinks } from 'app/modules/common/enums-constants/app-links.const';

import { DataService } from '../data.service';
import * as ActionTypeConst from '../common/common.const';
import { LoginActions } from '../login/login.actions';
import { DeallockConstant } from 'app/modules/operations/components/common/deal-lock.const';
import { MenuActions } from '../menu/menu.actions';
import { GridEnums } from 'app/modules/common/enums-constants/detail-enums.enum';

// const _DataService = require('../../data.service')

@Injectable({
  providedIn: 'root'
})
export class CommonActions {
  constructor(
    private dataService: DataService,
    private loginActions: LoginActions,
    private router: Router,
    private menuActions: MenuActions
  ) {}

  unauthorizedAccess() {
    this.router.navigate(['/']);
    return dispatch => {
      return dispatch(this.loginActions.authLogout());
    };
  }

  /*=========== Toggle Menu =========================================================*/

  toggleMenu() {
    return (dispatch, getState) => {
      // dispatch(this.resetTimer());
      const { toggleMenu } = getState().common.inputData;
      return dispatch(this.setInputData('toggleMenu', !toggleMenu));
    };
  }

  toggleMenuOnGridClick() {
    return (dispatch, getState) => {
      // dispatch(this.resetTimer());

      return dispatch(this.setInputData('toggleMenu', false));
    };
  }

  /*=========== RESET TIMER =========================================================*/

  resetTimer() {
    return { type: ActionTypeConst.RESET_TIMER, payload: {} };
  }

  /*======================= NORMAL LOOKUP ===========================================*/
  setLookupParamData(_key: any, _value: any) {
    return {
      type: ActionTypeConst.SET_LOOKUP_PARAMS,
      payload: { key: _key, value: _value }
    };
  }

  loadLookup(_params: any) {
    return (dispatch, getState) => {
      dispatch(this.resetTimer());
      dispatch(this.setLookupParamData('lookupGridParams', _params));
      return dispatch(this.getLookupGrid());
    };
  }

  reInitializeData() {
    // export const RE_INITIALIZE = 'RE_INITIALIZE'
    return { type: ActionTypeConst.RE_INITIALIZE, payload: null };
  }

  // Hadi Work -- Remove krna hai
  savePreviousValues(name, obj, form) {
    obj[name] = form.controls[name].value;
    //let i = obj[name].indexOf(',')
    if ((obj[name] + '').includes(',')) {
      let s = obj[name].split(',');
      if (s[s.length - 1].length >= 4)
        for (let index = 0; index < s.length - 1; index++) {
          s[index] += s[index + 1][0];
          s[index + 1] = s[index + 1].substr(1, s[index + 1].length);
        }
      let t = s.join(',');

      obj[name] = t;
    }

    let test = this.convertToSimpleValue(obj[name]);

    form.controls[name].setValue(test);
  }

  resetTheValues(obj, form) {
    if (form.controls['sysSeq'].value === '') return;
    for (const key in obj) {
      if (obj.hasOwnProperty(key)) {
        const element = obj[key];

        form.controls[key].setValue(element);
      }
    }
    obj = {};
  }

  resetState = () => {
    return { type: 'reset', value: undefined };
  };

  convertToSimpleValue(value) {
    let decimalSymbol = '.';
    let digitGroupingSymbol = ',';
    let a = '1000';
    let b = '0.11';
    digitGroupingSymbol = Number.parseFloat(a).toLocaleString()[1];
    decimalSymbol = Number.parseFloat(b).toLocaleString()[1];
    value = value + '';
    let simplValue = value;
    if (value.includes(','))
      simplValue = value.split(digitGroupingSymbol).join('');
    return simplValue;
  }

  // --- End ---
  getLookupGrid() {
    return (dispatch, getState) => {
      const { csLookupObject } = getState().common;
      console.log(csLookupObject, 'lookuppp');
      // debugger;
      let commentUrl = csLookupObject.commentUrl;
      if (csLookupObject.lookupArgs.siteSysSeq) {
        console.log('AppOperation');
        return this.dataService
          .getLookupGridForOperation(
            csLookupObject.lookupUrl,
            csLookupObject.additionalUrl,
            csLookupObject.lookupGridParams,
            csLookupObject.ConditionObjUrl,
            commentUrl
          )
          .toPromise()
          .then(
            (data: any) => {
              if (getState().common.csLookupObject.lookupArgs !== undefined) {
                const excludeFilterCheck = getState().common.csLookupObject
                  .lookupArgs.excludeFilter;

                if (excludeFilterCheck !== undefined) {
                  for (let i in data.corrdata.content) {
                    if (
                      data.corrdata.content[i].sysSeq === excludeFilterCheck
                    ) {
                      delete data.corrdata.content[i];
                    }
                  }
                }

                //  const filteredData = data.filter(node => node.data.corrdata.content[0].sysSeq ===  secondaryfacilityFilterCheck)
                //   const filteredData = data.filter(node1 => {
                //     node1.corrdata.filter(node2 => { node2.content.filter(node3 => node3.sysSeq !== secondaryfacilityFilterCheck);
                //   });
                // });
              }

              dispatch(this.loadedLookupGrid(data.corrdata));
              //dispatch(this.setLoadVisible(false));
            },
            (err: HttpErrorResponse) => {
              //dispatch(this.setLoadVisible(false));
              if (err.error instanceof Error) {
                //      console.log('Client-side error occured.');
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
      }
      if (
        csLookupObject.lookupArgs.leSysSeq &&
        csLookupObject.lookupArgs.dealType
      ) {
        console.log('AppOperation');
        return this.dataService
          .getLookupGridForOperation(
            csLookupObject.lookupUrl,
            csLookupObject.additionalUrl,
            csLookupObject.lookupGridParams,
            csLookupObject.ConditionObjUrl,
            commentUrl
          )
          .toPromise()
          .then(
            (data: any) => {
              if (getState().common.csLookupObject.lookupArgs !== undefined) {
                const excludeFilterCheck = getState().common.csLookupObject
                  .lookupArgs.excludeFilter;

                if (excludeFilterCheck !== undefined) {
                  for (let i in data.corrdata.content) {
                    if (
                      data.corrdata.content[i].sysSeq === excludeFilterCheck
                    ) {
                      delete data.corrdata.content[i];
                    }
                  }
                }

                //  const filteredData = data.filter(node => node.data.corrdata.content[0].sysSeq ===  secondaryfacilityFilterCheck)
                //   const filteredData = data.filter(node1 => {
                //     node1.corrdata.filter(node2 => { node2.content.filter(node3 => node3.sysSeq !== secondaryfacilityFilterCheck);
                //   });
                // });
              }

              dispatch(this.loadedLookupGrid(data.corrdata));
              //dispatch(this.setLoadVisible(false));
            },
            (err: HttpErrorResponse) => {
              //dispatch(this.setLoadVisible(false));
              if (err.error instanceof Error) {
                //      console.log('Client-side error occured.');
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
      } else {
        //   debugger;
        console.log('Normal Lookup');
        if (commentUrl && getState().common.inputData.newWindowSysSeq) {
          commentUrl =
            '/comment/' + getState().common.inputData.newWindowSysSeq + '/grid';
        }
        return this.dataService
          .getLookupGrid(
            csLookupObject.lookupUrl,
            csLookupObject.additionalUrl,
            csLookupObject.lookupGridParams,
            csLookupObject.ConditionObjUrl,
            commentUrl
          )
          .toPromise()
          .then(
            (data: any) => {
              if (getState().common.csLookupObject.lookupArgs !== undefined) {
                const excludeFilterCheck = getState().common.csLookupObject
                  .lookupArgs.excludeFilter;

                if (excludeFilterCheck !== undefined) {
                  for (let i in data.corrdata.content) {
                    if (
                      data.corrdata.content[i].sysSeq === excludeFilterCheck
                    ) {
                      delete data.corrdata.content[i];
                    }
                  }
                }

                //  const filteredData = data.filter(node => node.data.corrdata.content[0].sysSeq ===  secondaryfacilityFilterCheck)
                //   const filteredData = data.filter(node1 => {
                //     node1.corrdata.filter(node2 => { node2.content.filter(node3 => node3.sysSeq !== secondaryfacilityFilterCheck);
                //   });
                // });
              }

              dispatch(this.loadedLookupGrid(data.corrdata));
              //dispatch(this.setLoadVisible(false));
            },
            (err: HttpErrorResponse) => {
              //dispatch(this.setLoadVisible(false));
              if (err.error instanceof Error) {
                //      console.log('Client-side error occured.');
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
      }
    };
  }

  loadLookupvalidationCheck(_params: any, url) {
    return (dispatch, getState) => {
      dispatch(this.resetTimer());
      dispatch(this.setLookupParamData('lookupGridParams', _params));
      return dispatch(this.getLookupGridValidationChecks(url, _params));
    };
  }

  getLookupGridValidationChecks(url, _params) {
    return (dispatch, getState) => {
      const { csLookupObject } = getState().common;

      const URL = csLookupObject.lookupUrl + url;
      return this.dataService
        .post(URL, _params)
        .toPromise()
        .then(
          (data: any) => {
            dispatch(this.loadedLookupGrid(data.corrdata));
          },
          (err: HttpErrorResponse) => {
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

  // getLookupGridOperations() {
  //   return (dispatch, getState) => {
  //     // debugger;
  //     const { csLookupObject } = getState().common;

  //     return this.dataService
  //       .getLookupGridForOperation(
  //         csLookupObject.lookupUrl,
  //         csLookupObject.additionalUrl,
  //         csLookupObject.lookupGridParams,
  //         csLookupObject.ConditionObjUrl,
  //         csLookupObject.commentUrl
  //       )
  //       .toPromise()
  //       .then(
  //         (data: any) => {
  //           if (getState().common.csLookupObject.lookupArgs !== undefined) {
  //             const excludeFilterCheck = getState().common.csLookupObject
  //               .lookupArgs.excludeFilter;

  //             if (excludeFilterCheck !== undefined) {
  //               for (let i in data.corrdata.content) {
  //                 if (data.corrdata.content[i].sysSeq === excludeFilterCheck) {
  //                   delete data.corrdata.content[i];
  //                 }
  //               }
  //             }

  //             //  const filteredData = data.filter(node => node.data.corrdata.content[0].sysSeq ===  secondaryfacilityFilterCheck)
  //             //   const filteredData = data.filter(node1 => {
  //             //     node1.corrdata.filter(node2 => { node2.content.filter(node3 => node3.sysSeq !== secondaryfacilityFilterCheck);
  //             //   });
  //             // });
  //           }

  //           dispatch(this.loadedLookupGrid(data.corrdata));
  //           //dispatch(this.setLoadVisible(false));
  //         },
  //         (err: HttpErrorResponse) => {
  //           //dispatch(this.setLoadVisible(false));
  //           if (err.error instanceof Error) {
  //             //      console.log('Client-side error occured.');
  //           } else {
  //             if (err.status === 401) {
  //               dispatch(this.unauthorizedAccess());
  //             }
  //             dispatch(
  //               this.errormsg(
  //                 err.error.apierror !== undefined
  //                   ? err.error.apierror.message
  //                   : err.error.message
  //               )
  //             );
  //             notify(
  //               err.error.apierror !== undefined
  //                 ? err.error.apierror.message
  //                 : err.error.message
  //             );
  //           }
  //         }
  //       );
  //   };
  // }

  loadedLookupGrid(lookupGridData) {
    return dispatch => {
      return dispatch(
        this.setLookupParamData('lookupGridData', lookupGridData)
      );
    };
  }

  /*======================= NORMAL LOOKUP END ========================================*/

  /*======================= AUTO LOOKUP =============================================*/
  loadAutoLookup(_params: any) {
    return (dispatch, getState) => {
      dispatch({
        type: ActionTypeConst.SET_AUTO_LOOKUP_PARAMS,
        payload: _params
      });
      return dispatch(this.getAutoLookup());
    };
  }

  getCommentLookupGrid() {
    return (dispatch, getState) => {
      let { csLookupObject, csGridParams } = getState().common;
      let { sysSeq } = getState().common.inputData;
      let operationActionType = getState().common.operationActionType;

      let commentUrl = '/comment/' + sysSeq + '/grid';
      return this.dataService
        .getLookup(
          '',
          csGridParams,
          { lookupArgs: csLookupObject.lookupArgs },
          '',
          commentUrl
        )
        .toPromise()
        .then(
          (data: any) => {
            dispatch(this.loadCommentGrid(data));
            if (operationActionType === 'AppBeneComments') {
              data.msg = 'Comment add successfully.';
              dispatch(this.errormsg(data.msg));
            }

            //dispatch(this.setLoadVisible(false));
          },
          (err: HttpErrorResponse) => {
            //dispatch(this.setLoadVisible(false));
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

  getAutoLookup() {
    return (dispatch, getState) => {
      // const {currentUrl} = getState().menu
      // const { actionUrl } = getState().common.inputData;
      let { csAutoLookupParams, csGridParams } = getState().common;
      let params: any = csGridParams === '' ? {} : csGridParams;
      if (params.size) {
      } else {
        params.size = 7;
        params.page = 0;
        params.requireTotalCount = true;
        params.requireGroupCount = false;
      }
      ////commentRemoved
      return this.dataService
        .getLookup(
          csAutoLookupParams.lookupUrl,
          csAutoLookupParams.filter,
          params,
          csAutoLookupParams.ConditionObjUrl,
          csAutoLookupParams.commentUrl
        )
        .toPromise()
        .then(
          (data: any) => {
            return dispatch(this.loadedAutoLookup(data.corrdata));
            //dispatch(this.setLoadVisible(false));
          },
          (err: HttpErrorResponse) => {
            //dispatch(this.setLoadVisible(false));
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

  loadCommentGrid(data) {
    ////commentRemoved!!');
    return {
      type: ActionTypeConst.LOAD_COMMENT_GRID,
      payload: data
    };
  }

  loadedAutoLookup(autoLookupData) {
    return {
      type: ActionTypeConst.LOADED_AUTO_LOOKUP,
      payload: autoLookupData
    };
  }

  /*======================= AUTO LOOKUP END ==========================================*/

  LimitAllocationGrid() {
    return (dispatch, getState) => {
      // dispatch(this.resetTimer());
      const { isLimitAllocationGrid } = getState().common.inputData;
      return dispatch(
        this.setInputData('isLimitAllocationGrid', !isLimitAllocationGrid)
      );
    };
  }

  /*======================= LOG START =================================================*/
  loadLogGrid(_params: any, logUrl) {
    return (dispatch, getState) => {
      const { tableId, sysSeq } = getState().common.inputData;

      _params.tableID = tableId;
      _params.recordID = sysSeq;

      dispatch({ type: ActionTypeConst.SET_LOG_GRID_PARAMS, payload: _params });
      return dispatch(this.getLogGrid(logUrl));
    };
  }

  // addComment(url,data){
  //   return(dispatch,getState) => {
  //     let {csLookupObject , sysSeq ,  } = getState().common

  //     this.dataService
  //     .addData(url, data)
  //     .subscribe(data => {

  //       dispatch(this.loadLookup({commentUrl:url + sysSeq + '/grid',lookupGridParams : { lookupArgs : csLookupObject.lookupArgs} }))

  //       //refreshGrid
  //       // this.dataService.getLookup("",{},csLookupObject.lookupArgs,"",url + sysSeq + '/grid')
  //       // .subscribe((data)=> {
  //       //   dispatch(this.loadLookup())
  //       // });
  //     });
  //   }
  // }

  getLogGrid(logUrl: string) {
    return (dispatch, getState) => {
      const { currentUrl } = getState().menu;
      // const { actionUrl } = getState().common.inputData; // currentUrl + '/' + sysSeq +
      const { csLogGridParams } = getState().common;
      const { sysSeq } = getState().common.inputData;
      return this.dataService
        .getGrid('/' + logUrl, csLogGridParams)
        .toPromise()
        .then(
          (data: any) => {
            dispatch(this.loadedLogGrid(data.corrdata));
            //dispatch(this.setLoadVisible(false));
          },
          (err: HttpErrorResponse) => {
            //dispatch(this.setLoadVisible(false));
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

  loadedLogGrid(gridData) {
    return { type: ActionTypeConst.LOADED_LOG, payload: gridData };
  }

  /*======================= LOG END ==========================================*/

  syncData() {
    return { type: ActionTypeConst.SYNC_DATA, payload: true };
  }

  isActionError(val: boolean) {
    return { type: ActionTypeConst.IS_ACTION_ERROR, payload: val };
  }

  isNewRecord(val: boolean) {
    return { type: ActionTypeConst.IS_NEW_RECORD, payload: val };
  }

  isUnlimited(val: boolean) {
    return { type: ActionTypeConst.IS_UNLMTD, payload: val };
  }

  showGrid() {
    return { type: ActionTypeConst.SHOW_GRID, payload: true };
  }

  showDetail() {
    return { type: ActionTypeConst.SHOW_GRID, payload: false };
  }

  showLookup() {
    //commentRemoved(ActionTypeConst.SHOW_LOOKUP);

    return { type: ActionTypeConst.SHOW_LOOKUP, payload: true };
  }

  showLookupCond() {
    //commentRemoved(ActionTypeConst.SHOW_LOOKUP_COND);

    return { type: ActionTypeConst.SHOW_LOOKUP_COND, payload: true };
  }

  hideLookup() {
    return { type: ActionTypeConst.SHOW_LOOKUP, payload: false };
  }

  showlookupApprovedExceptions() {
    return { type: ActionTypeConst.SHOW_LOOKUP_APPR_EXPT, payload: true };
  }
  hidelookupApprovedExceptions() {
    return { type: ActionTypeConst.SHOW_LOOKUP_APPR_EXPT, payload: false };
  }

  showlookupReservedLimitLookup() {
    return {
      type: ActionTypeConst.SHOW_LOOKUP_RESERVEDLIMITLOOKUP,
      payload: true
    };
  }
  hidelookupReservedLimitLookup() {
    return {
      type: ActionTypeConst.SHOW_LOOKUP_RESERVEDLIMITLOOKUP,
      payload: false
    };
  }

  showlookupApprLmtExcsViol() {
    return {
      type: ActionTypeConst.SHOW_LOOKUP_APPR_LMT_EXCS_VIOL,
      payload: true
    };
  }
  hidelookupApprLmtExcsViol() {
    return {
      type: ActionTypeConst.SHOW_LOOKUP_APPR_LMT_EXCS_VIOL,
      payload: false
    };
  }

  hideLookupCond() {
    return { type: ActionTypeConst.SHOW_LOOKUP_COND, payload: false };
  }

  clearLookup() {
    return (dispatch, getState) => {
      dispatch(this.resetlookupResultSet());
    };
  }

  resetlookupResultSet() {
    ////commentRemoved
    return { type: ActionTypeConst.RESET_LOOKUP_RES, payload: {} };
  }

  showLookupRes() {
    return { type: ActionTypeConst.SHOW_LOOKUP_RES, payload: true };
  }
  hideLookupRes() {
    return { type: ActionTypeConst.SHOW_LOOKUP_RES, payload: false };
  }

  showLookupVoA() {
    return { type: ActionTypeConst.SHOW_LOOKUP_VOF, payload: true };
  }
  hideLookupVoA() {
    return { type: ActionTypeConst.SHOW_LOOKUP_VOF, payload: false };
  }

  showLookupCom() {
    return { type: ActionTypeConst.SHOW_LOOKUP_COM, payload: true };
  }
  hideLookupCom() {
    return { type: ActionTypeConst.SHOW_LOOKUP_COM, payload: false };
  }

  showLookupDrillDown() {
    //commentRemoved(ActionTypeConst.SHOW_LOOKUP_COND);

    return { type: ActionTypeConst.SHOW_LOOKUP_DRILLDOWN, payload: true };
  }

  hideLookupDrillDown() {
    return { type: ActionTypeConst.SHOW_LOOKUP_DRILLDOWN, payload: false };
  }

  // showLookupReser() {
  //   return { type: ActionTypeConst.SHOW_LOOKUP_COM, payload: true };
  // }
  // hideLookupCom() {
  //   return { type: ActionTypeConst.SHOW_LOOKUP_COM, payload: false };
  // }

  setInputData(_key: any, _value: any) {
    return {
      type: ActionTypeConst.SET_INPUT_DATA,
      payload: { key: _key, value: _value }
    };
  }
  //Acordian Item
  emitAccordianItem(_key: any, _value: any) {
    return {
      type: ActionTypeConst.SET_ACCORDIAN_ITEM,
      payload: { key: _key, value: _value }
    };
  }
  emitAccordianItemArr(_key: any, _value: any) {
    return {
      type: ActionTypeConst.SET_ACCORDIAN_ITEM_ARR,
      payload: { key: _key, value: _value }
    };
  }

  incrementLevel() {
    return {
      type: ActionTypeConst.SET_ACCORDIAN_INCREMENT_LEVEL
    };
  }
  decrementLevel() {
    return {
      type: ActionTypeConst.SET_ACCORDIAN_DECREMENT_LEVEL
    };
  }

  //Acordian Item

  setUserPreferences(_key: any, _value: any) {
    return {
      type: ActionTypeConst.SET_USER_PREFERENCES,
      payload: { key: _key, value: _value }
    };
  }

  resetGridParams() {
    return { type: ActionTypeConst.SET_GRID_PARAMS, payload: '' };
  }

  refreshGrid() {
    return (dispatch, getState) => {
      return dispatch(this.getGrid());
    };
  }

  loadGrid(_params: any) {
    // debugger;
    return (dispatch, getState) => {
      dispatch(this.resetTimer());
      dispatch({ type: ActionTypeConst.SET_GRID_PARAMS, payload: _params });
      return dispatch(this.getGrid());
    };
  }

  getAll() {
    return (dispatch, getState) => {
      const { currentUrl } = getState().menu;
      // const { actionUrl } = getState().common.inputData;
      const { csGridParams } = getState().common;

      return this.dataService
        .getAll(currentUrl, csGridParams)
        .toPromise()
        .then(
          (data: any) => {
            dispatch(this.loadedGrid(data.corrdata));
            //dispatch(this.setLoadVisible(false));
          },
          (err: HttpErrorResponse) => {
            //dispatch(this.setLoadVisible(false));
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

  getGrid() {
    return (dispatch, getState) => {
      const { currentUrl } = getState().menu;
      // const { actionUrl } = getState().common.inputData;
      const { csGridParams } = getState().common;

      return this.dataService
        .getGrid(currentUrl, csGridParams)
        .toPromise()
        .then(
          (data: any) => {
            dispatch(this.loadedGrid(data.corrdata));
            //dispatch(this.setLoadVisible(false));
          },
          (err: HttpErrorResponse) => {
            //dispatch(this.setLoadVisible(false));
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

  getDistributionsWithDeal(sysSeq, dealType) {
    return (dispatch, getState) => {
      let { csGridParams, csDetailData } = getState().common;
      let prntSysSeq = -1;
      csGridParams['lookupArgs'] = { dealType: dealType };
      // debugger;
      if (dealType.includes('A')) {
        // debugger;
        prntSysSeq =
          csDetailData[0].trxType == 'TA'
            ? csDetailData[0].parentTrxSysSeq
            : csDetailData[0].parentPbSysSeq;
        csGridParams['lookupArgs'] = {
          dealType: dealType,
          prntSysSeq: prntSysSeq
        };
      }

      csGridParams['dealSysSeq'] = sysSeq;
      return this.dataService
        .getGrid('/distribution/distlookuponparent', csGridParams)
        .toPromise()
        .then(
          (data: any) => {
            dispatch(this.loadedParentLookupGrid(data.corrdata.content));

            let length = data.corrdata.content.length;
            if (length > 0) {
              let item = data.corrdata.content[0];
              // debugger;
              dispatch(this.setInputData('newWindowSysSeq', item.sysSeq));
              dispatch(
                this.setInputData(
                  'newWindowActionUrl',
                  item.amdMode == undefined
                    ? '/distribution'
                    : '/distributionamendment'
                )
              );
              dispatch(
                this.setInputData(
                  'isAmendment',
                  item.amdMode == undefined ? false : true
                )
              );
              dispatch(this.setInputData('gActionDsDist', []));
              let sysSeq;
              switch (dealType) {
                case 'T':
                  sysSeq = item.trxSysSeq;
                  break;
                case 'TA':
                  sysSeq = item.trxSysSeq;
                  if (sysSeq) {
                  } else {
                    sysSeq = item.trxAmdSysSeq;
                  }
                  break;
                case 'PB':
                  sysSeq = item.trxPbSysSeq;
                  break;
                case 'PBA':
                  sysSeq = item.trxPbSysSeq;
                  if (sysSeq) {
                  } else {
                    sysSeq = item.trxPbAmdSysSeq;
                  }
                  break;
              }
              dispatch(this.errormsg('distLookupGridLoaded,' + sysSeq));
              dispatch(this.setInputData('hideActionList', true));
              // dispatch(this.getDetail());
            } else {
              dispatch(this.setLoadVisibleTemp(false));
              dispatch(this.setInputData('hideDetail', true));
              dispatch(this.errormsg('distLookupGridLoaded'));
            }
          },
          (err: HttpErrorResponse) => {
            console.log(err, '');
          }
        );
    };
  }

  getAmendmentLookupGrid(sysSeq, parentLookupGridUrl, dealType) {
    return (dispatch, getState) => {
      let { csGridParams } = getState().common;
      csGridParams['lookupArgs'] = {};
      csGridParams['dealSysSeq'] = sysSeq;
      return this.dataService
        .getGrid(parentLookupGridUrl, csGridParams)
        .toPromise()
        .then((data: any) => {
          dispatch(this.loadedParentLookupGrid(data.corrdata.content));
          let length = data.corrdata.content.length;
          if (length > 0) {
            let item = data.corrdata.content[0];

            if (dealType == 'DA') {
              dispatch(
                this.setInputData('newWindowActionUrl', '/distributionamend')
              );
            } else if (dealType == 'PBA') {
              dispatch(
                this.setInputData('newWindowActionUrl', '/partboughtammendment')
              );
            } else if (dealType == 'TA') {
              dispatch(
                this.setInputData('newWindowActionUrl', '/transactionamendment')
              );
            }
            dispatch(this.setInputData('CurrentRoute', ''));
            dispatch(this.setInputData('newWindowSysSeq', item.sysSeq));
            dispatch(this.errormsg('amendmentLookupGridLoaded,' + item.sysSeq));
          } else {
            dispatch(this.setLoadVisibleTemp(false));
            dispatch(this.setInputData('hideDetail', true));
            dispatch(this.errormsg('amendmentLookupGridLoaded'));
            return;
          }
        });
    };
  }

  getParentLookupGrid(
    sysSeq,
    parentLookupGridUrl,
    isDetached,
    dealType,
    prntSysSeq?
  ) {
    return (dispatch, getState) => {
      // const { parentLookupGridUrl,isDetached } = getState().common.inputData;
      let { csGridParams } = getState().common;
      csGridParams['lookupArgs'] = {
        isDetached: isDetached,
        parentSysSeq: prntSysSeq
      };
      csGridParams['dealSysSeq'] = sysSeq;
      return this.dataService
        .getGrid(parentLookupGridUrl, csGridParams)
        .toPromise()
        .then(
          (data: any) => {
            // debugger;
            dispatch(this.loadedParentLookupGrid(data.corrdata.content));

            let length = data.corrdata.content.length;
            if (length > 0) {
              let item = data.corrdata.content[0];
              dispatch(this.setInputData('newWindowSysSeq', item.sysSeq));
              let url = '';
              switch (item.trxType) {
                case 'T':
                  url = '/transaction';
                  dispatch(this.setInputData('isAmendment', false));
                  break;
                case 'TA':
                  url = '/transactionamendment';
                  dispatch(this.setInputData('isAmendment', true));
                  break;
                case 'D':
                  url = '/distribution';
                  break;
                case 'PB':
                  url = '/partbought';
                  dispatch(this.setInputData('isAmendment', false));
                  break;
                case 'PBA':
                  url = '/partboughtammendment';
                  dispatch(this.setInputData('isAmendment', true));
                  break;
              }

              dispatch(this.setInputData('newWindowActionUrl', url));
              if (item.trxType === 'T') {
                dispatch(this.setInputData('CurrentRoute', ''));
                dispatch(
                  this.setInputData(
                    'newWindowGuaranterUrl',
                    '/transaction/' + item.sysSeq + '/guarantor'
                  )
                );
              } else if (item.trxType === 'TA') {
                dispatch(this.setInputData('CurrentRoute', ''));
                dispatch(
                  this.setInputData(
                    'newWindowGuaranterUrl',
                    '/transactionamendment/' + item.sysSeq + '/guarantor'
                  )
                );
              } else if (item.trxType === 'PB') {
                dispatch(this.setInputData('hideInsertComment', true));
                dispatch(this.setInputData('gActionDsPb', []));
                dispatch(
                  this.setInputData('pbDetailLookupSysSeq', item.sysSeq)
                );
              }

              dispatch(this.errormsg('parentLookupGridLoaded,' + item.sysSeq));
              // dispatch(this.setLoadVisibleTemp(false));
              // dispatch(this.getDetail());
            } else {
              dispatch(this.setLoadVisibleTemp(false));
              dispatch(this.setInputData('hideDetail', true));
              dispatch(this.errormsg('parentLookupGridLoaded'));
            }

            //dispatch(this.setLoadVisible(false));
          },
          (err: HttpErrorResponse) => {
            dispatch(this.setLoadVisibleTemp(false));
            //dispatch(this.setLoadVisible(false));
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

  // setSubmitStatus(msg) {
  //   return { type: ActionTypeConst.SET_SUBMIT_STATUS, payload: msg };
  // }

  getDetail(args?) {
    return (dispatch, getState) => {
      //dispatch(this.setLoadVisible(true));
      dispatch(this.setLoadVisibleTemp(true));
      dispatch(this.resetTimer());
      let actionUrl;
      let sysSeq;

      const newWindowActionUrl = getState().common.inputData.newWindowActionUrl;
      const newWindowSysSeq = getState().common.inputData.newWindowSysSeq;

      if (newWindowSysSeq && newWindowActionUrl) {
        actionUrl = getState().common.inputData.newWindowActionUrl;
        sysSeq = getState().common.inputData.newWindowSysSeq;
      } else {
        actionUrl = getState().common.inputData.actionUrl;
        sysSeq = getState().common.inputData.sysSeq;
      }

      if (sysSeq === 0) {
        return;
      }
      if (typeof args === typeof 'hello') {
        actionUrl = args;
      }

      return this.dataService.getDetail(actionUrl, sysSeq).subscribe(
        (data: any) => {
          dispatch(this.isUnlimited(false));
          // debugger;
          if (args && args.sampleFn) {
            args.sampleFn(data.corrdata.isUnlmtd, dispatch, this.isUnlimited);
          }

          this.setInputData('newWindowActionUrl', '');
          this.setInputData('newWindowSysSeq', '');

          if (!(newWindowSysSeq && newWindowActionUrl)) {
            dispatch(this.resetLoadedDetail());
          }
          dispatch(this.loadedDetail(data.corrdata));
          //  debugger;
          // if (
          //   newWindowSysSeq != '' &&
          //   newWindowSysSeq != undefined &&
          //   newWindowActionUrl != undefined &&
          //   newWindowActionUrl != ''
          // ) {
          //   dispatch(this.loadParentData(data.corrdata));
          //   this.setInputData('newWindowActionUrl', '');
          //   this.setInputData('newWindowSysSeq', '');
          // } else {
          //   dispatch(this.loadedDetail(data.corrdata));
          // }

          dispatch(this.setOperationDealData(data.corrdata));
          ////commentRemoved
          dispatch(this.errormsg('NULL'));
          //    debugger;
          dispatch(this.setLoadVisibleTemp(false));
          //dispatch(this.setLoadVisible(false));
        },
        (err: HttpErrorResponse) => {
          //dispatch(this.setLoadVisible(false));
          dispatch(this.setLoadVisibleTemp(false));
          if (err.error instanceof Error) {
            ////commentRemoved
          } else {
            if (err.status === 401) {
              dispatch(this.unauthorizedAccess());
            }
            // if (parentUrl === '')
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

  // This is only if we ever want to seperate getDetail of transaction.
  // do not uncomment
  // getTransDetail(args?) {
  //   return (dispatch, getState) => {
  //     dispatch(this.resetTimer());
  //     const { actionUrl, sysSeq } = getState().common.inputData;

  //     if (sysSeq === 0) {
  //       return;
  //     }

  //     return this.dataService.getDetail(actionUrl, sysSeq).subscribe(
  //       (data: any) => {
  //         dispatch(this.isUnlimited(false));

  //         if (args && args.sampleFn) {
  //           args.sampleFn(data.corrdata.isUnlmtd, dispatch, this.isUnlimited);
  //         }

  //          dispatch(this.transactionActions.getDealExposureGrid(OperationCommonEnums.TRANSACTION, data.corrdata.sysSeq));

  //         dispatch(this.loadedDetail(data.corrdata));
  //         //dispatch(this.setLoadVisible(false));

  //       },
  //       (err: HttpErrorResponse) => {
  //         //dispatch(this.setLoadVisible(false));
  //         if (err.error instanceof Error) {
  //           ////commentRemoved
  //         } else {
  //           if (err.status === 401) {
  //             dispatch(this.unauthorizedAccess());
  //           }
  //           // if (parentUrl === '')
  //           dispatch(
  //             this.errormsg(
  //               err.error.apierror !== undefined
  //                 ? err.error.apierror.message
  //                 : err.error.message
  //             )
  //           );
  //           notify(
  //             err.error.apierror !== undefined
  //               ? err.error.apierror.message
  //               : err.error.message
  //           );
  //         }
  //       }
  //     );
  //   };
  // }

  // forUnlimited(val, dispatch) {
  //   if (val === 1 || val === 0) {
  //     if (val === 1) {
  //       dispatch(this.isUnlimited(true));
  //     }
  //     if (val === 0) {
  //       dispatch(this.isUnlimited(false));
  //     }
  //   } else {
  //     dispatch(this.isUnlimited(false));
  //   }
  // }

  setAmendEffectiveDetail(data) {
    // debugger;
    return { type: ActionTypeConst.AMNDT_EFFECT_DETAIL, payload: data };
  }

  getAmendEffectiveDetail(actionUrl: string, sysSeq: any) {
    // debugger;
    return (dispatch, getState) => {
      return this.dataService
        .getDetail(actionUrl, sysSeq)
        .subscribe((data: any) => {
          return dispatch(this.setAmendEffectiveDetail(data.corrdata));
        });
    };
  }

  getChildDetail(childUrl: string, childSysSeq: number) {
    // tslint:disable-next-line: no-shadowed-variable
    return (dispatch, getState) => {
      const { actionUrl, sysSeq } = getState().common.inputData;

      if (sysSeq === 0) {
        return;
      }

      //dispatch(this.setLoadVisible(true));
      return this.dataService
        .getChildDetail(actionUrl, sysSeq, childUrl, childSysSeq)
        .subscribe(
          (data: any) => {
            dispatch(this.loadedChildDetail(data.corrdata));
            //dispatch(this.setLoadVisible(false));
          },
          (err: HttpErrorResponse) => {
            //dispatch(this.setLoadVisible(false));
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

  associateRecord(plistUrl: string, id: number) {
    //debugger;
    // tslint:disable-next-line: no-shadowed-variable
    return (dispatch, getState) => {
      // debugger;
      dispatch(this.resetTimer());
      const { currentUrl } = getState().menu;
      const { sysSeq, listUrl } = getState().common.inputData;

      //commentRemoved(currentUrl, sysSeq, listUrl, id, 'urls');
      return this.dataService
        .associateData(currentUrl, sysSeq, listUrl, id)
        .subscribe(
          (data: any) => {
            // dispatch(this.associatedRecord(data.corrdata));
            ////commentRemoved
            notify(data.msg, 'success', 3000);
            // dispatch(this.addedRecord(data.corrdata));
            dispatch(this.errormsg(data.msg));
            dispatch(this.getList(listUrl));
            //dispatch(this.setLoadVisible(false));
          },
          (err: HttpErrorResponse) => {
            //dispatch(this.setLoadVisible(false));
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

  specificDisassociateRecord(listUrl: string, id: number) {
    // tslint:disable-next-line: no-shadowed-variable
    return (dispatch, getState) => {
      dispatch(this.resetTimer());
      const { currentUrl } = getState().menu;
      const { sysSeq } = getState().common.inputData;
      return this.dataService
        .specificDisassociateData(currentUrl, sysSeq, listUrl, id)
        .subscribe(
          (data: any) => {
            notify(data.msg, 'success', 3000);
            dispatch(this.errormsg(data.msg));
            dispatch(this.getList(listUrl));
            //dispatch(this.setLoadVisible(false));
          },
          (err: HttpErrorResponse) => {
            //dispatch(this.setLoadVisible(false));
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

  dissociateRecord(listUrl: string, id: number) {
    // tslint:disable-next-line: no-shadowed-variable
    return (dispatch, getState) => {
      dispatch(this.resetTimer());
      const { currentUrl } = getState().menu;
      const { sysSeq } = getState().common.inputData;
      return this.dataService
        .dissociateData(currentUrl, sysSeq, listUrl, id)
        .subscribe(
          (data: any) => {
            // dispatch(this.dissociatedRecord(data.corrdata));
            notify(data.msg, 'success', 3000);
            // dispatch(this.addedRecord(data.corrdata));
            dispatch(this.errormsg(data.msg));
            dispatch(this.getList(listUrl));
            //dispatch(this.setLoadVisible(false));
          },
          (err: HttpErrorResponse) => {
            //dispatch(this.setLoadVisible(false));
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

  submitRecord(record: any, args?) {
    ////commentRemoved>> Common');
    return (dispatch, getState) => {
      dispatch(this.resetTimer());
      dispatch(this.setLoadVisibleTemp(true));
      const { actionUrl, sysSeq, versionNo } = getState().common.inputData;
      return this.dataService.submitData(actionUrl, record).subscribe(
        (data: any) => {
          notify(data.msg, 'success', 3000);
          // notify('Verify successfully', 'success', 3000);
          /*If Server does NOT send data with add request then use below line*/
          // dispatch(this.getDetail(args));
          dispatch(this.setLoadVisibleTemp(false));
          //  dispatch(this.addedRecord(data.corrdata));
          dispatch(this.errormsg(data.msg));
          //dispatch(this.setLoadVisible(false));
          /*If Server sends data with add request then use below line*/
          // dispatch(this.verifiedRecord(data.corrdata))
        },
        (err: HttpErrorResponse) => {
          dispatch(this.setLoadVisibleTemp(false));
          //dispatch(this.setLoadVisible(false));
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
  permitRecord(record: any, args?) {
    ////commentRemoved>> Common');
    return (dispatch, getState) => {
      dispatch(this.resetTimer());
      dispatch(this.setLoadVisibleTemp(true));
      const { actionUrl, sysSeq, versionNo } = getState().common.inputData;
      return this.dataService.permitData(actionUrl, record).subscribe(
        (data: any) => {
          notify(data.msg, 'success', 3000);
          // notify('Verify successfully', 'success', 3000);
          /*If Server does NOT send data with add request then use below line*/

          dispatch(this.getDetail(args));
          dispatch(this.setLoadVisibleTemp(false));
          //  dispatch(this.addedRecord(data.corrdata));
          //dispatch(this.setLoadVisible(false));
          /*If Server sends data with add request then use below line*/
          // dispatch(this.verifiedRecord(data.corrdata))

          // if (record.longData.secStatus != 650) {
          //   dispatch(this.errormsg('First ' + data.msg));
          // } else {
          //   dispatch(this.errormsg(data.msg));
          // }
          dispatch(this.errormsg(data.msg));
        },
        (err: HttpErrorResponse) => {
          dispatch(this.setLoadVisibleTemp(false));
          //dispatch(this.setLoadVisible(false));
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

  declineDealRecord(record: any, args?) {
    ////commentRemoved>> Common');
    return (dispatch, getState) => {
      dispatch(this.resetTimer());
      dispatch(this.setLoadVisibleTemp(true));
      const { actionUrl, sysSeq, versionNo } = getState().common.inputData;
      return this.dataService.declineDealData(actionUrl, record).subscribe(
        (data: any) => {
          notify(data.msg, 'success', 3000);
          // notify('Verify successfully', 'success', 3000);
          /*If Server does NOT send data with add request then use below line*/
          // dispatch(this.getDetail(args));
          //   dispatch(this.addedRecord(data.corrdata));
          //dispatch(this.setLoadVisible(false));
          dispatch(this.setLoadVisibleTemp(false));
          /*If Server sends data with add request then use below line*/
          // dispatch(this.verifiedRecord(data.corrdata))

          // if (record.longData.secStatus != 650) {
          //   dispatch(this.errormsg('First ' + data.msg));
          // } else {
          dispatch(this.errormsg(data.msg));
          // }
        },
        (err: HttpErrorResponse) => {
          dispatch(this.setLoadVisibleTemp(false));
          //dispatch(this.setLoadVisible(false));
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

  declineRecord(record: any, args?) {
    ////commentRemoved>> Common');
    return (dispatch, getState) => {
      dispatch(this.resetTimer());
      dispatch(this.setLoadVisibleTemp(true));
      const { actionUrl, sysSeq, versionNo } = getState().common.inputData;
      return this.dataService.declineData(actionUrl, record).subscribe(
        (data: any) => {
          notify(data.msg, 'success', 3000);
          // notify('Verify successfully', 'success', 3000);
          /*If Server does NOT send data with add request then use below line*/
          // dispatch(this.getDetail(args));
          if (record.longData.secStatus !== 650) dispatch(this.getDetail(args));
          // dispatch(this.addedRecord(data.corrdata));
          //dispatch(this.setLoadVisible(false));
          dispatch(this.setLoadVisibleTemp(false));
          /*If Server sends data with add request then use below line*/
          // dispatch(this.verifiedRecord(data.corrdata))

          if (record.longData.secStatus != 650) {
            dispatch(this.errormsg('First ' + data.msg));
          } else {
            dispatch(this.errormsg(data.msg));
          }
        },
        (err: HttpErrorResponse) => {
          //dispatch(this.setLoadVisible(false));
          dispatch(this.setLoadVisibleTemp(false));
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

  // this method is for deleting violations and declining the deal
  declineAndDeleteViolations(record: any, violationSysSeq: any, args?) {
    return (dispatch, getState) => {
      dispatch(this.resetTimer());
      dispatch(this.setLoadVisibleTemp(true));
      const { actionUrl } = getState().common.inputData;
      return this.dataService
        .declineAndDeleteViolations(actionUrl, record, violationSysSeq)
        .subscribe(
          (data: any) => {
            notify(data.msg, 'success', 3000);
            if (record.longData.secStatus !== 650)
              dispatch(this.getDetail(args));
            dispatch(this.setLoadVisibleTemp(false));
            if (record.longData.secStatus != 650) {
              dispatch(this.errormsg('First ' + data.msg));
            } else {
              dispatch(this.errormsg(data.msg));
            }
          },
          (err: HttpErrorResponse) => {
            dispatch(this.setLoadVisibleTemp(false));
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

  reboundRecord(record: any, args?) {
    return (dispatch, getState) => {
      dispatch(this.resetTimer());
      dispatch(this.setLoadVisibleTemp(true));
      const { actionUrl, sysSeq, versionNo } = getState().common.inputData;
      return this.dataService.reboundData(actionUrl, record).subscribe(
        (data: any) => {
          notify(data.msg, 'success', 3000);
          // notify('Verify successfully', 'success', 3000);
          /*If Server does NOT send data with add request then use below line*/
          // dispatch(this.getDetail(args));
          // dispatch(this.addedRecord(data.corrdata));
          dispatch(this.errormsg(data.msg));
          //dispatch(this.setLoadVisible(false));
          dispatch(this.setLoadVisibleTemp(false));
          /*If Server sends data with add request then use below line*/
          // dispatch(this.verifiedRecord(data.corrdata))
        },
        (err: HttpErrorResponse) => {
          dispatch(this.setLoadVisibleTemp(false));
          //dispatch(this.setLoadVisible(false));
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
  approveRecord(record: any, args?) {
    return (dispatch, getState) => {
      dispatch(this.setlimitExceptionWindow(null));
      dispatch(this.setReservedLimitWindow(null));

      dispatch(this.resetTimer());
      dispatch(this.setLoadVisibleTemp(true));
      const {
        actionUrl,
        sysSeq,
        versionNo,
        statusDescr
      } = getState().common.inputData;

      const isBidDeal = getState().common.inputData.isBid;

      return this.dataService.approveData(actionUrl, record).subscribe(
        (data: any) => {
          dispatch(this.setLoadVisibleTemp(false));

          const validityData = {
            sysSeq: sysSeq,
            appValDate: new Date(),
            versionNo: record.intData.versionNo,
            statusDescr: record.statusDescr
          };

          if (data.msg.includes('successfully')) {
            notify(data.msg, 'success', 3000);
            if (record.longData.secStatus !== 640) {
              console.log(data.msg, data, 'APPROVED');
              dispatch(this.getDetail(args));
            }
            if (isBidDeal === 0 && actionUrl !== '/distribution') {
              dispatch(this.updateValidityDate(validityData));
            }
            // dispatch(this.addedRecord(data.corrdata));
          } else if (data.msg.includes('exception')) {
            //  debugger
            dispatch(this.setOperationActionType('Approve'));
            dispatch(this.setlimitExceptionWindow(data));
          } else if (data.msg.includes('Reservations')) {
            dispatch(this.setOperationActionType('Approve'));
            dispatch(this.setReservedLimitWindow(data));
          }
          dispatch(this.setIsSucessValidityOfApprDate(false));
          dispatch(this.errormsg(data.msg));
          return; //dispatch(this.setLoadVisible(false));
        },
        (err: HttpErrorResponse) => {
          //dispatch(this.setLoadVisible(false));
          dispatch(this.setLoadVisibleTemp(false));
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

  // this method opens grid when no violations occur
  showGridWindow() {
    return (dispatch, getState) => {
      const moduleUrl = getState().menu.currentModule;
      const currentObjectUrl = getState().menu.currentUrl;
      this.router.navigate(
        [AppLinks.BASE_APP_URL + moduleUrl + currentObjectUrl],
        { skipLocationChange: false }
      );
    };
  }

  setlimitExceptionWindow(data) {
    return { type: ActionTypeConst.EXCEPTION_WINDOW, payload: data };
  }

  executeManualProcees(params, args?) {
    return (dispatch, getState) => {
      dispatch(this.resetTimer());
      dispatch(this.setLoadVisibleTemp(true));
      const { actionUrl, sysSeq, versionNo } = getState().common.inputData;
      return this.dataService
        .postWithOnlyParams(actionUrl + GridEnums.EXECUTEPROCESS, params)
        .subscribe(
          (data: any) => {
            notify(data.msg, 'success', 3000);

            dispatch(this.errormsg(data.msg));
            // notify('Verify successfully', 'success', 3000);
            /*If Server does NOT send data with add request then use below line*/
            // dispatch(this.getDetail(args));
            // dispatch(this.addedRecord(data.corrdata));
            dispatch(this.errormsg(data.msg));
            //dispatch(this.setLoadVisible(false));
            this.refreshGrid();

            dispatch(this.setLoadVisibleTemp(false));
            /*If Server sends data with add request then use below line*/
            // dispatch(this.verifiedRecord(data.corrdata))
          },
          (err: HttpErrorResponse) => {
            dispatch(this.setLoadVisibleTemp(false));
            //dispatch(this.setLoadVisible(false));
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

  stopManualProcees(params, args?) {
    return (dispatch, getState) => {
      dispatch(this.resetTimer());
      dispatch(this.setLoadVisibleTemp(true));
      const { actionUrl, sysSeq, versionNo } = getState().common.inputData;
      return this.dataService
        .postWithOnlyParams(actionUrl + GridEnums.STOPPROCESS, params)
        .subscribe(
          (data: any) => {
            notify(data.msg, 'success', 3000);

            dispatch(this.errormsg(data.msg));
            // notify('Verify successfully', 'success', 3000);
            /*If Server does NOT send data with add request then use below line*/
            // dispatch(this.getDetail(args));
            // dispatch(this.addedRecord(data.corrdata));
            dispatch(this.errormsg(data.msg));
            //dispatch(this.setLoadVisible(false));
            dispatch(this.setLoadVisibleTemp(false));
            this.refreshGrid();

            /*If Server sends data with add request then use below line*/
            // dispatch(this.verifiedRecord(data.corrdata))
          },
          (err: HttpErrorResponse) => {
            dispatch(this.setLoadVisibleTemp(false));
            //dispatch(this.setLoadVisible(false));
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

  bookRecord(record: any, args?) {
    return (dispatch, getState) => {
      dispatch(this.resetTimer());
      dispatch(this.setLoadVisibleTemp(true));
      const { actionUrl, sysSeq, versionNo } = getState().common.inputData;
      return this.dataService.bookData(actionUrl, record).subscribe(
        (data: any) => {
          notify(data.msg, 'success', 3000);

          dispatch(this.errormsg(data.msg));
          // notify('Verify successfully', 'success', 3000);
          /*If Server does NOT send data with add request then use below line*/
          // dispatch(this.getDetail(args));
          // dispatch(this.addedRecord(data.corrdata));
          dispatch(this.errormsg(data.msg));
          //dispatch(this.setLoadVisible(false));
          dispatch(this.setLoadVisibleTemp(false));
          /*If Server sends data with add request then use below line*/
          // dispatch(this.verifiedRecord(data.corrdata))
        },
        (err: HttpErrorResponse) => {
          dispatch(this.setLoadVisibleTemp(false));
          //dispatch(this.setLoadVisible(false));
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

  cancelRecord(record: any, args?) {
    return (dispatch, getState) => {
      dispatch(this.resetTimer());
      dispatch(this.setLoadVisibleTemp(true));
      const { actionUrl, sysSeq, versionNo } = getState().common.inputData;
      return this.dataService.cancelData(actionUrl, record).subscribe(
        (data: any) => {
          notify(data.msg, 'success', 3000);

          // notify('Verify successfully', 'success', 3000);
          /*If Server does NOT send data with add request then use below line*/
          // dispatch(this.getDetail(args));
          //  dispatch(this.addedRecord(data.corrdata));
          dispatch(this.errormsg(data.msg));
          //dispatch(this.setLoadVisible(false));
          dispatch(this.setLoadVisibleTemp(false));
          /*If Server sends data with add request then use below line*/
          // dispatch(this.verifiedRecord(data.corrdata))
        },
        (err: HttpErrorResponse) => {
          dispatch(this.setLoadVisibleTemp(false));
          //dispatch(this.setLoadVisible(false));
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

  pullBackRecord(record: any, args?) {
    return (dispatch, getState) => {
      dispatch(this.resetTimer());
      dispatch(this.setLoadVisibleTemp(true));
      const { actionUrl, sysSeq, versionNo } = getState().common.inputData;
      return this.dataService.pullbackData(actionUrl, record).subscribe(
        (data: any) => {
          notify(data.msg, 'success', 3000);
          dispatch(this.errormsg(data.msg));
          // notify('Verify successfully', 'success', 3000);
          /*If Server does NOT send data with add request then use below line*/
          // dispatch(this.getDetail(args));
          //   dispatch(this.addedRecord(data.corrdata));
          dispatch(this.errormsg(data.msg));
          //dispatch(this.setLoadVisible(false));
          dispatch(this.setLoadVisibleTemp(false));
          /*If Server sends data with add request then use below line*/
          // dispatch(this.verifiedRecord(data.corrdata))
        },
        (err: HttpErrorResponse) => {
          dispatch(this.setLoadVisibleTemp(false));
          //dispatch(this.setLoadVisible(false));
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

  maturedRecord(record: any, args?) {
    return (dispatch, getState) => {
      dispatch(this.resetTimer());
      dispatch(this.setLoadVisibleTemp(true));
      const { actionUrl, sysSeq, versionNo } = getState().common.inputData;
      return this.dataService.maturedData(actionUrl, record).subscribe(
        (data: any) => {
          notify(data.msg, 'success', 3000);
          dispatch(this.errormsg(data.msg));
          // notify('Verify successfully', 'success', 3000);
          /*If Server does NOT send data with add request then use below line*/
          // dispatch(this.getDetail(args));
          //  dispatch(this.addedRecord(data.corrdata));
          dispatch(this.errormsg(data.msg));
          //dispatch(this.setLoadVisible(false));
          dispatch(this.setLoadVisibleTemp(false));
          /*If Server sends data with add request then use below line*/
          // dispatch(this.verifiedRecord(data.corrdata))
        },
        (err: HttpErrorResponse) => {
          dispatch(this.setLoadVisibleTemp(false));
          //dispatch(this.setLoadVisible(false));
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

  addDlDistReqRecord(record: any, args?) {
    return (dispatch, getState) => {
      dispatch(this.resetTimer());
      dispatch(this.setLoadVisibleTemp(true));
      let url = '/dldistrequest';

      return this.dataService.addData(url, record).subscribe(
        (data: any) => {
          notify(data.msg, 'success', 3000);
          /*If Server does NOT send data with add request then use these lines*/
          dispatch(this.loadDlDistReqRecord(data.corrdata));
          dispatch(this.getDetail(args));
          //  dispatch(this.isNewRecord(false));
          /*If Server sends data with add request then use below line*/
          //   dispatch(this.addedRecord(data.corrdata));
          dispatch(this.errormsg(data.msg));
          //dispatch(this.setLoadVisible(false));
          dispatch(this.setLoadVisibleTemp(false));
        },
        (err: HttpErrorResponse) => {
          //  debugger;
          //   dispatch(this.setSubmitStatus('error'));
          //dispatch(this.setLoadVisible(false));
          dispatch(this.setLoadVisibleTemp(false));
          if (err.error instanceof Error) {
            dispatch(this.errormsg('Client-side error occured.'));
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
  pullbackDlDistReqRecord(record: any, args?) {
    return (dispatch, getState) => {
      dispatch(this.resetTimer());
      dispatch(this.setLoadVisibleTemp(true));
      // let actionUrl = getState().common.inputData.actionUrl;
      // actionUrl = actionUrl + '/pullbackdealdistrequest';
      let actionUrl = '/pullbackdealdistrequest';
      return this.dataService.dlDistRequestData(actionUrl, record).subscribe(
        (data: any) => {
          notify(data.msg, 'success', 3000);
          // notify('Verify successfully', 'success', 3000);
          /*If Server does NOT send data with add request then use below line*/
          dispatch(this.getDetail(args));
          // dispatch(this.addedRecord(data.corrdata));
          dispatch(this.errormsg(data.msg));
          //dispatch(this.setLoadVisible(false));
          dispatch(this.setLoadVisibleTemp(false));
          /*If Server sends data with add request then use below line*/
          // dispatch(this.verifiedRecord(data.corrdata))
        },
        (err: HttpErrorResponse) => {
          dispatch(this.setLoadVisibleTemp(false));
          //dispatch(this.setLoadVisible(false));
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
  releaseDlDistReqRecord(record: any, args?) {
    return (dispatch, getState) => {
      dispatch(this.resetTimer());
      dispatch(this.setLoadVisibleTemp(true));
      // let actionUrl = getState().common.inputData.actionUrl;
      // actionUrl = actionUrl + '/releasedealdistrequest';
      let actionUrl = '/releasedealdistrequest';
      return this.dataService.dlDistRequestData(actionUrl, record).subscribe(
        (data: any) => {
          notify(data.msg, 'success', 3000);
          // notify('Verify successfully', 'success', 3000);
          /*If Server does NOT send data with add request then use below line*/
          dispatch(this.getDetail(args));
          // dispatch(this.addedRecord(data.corrdata));
          dispatch(this.errormsg(data.msg));
          //dispatch(this.setLoadVisible(false));
          dispatch(this.setLoadVisibleTemp(false));
          /*If Server sends data with add request then use below line*/
          // dispatch(this.verifiedRecord(data.corrdata))
        },
        (err: HttpErrorResponse) => {
          dispatch(this.setLoadVisibleTemp(false));
          //dispatch(this.setLoadVisible(false));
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
  rejectDlDistReqRecord(record: any, args?) {
    return (dispatch, getState) => {
      dispatch(this.resetTimer());
      dispatch(this.setLoadVisibleTemp(true));
      // let actionUrl = getState().common.inputData.actionUrl;
      // actionUrl = actionUrl + '/rejectdealdistrequest';
      let actionUrl = '/rejectdealdistrequest';
      return this.dataService.dlDistRequestData(actionUrl, record).subscribe(
        (data: any) => {
          notify(data.msg, 'success', 3000);
          // notify('Verify successfully', 'success', 3000);
          /*If Server does NOT send data with add request then use below line*/
          dispatch(this.getDetail(args));
          // dispatch(this.addedRecord(data.corrdata));
          dispatch(this.errormsg(data.msg));
          //dispatch(this.setLoadVisible(false));
          dispatch(this.setLoadVisibleTemp(false));
          /*If Server sends data with add request then use below line*/
          // dispatch(this.verifiedRecord(data.corrdata))
        },
        (err: HttpErrorResponse) => {
          dispatch(this.setLoadVisibleTemp(false));
          //dispatch(this.setLoadVisible(false));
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
  addDealLockRecord(record: any, args?) {
    return (dispatch, getState) => {
      dispatch(this.resetTimer());
      // dispatch(this.setLoadVisibleTemp(true));
      // const { actionUrl } = getState().common.inputData;
      let url = '/deallock';
      return this.dataService.dealLockData(url, record).subscribe(
        (data: any) => {
          /*If Server does NOT send data with add request then use these lines*/
          if (record.lockId === DeallockConstant.EXPLICIT_LOCK) {
            notify(data.msg, 'success', 3000);
            dispatch(this.getDetail(args));
          }
          //  dispatch(this.isNewRecord(false));
          /*If Server sends data with add request then use below line*/
          //  dispatch(this.addedRecord(data.corrdata));
          dispatch(this.errormsg(data.msg));
          //dispatch(this.setLoadVisible(false));
          // dispatch(this.setLoadVisibleTemp(false));
        },
        (err: HttpErrorResponse) => {
          //  debugger;
          //   dispatch(this.setSubmitStatus('error'));
          dispatch(this.setLoadVisibleTemp(false));
          //dispatch(this.setLoadVisible(false));
          if (err.error instanceof Error) {
            dispatch(this.errormsg('Client-side error occured.'));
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
  addParentDealLockRecord(record: any, args?) {
    return (dispatch, getState) => {
      dispatch(this.resetTimer());
      // const { actionUrl } = getState().common.inputData;
      let url = '/deallock';
      return this.dataService.dealLockData(url, record).subscribe(
        (data: any) => {
          // notify(data.msg, 'success', 3000);
          /*If Server does NOT send data with add request then use these lines*/

          dispatch(this.errormsg(data.msg));
          //dispatch(this.setLoadVisible(false));
        },
        (err: HttpErrorResponse) => {
          //  debugger;
          //   dispatch(this.setSubmitStatus('error'));
          //dispatch(this.setLoadVisible(false));
          if (err.error instanceof Error) {
            dispatch(this.errormsg('Client-side error occured.'));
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
  releaseAutoAndParentLocks(args?) {
    return (dispatch, getState) => {
      dispatch(this.resetTimer());
      // const { actionUrl } = getState().common.inputData;
      let url = '/deallock/releasealllocks';
      return this.dataService.dealReleaseAllLocks(url).subscribe(
        (data: any) => {
          //  dispatch(this.addedRecord(data.corrdata));
          //  dispatch(this.errormsg(data.msg));
          //dispatch(this.setLoadVisible(false));
        },
        (err: HttpErrorResponse) => {
          //  debugger;
          //   dispatch(this.setSubmitStatus('error'));
          //dispatch(this.setLoadVisible(false));
          if (err.error instanceof Error) {
            dispatch(this.errormsg('Client-side error occured.'));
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
  releaseParentDealLock(sysSeq: any, args?) {
    return (dispatch, getState) => {
      dispatch(this.resetTimer());

      let actionurl = '/deallock/releaseparentlock/' + sysSeq;
      return this.dataService.dealReleaseParentLock(actionurl).subscribe(
        (data: any) => {
          // notify(data.msg, 'success', 3000);
          /*If Server does NOT send data with add request then use these lines*/
          //  dispatch(this.getDetail(args));
          // dispatch(this.isNewRecord(false));
          /*If Server sends data with add request then use below line*/
          //  dispatch(this.addedRecord(data.corrdata));
          //  dispatch(this.errormsg(data.msg));
          //dispatch(this.setLoadVisible(false));
        },
        (err: HttpErrorResponse) => {
          //  debugger;
          //   dispatch(this.setSubmitStatus('error'));
          //dispatch(this.setLoadVisible(false));
          if (err.error instanceof Error) {
            dispatch(this.errormsg('Client-side error occured.'));
            ////commentRemoved
          } else {
            if (err.status === 401) {
              dispatch(this.unauthorizedAccess());
            }

            dispatch(
              this.errormsg(
                err.error.apierror !== null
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
  releaseDealLock(record: any, args?) {
    return (dispatch, getState) => {
      dispatch(this.resetTimer());
      let actionUrl = getState().common.inputData.actionUrl;
      actionUrl = actionUrl + '/releaselock';
      return this.dataService.dealReleaseLockData(actionUrl, record).subscribe(
        (data: any) => {
          notify(data.msg, 'success', 3000);
          // notify('Verify successfully', 'success', 3000);
          /*If Server does NOT send data with add request then use below line*/
          dispatch(this.getDetail(args));
          // dispatch(this.addedRecord(data.corrdata));
          dispatch(this.errormsg(data.msg));
          //dispatch(this.setLoadVisible(false));
          /*If Server sends data with add request then use below line*/
          // dispatch(this.verifiedRecord(data.corrdata))
        },
        (err: HttpErrorResponse) => {
          //dispatch(this.setLoadVisible(false));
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
  reserveLimitRecord(record: any, args?) {
    return (dispatch, getState) => {
      dispatch(this.resetTimer());
      dispatch(this.setLoadVisibleTemp(true));
      dispatch(this.setlimitExceptionWindow(null));
      dispatch(this.setReservedLimitWindow(null));
      const { actionUrl, sysSeq, versionNo } = getState().common.inputData;

      return this.dataService.reserveData(actionUrl, record).subscribe(
        (data: any) => {
          dispatch(this.setLoadVisibleTemp(false));
          if (data.msg.includes('Reserved')) {
            dispatch(this.getDetail(args));
            //   dispatch(this.addedRecord(data.corrdata));
            notify(data.msg, 'success', 3000);
          } else if (data.msg.includes('exception')) {
            //debugger
            dispatch(this.setOperationActionType('Reserve'));
            dispatch(this.setlimitExceptionWindow(data));
          }

          dispatch(this.errormsg(data.msg));
          // else if (data.msg.includes('Reservations')) {
          //   dispatch(this.setOperationActionType('Reserve'));
          //   dispatch(this.setReservedLimitWindow(data));
          // }
        },
        (err: HttpErrorResponse) => {
          dispatch(this.setLoadVisibleTemp(false));
          //dispatch(this.setLoadVisible(false));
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

  reboundWithReserveRecord(record: any, args?) {
    // debugger;
    return (dispatch, getState) => {
      dispatch(this.resetTimer());
      dispatch(this.setLoadVisibleTemp(true));
      const { actionUrl, sysSeq, versionNo } = getState().common.inputData;
      return this.dataService
        .reboundwithreserveData(actionUrl, record)
        .subscribe(
          (data: any) => {
            dispatch(this.setLoadVisibleTemp(false));
            if (data.msg.includes('Rebounded and Reserved successfully.')) {
              dispatch(this.getDetail(args));
              //  dispatch(this.addedRecord(data.corrdata));
              notify(data.msg, 'success', 3000);
            } else if (data.msg.includes('exception')) {
              //debugger
              dispatch(this.setOperationActionType('ReboundWithReserveLimit'));
              dispatch(this.setlimitExceptionWindow(data));
            }

            dispatch(this.errormsg(data.msg));

            // dispatch(this.setLoadVisibleTemp(false));
            // if (data.msg.includes('exception')) {
            //   // debugger
            //   dispatch(this.setOperationActionType('ReboundWithReserveLimit'));
            //   dispatch(this.setlimitExceptionWindow(data));
            //   dispatch(this.errormsg(data.msg));
            // } else if (data.msg !== 'Limits violations exception.') {
            //   //debugger;
            //   notify(data.msg, 'success', 3000);
            //   // notify('Verify successfully', 'success', 3000);
            //   /*If Server does NOT send data with add request then use below line*/
            //   // dispatch(this.getDetail(args));
            //   dispatch(this.addedRecord(data.corrdata));
            //   dispatch(this.errormsg(data.msg));
            //   //dispatch(this.setLoadVisible(false));
            //   dispatch(this.setLoadVisibleTemp(false));
            //   /*If Server sends data with add request then use below line*/
            //   // dispatch(this.verifiedRecord(data.corrdata))
            // }
          },
          (err: HttpErrorResponse) => {
            dispatch(this.setLoadVisibleTemp(false));
            //dispatch(this.setLoadVisible(false));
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

  unboundRecord(record: any, args?) {
    return (dispatch, getState) => {
      dispatch(this.resetTimer());
      dispatch(this.setLoadVisibleTemp(true));
      const { actionUrl, sysSeq, versionNo } = getState().common.inputData;
      console.log(record.intData.isResrvLmt, 'Record');
      if (record.intData.isResrvLmt === 0) {
        return this.dataService.unboundData(actionUrl, record).subscribe(
          (data: any) => {
            notify(data.msg, 'success', 3000);
            // notify('Verify successfully', 'success', 3000);
            /*If Server does NOT send data with add request then use below line*/
            // dispatch(this.getDetail(args));
            // dispatch(this.addedRecord(data.corrdata));
            dispatch(this.errormsg(data.msg));
            //dispatch(this.setLoadVisible(false));
            dispatch(this.setLoadVisibleTemp(false));
            /*If Server sends data with add request then use below line*/
            // dispatch(this.verifiedRecord(data.corrdata))
          },
          (err: HttpErrorResponse) => {
            dispatch(this.setLoadVisibleTemp(false));
            //dispatch(this.setLoadVisible(false));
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
      } else {
        return this.dataService
          .unboundWithUnReserveData(actionUrl, record)
          .subscribe(
            (data: any) => {
              notify(data.msg, 'success', 3000);
              // notify('Verify successfully', 'success', 3000);
              /*If Server does NOT send data with add request then use below line*/
              // dispatch(this.getDetail(args));
              //  dispatch(this.addedRecord(data.corrdata));
              dispatch(this.errormsg(data.msg));
              //dispatch(this.setLoadVisible(false));
              dispatch(this.setLoadVisibleTemp(false));
              /*If Server sends data with add request then use below line*/
              // dispatch(this.verifiedRecord(data.corrdata))
            },
            (err: HttpErrorResponse) => {
              dispatch(this.setLoadVisibleTemp(false));
              //dispatch(this.setLoadVisible(false));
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
      }
    };
  }

  rollbackRecord(record: any, args?) {
    return (dispatch, getState) => {
      dispatch(this.resetTimer());
      dispatch(this.setLoadVisibleTemp(true));
      const { actionUrl, sysSeq, versionNo } = getState().common.inputData;
      return this.dataService.rollbackData(actionUrl, record).subscribe(
        (data: any) => {
          notify(data.msg, 'success', 3000);
          // notify('Verify successfully', 'success', 3000);
          /*If Server does NOT send data with add request then use below line*/
          // dispatch(this.getDetail(args));
          //   dispatch(this.addedRecord(data.corrdata));
          dispatch(this.errormsg(data.msg));
          //dispatch(this.setLoadVisible(false));
          dispatch(this.setLoadVisibleTemp(false));
          /*If Server sends data with add request then use below line*/
          // dispatch(this.verifiedRecord(data.corrdata))
        },
        (err: HttpErrorResponse) => {
          dispatch(this.setLoadVisibleTemp(false));
          //dispatch(this.setLoadVisible(false));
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

  unreserveRecord(record: any, args?) {
    return (dispatch, getState) => {
      dispatch(this.resetTimer());
      dispatch(this.setLoadVisibleTemp(true));
      const { actionUrl, sysSeq, versionNo } = getState().common.inputData;
      return this.dataService.unreserveData(actionUrl, record).subscribe(
        (data: any) => {
          notify(data.msg, 'success', 3000);
          // notify('Verify successfully', 'success', 3000);
          /*If Server does NOT send data with add request then use below line*/
          // dispatch(this.getDetail(args));
          //   dispatch(this.addedRecord(data.corrdata));
          dispatch(this.errormsg(data.msg));
          //dispatch(this.setLoadVisible(false));
          dispatch(this.setLoadVisibleTemp(false));
          /*If Server sends data with add request then use below line*/
          // dispatch(this.verifiedRecord(data.corrdata))
          if (data.msg.includes('Unreserved')) {
            dispatch(this.getDetail(args));
            //     dispatch(this.addedRecord(data.corrdata));
          }
        },
        (err: HttpErrorResponse) => {
          //dispatch(this.setLoadVisible(false));
          dispatch(this.setLoadVisibleTemp(false));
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

  addRecord(record: any, args?) {
    return (dispatch, getState) => {
      dispatch(this.resetTimer());
      dispatch(this.setLoadVisibleTemp(true));
      const { actionUrl } = getState().common.inputData;

      ////commentRemoved
      return this.dataService.addData(actionUrl, record).subscribe(
        (data: any) => {
          notify(data.msg, 'success', 3000);

          /*If Server does NOT send data with add request then use these lines*/
          // debugger;
          dispatch(this.setInputData('sysSeq', data.sysSeq));
          dispatch(this.setInputData('trxType', record.trxType));
          // //dispatch(this.setLoadVisible(false));

          dispatch(this.setOperationActionType('CreateNew'));
          dispatch(this.getDetail(args));

          dispatch(this.isNewRecord(false));
          /*If Server sends data with add request then use below line*/
          // dispatch(this.addedRecord(data.corrdata));
          dispatch(this.errormsg(data.msg));
          // debugger;
          dispatch(this.menuActions.setEnteredFldrKey());
          // //dispatch(this.setLoadVisible(false));
        },
        (err: HttpErrorResponse) => {
                    dispatch(this.setInputData('isErrorInResponse',true)) // accordion create new case for hide accordions

          //  debugger;
          //   dispatch(this.setSubmitStatus('error'));
          dispatch(this.setLoadVisibleTemp(false));
          // //dispatch(this.setLoadVisible(false));
          if (err.error instanceof Error) {
            dispatch(this.errormsg('Client-side error occured.'));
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

  updateRecord(record: any, args?) {
    // debugger;
    return (dispatch, getState) => {
      dispatch(this.resetTimer());

      if (args && args !== 'PB') {
        dispatch(this.setLoadVisibleTemp(true));
      }
      let {
        actionUrl,
        parentUrl,
        sysSeq,
        TransactionData
      } = getState().common.inputData;
      // ////commentRemoved
      // if (parentUrl !== undefined && parentUrl !== null && parentUrl !== '')
      //   actionUrl = parentUrl + sysSeq + actionUrl;
      // if (TransactionData !== undefined) {
      //   if (TransactionData.versionNo !== '')
      //     actionUrl +=
      //       '?versionNo=' +
      //       TransactionData.versionNo +
      //       '&sysSeq=' +
      //       TransactionData.sysSeq +
      //       '&type=' +
      //       TransactionData.trxType;
      //   //commentRemoved(actionUrl, 'yuhuuuuuuuuuuuuuuuuuuuuuuuuuuu');
      // }

      ////commentRemoved
      return this.dataService.updateData(actionUrl, record).subscribe(
        (data: any) => {
          dispatch(this.setLoadVisibleTemp(false));
          dispatch(this.setInputData('trxType', record.trxType));
          // //dispatch(this.setLoadVisible(false));

          dispatch(this.setOperationActionType('CreateNew'));
          console.log(data.corrdata, '-- UPDATE --');
          if (args === 'PB') {
            dispatch(this.getDetail(args));
            // dispatch(this.addedRecord(data.corrdata));

            dispatch(this.errormsg(data.msg));
            //dispatch(this.setLoadVisible(false));
          } else {
            notify(data.msg, 'success', 3000);
            //     dispatch(this.setSubmitStatus('success'));
            /*If Server does NOT send data with add request then use below line*/
            dispatch(this.getDetail(args));
            // dispatch(this.addedRecord(data.corrdata));
            dispatch(this.errormsg(data.msg));
            //dispatch(this.setLoadVisible(false));
          }

          /*If Server sends data with add request then use below line*/
          // dispatch(this.updatedRecord(data.corrdata))
        },
        (err: HttpErrorResponse) => {
          dispatch(this.setLoadVisibleTemp(false));
          //dispatch(this.setLoadVisible(false));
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

  updateValidityDate(record: any, args?) {
    return (dispatch, getState) => {
      dispatch(this.resetTimer());
      if (args && args !== 'PB') {
        dispatch(this.setLoadVisibleTemp(true));
      }
      let { actionUrl } = getState().common.inputData;
      return this.dataService.updateValidityData(actionUrl, record).subscribe(
        (data: any) => {
          dispatch(this.setLoadVisibleTemp(false));
          if (args === 'PB') {
            dispatch(this.getDetail(args));
            //  dispatch(this.addedRecord(data.corrdata));
            // dispatch(this.errormsg(data.msg));
          } else {
            if (getState().common.inputData.isBid != 0) {
              notify(data.msg, 'success', 3000);
            }
            dispatch(this.getDetail(args));
            //   dispatch(this.addedRecord(data.corrdata));
            // dispatch(this.errormsg(data.msg));
          }
          dispatch(this.setIsSucessValidityOfApprDate(true));
        },
        (err: HttpErrorResponse) => {
          dispatch(this.setLoadVisibleTemp(false));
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

  updateValueDate(record: any, args?) {
    return (dispatch, getState) => {
      dispatch(this.resetTimer());
      // debugger;
      let { actionUrl, parentUrl, sysSeq } = getState().common.inputData;
      let TransactionData = getState().transaction.inputData.TransactionData;
      // let { actionUrl } = getState().common.inputData;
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
      return this.dataService.updateValueDate(actionUrl, record).subscribe(
        (data: any) => {
          // notify(data.msg, 'success', 3000);
          dispatch(this.setLoadVisibleTemp(false));
          dispatch(this.getDetail(args));
          //   dispatch(this.addedRecord(data.corrdata));
          // dispatch(this.errormsg(data.msg));
        },
        (err: HttpErrorResponse) => {
          dispatch(this.setLoadVisibleTemp(false));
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

  resubmitRecord(record: any, args?) {
    ////commentRemoved>> Common');
    return (dispatch, getState) => {
      dispatch(this.resetTimer());
      dispatch(this.setLoadVisibleTemp(true));
      const { actionUrl, sysSeq, versionNo } = getState().common.inputData;
      return this.dataService.resubmitData(actionUrl, record).subscribe(
        (data: any) => {
          notify(data.msg, 'success', 3000);
          // notify('Verify successfully', 'success', 3000);
          /*If Server does NOT send data with add request then use below line*/
          // dispatch(this.getDetail(args));
          //   dispatch(this.addedRecord(data.corrdata));
          dispatch(this.errormsg(data.msg));
          ////commentRemoved
          //dispatch(this.setLoadVisible(false));
          dispatch(this.setLoadVisibleTemp(false));
          /*If Server sends data with add request then use below line*/
          // dispatch(this.verifiedRecord(data.corrdata))
        },
        (err: HttpErrorResponse) => {
          dispatch(this.setLoadVisibleTemp(false));
          //dispatch(this.setLoadVisible(false));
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
      dispatch(this.resetTimer());
      dispatch(this.isActionError(false));
      let {
        actionUrl,
        sysSeq,
        versionNo,
        parentUrl,
        TransactionData
      } = getState().common.inputData;

      // if (parentUrl !== undefined && parentUrl !== null && parentUrl !== '')
      //   actionUrl = parentUrl + sysSeq + actionUrl;
      // if (TransactionData !== undefined && TransactionData.versionNo !== '') {
      //   versionNo = TransactionData.versionNo;
      //   sysSeq = TransactionData.sysSeq;
      //   //commentRemoved(TransactionData, versionNo, sysSeq, 'yuuuuuu');
      // }
      return this.dataService
        .deleteData(actionUrl, {
          sysSeq: sysSeq || 0,
          versionNo: versionNo || 0
          // type: TransactionData === undefined ? 'T' : TransactionData.trxType
        })
        .subscribe(
          (data: any) => {
            notify(data.msg, 'success', 3000);
            //    dispatch(this.setSubmitStatus('success'));
            ////commentRemoved
            // dispatch(this.getGrid());
            // NO CHANGE
            //   dispatch(this.addedRecord(data.corrdata));
            dispatch(this.errormsg(data.msg));
            //dispatch(this.setLoadVisible(false));
            // dispatch(this.deletedRecord(data));
          },
          (err: HttpErrorResponse) => {
            //dispatch(this.setLoadVisible(false));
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

  deleteLimitExcessWindow(sysSeq: number) {
    return (dispatch, getState) => {
      const LIMIT_CHECK_URL = '/limitcheck';
      dispatch(this.resetTimer());
      dispatch(this.isActionError(false));
      return this.dataService
        .deleteData(LIMIT_CHECK_URL, {
          sysSeq: sysSeq || 0
        })
        .subscribe(
          (data: any) => {
            // notify(data.msg, 'success', 3000); no need to notify
            dispatch(this.errormsg(data.msg));
            //dispatch(this.setLoadVisible(false));
          },
          (err: HttpErrorResponse) => {
            //dispatch(this.setLoadVisible(false));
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

  verifyRecord(args?) {
    return (dispatch, getState) => {
      dispatch(this.resetTimer());
      dispatch(this.setLoadVisibleTemp(true));
      const { actionUrl, sysSeq, versionNo } = getState().common.inputData;
      return this.dataService
        .verifyData(actionUrl, { sysSeq: sysSeq, versionNo: versionNo })
        .subscribe(
          (data: any) => {
            notify(data.msg, 'success', 3000);
            // notify('Verify successfully', 'success', 3000);
            /*If Server does NOT send data with add request then use below line*/
            dispatch(this.getDetail(args));
            //    dispatch(this.addedRecord(data.corrdata));
            dispatch(this.errormsg(data.msg));
            //dispatch(this.setLoadVisible(false));
            dispatch(this.setLoadVisibleTemp(false));
            /*If Server sends data with add request then use below line*/
            // dispatch(this.verifiedRecord(data.corrdata))
          },
          (err: HttpErrorResponse) => {
            //dispatch(this.setLoadVisible(false));
            dispatch(this.setLoadVisibleTemp(false));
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
  readAsRecord(rowObj: any) {
    return (dispatch, getState) => {
      dispatch(this.resetTimer());
      const { actionUrl, sysSeq } = getState().common.inputData;
      //commentRemoved(rowObj, 'action');
      return this.dataService.readAsData(actionUrl, rowObj).subscribe(
        (data: any) => {
          // notify(data.msg, 'success', 3000);
          // notify('Verify successfully', 'success', 3000);
          /*If Server does NOT send data with add request then use below line*/
          // dispatch(this.getDetail(args));
          //    dispatch(this.addedRecord(data.corrdata));
          dispatch(this.errormsg(data.msg));
          //dispatch(this.setLoadVisible(false));
          /*If Server sends data with add request then use below line*/
          // dispatch(this.verifiedRecord(data.corrdata))
        },
        (err: HttpErrorResponse) => {
          //dispatch(this.setLoadVisible(false));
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
  UnReadRecord(rowObj: any) {
    return (dispatch, getState) => {
      dispatch(this.resetTimer());
      const { actionUrl, sysSeq } = getState().common.inputData;
      //commentRemoved(rowObj, 'action');
      return this.dataService.unReadData(actionUrl, rowObj).subscribe(
        (data: any) => {
          // notify(data.msg, 'success', 3000);
          // notify('Verify successfully', 'success', 3000);
          /*If Server does NOT send data with add request then use below line*/
          // dispatch(this.getDetail(args));
          //   dispatch(this.addedRecord(data.corrdata));
          dispatch(this.errormsg(data.msg));
          //dispatch(this.setLoadVisible(false));
          /*If Server sends data with add request then use below line*/
          // dispatch(this.verifiedRecord(data.corrdata))
        },
        (err: HttpErrorResponse) => {
          //dispatch(this.setLoadVisible(false));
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

  failedEmailRecord(rowObj: any) {
    return (dispatch, getState) => {
      dispatch(this.resetTimer());
      const { actionUrl, sysSeq } = getState().common.inputData;
      //commentRemoved(rowObj, 'action');
      //commentRemoved(actionUrl, 'action');
      return this.dataService
        .deleteFailedEmailData(actionUrl, rowObj)
        .subscribe(
          (data: any) => {
            notify(data.msg, 'success', 3000);
            //    dispatch(this.setSubmitStatus('success'));
            ////commentRemoved
            // dispatch(this.getGrid());
            // NO CHANGE
            //   dispatch(this.addedRecord(data.corrdata));
            dispatch(this.errormsg(data.msg));
            //dispatch(this.setLoadVisible(false));
            // dispatch(this.deletedRecord(data));
          },
          (err: HttpErrorResponse) => {
            //dispatch(this.setLoadVisible(false));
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

  revertRecord(args?) {
    return (dispatch, getState) => {
      dispatch(this.resetTimer());
      dispatch(this.setLoadVisibleTemp(true));
      const { actionUrl, sysSeq, versionNo } = getState().common.inputData;
      return this.dataService
        .revertData(actionUrl, { sysSeq: sysSeq, versionNo: versionNo })
        .subscribe(
          (data: any) => {
            notify(data.msg, 'success', 3000);
            // notify('Revert successfully', 'success', 3000);
            /*If Server does NOT send data with add request then use below line*/
            dispatch(this.getDetail(args));
            //   dispatch(this.addedRecord(data.corrdata));
            dispatch(this.errormsg(data.msg));
            //dispatch(this.setLoadVisible(false));
            dispatch(this.setLoadVisibleTemp(true));
            /*If Server sends data with add request then use below line*/
            // dispatch(this.verifiedRecord(data.corrdata))
          },
          (err: HttpErrorResponse) => {
            //dispatch(this.setLoadVisible(false));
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

  activateRecord(args?) {
    return (dispatch, getState) => {
      const { actionUrl, sysSeq, versionNo } = getState().common.inputData;
      return this.dataService
        .activateData(actionUrl, { sysSeq: sysSeq, versionNo: versionNo })
        .subscribe(
          (data: any) => {
            notify(data.msg, 'success', 3000);
            // notify('Activate successfully', 'success', 3000);
            /*If Server does NOT send data with add request then use below line*/
            dispatch(this.getDetail(args));
            //    dispatch(this.addedRecord(data.corrdata));
            dispatch(this.errormsg(data.msg));
            //dispatch(this.setLoadVisible(false));
            /*If Server sends data with add request then use below line*/
            // dispatch(this.activatedRecord(data.corrdata))
          },
          (err: HttpErrorResponse) => {
            //dispatch(this.setLoadVisible(false));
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

  deactivateRecord(args?) {
    return (dispatch, getState) => {
      const { actionUrl, sysSeq, versionNo } = getState().common.inputData;
      return this.dataService
        .deactivateData(actionUrl, { sysSeq: sysSeq, versionNo: versionNo })
        .subscribe(
          (data: any) => {
            notify(data.msg, 'success', 3000);
            // notify('Deactivate successfully', 'success', 3000);
            /*If Server does NOT send data with add request then use below line*/
            dispatch(this.getDetail(args));
            //   dispatch(this.addedRecord(data.corrdata));
            dispatch(this.errormsg(data.msg));
            //dispatch(this.setLoadVisible(false));
            /*If Server sends data with add request then use below line*/
            // dispatch(this.deactivatedRecord(data.corrdata))
          },
          (err: HttpErrorResponse) => {
            //dispatch(this.setLoadVisible(false));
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

  getParentSysSeq() {
    return (dispatch, getState) => {
      const { sysSeq } = getState().common.inputData;
      //commentRemoved(sysSeq);

      //commentRemoved(getState().common.csDetailData);
    };
  }

  getList(plistUrl?: string) {
    return (dispatch, getState) => {
      const { currentUrl } = getState().menu;
      const { sysSeq, listUrl } = getState().common.inputData;

      return this.dataService
        .getList(currentUrl + '/' + sysSeq + listUrl)
        .toPromise()
        .then(
          (data: any) => {
            dispatch(this.loadedList(data.corrdata));
            //dispatch(this.setLoadVisible(false));
          },
          (err: HttpErrorResponse) => {
            //dispatch(this.setLoadVisible(false));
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

  addChildRecord(record: any) {
    return (dispatch, getState) => {
      const { currentUrl } = getState().menu;
      const { actionUrl, sysSeq, listUrl } = getState().common.inputData;
      return this.dataService
        .addChildData(currentUrl, sysSeq, actionUrl, record)
        .subscribe(
          (data: any) => {
            notify(data.msg, 'success', 3000);
            // notify('Add successfully', 'success', 3000);

            /*If Server does NOT send data with add request then use below line*/
            dispatch(this.getList(listUrl));
            // dispatch(this.addedRecord(data.corrdata));
            dispatch(this.errormsg(data.msg));
            //dispatch(this.setLoadVisible(false));
            /*If Server sends data with add request then use below line*/
            // dispatch(this.addedChildRecord(data.corrdata))
          },
          (err: HttpErrorResponse) => {
            //dispatch(this.setLoadVisible(false));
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
  updateChildRecord(record: any) {
    return (dispatch, getState) => {
      dispatch(this.resetTimer());
      const { currentUrl } = getState().menu;
      const { actionUrl, sysSeq, listUrl } = getState().common.inputData;
      //commentRemoved(actionUrl, listUrl);
      return this.dataService
        .updateChildData(currentUrl, sysSeq, actionUrl, record)
        .subscribe(
          (data: any) => {
            notify(data.msg, 'success', 3000);
            // notify('Update successfully', 'success', 3000);
            /*If Server does NOT send data with add request then use below line*/
            //  dispatch(this.getDetail());
            dispatch(this.getList(listUrl));
            // dispatch(this.addedRecord(data.corrdata));
            dispatch(this.errormsg(data.msg));
            //dispatch(this.setLoadVisible(false));
            /*If Server sends data with add request then use below line*/
            // dispatch(this.updatedRecord(data.corrdata))
          },
          (err: HttpErrorResponse) => {
            //dispatch(this.setLoadVisible(false));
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

  deleteChildRecord(childSysSeq) {
    return (dispatch, getState) => {
      const { currentUrl } = getState().menu;
      const { actionUrl, sysSeq, listUrl } = getState().common.inputData;
      return this.dataService
        .deleteChildData(currentUrl, sysSeq, actionUrl, childSysSeq)
        .subscribe(
          (data: any) => {
            notify(data.msg, 'success', 3000);
            // notify('Delete successfully', 'success', 3000);
            /*If Server does NOT send data with add request then use below line*/
            dispatch(this.getList(listUrl));
            // dispatch(this.addedRecord(data.corrdata));
            dispatch(this.errormsg(data.msg));
            //dispatch(this.setLoadVisible(false));
            /*If Server sends data with delete request then use below line*/
            // dispatch(this.deletedChildRecord(data))
          },
          (err: HttpErrorResponse) => {
            //dispatch(this.setLoadVisible(false));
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

  getSLacLookup(record?) {
    return (dispatch, getState) => {
      const { currentUrl } = getState().menu;
      const { listUrl, actionUrl, sysSeq } = getState().common.inputData;

      const { csLookupObject } = getState().common;

      const lacURL = currentUrl;
      return this.dataService.addData(lacURL, record).subscribe(
        (data: any) => {
          //debugger;
          dispatch(this.loadedLacList(data.corrdata));
        },
        (err: HttpErrorResponse) => {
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

  getSLaccommittedResLookup(record?) {
    return (dispatch, getState) => {
      const { slacData, actionUrl } = getState().common.inputData;
      const { csLookupObject } = getState().common;

      let lacURL = actionUrl + '/committedRestirction';
      if (csLookupObject.lookupUrlCmtdResSinglActr == '/transaction/') {
        lacURL =
          csLookupObject.lookupUrlCmtdResSinglActr +
          csLookupObject.committedLimitLookup;

        return this.dataService.getList(lacURL).subscribe(
          (data: any) => {
            //debugger;
            //dispatch(this.loadedLacList(data.corrdata));
            dispatch(this.commitedData(data.corrdata));
            dispatch(this.restrictionsData(data.corrdata));
          },
          (err: HttpErrorResponse) => {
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
      } else {
        return this.dataService.addData(lacURL, slacData).subscribe(
          (data: any) => {
            //debugger;
            //dispatch(this.loadedLacList(data.corrdata));
            dispatch(this.commitedData(data.corrdata));
            dispatch(this.restrictionsData(data.corrdata));
          },
          (err: HttpErrorResponse) => {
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
      }
    };
  }

  getLacLookup(plistUrl?: string) {
    return (dispatch, getState) => {
      const { currentUrl } = getState().menu;
      const {
        listUrl,
        UWsysseqForLAC,
        actionUrl,
        newWindowSysSeq,
        newWindowActionUrl,
        sysSeq
      } = getState().common.inputData;

      const { csLookupObject } = getState().common;

      let lacURL;

      if (getState().common.csDetailData.length > 1) {
        // debugger;
        const newWindowData = getState().common.csDetailData[
          getState().common.csDetailData.length - 1
        ];

        let newWindowDataActionUrl;
        const newWindowDataSysseq = newWindowData.sysSeq;

        if (newWindowData.trxType) {
          switch (newWindowData.trxType) {
            case 'PB':
              newWindowDataActionUrl = '/partbought';
              break;

            case 'T':
              newWindowDataActionUrl = '/transaction';
              break;
          }
        } else {
          newWindowDataActionUrl = '/distribution';
        }

        lacURL = newWindowDataActionUrl + '/' + newWindowDataSysseq + listUrl;

        if (newWindowActionUrl === '/distribution') {
          lacURL =
            newWindowDataActionUrl +
            '/' +
            newWindowDataSysseq +
            listUrl +
            UWsysseqForLAC;
        }
      } else {
        lacURL = csLookupObject.lacLookupUrl + listUrl;
        //debugger
        if (csLookupObject.lacLookupUrl.includes('/distribution')) {
          lacURL = csLookupObject.lacLookupUrl + listUrl + UWsysseqForLAC;
        }
      }

      return this.dataService
        .getList(lacURL)
        .toPromise()
        .then(
          (data: any) => {
            // debugger;
            dispatch(this.loadedLacList(data.corrdata));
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
  getlacglobalpositionLookup(plistUrl?: string) {
    // debugger;
    return (dispatch, getState) => {
      // const { currentUrl } = getState().menu;
      const {
        lacglobalpositionURL,
        newWindowSysSeq,
        newWindowActionUrl
      } = getState().common.inputData;

      const { csLookupObject } = getState().common;

      let lacGlobalURL;

      //  debugger;
      console.log(
        getState().common.csDetailData[
          getState().common.csDetailData.length - 1
        ]
      );
      if (getState().common.csDetailData.length > 1) {
        // debugger;
        const newWindowData = getState().common.csDetailData[
          getState().common.csDetailData.length - 1
        ];

        let newWindowDataActionUrl;
        const newWindowDataSysseq = newWindowData.sysSeq;

        if (newWindowData.trxType) {
          switch (newWindowData.trxType) {
            case 'PB':
              newWindowDataActionUrl = '/partbought';
              break;

            case 'T':
              newWindowDataActionUrl = '/transaction';
              break;
          }
        } else {
          newWindowDataActionUrl = '/distribution';
        }

        lacGlobalURL =
          newWindowDataActionUrl +
          '/' +
          newWindowDataSysseq +
          lacglobalpositionURL;
      }

      // if (newWindowActionUrl && newWindowSysSeq) {
      //   lacGlobalURL =
      //     newWindowActionUrl + '/' + newWindowSysSeq + lacglobalpositionURL;
      // }
      else {
        lacGlobalURL = csLookupObject.lacLookupUrl + lacglobalpositionURL;
      }

      return this.dataService
        .getList(lacGlobalURL)
        .toPromise()
        .then(
          (data: any) => {
            // debugger;
            dispatch(this.loadedglobalpositionLacList(data.corrdata));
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

  getLimitViolationLookup(plistUrl?: string) {
    return (dispatch, getState) => {
      // const { currentUrl } = getState().menu;
      const { listUrl } = getState().common.inputData;

      const { csLookupObject } = getState().common;

      return this.dataService
        .getList(csLookupObject.violationLookupUrl + listUrl)
        .toPromise()
        .then(
          (data: any) => {
            dispatch(this.loadedLacList(data.corrdata));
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

  getRestriction() {
    return (dispatch, getState) => {
      const { csLookupObject } = getState().common;
      let resUrl = csLookupObject.lookupUrl + csLookupObject.CommittedRes;
      if (csLookupObject.lookupUrl === '') {
        resUrl = csLookupObject.lookupUrlRes + csLookupObject.CommittedRes;
      }
      return this.dataService
        .getList(resUrl)
        .toPromise()
        .then(
          (data: any) => {
            dispatch(this.restrictionsData(data.corrdata));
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

  getCommited() {
    return (dispatch, getState) => {
      const { csLookupObject } = getState().common;
      const { actionUrl } = getState().common.inputData;

      // debugger;
      let commtedUrl =
        csLookupObject.lookupUrl + csLookupObject.committedLimitLookup;
      if (csLookupObject.lookupUrl === '') {
        commtedUrl =
          csLookupObject.lookupUrlComtd + csLookupObject.committedLimitLookup;
      }
      return this.dataService
        .getList(commtedUrl)
        .toPromise()
        .then(
          (data: any) => {
            dispatch(this.commitedData(data.corrdata));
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

  excessapprovalRequestAdd(record: any, args?) {
    return (dispatch, getState) => {
      dispatch(this.resetTimer());
      // const { actionUrl } = getState().common.inputData;
      const { csLookupObject } = getState().common;
      // ////commentRemoved
      return this.dataService
        .addData(csLookupObject.lookupUrl, record)
        .subscribe(
          (data: any) => {
            notify(data.msg, 'success', 3000);
            /*If Server does NOT send data with add request then use these lines*/

            dispatch(this.errormsg(data.msg));
            //dispatch(this.setLoadVisible(false));
            dispatch(this.getDetail(args));
            dispatch(this.hideLookup());
          },
          (err: HttpErrorResponse) => {
            //  debugger;
            //   dispatch(this.setSubmitStatus('error'));
            //dispatch(this.setLoadVisible(false));
            if (err.error instanceof Error) {
              dispatch(this.errormsg('Client-side error occured.'));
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

  ExcesApprovalApprovDecline(url, record) {
    return (dispatch, getState) => {
      dispatch(this.resetTimer());
      // let actionUrl = getState().common.inputData.actionUrl;
      // actionUrl = actionUrl + url;
      let actionUrl = url;
      return this.dataService.addData(actionUrl, record).subscribe(
        (data: any) => {
          notify(data.msg, 'success', 3000);
          // let alertboxresult;
          if (url === '/declineexcessapproval') {
            dispatch(this.showGridWindow());
          } else if (url === '/approveexcessrequest') {
            dispatch(this.showGridWindow());
          } else {
            dispatch(this.getDetail());
          }
          // //commentRemoved(alertboxresult);
          // let result = alert('Deal Excess Approval Request has been approved')
          // notify('Verify successfully', 'success', 3000);
          /*If Server does NOT send data with add request then use below line*/

          // dispatch(this.addedRecord(data.corrdata));
          dispatch(this.errormsg(data.msg));
          //dispatch(this.setLoadVisible(false));

          // this.router.navigate(['/corrrisk/operations/transaction', 0]);

          /*If Server sends data with add request then use below line*/
          // dispatch(this.verifiedRecord(data.corrdata))
        },
        (err: HttpErrorResponse) => {
          //dispatch(this.setLoadVisible(false));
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

  getApprovedExceptionsLookup() {
    return (dispatch, getState) => {
      const { csLookupObject } = getState().common;

      return this.dataService
        .getList(csLookupObject.lookupUrl)
        .toPromise()
        .then(
          (data: any) => {
            dispatch(this.loadedApprExcepList(data.corrdata));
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

  getApprovedLmtExceptionsViolLookup() {
    return (dispatch, getState) => {
      // debugger
      const { csLookupObject } = getState().common;

      return this.dataService
        .getList(csLookupObject.lookupUrl)
        .toPromise()
        .then(
          (data: any) => {
            dispatch(this.loadedApprLmtExcepViolList(data.corrdata));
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

  getDrillDownLookup() {
    return (dispatch, getState) => {
      // debugger
      const { csLookupObject } = getState().common;

      return this.dataService
        .post(csLookupObject.lookupUrl, csLookupObject.lookupArgs)
        .toPromise()
        .then(
          (data: any) => {
            dispatch(this.loadDrillDownData(data.corrdata));
          },
          (err: HttpErrorResponse) => {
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

  // getReservedLimitList(plistUrl?: string) {
  //   return (dispatch, getState) => {
  //     // const { currentUrl } = getState().menu;
  //     // const { sysSeq, listUrl } = getState().common.inputData;

  //     return this.dataService
  //       .getList(plistUrl)
  //       .toPromise()
  //       .then(
  //         (data: any) => {
  //           dispatch(this.loadedReservedLimitList(data.corrdata));
  //           // //dispatch(this.setLoadVisible(false));
  //         },
  //         (err: HttpErrorResponse) => {
  //           //dispatch(this.setLoadVisible(false));
  //           if (err.error instanceof Error) {
  //             ////commentRemoved
  //           } else {
  //             if (err.status === 401) {
  //               dispatch(this.unauthorizedAccess());
  //             }
  //             dispatch(
  //               this.errormsg(
  //                 err.error.apierror !== undefined
  //                   ? err.error.apierror.message
  //                   : err.error.message
  //               )
  //             );
  //             notify(
  //               err.error.apierror !== undefined
  //                 ? err.error.apierror.message
  //                 : err.error.message
  //             );
  //           }
  //         }
  //       );
  //   };
  // }

  removeLastloadedDetail(val) {
    return (dispatch, getState) => {
      if (val === true) {
        dispatch(this.operationLookupCloseaction(false));
        //debugger;
        dispatch(this.removeLastloadedDetailfun());
      }
    };
  }
  setReservedLimitWindow(data) {
    return { type: ActionTypeConst.SET_RESERVED_LIMIT_WINDOW, payload: data };
  }

  setIsSucessValidityOfApprDate(data) {
    console.log('setIsSucessValidityOfApprDate ', data);
    return { type: ActionTypeConst.IS_SUCCESS_VALIDITY_DATE, payload: data };
  }

  loadedReservedLimitList(data) {
    return { type: ActionTypeConst.RESERVEDLIMITLOOKUP_DATA, payload: data };
  }
  commitedData(data) {
    return { type: ActionTypeConst.COMMITED_LIST_DATA, payload: data };
  }

  restrictionsData(data) {
    return { type: ActionTypeConst.RESTRICTIONS_LIST_DATA, payload: data };
  }
  loadedLacList(data) {
    return { type: ActionTypeConst.LOADED_LAC_LIST, payload: data };
  }

  loadedApprExcepList(data) {
    return { type: ActionTypeConst.LOADED_APPR_EXCEP_LIST, payload: data };
  }

  loadedApprLmtExcepViolList(data) {
    return { type: ActionTypeConst.APPR_LMT_EXCEP_VIOL_LIST, payload: data };
  }

  loadedglobalpositionLacList(data) {
    return {
      type: ActionTypeConst.LOADED_GLOBALPOSITION_LAC_LIST,
      payload: data
    };
  }

  loadedList(listData) {
    return { type: ActionTypeConst.LOADED_LIST, payload: listData };
  }

  loadedGrid(gridData) {
    return { type: ActionTypeConst.LOADED_GRID, payload: gridData };
  }

  loadedParentLookupGrid(gridData) {
    return {
      type: ActionTypeConst.LOADED_PARENT_LOOKUP_GRID,
      payload: gridData
    };
  }

  loadedDetail(record) {
    return { type: ActionTypeConst.LOADED_DETAIL, payload: record };
  }

  removeLastloadedDetailfun() {
    return { type: ActionTypeConst.REMOVE_LAST_LOADED_DETAIL };
  }

  operationLookupCloseaction(data) {
    return {
      type: ActionTypeConst.OPERATION_LOOKUP_CLOSED_ACTION,
      payload: data
    };
  }

  resetLoadedDetail() {
    return { type: ActionTypeConst.RESET_LOADED_DETAIL };
  }

  releaseDetailData(record) {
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
  loadDlDistReqRecord(data) {
    return { type: ActionTypeConst.DL_DIST_REQUEST_DATA, payLoad: data };
  }
  dissociatedRecord(data) {
    return { type: ActionTypeConst.DISSOCIATED_RECORD, payload: data };
  }

  errormsg(data) {
    return { type: ActionTypeConst.ERROR_MSG, payload: data };
  }
  setValidationMsg(data) {
    return { type: ActionTypeConst.VALIDATION_MSG, payload: data };
  }
  setLoadVisible(data) {
    return { type: ActionTypeConst.LOAD_VISIBLE, payload: data };
  }
  setLoadVisibleTemp(data) {
    return { type: ActionTypeConst.LOAD_VISIBLE_TEMP, payload: data };
  }
  setOperationDealData(data) {
    return { type: ActionTypeConst.OPERATION_DEAL_DATA, payload: data };
  }

  setOperationActionType(data) {
    return { type: ActionTypeConst.OPERATION_ACTION_DATA, payload: data };
  }
  setIsNewFromMenu(data) {
    return {
      type: ActionTypeConst.IS_NEW_FROM_MENU,
      payload: data
    };
  }
  setcurrentTheme(data) {
    return { type: ActionTypeConst.CURRENT_THEME, payload: data };
  }
  forLookupLevel(val) {
    return { type: ActionTypeConst.LOOKUPLEVEL, payload: val };
  }

  addLookupCounter() {
    return { type: ActionTypeConst.ADD_LOOKUP_COUNTER, payload: true };
  }

  loadParentData(data) {
    return { type: ActionTypeConst.DETAIL_DATA_FOR_PARENT, payload: data };
  }
  setHostReference(data) {
    return { type: ActionTypeConst.SET_CLEAR_HOST_REFERENCE, payload: data };
  }

  loadDrillDownData(data) {
    return { type: ActionTypeConst.DRILLDOWN_DATA, payload: data };
  }

  setGlobalGridObj(obj) {
    return { type: ActionTypeConst.SET_GLOBAL_GRID_OBJ, payload: obj };
  }
}

/*

  export interface PayLoad extends Action { payLoad: any; }
  export interface SetShowGridAction extends Action { isShowGrid: boolean; }
  export interface SetShowLookupAction extends Action { isShowLookup: boolean; }
  export interface SetInputDataAction extends Action { key: string, value: any }
  export interface SetGridDataAction extends Action { pcsGridData: {}; }
  export interface SetLookupParamsObjectAction extends Action { pcsLookUpParamsObject: LookupParamsObject; }


  export const showGrid: ActionCreator<SetShowGridAction> = () => ({
                                                            type: ActionTypeConst.SHOW_GRID,
                                                            isShowGrid: true
                                                          });

  export const showDetail: ActionCreator<SetShowGridAction> = () => ({
                                                            type: ActionTypeConst.SHOW_GRID,
                                                            isShowGrid: false
                                                          });

  export const showLookup: ActionCreator<SetShowLookupAction> = () => ({
                                                            type: ActionTypeConst.SHOW_LOOKUP,
                                                            isShowLookup: true
                                                          });

  export const hideLookup: ActionCreator<SetShowLookupAction> = () => ({
                                                            type: ActionTypeConst.SHOW_LOOKUP,
                                                            isShowLookup: false
                                                          });

 export const setInputData: ActionCreator<SetInputDataAction> = (_key, _value) => ({
                                                            type: ActionTypeConst.SET_INPUT_DATA,
                                                            key: _key,
                                                            value: _value
                                                          });

export const setInputLookupData: ActionCreator<SetInputDataAction> = (_key, _value) => ({
                                                            type: ActionTypeConst.SET_INPUT_DATA,
                                                            key: _key,
                                                            value: _value
                                                          });


export const setLookupParamsObjectAction: ActionCreator<SetLookupParamsObjectAction> = (data) => ({
                                                            type: ActionTypeConst.SET_LOOKUP_PARAMS_OBJECT,
                                                            pcsLookUpParamsObject: data
                                                          });


export const deleteInputData: ActionCreator<SetInputDataAction> = (_key) => ({
                                                            type: ActionTypeConst.DELETE_INPUT_DATA,
                                                            key: _key,
                                                            value: ''
                                                          });

export const setGridtData: ActionCreator<SetGridDataAction> = (_gridData) => ({
                                                            type: ActionTypeConst.SET_GRID_DATA,
                                                            pcsGridData: _gridData
                                                          });


// */
