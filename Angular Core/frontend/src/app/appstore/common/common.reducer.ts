import { TableEnums } from 'app/modules/common/enums-constants/table-enum.enum';

import * as ActionTypeConst from '../common/common.const';
import * as LookupObject from './../../modules/common/components/Lookups/lookupObject';

import { CommonState } from './common.state';

const initialState: CommonState = {
  timerFutureDate: new Date(new Date().getTime() + 20 * 60000),
  accordianLevel: -1,
  isActionError: false,
  isNewRecord: false,
  effectiveAmndDetail: {},
  isUnlmtd: false,
  isShowGrid: true,
  isShowLookup: false,
  isShowLookupCond: false,
  loadingVisible: false,
  csLogData: {},
  csLogGridParams: {},
  csListData: {},
  csGridData: {},
  csGridParams: {},
  csDetailData: [],
  csChildDetailData: {},
  inputData: {},
  getAccordianItem: {},
  getAccordianItemArr: {},
  csLookupObject: {},
  csAutoLookupParams: {},
  csAutoLookupData: {},
  userPreferences: {},
  submitStatus: '',
  errormsg: null,
  lookupLevel: 1,
  lookupCounter: 0,
  LacListData: null,
  LacGlobalPositionListData: {},
  isShowLookupRes: false,
  restrictionListData: {},
  isShowLookupCom: false,
  commitedListData: {},
  operationDealData: {},
  limitExceptionWindow: null,
  operationActionType: '',
  dlDistReqData: {},
  isNewFromMenu: false,
  csDetailDataForParent: '',
  clearHostReference: false,
  isShowLookupApprExcptns: false,
  apprExcepListData: {},
  isShowLookupApprExcsViol: false,
  apprLmtExcepViolListData: {},
  isShowLookupReservedLimit: false,
  reservedLimitData: {},
  setReservedWindowData: null,
  isshowlookupvof: false,
  isShowLookupDrillDawn: false,
  drillDownData: {},
  globalGridObj: {},
  operationlookupclosedaction: false,
  parentLookupGridData: [],
  currentTheme: 'light',
  validationmsg: null,
  isSucessValidityOfApprDate: false
};

