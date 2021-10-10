import { SysparamsState } from './sysparams.state';
// import { SysparamsActions } from './sysparams.actions';
import * as SysparamsActions from './sysparams.actions';

const initialState: SysparamsState = {
  sysParamsDetailData: '',
  errormsg: ''
};

export const SysparamsReducer = function(
  state: SysparamsState = initialState,
  action: any
): SysparamsState {
  switch (action.type) {
    case SysparamsActions.SYS_PARAM_LOADED_DETAIL:
      return { ...state, sysParamsDetailData: action.payload };
    case SysparamsActions.ERROR_MSG:
      return { ...state, errormsg: action.payload };

    default:
      return state;
  }
};
