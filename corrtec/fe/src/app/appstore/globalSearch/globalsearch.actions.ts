import { Injectable } from '@angular/core';
import { DataService } from '../data.service';
import { LoginActions } from '../login/login.actions';
import { Router } from '@angular/router';
import { HttpErrorResponse } from '@angular/common/http';
import notify from 'devextreme/ui/notify';
import { NgRedux } from '@angular-redux/store';
export const ERROR_MSG = 'ERROR_MSG';
import * as ActionTypeConst from '../common/common.const';
import { CommonActions } from '../common/common.actions';

export const GLOBAL_SEARCH_LOADED_RESULT = 'GLOBAL_SEARCH_LOADED_RESULT';
export const GLOBAL_SEARCH_LOADED_RESULT_RESET =
  'GLOBAL_SEARCH_LOADED_RESULT_RESET';

export const SET_INPUT_DATA_GLOBALSEARCH = 'SET_INPUT_DATA_GLOBALSEARCH';
export const GLOBAL_SEARCH_FILTER = 'GLOBAL_SEARCH_FILTER';
@Injectable({
  providedIn: 'root'
})
export class GlobalSearchActions {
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

  getResult(model) {
    this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
    return (dispatch, getState) => {
      // const { actionUrl, sysSeq } = getState().common.inputData;
      const globalSearchUrl = '/globalSearch';

      const { globalSearchFilter } = getState().globalSearch;
      // model.page = 0;
      // model.size =5;
      dispatch(this.globalSearchFilter(model));

      //commentRemoved(model);
      //commentRemoved(globalSearchUrl);
      return this.dataService.getResult(globalSearchUrl, model).subscribe(
        (data: any) => {
          ////commentRemoved
          dispatch(this.loadedResult(data.corrdata));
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
            if (err.error.apierror.message === 'No record found.') {
              this.store.dispatch<any>(this.globalSearchResultReset());
            }
          }
          this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        }
      );
    };
  }
  setInputData(_key: any, _value: any) {
    return {
      type: SET_INPUT_DATA_GLOBALSEARCH,
      payload: { key: _key, value: _value }
    };
  }

  globalSearchFilter(record) {
    return { type: GLOBAL_SEARCH_FILTER, payload: record };
  }

  globalSearchResultReset() {
    return { type: GLOBAL_SEARCH_LOADED_RESULT_RESET, payload: {} };
  }

  loadedResult(record) {
    return { type: GLOBAL_SEARCH_LOADED_RESULT, payload: record };
  }
  errormsg(data) {
    return { type: ERROR_MSG, payload: data };
  }
}