export const CommonReducer = function(
  state: CommonState = initialState,
  action: any
): CommonState {
  switch (action.type) {
    case ActionTypeConst.RE_INITIALIZE:
      return {
        ...state,
        // csLogData: {},
        csListData: {},
        csGridData: {},
        // csGridParams: {},
        csDetailData: [],
        csChildDetailData: {},
        inputData: {},
        csLookupObject: {},
        // csAutoLookupParams: {},
        // csAutoLookupData: {},
        // LacListData: {},
        // LacGlobalPositionListData: {},
        // restrictionListData: {},
        // commitedListData: {},
        // operationDealData: {},
        // dlDistReqData: {},
        // apprExcepListData: {},
        // apprLmtExcepViolListData: {},
        // reservedLimitData: {},
        // drillDownData: {},
        csDetailDataForParent: ''
      };
    case ActionTypeConst.SET_GLOBAL_GRID_OBJ:
      return {
        ...state,
        globalGridObj: action.payload
      };
    case ActionTypeConst.ERROR_MSG:
      return {
        ...state,
        errormsg: action.payload
      };
    case ActionTypeConst.VALIDATION_MSG:
      return {
        ...state,
        validationmsg: action.payload
      };
    case ActionTypeConst.RESET_TIMER:
      return {
        ...state,
        timerFutureDate: new Date(new Date().getTime() + 20 * 60000)
      };

    case ActionTypeConst.LOOKUPLEVEL:
      return {
        ...state,
        lookupLevel: action.payload
      };

    case ActionTypeConst.IS_ACTION_ERROR:
      return {
        ...state,
        isActionError: action.payload
      };

    case ActionTypeConst.LOAD_COMMENT_GRID:
      ////commentRemoved!!', action);
      const { payload } = action;
      ////commentRemoved
      return {
        ...state,
        csGridData: payload
      };

    case ActionTypeConst.ADD_LOOKUP_COUNTER:
      const { lookupCounter } = state;
      return {
        ...state,
        lookupCounter: lookupCounter + 1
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
        isShowLookupApprExcptns: false,
        csLogData: {},
        csLogGridParams: {},
        csListData: {},
        csGridData: {},
        csGridParams: {},
        csDetailData: [],
        csChildDetailData: {},
        inputData: {},
        getAccordianItem: {},
        getAccordianItemArr: {},
        csLookupObject: {},
        csAutoLookupParams: {},
        csAutoLookupData: {},
        userPreferences: {},
        LacListData: null,
        LacGlobalPositionListData: {},
        restrictionListData: {},
        commitedListData: {},
        apprExcepListData: {},
        isShowLookupApprExcsViol: false,
        apprLmtExcepViolListData: {},
        isShowLookupReservedLimit: false,
        reservedLimitData: {},
        setReservedWindowData: null,
        isshowlookupvof: false,
        isShowLookupDrillDawn: false,
        drillDownData: {},
        operationlookupclosedaction: false
      };

    case ActionTypeConst.SET_LOOKUP_PARAMS: {
      // debugger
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

    case ActionTypeConst.RESET_LOOKUP_RES:
      ////commentRemoved
      return {
        ...state,
        csLookupObject: {},
        csAutoLookupParams: {},
        csAutoLookupData: {}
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

    case ActionTypeConst.SHOW_LOOKUP_DRILLDOWN:
      return {
        ...state,
        isShowLookupDrillDawn: action.payload
      };

    case ActionTypeConst.SHOW_LOOKUP_RES:
      return {
        ...state,
        isShowLookupRes: action.payload
      };

    case ActionTypeConst.SHOW_LOOKUP_COM:
      return {
        ...state,
        isShowLookupCom: action.payload
      };

    case ActionTypeConst.SHOW_LOOKUP_COND:
      return {
        ...state,
        isShowLookupCond: action.payload
      };

    case ActionTypeConst.SHOW_LOOKUP_RESERVEDLIMITLOOKUP:
      return {
        ...state,
        isShowLookupReservedLimit: action.payload
      };
    case ActionTypeConst.RESERVEDLIMITLOOKUP_DATA:
      return {
        ...state,
        reservedLimitData: action.payload
      };

    case ActionTypeConst.SHOW_LOOKUP_APPR_EXPT:
      return {
        ...state,
        isShowLookupApprExcptns: action.payload
      };

    case ActionTypeConst.SHOW_LOOKUP_APPR_LMT_EXCS_VIOL:
      return {
        ...state,
        isShowLookupApprExcsViol: action.payload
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

    case ActionTypeConst.SET_ACCORDIAN_ITEM: {
      const { payload } = action;
      return {
        ...state,
        getAccordianItem: {
          ...state.getAccordianItem,
          [payload.key]: payload.value
        }
      };
    }

    case ActionTypeConst.SET_ACCORDIAN_ITEM_ARR: {
      const { payload } = action;
      return {
        ...state,
        getAccordianItemArr: {
          ...state.getAccordianItemArr,
          [payload.key]: payload.value
        }
      };
    }

    case ActionTypeConst.SET_ACCORDIAN_INCREMENT_LEVEL: {
      const { payload } = action;
      return {
        ...state,
        accordianLevel: state.accordianLevel + 1
      };
    }

    case ActionTypeConst.SET_ACCORDIAN_DECREMENT_LEVEL: {
      const { payload } = action;
      return {
        ...state,
        accordianLevel: state.accordianLevel - 1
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

    case 'reset':
      return initialState;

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

    case ActionTypeConst.LOADED_LAC_LIST:
      return {
        ...state,
        LacListData: action.payload
      };

    case ActionTypeConst.LOADED_GLOBALPOSITION_LAC_LIST:
      return {
        ...state,
        LacGlobalPositionListData: action.payload
      };

    case ActionTypeConst.LOADED_DETAIL:
      //  debugger;
      return {
        ...state,
        csDetailData: [...state.csDetailData, action.payload]
      };

    case ActionTypeConst.REMOVE_LAST_LOADED_DETAIL:
      // const lastLoadedDetailRem = state.csDetailData.filter( (item, index) =>
      // index !== (state.csDetailData.length - 1) );

      // console.log(lastLoadedDetailRem)
      return {
        ...state,
        csDetailData: [
          ...state.csDetailData.filter(
            (item, index) => index !== state.csDetailData.length - 1
          )
        ]
      };

    case ActionTypeConst.RESET_LOADED_DETAIL:
      return {
        ...state,
        csDetailData: []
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

    case ActionTypeConst.AMNDT_EFFECT_DETAIL:
      // const csGridDataFiltered =  state.csGridData.filter(record => record.id !== action.payload);
      return {
        ...state,
        effectiveAmndDetail: action.payload
      };

    case ActionTypeConst.DELETED_RECORD:
      // const csGridDataFiltered =  state.csGridData.filter(record => record.id !== action.payload);
      return {
        ...state
        // csGridData: csGridDataFiltered
      };
    case ActionTypeConst.LOAD_VISIBLE:
      return {
        ...state
        // loadingVisible: false // --Temporarily Stopped This method --
      };
    case ActionTypeConst.LOAD_VISIBLE_TEMP:
      return {
        ...state,
        loadingVisible: action.payload // --Temporarily Used This method --
      };

    case ActionTypeConst.RESTRICTIONS_LIST_DATA:
      return {
        ...state,
        restrictionListData: action.payload
      };

    case ActionTypeConst.COMMITED_LIST_DATA:
      return {
        ...state,
        commitedListData: action.payload
      };
    case ActionTypeConst.LOADED_APPR_EXCEP_LIST:
      return {
        ...state,
        apprExcepListData: action.payload
      };

    case ActionTypeConst.APPR_LMT_EXCEP_VIOL_LIST:
      return {
        ...state,
        apprLmtExcepViolListData: action.payload
      };
    case ActionTypeConst.SYNC_DATA:
      return state;

    case ActionTypeConst.OPERATION_DEAL_DATA:
      return {
        ...state,
        operationDealData: action.payload
      };

    case ActionTypeConst.EXCEPTION_WINDOW:
      return {
        ...state,
        limitExceptionWindow: action.payload
      };

    case ActionTypeConst.SHOW_LOOKUP_VOF:
      return {
        ...state,
        isshowlookupvof: action.payload
      };

    case ActionTypeConst.OPERATION_ACTION_DATA:
      return {
        ...state,
        operationActionType: action.payload
      };
    case ActionTypeConst.DL_DIST_REQUEST_DATA:
      return {
        ...state,
        dlDistReqData: action.payload
      };
    case ActionTypeConst.SET_RESERVED_LIMIT_WINDOW:
      return {
        ...state,
        setReservedWindowData: action.payload
      };
    case ActionTypeConst.DRILLDOWN_DATA:
      return {
        ...state,
        drillDownData: action.payload
      };
    case ActionTypeConst.IS_NEW_FROM_MENU:
      return {
        ...state,
        isNewFromMenu: action.payload
      };

    case ActionTypeConst.DETAIL_DATA_FOR_PARENT:
      return {
        ...state,
        csDetailDataForParent: action.payload
      };
    case ActionTypeConst.SET_CLEAR_HOST_REFERENCE:
      return {
        ...state,
        clearHostReference: action.payload
      };

    case ActionTypeConst.OPERATION_LOOKUP_CLOSED_ACTION:
      return {
        ...state,
        operationlookupclosedaction: action.payload
      };
    case ActionTypeConst.LOADED_PARENT_LOOKUP_GRID:
      return {
        ...state,
        parentLookupGridData: action.payload
      };

    case ActionTypeConst.CURRENT_THEME:
      return {
        ...state,
        currentTheme: action.payload
      };
    case ActionTypeConst.IS_SUCCESS_VALIDITY_DATE:
      return {
        ...state,
        isSucessValidityOfApprDate: action.payload
      };
    // case ActionTypeConst.SET_SUBMIT_STATUS:
    //   const { payload } = action;
    //   return {
    //     ...state,
    //     submitStatus: payload
    //   };

    default:
      return state;
  }
};
