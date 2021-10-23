export interface ParticipationBoughtAmmendment {
  sysSeq: number;
  parentPbSysSeq: number;

  tolAmount: number;
  tolAmountCv: number;

  status: number;
  statusDescr: string;

  secStatus: number;
  secStatusDescr: string;

  versionNo: number;

  advCbSysSeq: number;
  advCbCode: string;
  advCbName: string;

  amount: number;
  amountCv: number;

  amendmentMode: number;
  amendmentModeAmount: number;
  amendmentModeAmountCv: number;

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

  ccyRate: number;
  ccySysSeq: number;
  ccyName: string;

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
  cuCode: string;
  cuName: string;

  custSysSeq: number;
  custCode: string;
  custName: string;

  dcrSysSeq: number;
  dcrCode: string;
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
  icrCode: string;
  icrName: string;

  icr2SysSeq: number;
  icr2Code: string;
  icr2Name: string;

  incdntDlIndctr: number;
  prodIncdntDlIndctr: number;

  indSysSeq: number;
  indCode: string;
  indName: string;

  isAutoLqdt: number;

  isFunded: number;

  isOpenEnd: number;

  isResrvLmt: number;

  isReservationReq: number;

  lastShipDate: Date;

  leSysSeq: number;
  leCode: string;
  leName: string;

  lgdSysSeq: number;
  lgdCode: string;
  lgdName: string;

  matDate: Date;

  maxTrxAmount: number;

  maxTrxAmountCv: number;

  negtvTlrnce: number;

  origStDate: Date;

  othRefNo: string;

  pcpSysSeq: number;
  pcpCode: string;
  pcpName: string;

  postvTlrnce: number;

  prevBalAmount: number;

  prevBalAmountCv: number;

  prodSysSeq: number;
  prodCode: string;
  prodName: string;

  regnSysSeq: number;
  regnCode: string;
  regnName: string;

  resrvLmtUpto: Date;

  sctrSysSeq: number;
  sctrCode: string;
  sctrName: string;

  shipComments: string;

  shipDate: Date;

  shipFinlDestCtrySysSeq: number;
  shipFinlDestCtryCode: string;
  shipFinlDestCtryName: string;

  shipFromCtrySysSeq: number;
  shipFromCtryCode: string;
  shipFromCtryName: string;

  shipToCtrySysSeq: number;
  shipToCtryCode: string;
  shipToCtryName: string;

  shipViaCtrySysSeq: number;
  shipViaCtryCode: string;
  shipViaCtryName: string;

  stDate: Date;

  tfsRefNo: string;

  trxType: string;

  valueDate: Date;

  bidTrxSysSeq: number;
  isBidDeal: number;
  isDetached: number;
  bidDetchAmount: number;
  bidDetchAmountCv: number;
  bidInprocessAmount: number;
  bidInprocessAmountCv: number;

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
  isRefrReq: number;

  moveToHistDate: Date;

  pcpCustGrpSysSeq: number;
  pcpCustGrpName: string;

  pcpIsLclRisk: number;

  secndApprDate: Date;
  secndApprUserSysSeq: number;
  secndApprUserName: string;

  stpRuleSysSeq: number;

  sellerRefNo: string;
  sellerCpSysSeq: number;
  sellerCpCode: string;
  sellerCpName: string;
  sellerCpBranchName: string;
  sellerCtry: string;

  origPurchaseDate: Date;
  purchaseDate: Date;
  purchaseMatDate: Date;

  purchaseIsOpenEnded: number;

  purchasePcntBought: number;

  purchaseAmount: number;
  purchaseAmountCv: number;

  feeAmt: number;

  feeAmtCntrval: number;

  anulizeFeeBpa: number;

  anulizeFee: number;

  anulizeFeeCntrval: number;

  totalGrosMrgn: number;

  totalGrosMrgnCntrval: number;

  totalNetMrgn: number;

  totalNetMrgnCntrval: number;

  lstActnStatus: number;

  isLock: number;
  lockBySysSeq: number;
  lockByUsername: string;
  lockId: number;
  lockOn: Date;
  isLockByOtherUser: number;
  isLockByMe: number;
  isExplicitLock: number;
  name: string;

  dlDistReqCounts: number;
}
