import * as RoutineActions from './routine.actions';
import { RoutineState } from './routine.state';

const initialState: RoutineState = {
  controllingRoutineList: []
};

export const RoutineReducer = function(
  state: RoutineState = initialState,
  action: any
): RoutineState {
  // //commentRemoved(state,"state+_+_+_+_+_+_+_+_")
  // //commentRemoved(action,"reducer action+_+_+_+_+_+_+_+_")
  switch (action.type) {
    case RoutineActions.RE_INITIALIZE:
      return initialState;
    case RoutineActions.SET_CONTROLLING_ROUTINE_LIST:
      return {
        ...state,
        controllingRoutineList: action.payload
      };

    default:
      return state;
  }
};
