import * as RatingActions from './rating.actions';
import { RatingState } from './rating.state';

const initialState: RatingState = {
  controllingRatingList: []
};

export const RatingReducer = function(
  state: RatingState = initialState,
  action: any
): RatingState {
  // //commentRemoved(state,"state+_+_+_+_+_+_+_+_")
  // //commentRemoved(action,"reducer action+_+_+_+_+_+_+_+_")
  switch (action.type) {
    case RatingActions.RE_INITIALIZE:
      return initialState;
    case RatingActions.SET_CONTROLLING_RATING_LIST:
      return {
        ...state,
        controllingRatingList: action.payload
      };

    default:
      return state;
  }
};
