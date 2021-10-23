export interface GlobalLimit {
  sysSeq: number;

  masterLmtSysSeq: number;

  cbCode: string;

  cbName: string;

  prntDETSysSeq: number;

  lmtEntitySysSeq: number;

  lmtEntityCode: string;

  lmtEntityName: string;

  lmtKey: string;

  lmtName: string;

  cummAlloc: number;

  cummAllocCV: number;

  loanAmtCV: number;

  nonCummAlloc: number;

  nonCummAllocCV: number;

  MtgAmtCv: number;

  borrowAmtCV: number;

  utlzAmtCV: number;

  blkAmtCV: number;

  hierarchy: number;

  SubmitAmtCV: number;

  totalAlloc: number;

  totalAllocCV: number;

  tempAllocCV: number;

  isAutoCreated: number;

  isTemp: number;

  code: string;

  codeValue: string;

  codeValueDesc: string;

  lmtState: number;

  isTwoHndrdPrcnt: number;

  mdlAmtCV: number;

  lmtKeyFrmTenor: number;

  isTenor: number;

  tenorDigit: number;

  tenorValue: number;

  tenorCalender: string;

  tenorDate: Date;

  availableReserveAmtCV: number;

  availableAmt: number;

  availableAmtCV: number;
}

export interface TenorLimit {
  sysSeq: number;

  masterLmtSysSeq: number;

  cbCode: string;

  cbName: string;

  prntDETSysSeq: number;

  lmtEntitySysSeq: number;

  lmtEntityCode: string;

  lmtEntityName: string;

  lmtKey: string;

  lmtName: string;

  cummAlloc: number;

  cummAllocCV: number;

  loanAmtCV: number;

  nonCummAlloc: number;

  nonCummAllocCV: number;

  MtgAmtCv: number;

  borrowAmtCV: number;

  utlzAmtCV: number;

  blkAmtCV: number;

  hierarchy: number;

  SubmitAmtCV: number;

  totalAlloc: number;

  totalAllocCV: number;

  tempAllocCV: number;

  isAutoCreated: number;

  isTemp: number;

  code: string;

  codeValue: string;

  codeValueDesc: string;

  lmtState: number;

  isTwoHndrdPrcnt: number;

  mdlAmtCV: number;

  lmtKeyFrmTenor: number;

  isTenor: number;

  tenorDigit: number;

  tenorValue: number;

  tenorCalender: string;

  tenorDate: Date;
}
export interface ctryLimitTypeDetail {
  sysSeq: number;
}
export interface ctryLookupGrid {
  sysSeq: number;
}
