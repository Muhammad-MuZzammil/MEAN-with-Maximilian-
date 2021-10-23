// import { UserdataActions } from './userdata.actions';
// import * as UserdataActions from './userdata.actions';
import { ConditionState } from './condition.state';
import * as ConditionActions from './condition.actions';

const initialState: ConditionState = {
  conditionSetGrid: '',
  conditionSetDetail: '',

  ConditionGrid: '',
  errormsg: ''
};

export const ConditionaReducer = function(
  state: ConditionState = initialState,
  action: any
): ConditionState {
  switch (action.type) {
    case ConditionActions.RE_INITIALIZE:
      return initialState;
    case ConditionActions.CONDITION_SET_GRID:
      return { ...state, conditionSetGrid: action.payload };

    case ConditionActions.CONDITION_SET_DETAIL:
      return { ...state, conditionSetDetail: action.payload };

    case ConditionActions.CONDITION_GRID:
      return { ...state, ConditionGrid: action.payload };
    case ConditionActions.ERROR_MSG:
      return { ...state, errormsg: action.payload };

    default:
      return state;
  }
};
