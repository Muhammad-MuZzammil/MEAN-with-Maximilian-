export interface SetuplimitPortFolioFacilityType {
  // private String PFCode;
  // private String PFName;
  sysSeq: number; // auto generated--
  masterLmtSysSeq: number; // Limit Master sysSeq--
  prntDETSysSeq: number; // MT --
  lmtTypeSysSeq: number;
  lmtEntitySysSeq: number; // old field ( lmtEntitySysSeq ) --
  lmtEntityCode: string; // --
  lmtEntityName: string; // --
  lmtKey: string; // old field ( lmtTypeCode ) --
  lmtName: string; // old field ( lmtTypeName ) --
  cummAlloc: number; // old field ( cummAlloc ) --
  cummAllocCV: number; // old field ( cummAllocCV ) --
  loanAmtCV: number; // not fill from FE --
  nonCummAlloc: number; // not fill from FE --
  nonCummAllocCV: number; // not fill from FE --
  borrowAmtCV: number; // not fill from FE --
  utlzAmtCV: number; // not fill from FE --
  blkAmtCV: number; // not fill from FE --
  hierarchy: number; // old field ( lmtHierarchySysSeq ) --
  hierarchyList: string; // --
  submitAmtCV: number; // not fill from FE --
  totalAlloc: number; // not fill from FE --
  totalAllocCV: number; // not fill from FE --
  tempAllocCV: number; // not fill from FE --
  isAutoCreated: number; // not fill from FE --
  // isTemp: number; // Fill Hard code 0
  code: number; // old field ( lmtEntityCode) --
  codeValue: string; // old field ( lmtEntityName) --
  codeValueDesc: string; // --
  codeValueSysSeq: string; // --
  lmtState: number; // not fill from FE --
  // isTwoHndrdPrcnt: number; // not fill from FE
  // mdlAmtCV: number; // not fill from FE
  // lmtKeyFrmTenor: number; // not fill from FE
  mtgAmtCv: number; // --
  tenorDate: Date; // --
  tenorCalender: string; // --
  isTenor: number; // --
  isTenorSelected: string;
  // cbLmtTypeInfoSysSeq: number;
  pfSysSeq: number;
  masterLmtVersionNo: number; // --
}
