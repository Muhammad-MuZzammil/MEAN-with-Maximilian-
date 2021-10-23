export interface LimitType {
  sysSeq: number;
  lmtTypeCode: string;
  lmtTypeName: string;
  systemSysSeq: number;
  systemName: string;
  lmttCatSysSeq: number;
  lmtCategoryName: string;
  isCummLmtSturct: boolean;
  isThershldEnbl: boolean;
  exposurFormulaSysSeq: number;
  isAllowTenor: boolean;
  isGrossLmt: boolean;
  isMandstoryLmt: boolean;
  thersholdPercent: number;
  isAllowAutoCreateLmt: boolean;
  riskweightingPercent: boolean;
  tenorManualDef: boolean;
  isLocalExp: boolean;
  isAllowLmtSharing: boolean;
  isSettlementLmt: boolean;
  isAllowExcessChecking: boolean;
  isAllowLinkWithSAF: boolean;
  isAllowMDL: boolean;
}
