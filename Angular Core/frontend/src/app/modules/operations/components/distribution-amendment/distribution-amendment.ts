export interface DistributionAmendment {
  sysSeq: number;
  // tranSysSeq: number;
  trxSysSeq: number;
  trxAmdSysSeq: number;
  distType: number;
  isReserveReq: number;
  enteredBySysSeq: number;
  branchSysSeq: number;
  distRefNo: string;
  cpSysSeq: number;
  custSysSeq: number;
  pcpSysSeq: number;
  dcrSysSeq: number;
  icrSysSeq: number;
  icr2SysSeq: number;
  cpBranchName: string;
  leSysSeq: number;
  cuSysSeq: number;
  ccySysSeq: number;
  ccyRate: number;
  origStDate: Date;
  stDate: Date;
  mtDate: Date;
  isCntrGuarDeal: number;
  extTnrDays: number;
  exMatDate: Date;

  facltySysSeq: number;
  uwSysSeq: number;
  isSettle: number;
  settleDate: Date;
  settledOnDate: Date;
  valueDt: Date;
  valOfAppDt: Date;
  matGraceDays: number;
  tnrDays: number;
  reqstSysSeq: number;
  isEffctAppl: number;
  expSettleDate: Date;
  distPcnt: number;
  amount: string;
  amountCv: string;
  balAmount: string;
  balAmountCv: string;
  prevBalAmount: number;
  prevBalAmountCv: string;
  isFunded: number;
  coverType: number;
  isResrvLmt: number;
  resrvLmtUpTo: Date;
  comments: string;
  status: number;
  prntDlType: string;
  versionNo: number;
  isInterfaceDeal: number;
  bidDetchAmountCv: number;
  bidDetchAmount: number;
  bidTrxDistSysSeq: number;
  isDetached: number;
  isBidDeal: number;
  isRefrReq: number;
  STP_RULE_SYS_SEQ: number;
  isApprStp: number;
  secndApprUserSysSeq: number;
  firstApprUserSysSeq: number;
  secStatus: number;
  icr2CbtierSysSeq: number;
  icrCbtierSysSeq: number;
  dcrCbtierSysSeq: number;
  pcpCbtierSysSeq: number;
  CUST_CBTIER_SYS_SEQ: number;
  cpCbtierSysSeq: number;
  icr2CustGrpSysSeq: number;
  dcrCustGrpSysSeq: number;
  pcpCustGrpSysSeq: number;
  custCustGrpSysSeq: number;
  cpCustGrpSysSeq: number;
  icr2IsLclRisk: number;
  icrIsLclRisk: number;
  dcrIsLclRisk: number;
  pcpIsLclRisk: number;
  custIsLclRisk: number;
  cpIsLclRisk: number;

  custCode: string;
  custName: string;

  pcpCode: string;
  pcpName: string;

  icrCode: string;
  icrName: string;

  icr2Code: string;
  icr2Name: string;

  leCode: string;

  regnSysSeq: number;
  regnCode: string;
  regnName: string;
  matDate: Date;
  cpCustGrpName: string;
  custCustGrpName: string;
  pcpCustGrpName: string;

  dcrCustGrpName: string;

  icrCustGrpSysSeq: number;
  icrCustGrpName: string;

  icr2CustGrpName: string;
  cpCbtierCode: string;
  cpCbtierName: string;
  custCbtierSysSeq: number;
  custCbtierCode: string;
  custCbtierName: string;
  pcpCbtierCode: string;
  pcpCbtierName: string;
  dcrCbtierCode: string;
  dcrCbtierName: string;
  icrCbtierCode: string;
  icrCbtierName: string;
  icr2CbtierCode: string;
  icr2CbtierName: string;
  firstApprUserName: string;
  firstApprDate: number;
  secndApprUserName: string;
  secndApprDate: number;
  stpRuleSysSeq: number;
  moveToHistDate: number;
  trxPbSysSeq: number;
  trxPbAmdSysSeq: number;
  //fields for grid
  brSysSeq: number;
  brsiteCode: string;
  brSiteName: string;
  secStatusDescr: string;
  cpCode: string;
  cpName: string;
  cuCode: string;
  cuName: string;
  dcrCode: string;
  dcrName: string;
  ccyCode: string;
  ccyName: string;
  statusDescr: string;
  leName: string;

  dealCpSysSeq: number;

  gernalSysSeq: number;
  maxTrxAmount: string;
  maxTrxAmountCv: string;
  prntContrRefNo: string;

  //Insurance premium amount
  insPremAmt: number;

  //Insurance premium amount Counter Value
  insPremAmtCntrval: number;

  //Annualize insurance premium bppa
  anulizeInsPremBppa: number;

  //Insurance skim bppa
  insSkimBppa: number;

  //Asset annualize fee bpppa
  asstAnulizeFeeBppa: number;

  //Insurance skim amount
  insSkimAmt: number;

  //Insurance skim amount counter value
  insSkimAmtCntrval: number;

  lstActnStatus: number;

  agrmtSysSeq: number;
  agreementCode: string;
  facilityAgreementName: string;
  uwPrtcpnt: UnderWriter[];

  //for locking mechanism
  isLock: number;
  lockBySysSeq: number;
  lockByUsername: string;
  lockId: number;
  lockOn: Date;
  isLockByOtherUser: number;
  isLockByMe: number;
  isExplicitLock: number;
  name: string;

  //bid amount
  bidInprocessAmount: string;
  bidInprocessAmountCv: string;
  totallinkedAmount: string;
  totallinkedAmountCv: string;

  //payment Fields
  postedPaymentAmount: number;
  postedPaymentAmountCv: string;
  inProcessPaymentCount: string;

  //Fields From Agreement Lookup
  invstrShare: number;
  bankSharePcnt: number;

  //distamend field
  distAmendRefNo: string;
  trxDistSysSeq: number;
  amdMode: number;
  amdModeAmount: number;
  amdModeAmountCv: number;
  isMerged: number;
  prntDlStDate: Date;
  isSettleWithPrnt: number;
}
export interface UnderWriter {
  sysSeq: number;
  trxDistSysSeq: number;
  cpSysSeq: number;
  cpIsLclRisk: number;
  cpCustGrpSysSeq: number;
  custSysSeq: number;
  custIsLclRisk: number;
  custCustGrpSysSeq: number;
  pcpSysSeq: number;
  pcpIsLclRisk: number;
  pcpCustGrpSysSeq: number;
  dcrSysSeq: number;
  dcrIsLclRisk: number;
  dcrCustGrpSysSeq: number;
  icrSysSeq: number;
  icrIsLclRisk: number;
  icrCustGrpSysSeq: number;
  icr2SysSeq: number;
  icr2IsLclRisk: number;
  icr2CustGrpSysSeq: number;
  cpBranchName: number;
  coverType: number;
  uwCcySysSeq: number;
  uwCcyRate: number;
  uwPcnt: number;
  uwAmount: number;
  uwAmountCv: number;
  uwEftvAmount: number;
  uwEftvAmountCv: number;
  uwCpSysSeq: number;
  cpCbtierSysSeq: number;
  custCbtierSysSeq: number;
  pcpCbtierSysSeq: number;
  dcrCbtierSysSeq: number;
  icrCbtierSysSeq: number;
  icr2CbtierSysSeq: number;
}
