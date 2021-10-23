import { LoginState } from './login.state';
import * as LoginActions from './login.actions';

const initialState: LoginState = {
  isAuthenticated: false,
  token: '',
  refreshToken: '',
  sysTableTask: {}
};

export const LoginReducer = function(
  state: LoginState = initialState,
  action: any
): LoginState {
  switch (action.type) {
    case LoginActions.AUTH_STATUS:
      return {
        ...state,
        isAuthenticated: action.payload.isAuthenticated,
        token: action.payload.token,
        refreshToken: action.payload.refreshToken,
        sysTableTask: action.payload.sysTableTask
      };

    case LoginActions.AUTH_LOGOUT:
      return {
        ...state,
        isAuthenticated: false,
        token: '',
        refreshToken: '',
        sysTableTask: {}
      };

    default:
      return state;
  }
};
