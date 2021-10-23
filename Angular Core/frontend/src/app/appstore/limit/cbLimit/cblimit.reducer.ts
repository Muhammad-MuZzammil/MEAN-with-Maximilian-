import * as CBLimitActions from './cblimit.actions';

import { LimitTypeLookupState } from './cblimit.state';


const initialState: LimitTypeLookupState = {
  lookupLimitTypeDataList: {}

  };


  export const LookupLimitTypeReducer =
  function(state: LimitTypeLookupState = initialState, action: any): LimitTypeLookupState {
  switch (action.type) {

    // case CBLimitActions.GET_LIMITTYPE_LOOKUP:
    //   return {...state,
    //     lookupLimitTypeDataList: action.payload
    //   };

    case CBLimitActions.SET_LIMITTYPE_LOOKUP:
      return {...state,
        lookupLimitTypeDataList: action.payload
      };

    default:
              return state;
  }
};
