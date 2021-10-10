export interface TransactionState {
  TransactionDealInfo: any;
  CpViewMoreData: any;
  branchSysSeq: any;
  cpSysSeq: any;
  DistributionDetailGrid: any;
  isdealType: any;
  DealExposureGrid: any; // added state for exposure grid
  DealAmndExposureGrid: any;
  DistExposureGrid: any;
  ViewCommentsData: any;
  inputData: { [k: string]: any };
  isBacklookup: boolean;
  errormsg: string;
  transDetaillookupData: any;
  dealDistReqData: any;
  isNewDistRecord: boolean;
  paymentEffectLookup: any;
  distUWGridData: any;
  approvalDetailData: any;
  approvalDetailDataForDist: any;
  dealScreenCountsData: any;
  tabSelectedIndex: number;
}
