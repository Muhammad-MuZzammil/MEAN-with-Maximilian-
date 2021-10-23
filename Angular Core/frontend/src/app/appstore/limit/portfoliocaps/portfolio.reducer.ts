import * as PortfoliocapsActions from './portfolio.actions';

import { PortfoliocapsState } from './portfolio.state';

const initialState: PortfoliocapsState = {
  GridDetailData: ''
};

export const PortfoliocapReducer = function(
  state: PortfoliocapsState = initialState,
  action: any
): PortfoliocapsState {
  switch (action.type) {
    case PortfoliocapsActions.RE_INITIALIZE:
      return initialState;
    case PortfoliocapsActions.LOAD_DETAIL_GRID:
      return { ...state, GridDetailData: action.payload };

    default:
      return state;
  }
};
