export interface Cblimit {
  // ---------------------------------For Grid-----------------------------------
  sysSeq: number;
  cbSysSeq: number;
  sysSeqUV: number;
  cbCode: string;
  cbName: string;
  cummAllocCV: number;
  nonCummAllocCV: number;
  tempAllocCV: number;
  blkAmtCV: number;
  utlzAmtCV: number;
  status: number;
  statusDescr: string;
  code: string;

  codeValueDesc: string;
  availableRes: number;
  totalAlloc: number;
  availableAmt: number;
  mtgAmtCv: number;
  submitAmtCV: number;
  groupStatus: number;
  cbCodeName: string;

  // ---------------------------------For Detail---------------------------

  limitHierarchyStructure: string;
  parentCBName: string;
  limitMultiplier: number;
  ccySysSeq: number;
  ccyRate: number;
  ccyCode: string;
  cuSysSeq: number;
  cuName: string;
  expireOn: Date;
  isAutoAppAllow: number;
  isAutpLiqd: number;
  isRestrict: number;
  isUnlmtd: number;
  leSysSeq: number;
  leName: string;
  lmtComments: string;
  lmtGenRestrc: string;
  lmtStdRestrc: string;
  reviewOn: Date;
  versionNo: number;

  gross_Net: string;

  committedLimitCcySysSeq: number;
  committedLimitCcyRate: number;
  committedLimitCcyCode: string;
  committedLimitAmt: number;
  committedLimitAmtCV: number;
  committedLimitComments: string;
}
