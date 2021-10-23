export interface TransactionAmendment {
  sysSeq: number;
  parentTrxSysSeq: number;

  amendmentMode: number;
  amendmentModeAmount: number;
  amendmentModeAmountCv: number;
  trxIntInfoSysSeq: number;

  tolAmount: number;
  tolAmountCv: number;
  cumCollateralAmt: number;
  cumCollateralAmtCV: number;
  cumGuarantorAmt: number;
  cumGuarantorAmtCV: number;

  versionNo: number;

  isReservationReq: number;

  advCbSysSeq: number;
  advCbCode: string;
  advCbName: string;

  ccySysSeq: number;
  ccyCode: string;
  ccyName: string;
  amount: number;
  amountCv: number;

  ccyRate: number;

  appValDate: Date;

  applFreeTxtName: string;
  applSysSeq: number;
  applCode: string;
  applName: string;

  autoLqdtDays: number;

  balAmount: number;
  balAmountCv: number;

  beneFreeTxtName: string;
  beneSysSeq: number;
  beneCode: string;
  beneName: string;
  beneHoCtryName: string;

  branchSysSeq: number;
  branchCode: string;
  branchName: string;

  enteredBySysSeq: number;
  enteredByCode: string;
  enteredByName: string;

  contrRefNo: string;

  cpBranchName: string;

  cpSysSeq: number;
  cpCode: string;
  cpName: string;
  cityName: string;

  cttypeSysSeq: number;
  cttypeCode: string;
  ctTypeName: string;

  cuSysSeq: number;
  cuName: string;
  cuCode: string;

  custSysSeq: number;
  custName: string;

  dcrSysSeq: number;
  dcrName: string;

  deffPyDays: number;

  docDays: number;

  expDate: Date;

  extMatDate: Date;

  extTnrDays: number;

  gdsSysSeq: number;
  gdsCode: string;
  gdsName: string;
  gdsIsRequiredComments: number;

  icrSysSeq: number;
  icrName: string;

  icr2SysSeq: number;
  icr2Name: string;

  /**
   * ACCORDION = basic info accordion
   * FIELD NAME = Incidental Deal
   * VALUES = 0 -> Comprehensive(DEFAULT)
   *          1 -> Country
   *          2 -> Customer
   *          3 -> None
   */
  incdntDlIndctr: number;

  isRefrReq: number;

  indSysSeq: number;
  indCode: string;
  indName: string;

  isAutoLqdt: number;

  /**
   * ACCORDION = basic info accordion
   * FIELD NAME = Product Category
   * VALUES = 0 -> Unfunded(DEFAULT)
   *          1 -> Funded
   */
  isFunded: number; // 64

  /**
   * ACCORDION = basic info accordion
   * FIELD NAME = Open Ended Tenor
   * VALUES = 0 -> No(DEFAULT)
   *          1 -> Yes
   */
  isOpenEnd: number;

  isResrvLmt: number;

  lastShipDate: Date;

  leSysSeq: number;
  leName: string;

  lgdSysSeq: number;
  lgdName: string;

  matDate: Date;

  maxTrxAmount: number;
  maxTrxAmountCv: number;

  // amount accordion, FIELD NAME = Tolerance Percentage(-)
  // only 1 tolerance can be present at a time, negative or positive
  negtvTlrnce: number;

  // amount accordion, FIELD NAME = Tolerance Percentage(+)
  // only 1 tolerance can be present at a time, negative or positive
  postvTlrnce: number;

  origStDate: Date;

  othRefNo: string;

  pcpSysSeq: number;
  pcpName: string;

  prevBalAmount: number;
  prevBalAmountCv: number;

  prodSysSeq: number;
  prodCode: string;
  prodName: string;
  prodIncdntDlIndctr: number;

  regnSysSeq: number;
  regnName: string;

  resrvLmtUpto: Date;

  sctrSysSeq: number;
  sctrCode: string;
  sctrName: string;

  shipComments: string;

  shipDate: Date;

  shipFromCtrySysSeq: number;
  shipFromCtryCode: string;
  shipFromCtryName: string;

  shipToCtrySysSeq: number;
  shipToCtryCode: string;
  shipToCtryName: string;

  shipViaCtrySysSeq: number;
  shipViaCtryCode: string;
  shipViaCtryName: string;

  shipFinlDestCtrySysSeq: number;
  shipFinlDestCtryCode: string;
  shipFinlDestCtryName: string;

  stDate: Date;

  tfsRefNo: string;

  trxType: string;

  valueDate: Date;

  status: number;
  statusDescr: string;

  secStatus: number;
  secStatusDescr: string;

  /** BID FIELDS */
  bidTrxSysSeq: number; // hidden, 25, normal sysseq like any other
  bidDetchAmount: number; // hidden, 114, amount field
  bidDetchAmountCv: number; // hidden, 115, amount field
  isBidDeal: number; // hidden 142
  isDetached: number; // hidden 143
  bidInprocessAmount: number;
  bidInprocessAmountCv: number;
  /** BID FIELDS */
  cpCbtierSysSeq: number;
  custCbtierSysSeq: number;
  dcrCbtierSysSeq: number;
  icrCbtierSysSeq: number;
  icr2CbtierSysSeq: number;
  pcpCbtierSysSeq: number;

  cpCustGrpSysSeq: number;
  cpCustGrpName: string;

  cpIsLclRisk: number;

  custCustGrpSysSeq: number;
  custCustGrpName: string;

  custIsLclRisk: number;

  dcrCustGrpSysSeq: number;
  dcrCustGrpName: string;

  dcrIsLclRisk: number;

  firstApprDate: Date;

  firstApprUserSysSeq: number;
  firstApprUserName: string;

  icrCustGrpSysSeq: number;
  icrCustGrpName: string;

  icrIsLclRisk: number;

  icr2CustGrpSysSeq: number;
  icr2CustGrpName: string;

  icr2IsLclRisk: number;

  isApprStp: number;

  isCntrGuarDeal: number;

  isInterfaceDeal: number;

  moveToHistDate: Date;

  pcpCustGrpSysSeq: number;
  pcpCustGrpName: string;

  pcpIsLclRisk: number;

  secndApprDate: Date;

  secndApprUserSysSeq: number;
  secndApprUserName: string;

  stpRuleSysSeq: number;

  // Fee Amount(Editable)
  feeAmt: number;
  // Fee Amount CV
  feeAmtCntrval: number;
  // Annualized Fee Bppa
  anulizeFeeBpa: number;
  // Annualized Fee Amount
  anulizeFee: number;
  // Annualized Fee Amount CV
  anulizeFeeCntrval: number;
  // Gross Total Margin Amount
  totalGrosMrgn: number;
  // Gross Total Margin Amount CV
  totalGrosMrgnCntrval: number;
  // Net Total Margin Amount
  totalNetMrgn: number;
  // Net Total Margin Amount CV
  totalNetMrgnCntrval: number;

  // Transaction Lookup //
  dcrCode: string;
  cbCode: string;
  cbName: string;

  lstActnStatus: number;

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

  // for dialog message on approve deal
  isDistReq: number;
}
