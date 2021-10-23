import { MISState } from './mis.state';
import * as MISActions from './mis.actions';

const initialState: MISState = {
  errormsg: '',
  reportURL: '',
  generatedReport: ''
};

export const MISReducer = function(
  state: MISState = initialState,
  action: any
): MISState {
  switch (action.type) {
    case MISActions.ERROR_MSG:
      return { ...state, errormsg: action.payload };

    case MISActions.GENERATE_REPORT_URL:
      // debugger;
      return { ...state, reportURL: action.payload };

    default:
      return state;
  }
};
