export class Portfoliocaps {
  sysSeq: number;

  ccyRate: number;

  ccySysSeq: number;

  ccyCode: string;

  cuSysSeq: number;

  cuName: string;

  isProcessRequired: number;

  leSysSeq: number;

  leName: string;

  portfolioCode: string;

  portfolioName: string;

  rulModAppSysSeq: number;

  ruleModeAppName: string;

  status: string;

  statusDescr: string;

  useExposureOf: number;

  versionNo: number;

  whereClause: string;

  whereClauseDescr: string;

  ConditionSetOperator: string;
}

export class PortfoliocapsGrid {
  sysSeq: number;
  portfolioCode: string;
  portfolioName: string;
  cummAllocCV: number; //*
  nonCummAllocCV: number;
  tempAllocCV: number;

  blkAmtCV: number; //*
  utlzAmtCV: number; //*
  mtgAmtCv: number; //*
  submitAmtCV: number;
  status: number;
  statusDescr: string; //*
  codeValueDesc: string; //*

  availableRes: number;
  totalAlloc: number;
  availableAmt: number;

  portfolioCodeName: string; //*
  isUnlmtd: number;
  isDsplInGrid: number;
}

export class PortfoliocapsLookupGrid {
  sysSeq: number;

  portfolioCode: string;

  portfolioName: string;

  status: string;

  statusDescr: string;

  whereClauseDescr: string;
}
