import { Injectable } from '@angular/core';

import { HttpErrorResponse } from '@angular/common/http';
import { CorrLocaleService } from 'app/modules/common/services/corr-locale.service';
import * as _ from 'lodash';

export const GET_LIMITTYPE_LOOKUP = 'Get_LIMITTYPE_LOOKUP';
export const SET_LIMITTYPE_LOOKUP = 'Set_LIMITTYPE_LOOKUP';
@Injectable({
  providedIn: 'root'
})


export class CBLimitActions {
  constructor() {}

  setLimitTypeLookup(data) {
    return { type: SET_LIMITTYPE_LOOKUP, payload: data };
  }
}
