import { GlobalSearchState } from './globalsearch.state';
//import { GlobalSearchActions } from "./globalsearch.actions";
import * as GlobalSearchActions from './globalsearch.actions';

const initialState: GlobalSearchState = {
  globalSearchResultData: '',
  globalSearchFilter: '',
  errormsg: '',
  inputDataGlobalSearch: {}
};

export const GlobalSearchReducer = function(
  state: GlobalSearchState = initialState,
  action: any
): GlobalSearchState {
  switch (action.type) {
    case GlobalSearchActions.GLOBAL_SEARCH_LOADED_RESULT_RESET:
      // return { ...state, globalSearchResultData: {}, globalSearchFilter: '' };
      return { ...state, globalSearchResultData: {} };
      break;
    case GlobalSearchActions.GLOBAL_SEARCH_LOADED_RESULT:
      return { ...state, globalSearchResultData: action.payload };

    case GlobalSearchActions.GLOBAL_SEARCH_FILTER:
      return { ...state, globalSearchFilter: action.payload };

    case GlobalSearchActions.ERROR_MSG:
      return { ...state, errormsg: action.payload };

    case GlobalSearchActions.SET_INPUT_DATA_GLOBALSEARCH: {
      const { payload } = action;
      return {
        ...state,
        inputDataGlobalSearch: {
          ...state.inputDataGlobalSearch,
          [payload.key]: payload.value
        }
      };
    }
    default:
      return state;
  }
};
