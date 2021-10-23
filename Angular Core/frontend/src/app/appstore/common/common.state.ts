import { LookupParamsObject } from 'app/modules/common/components/Lookups/lookupObject';
import { TableEnums } from 'app/modules/common/enums-constants/table-enum.enum';

export interface CommonState {
  accordianLevel: number;
  timerFutureDate: Date;
  effectiveAmndDetail: any;
  isActionError: boolean;
  isNewRecord: boolean;
  isUnlmtd: boolean;
  isShowGrid: boolean;
  isShowLookup: boolean;
  isShowLookupCond: boolean;
  isShowLookupRes: boolean;
  isShowLookupCom: boolean;
  csLogData: any;
  csLogGridParams: any;
  csListData: any;
  csGridData: any;
  csGridParams: any;
  csDetailData: any;
  csChildDetailData: any;
  inputData: { [k: string]: any };
  getAccordianItem: { [k: string]: any };
  getAccordianItemArr: { [k: string]: any };
  csLookupObject: { [k: string]: any };
  csAutoLookupParams: any;
  csAutoLookupData: any;
  submitStatus: String;
  loadingVisible: boolean;
  userPreferences: { [k: string]: any };
  operationDealData: any;
  operationActionType: any; // to check action of deal
  restrictionListData: any;
  commitedListData: any;
  validationmsg: string;
  errormsg: string;
  LacListData: any;
  LacGlobalPositionListData: any;
  lookupLevel: any;
  lookupCounter: number;
  limitExceptionWindow: any;
  dlDistReqData: any;
  isNewFromMenu: boolean;

  csDetailDataForParent: any;
  clearHostReference: boolean;

  isShowLookupApprExcptns: boolean;
  apprExcepListData: any;
  isShowLookupApprExcsViol: boolean;
  apprLmtExcepViolListData: any;

  isShowLookupReservedLimit: boolean;
  reservedLimitData: any;

  setReservedWindowData: any;

  isshowlookupvof: any;

  isShowLookupDrillDawn: any;
  drillDownData: any;
  globalGridObj: any;

  operationlookupclosedaction: boolean;
  parentLookupGridData: any;
  currentTheme: any;

  isSucessValidityOfApprDate: boolean;
}
