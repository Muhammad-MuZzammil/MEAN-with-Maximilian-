import { TransGuarantorState } from './transGuarantor.state';
import * as TransGuarantorActions from './transGuarantor.actions';
import * as ActionTypeConst from '../../common/common.const';

const initialState: TransGuarantorState = {
  timerFutureDate: new Date(new Date().getTime() + 20 * 60000),
  isActionError: false,
  isNewRecord: false,
  isUnlmtd: false,
  isShowGrid: true,
  isShowLookup: false,
  isShowLookupCond: false,
  csLogData: {},
  csLogGridParams: {},
  csListData: {},
  csGridData: {},
  csGridParams: {},
  csDetailData: {},
  csChildDetailData: {},
  inputData: {},
  csLookupObject: {},
  csAutoLookupParams: {},
  csAutoLookupData: {},
  userPreferences: {},
  dataGrid: '',
  submitStatus: '',
  errormsg: '',
  csGuaranterDetailData: ''
};

export const TransGuarantorReducer = function(
  state: TransGuarantorState = initialState,
  action: any
): TransGuarantorState {
  switch (action.type) {
    case ActionTypeConst.RE_INITIALIZE:
      return initialState;
    case ActionTypeConst.RESET_TIMER:
      return {
        ...state,
        timerFutureDate: new Date(new Date().getTime() + 20 * 60000)
      };

    case ActionTypeConst.IS_ACTION_ERROR:
      return {
        ...state,
        isActionError: action.payload
      };

    case ActionTypeConst.RESET_COMMON_STATE:
      return {
        ...state,
        timerFutureDate: new Date(new Date().getTime() + 20 * 60000),
        isActionError: false,
        isNewRecord: false,
        isUnlmtd: false,
        isShowGrid: true,
        isShowLookup: false,
        isShowLookupCond: false,
        csLogData: {},
        csLogGridParams: {},
        csListData: {},
        csGridData: {},
        csGridParams: {},
        csDetailData: {},
        csChildDetailData: {},
        inputData: {},
        csLookupObject: {},
        csAutoLookupParams: {},
        csAutoLookupData: {},
        userPreferences: {}
      };

    case ActionTypeConst.SET_LOOKUP_PARAMS: {
      const { payload } = action;
      return {
        ...state,
        csLookupObject: {
          ...state.csLookupObject,
          [payload.key]: payload.value
        }
      };
    }

    case ActionTypeConst.SET_AUTO_LOOKUP_PARAMS:
      return {
        ...state,
        csAutoLookupParams: action.payload
      };

    case ActionTypeConst.LOADED_AUTO_LOOKUP:
      return {
        ...state,
        csAutoLookupData: action.payload
      };

    case ActionTypeConst.IS_NEW_RECORD:
      return {
        ...state,
        isNewRecord: action.payload
      };

    case ActionTypeConst.IS_UNLMTD:
      return {
        ...state,
        isUnlmtd: action.payload
      };

    case ActionTypeConst.SHOW_GRID:
      return {
        ...state,
        isShowGrid: action.payload
      };

    case ActionTypeConst.SHOW_LOOKUP:
      return {
        ...state,
        isShowLookup: action.payload
      };

    case ActionTypeConst.SHOW_LOOKUP_COND:
      return {
        ...state,
        isShowLookupCond: action.payload
      };

    case ActionTypeConst.SET_INPUT_DATA: {
      const { payload } = action;
      return {
        ...state,
        inputData: {
          ...state.inputData,
          [payload.key]: payload.value
        }
      };
    }

    case ActionTypeConst.SET_USER_PREFERENCES: {
      const { payload } = action;
      return {
        ...state,
        userPreferences: {
          ...state.userPreferences,
          [payload.key]: payload.value
        }
      };
    }

    case ActionTypeConst.DELETE_INPUT_DATA:
      return {
        ...state,
        inputData: {
          ...state.inputData,
          [action.payload.key]: null
        }
      };

    case ActionTypeConst.LOADED_GRID:
      return {
        ...state,
        csGridData: action.payload
      };

    case ActionTypeConst.ASSOCIATED_RECORD:
    case ActionTypeConst.DISSOCIATED_RECORD:
    case ActionTypeConst.LOADED_LIST:
      return {
        ...state,
        csListData: action.payload
      };

    case ActionTypeConst.LOADED_DETAIL:
      return {
        ...state,
        csDetailData: action.payload
      };

    case ActionTypeConst.LOADED_CHILD_DETAIL:
      return {
        ...state,
        csChildDetailData: action.payload
      };

    case ActionTypeConst.UNLOADED_CHILD_DETAIL:
      return {
        ...state,
        csChildDetailData: action.payload
      };

    case ActionTypeConst.SET_GRID_PARAMS:
      return {
        ...state,
        csGridParams: action.payload
      };

    case ActionTypeConst.SET_LOG_GRID_PARAMS:
      return {
        ...state,
        csLogGridParams: action.payload
      };

    case ActionTypeConst.LOADED_LOG:
      return {
        ...state,
        csLogData: action.payload
      };

    case ActionTypeConst.SET_GRID_DATA:
      return {
        ...state,
        csGridData: action.payload
      };

    case ActionTypeConst.ADDED_RECORD:
      return {
        ...state,
        csDetailData: action.payload
      };

    case ActionTypeConst.ADDED_CHILD_RECORD:
      return {
        ...state,
        csListData: action.payload
      };

    case ActionTypeConst.UPDATED_RECORD:
      return {
        ...state,
        csDetailData: action.payload
      };

    case ActionTypeConst.VERIFIED_RECORD:
      return {
        ...state,
        csDetailData: action.payload
      };

    case ActionTypeConst.ACTIVATED_RECORD:
      return {
        ...state,
        csDetailData: action.payload
      };

    case ActionTypeConst.DEACTIVATED_RECORD:
      return {
        ...state,
        csDetailData: action.payload
      };

    case ActionTypeConst.DELETED_RECORD:
      // const csGridDataFiltered =  state.csGridData.filter(record => record.id !== action.payload);
      return {
        ...state
        // csGridData: csGridDataFiltered
      };

    case ActionTypeConst.SYNC_DATA:
      return state;

    case ActionTypeConst.SET_SUBMIT_STATUS:
      const { payload } = action;
      return {
        ...state,
        submitStatus: payload
      };
    case TransGuarantorActions.ERROR_MSG:
      return { ...state, errormsg: action.payload };
    case TransGuarantorActions.GUARANTER_DETAIL_DATA:
      return {
        ...state,
        csGuaranterDetailData: action.payload
      };
    default:
      return state;
  }
};
