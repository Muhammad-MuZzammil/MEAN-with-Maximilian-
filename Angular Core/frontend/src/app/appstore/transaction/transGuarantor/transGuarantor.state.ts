export interface TransGuarantorState {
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
  userPreferences: any;
  dataGrid: '';
  submitStatus: String;
  errormsg: string;
  csGuaranterDetailData: any;
}
