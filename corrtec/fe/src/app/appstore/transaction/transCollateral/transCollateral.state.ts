export interface TransCollateralState {
  timerFutureDate: Date;
  isActionError: boolean;
  isNewRecord: boolean;
  isUnlmtd: boolean;
  isShowGrid: boolean;
  isShowLookup: boolean;
  isShowLookupCond: boolean;
  csLogData: any;
  csLogGridParams: any;
  csListData: any;
  csGridData: any;
  csGridParams: any;
  csDetailData: any;
  csChildDetailData: any;
  inputData: { [k: string]: any };
  csLookupObject: { [k: string]: any };
  csAutoLookupParams: any;
  csAutoLookupData: any;
  dataGrid: '';
  submitStatus: String;
  transCollateralDetailData: any;
  transCollateralListData: any;
  transCollateralShareListData: any;
  transCollateralGridDetailData: any;
  transcollateralAddedDetailData: any;
  userPreferences: { [k: string]: any };
  errormsg: string;
}
