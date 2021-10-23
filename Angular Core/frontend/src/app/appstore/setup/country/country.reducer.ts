import * as CountryActions from './country.actions';
import { CountryState } from './country.state';

const initialState: CountryState = {
  controllingUnitsList: []
};

export const CountryReducer = function(
  state: CountryState = initialState,
  action: any
): CountryState {
  switch (action.type) {
    case CountryActions.RE_INITIALIZE:
      return initialState;
    case CountryActions.SET_CONTROLLING_UNITS_LIST:
      return {
        ...state,
        controllingUnitsList: action.payload
      };

    default:
      return state;
  }
};
