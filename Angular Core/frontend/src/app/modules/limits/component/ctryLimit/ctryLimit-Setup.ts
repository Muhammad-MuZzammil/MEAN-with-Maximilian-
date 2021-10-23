export interface CtryLimitSetupType {
  sysSeq: number; // auto generated y
  masterLmtSysSeq: number; // Limit Master sysSeq y
  prntDETSysSeq: number; // MT Y
  lmtEntitySysSeq: number; // old field ( lmtEntitySysSeq ) Y
  lmtEntityCode: string; // Y
  lmtEntityName: string; // Y
  lmtKey: string; // old field ( lmtTypeCode ) Y
  lmtName: string; // old field ( lmtTypeName ) Y
  cummAlloc: number; // old field ( cummAlloc ) Y
  cummAllocCV: number; // old field ( cummAllocCV ) Y
  loanAmtCV: number; // not fill from FE Y
  nonCummAlloc: number; // not fill from FE Y
  nonCummAllocCV: number; // not fill from FE Y
  borrowAmtCV: number; // not fill from FE Y
  utlzAmtCV: number; // not fill from FE Y
  blkAmtCV: number; // not fill from FE Y
  hierarchy: number; // old field ( lmtHierarchySysSeq ) Y
  submitAmtCV: number; // not fill from FE Y
  totalAlloc: number; // not fill from FE Y
  totalAllocCV: number; // not fill from FE Y
  tempAllocCV: number; // not fill from FE (Yes)
  isAutoCreated: number; // not fill from FE (Yes)
  isTemp: number; // Fill Hard code 0 (Yes)
  code: number; // old field ( lmtEntityCode) (Yes)
  codeValue: string; // old field ( lmtEntityName) (Yes)
  codeValueDesc: string; // (Yes)
  codeValueSysSeq: string;
  lmtState: number; // not fill from FE (Yes)
  isTwoHndrdPrcnt: number; // not fill from FE (Yes)
  mdlAmtCV: number; // not fill from FE (Yes)
  lmtKeyFrmTenor: number; // not fill from FE (Yes)
  mtgAmtCv: number; // Y
  tenorDate: Date; // (Yes)
  tenorCalender: string; // (Yes)
  isTenor: number; // (Yes)
  isTenorSelected: string;
  ctryLmtTypeInfoSysSeq: number; // (Yes)
  ctrySysSeq: number;
  masterLmtVersionNo: number; // y
}
