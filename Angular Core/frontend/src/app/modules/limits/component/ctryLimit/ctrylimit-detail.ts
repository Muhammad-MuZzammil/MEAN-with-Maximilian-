export class CtrylimitDetail {
  sysSeq: number;
  statusDescr: string;
  status: number;
  ctrySysSeq: number;
  ctryCode: string;
  ctryName: string;
  expireOn: Date;
  reviewOn: Date;
  isUnlmtd: number;
  isAutpLiqd: number;
  ccySysSeq: number;
  ccyCode: string;
  ccyRate: number;
  leSysSeq: number;
  leCode: string;
  leName: string;
  cuSysSeq: number;
  cuName: string;
  isAutoAppAllow: number;
  isRestrict: number;
  lmtComments: string;
  lmtGenRestrc: string;
  lmtStdRestrc: string;
  committedLimitCcySysSeq: number;
  committedLimitCcyCode: string;
  committedLimitCcyRate: string;

  committedLimitAmt: number;
  committedLimitAmtCV: number;
  committedLimitComments: string;

  calcCurncysysSeq: number;
  calcCurncyCode: string;
  calcCurncyRate: number;
}
