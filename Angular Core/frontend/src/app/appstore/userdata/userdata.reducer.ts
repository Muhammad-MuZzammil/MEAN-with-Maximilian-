import { UserdataState } from './userdata.state';
// import { UserdataActions } from './userdata.actions';
import * as UserdataActions from './userdata.actions';

const initialState: UserdataState = {
  userDetailData: '',
  locale: '',
  errormsg: ''
};

export const userdataReducer = function(
  state: UserdataState = initialState,
  action: any
): UserdataState {
  switch (action.type) {
    case UserdataActions.USER_LOADED_DETAIL:
      return { ...state, userDetailData: action.payload };
    case UserdataActions.LOAD_LOCALE:
      return { ...state, locale: action.payload };
    case UserdataActions.ERROR_MSG:
      return { ...state, errormsg: action.payload };
    default:
      return state;
  }
};
