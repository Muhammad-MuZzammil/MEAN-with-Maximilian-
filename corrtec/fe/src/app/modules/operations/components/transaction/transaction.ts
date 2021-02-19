export interface Transaction {
  sysSeq: number; // general accordion, FIELD NAME = System Ref. No., read only, 1

  tolAmount: number;
  tolAmountCv: number;
  cumCollateralAmt: number;
  cumCollateralAmtCV: number;
  cumGuarantorAmt: number;
  cumGuarantorAmtCV: number;

  versionNo: number; // 2

  isReservationReq: number; // general accordion, FIELD NAME = Reservation Required(checkbox), 3

  advCbSysSeq: number; // other info accordion, hidden, 4
  advCbCode: string; // other info accordion, FIELD NAME = Advising Bank Code, 5
  advCbName: string; // other info accordion, FIELD NAME = Advising Bank Name, 6

  ccySysSeq: number; // hidden, FIELD NAME = Trans. CCY & Amount, 7
  ccyCode: string; // FIELD NAME = Trans. CCY & Amount, read only, 8
  ccyName: string; // FIELD NAME = Trans. CCY & Amount, read only, 9
  amount: number; // amount accordion, FIELD NAME = Trans. CCY & Amount, 10
  amountCv: number; // amount accordion, FIELD NAME = Countervalue, read only, 11

  ccyRate: number; // hidden, 12

  appValDate: Date; // hidden, 13

  applFreeTxtName: string; // basic info accordion, hidden, 14
  applSysSeq: number; // basic info accordion, hidden, 15
  applCode: string; // basic info accordion, FIELD NAME = Applicant Code, 16
  applName: string; // basic info accordion, FIELD NAME = Applicant Name, 17

  autoLqdtDays: number; // ??, 18

  balAmount: number; // amount accordion, FIELD NAME = Transaction Balance Amount, read only, 19
  balAmountCv: number; // amount accordion, FIELD NAME = Countervalue, read only, 20

  beneFreeTxtName: string; // basic info accordion, hidden, 21
  beneSysSeq: number; // basic info accordion, hidden, 22
  beneCode: string; // basic info accordion, FIELD NAME = Beneficiary Code, 23
  beneName: string; // basic info accordion, FIELD NAME = Beneficiary Name, 24
  beneHoCtryName: string;

  branchSysSeq: number; // basic info accordion, hidden, 26
  branchCode: string; // basic info accordion, FIELD NAME = Booking Branch (Site) Code, 27
  branchName: string; // basic info accordion, FIELD NAME = Booking Branch (Site) Name, 28

  enteredBySysSeq: number; // basic info accordion, hidden, 29
  enteredByCode: string; // basic info accordion, FIELD NAME = Entered By Branch Code, 30
  enteredByName: string; // basic info accordion, FIELD NAME = Entered By Branch Name, 31

  contrRefNo: string; // general accordion, FIELD NAME = Contract Ref. No., 32

  cpBranchName: string; // basic info accordion, FIELD NAME = Counter Party Branch Name, 33

  cpSysSeq: number; // basic info accordion, hidden, LK, 34
  cpCode: string; // basic info accordion, 35
  cpName: string; // basic info accordion, ON DEMAND, LK, 36
  cityName: string;

  cttypeSysSeq: number; // basic info accordion, hidden, ON DEMAND, LK, 37
  cttypeCode: string; // 38
  ctTypeName: string; // basic info accordion, ON DEMAND, LK, 39

  cuSysSeq: number; // basic info accordion, hidden, 40
  cuName: string; // basic info accordion, ON DEMAND, LK, 41
  cuCode: string;

  custSysSeq: number; // basic info accordion, hidden, 42
  custName: string; // basic info accordion, ON DEMAND, LK, 43

  dcrSysSeq: number; // basic info accordion, hidden, 44
  dcrName: string; // basic info accordion, ON DEMAND, LK, 45

  deffPyDays: number; // basic info accordion, FIELD NAME = Tenor Period, 46

  docDays: number; // basic info accordion, FIELD NAME = Documentation Days, 47

  expDate: Date; // basic info accordion, FIELD NAME = LC Expiry Date, 48

  extMatDate: Date; // ??, 49

  extTnrDays: number; // basic info accordion, hidden, ??, 50

  gdsSysSeq: number; // basic info accordion, hidden, 51
  gdsCode: string; // basic info accordion, FIELD NAME = Goods / Commodity Code, 52
  gdsName: string; // basic info accordion, FIELD NAME = Description, 53
  gdsIsRequiredComments: number;

  icrSysSeq: number; // basic info accordion, ON DEMAND, LK, 54
  icrName: string; // basic info accordion, ON DEMAND, LK, 55

  icr2SysSeq: number; // basic info accordion, ON DEMAND, LK, 56
  icr2Name: string; // basic info accordion, ON DEMAND, LK, 57

  /**
   * ACCORDION = basic info accordion
   * FIELD NAME = Incidental Deal
   * VALUES = 0 -> Comprehensive(DEFAULT)
   *          1 -> Country
   *          2 -> Customer
   *          3 -> None
   */
  incdntDlIndctr: number; // 58

  isRefrReq: number; // basic info accordion, FIELD NAME = Referer Required, 59

  indSysSeq: number; // other info accordion, hidden, 60
  indCode: string; // other info accordion, FIELD NAME = Industry Code, 61
  indName: string; // other info accordion, FIELD NAME = Industry Name, 62

  isAutoLqdt: number; // hidden, 63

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
  isOpenEnd: number; // 65

  isResrvLmt: number; // hidden, 66

  lastShipDate: Date; // basic info accordion, FIELD NAME = Latest Shipment Date, 67

  leSysSeq: number; // ON DEMAND, LK, 68
  leName: string; // ON DEMAND, LK, 69

  lgdSysSeq: number; // basic info accordion, hidden, 70
  lgdName: string; // basic info accordion, FIELD NAME = Loss Given Default (LGD), 71

  matDate: Date; // basic info accordion, FIELD NAME = Maturity Date, 72

  maxTrxAmount: number; // amount accordion, FIELD NAME = Maximum Trans. Amount, read only, 73
  maxTrxAmountCv: number; // amount accordion, FIELD NAME = Countervalue, read only, 74

  // amount accordion, FIELD NAME = Tolerance Percentage(-)
  // only 1 tolerance can be present at a time, negative or positive
  negtvTlrnce: number; // 75

  // amount accordion, FIELD NAME = Tolerance Percentage(+)
  // only 1 tolerance can be present at a time, negative or positive
  postvTlrnce: number; // 76

  origStDate: Date; // basic info accordion, FIELD NAME = Original Exposure Date, System Date, read only, 77

  othRefNo: string; // basic info accordion, FIELD NAME = Other Ext. Ref. No., 78

  pcpSysSeq: number; // ON DEMAND, LK, 79
  pcpName: string; // ON DEMAND, LK, 80

  prevBalAmount: number; // amount accordion, hidden, 81
  prevBalAmountCv: number; // amount accordion, hidden, 82

  prodSysSeq: number; // basic info accordion, hidden, 83
  prodCode: string; // basic info accordion, FIELD NAME = Product Code, 84
  prodName: string; // basic info accordion, FIELD NAME = Product Name, 85
  prodIncdntDlIndctr: number;

  regnSysSeq: number; // ON DEMAND, LK, 86
  regnName: string; // ON DEMAND, LK, 87

  resrvLmtUpto: Date; // hidden, 88

  sctrSysSeq: number; // other info accordion, hidden, 89
  sctrCode: string; // other info accordion, FIELD NAME = Sector / Desk Code, 90
  sctrName: string; // other info accordion, FIELD NAME = Name, 91

  shipComments: string; // other info accordion, FIELD NAME = Shipment Detail Comments, 92

  shipDate: Date; // ??, 93

  shipFromCtrySysSeq: number; // other info accordion, hidden, 94
  shipFromCtryCode: string; // other info accordion, FIELD NAME = Shipment From Country, 95
  shipFromCtryName: string; // other info accordion, FIELD NAME = Name, 96

  shipToCtrySysSeq: number; // other info accordion, hidden, 97
  shipToCtryCode: string; // other info accordion, FIELD NAME = Shipment To Country, 98
  shipToCtryName: string; // other info accordion, FIELD NAME = Name, 99

  shipViaCtrySysSeq: number; // other info accordion, hidden, 100
  shipViaCtryCode: string; // other info accordion, FIELD NAME = Shipment via Country, 101
  shipViaCtryName: string; // other info accordion, FIELD NAME = Name, 102

  shipFinlDestCtrySysSeq: number; // other info accordion, hidden, 103
  shipFinlDestCtryCode: string; // other info accordion, FIELD NAME = Shipment Final Destination Country, 104
  shipFinlDestCtryName: string; // other info accordion, FIELD NAME = Name, 105

  stDate: Date; // basic info accordion, FIELD NAME = Exposure Date, 106

  tfsRefNo: string; // general accordion, FIELD NAME = TFS / LC Ref. No., 107

  trxType: string; // hidden, set value 'T' / 'PB', 108

  valueDate: Date; // hidden, 109

  status: number; // general accordion, read only, 110
  statusDescr: string; // general accordion, FIELD NAME = Status, read only, 111

  secStatus: number; // general accordion, hidden, 112
  secStatusDescr: string; // general accordion, FIELD NAME = Secondary Status, 113

  /** BID FIELDS */
  bidTrxSysSeq: number; // hidden, 25, normal sysseq like any other
  bidDetchAmount: number; // hidden, 114, amount field
  bidDetchAmountCv: number; // hidden, 115, amount field
  isBidDeal: number; // hidden 142
  isDetached: number; // hidden 143
  bidInprocessAmount: number;
  bidInprocessAmountCv: number;
  /** BID FIELDS */

  // The Counter Party Tier Name needs NOT TO BE fetched from the repository
  // Unless there is a special need, there is no need for the CBTier Name in the
  // Dto

  cpCbtierSysSeq: number; // hidden, 116
  custCbtierSysSeq: number; // hidden 117
  dcrCbtierSysSeq: number; // hidden 118
  icrCbtierSysSeq: number; // hidden 119
  icr2CbtierSysSeq: number; // hidden 120
  pcpCbtierSysSeq: number; // hidden 121

  cpCustGrpSysSeq: number; // hidden 122
  cpCustGrpName: string; // hidden 123

  cpIsLclRisk: number; // hidden 124

  custCustGrpSysSeq: number; // hidden 125
  custCustGrpName: string; // hidden 126

  custIsLclRisk: number; // hidden 127

  dcrCustGrpSysSeq: number; // hidden 128
  dcrCustGrpName: string; // hidden 129

  dcrIsLclRisk: number; // hidden 130

  firstApprDate: Date; // hidden 131

  firstApprUserSysSeq: number; // hidden 132
  firstApprUserName: string; // hidden 133

  icrCustGrpSysSeq: number; // hidden 134
  icrCustGrpName: string; // hidden 135

  icrIsLclRisk: number; // hidden 136

  icr2CustGrpSysSeq: number; // hidden 137
  icr2CustGrpName: string; // hidden 138

  icr2IsLclRisk: number; // hidden 139

  isApprStp: number; // hidden 140

  isCntrGuarDeal: number; // hidden 141

  isInterfaceDeal: number; // hidden 144

  moveToHistDate: Date; // hidden 145

  pcpCustGrpSysSeq: number; // hidden 146
  pcpCustGrpName: string; // hidden 147

  pcpIsLclRisk: number; // hidden 148

  secndApprDate: Date; // hidden 149

  secndApprUserSysSeq: number; // hidden 150
  secndApprUserName: string; // hidden 151

  stpRuleSysSeq: number; // hidden 152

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
