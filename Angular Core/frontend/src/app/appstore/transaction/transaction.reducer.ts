import * as TrasactionActions from './transaction.actions';
import { TransactionState } from './transaction.state';
import * as ActionTypeConst from '../common/common.const';

const initialState: TransactionState = {
  TransactionDealInfo: [],
  CpViewMoreData: {},
  branchSysSeq: '',
  cpSysSeq: '',
  DistributionDetailGrid: [],
  DealExposureGrid: [],
  DealAmndExposureGrid: [],
  DistExposureGrid: [],
  isdealType: '',
  ViewCommentsData: {},
  inputData: {},
  isBacklookup: false,
  errormsg: '',
  transDetaillookupData: '',
  isNewDistRecord: false,
  dealDistReqData: [],
  paymentEffectLookup: {},
  distUWGridData: '',
  approvalDetailData: {},
  approvalDetailDataForDist: {},
  dealScreenCountsData: {},
  tabSelectedIndex: 0
};

export const TransactionReducer = function(
  state: TransactionState = initialState,
  action: any
): TransactionState {
  switch (action.type) {
    case TrasactionActions.RE_INITIALIZE:
      return initialState;
    case TrasactionActions.TAB_CHANGE:
      return { ...state, tabSelectedIndex: action.payload };
    case TrasactionActions.GET_DEAL_INFO:
      return {
        ...state,
        TransactionDealInfo: action.payload
      };
    case TrasactionActions.SET_CP_VIEW_MORE:
      return {
        ...state,
        CpViewMoreData: action.payload
      };
    case TrasactionActions.SET_PAYMENT_EFFECT_LOOKUP_DATA:
      return {
        ...state,
        paymentEffectLookup: action.payload
      };
    case TrasactionActions.SET_BRANCH_SYS_SEQ_AND_CP_SYS_SEQ:
      return {
        ...state,
        branchSysSeq: action.payload[0],
        cpSysSeq: action.payload[1]
      };
    case TrasactionActions.GET_DIST_DETAIL_GRID:
      return {
        ...state,
        DistributionDetailGrid: action.payload
      };
    case TrasactionActions.IS_DEAL_TYPE:
      return { ...state, isdealType: action.payload };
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
    case TrasactionActions.GET_VIEW_COMMENTS:
      return {
        ...state,
        ViewCommentsData: action.payload
      };
    case TrasactionActions.IS_BACK_LOOKUP:
      return {
        ...state,
        isBacklookup: action.payload
      };
    case TrasactionActions.ERROR_MSG:
      return {
        ...state,
        errormsg: action.payload
      };
    case TrasactionActions.GET_DEAL_EXPOSURE_GRID: // Exposure Grid Reducer Added
      return {
        ...state,
        DealExposureGrid: action.payload
      };

    case TrasactionActions.GET_AMND_DEAL_EXPOSURE_GRID: // Exposure Grid Reducer Added
      return {
        ...state,
        DealAmndExposureGrid: action.payload
      };

    case TrasactionActions.GET_DIST_EXPOSURE_GRID: // Exposure Grid Reducer Added
      return {
        ...state,
        DistExposureGrid: action.payload
      };

    case TrasactionActions.TRANS_DETAIL_LOOKUP_DATA:
      return {
        ...state,
        transDetaillookupData: action.payload
      };
    case TrasactionActions.IS_NEW_DIST_RECORD:
      return {
        ...state,
        isNewDistRecord: action.payload
      };
    case TrasactionActions.DEAL_DIST_REQ_DATA:
      return {
        ...state,
        dealDistReqData: action.payload
      };
    case TrasactionActions.UNDERWRITER_GRID_DATA:
      return {
        ...state,
        distUWGridData: action.payload
      };

    case TrasactionActions.LOAD_APPROVAL_DETAIL:
      return {
        ...state,
        approvalDetailData: action.payload
      };

    case TrasactionActions.GET_DEAL_SCREEN_COUNTS:
      return {
        ...state,
        dealScreenCountsData: action.payload
      };

    case TrasactionActions.LOAD_APPROVAL_DETAIL_FOR_DIST:
      return {
        ...state,
        approvalDetailDataForDist: action.payload
      };

    default:
      return state;
  }
};
