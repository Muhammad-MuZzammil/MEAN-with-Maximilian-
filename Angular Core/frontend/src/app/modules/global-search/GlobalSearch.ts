export interface GlobalSearch {
  cpCode;
  isShowGrid;
  dealType;
  amount;
  branchCode;
  contrRefNo;
  contrRefNoOptions;
  sellerRefNo; // where is this in transaction
  sellerRefNoOptions;
  tfsRefNo;
  tfsRefNoOptions;
  othRefNo;
  othRefNoOptions;
  gfid; // where is this in transaction
  gfidOptions;
  branchName;
  branchNameOptions;
  cpName;
  cpNameOptions;
  beneName;
  beneNameOptions;
  dealAmount; // where is this in transaction
  dealAmount2;
  dealAmountOptions;
  ccyName;
  ccyCode;
  ccyOptions;
  ctryName;
  ctryOptions;
  dcrName;
  icrName;
  dcr: boolean;
  icr: boolean;
  // ctryBoth: boolean;
  ctryType;
  originalOpeningDate; // where is this in transaction
  originalOpeningDate2;
  originalOpeningDateOptions;
  openingDate; // where is this in transaction
  openingDate2;
  openingDateOptions;
  matDate;
  matDate2;
  matDateOptions;
  prodName;
  prodOptions;
  gdsName;
  gdsOptions;
  // rdoActive;
  // activeRecordType;
  // rdoInActive
  // inActiveRecordType;
  rdoBid: boolean;
  rdoCredit: boolean;
  // applicationBoth: boolean;
  applicationType;
  status;
  ccySysSeq;
  branchSysSeq;
  cpSysSeq;
  ctrySysSeq;
  prodSysSeq;
  gdsSysSeq;
  beneSysSeq;
  usrSysSeq;
}
