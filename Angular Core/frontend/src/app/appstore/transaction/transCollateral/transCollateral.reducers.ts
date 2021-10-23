import { TransCollateralState } from './transCollateral.state';
import * as TransCollateralActions from './transCollateral.actions';
import * as ActionTypeConst from '../../common/common.const';
const initialState: TransCollateralState = {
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
  transCollateralDetailData: '',
  transCollateralListData: '',
  transCollateralShareListData: '',
  transCollateralGridDetailData: '',
  transcollateralAddedDetailData: '',
  userPreferences: {},
  dataGrid: '',
  submitStatus: '',
  errormsg: ''
};

export const TransCollateralReducer = function(
  state: TransCollateralState = initialState,
  action: any
): TransCollateralState {
  switch (action.type) {
    case ActionTypeConst.RE_INITIALIZE:
      return initialState;
    case ActionTypeConst.SET_SUBMIT_STATUS: {
      const { payload } = action;
      return {
        ...state,
        submitStatus: payload
      };
    }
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

    case TransCollateralActions.SUB_TAB_ADDED_RECORD:
      return { ...state, transcollateralAddedDetailData: action.payload };

    case TransCollateralActions.SUB_TAB_LOADED_DETAIL:
      return { ...state, transCollateralDetailData: action.payload };

    case TransCollateralActions.SUB_TAB_LODED_LIST:
      return {
        ...state,
        transCollateralListData: action.payload
      };
    case TransCollateralActions.SUB_TAB_SHARE_LODED_LIST:
      return {
        ...state,
        transCollateralShareListData: action.payload
      };
    case TransCollateralActions.LOADED_DETAIL_GRID:
      return {
        ...state,
        transCollateralGridDetailData: action.payload
      };
    case TransCollateralActions.DATA_GRID:
      return {
        ...state,
        dataGrid: action.payload
      };
    case TransCollateralActions.SET_SUBMIT_STATUS:
      const { payload } = action;
      return {
        ...state,
        submitStatus: payload
      };
    case TransCollateralActions.ERROR_MSG:
      return { ...state, errormsg: action.payload };
    default:
      return state;
  }
};
