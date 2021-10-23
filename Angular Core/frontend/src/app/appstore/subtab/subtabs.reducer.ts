import { SubtabState } from './subtab.state';
// import { SubtabActions } from './subtab.actions';
import * as SubtabActions from './subtab.actions';

const initialState: SubtabState = {
  subtabDetailData: '',
  subtabListData: '',
  subtabShareListData: '',
  subGridDetailData: '',
  subtabAddedDetailData: '',
  dataGrid: '',
  submitStatus: '',
  errormsg: ''
};

export const SubtabsReducer = function(
  state: SubtabState = initialState,
  action: any
): SubtabState {
  switch (action.type) {
    case SubtabActions.RE_INITIALIZE:
      return initialState;
    case SubtabActions.SUB_TAB_ADDED_RECORD:
      return { ...state, subtabAddedDetailData: action.payload };

    case SubtabActions.SUB_TAB_LOADED_DETAIL:
      return { ...state, subtabDetailData: action.payload };

    case SubtabActions.SUB_TAB_LODED_LIST:
      return {
        ...state,
        subtabListData: action.payload
      };
    case SubtabActions.SUB_TAB_SHARE_LODED_LIST:
      return {
        ...state,
        subtabShareListData: action.payload
      };
    case SubtabActions.LOADED_DETAIL_GRID:
      return {
        ...state,
        subGridDetailData: action.payload
      };
    case SubtabActions.DATA_GRID:
      return {
        ...state,
        dataGrid: action.payload
      };
    case SubtabActions.SET_SUBMIT_STATUS:
      const { payload } = action;
      return {
        ...state,
        submitStatus: payload
      };
    case SubtabActions.ERROR_MSG:
      return { ...state, errormsg: action.payload };
    default:
      return state;
  }
};
