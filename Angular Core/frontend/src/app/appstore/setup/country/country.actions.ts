import { Injectable } from '@angular/core';
import { DataService } from '../../data.service';
import { HttpErrorResponse } from '@angular/common/http';

export const GET_CONTROLLING_UNITS_LIST = 'GET_CONTROLLING_UNITS_LIST';
export const SET_CONTROLLING_UNITS_LIST = 'SET_CONTROLLING_UNITS_LIST';
export const RE_INITIALIZE = 'RE_INITIALIZE';
@Injectable({
  providedIn: 'root'
})
export class CountryActions {
  constructor(private dataservice: DataService) {}

  getControllingUnitsList() {
    return (dispatch, getState) => {
      const { currentUrl } = getState().menu;
      const { sysSeq } = getState().common.inputData;
      return this.dataservice.getList(currentUrl + '/allcu').subscribe(
        (data: any) => {
          dispatch(this.loadControllingUnitsList(data.corrdata));
        },
        (err: HttpErrorResponse) => {
          if (err.error instanceof Error) {
            ////commentRemoved
          } else {
            //commentRemoved(err.error);
          }
        }
      );
    };
  }

  loadControllingUnitsList(data) {
    return { type: SET_CONTROLLING_UNITS_LIST, payload: data };
  }
  reInitializeData() {
    // export const RE_INITIALIZE = 'RE_INITIALIZE'
    return { type: RE_INITIALIZE, payload: null };
  }
}
