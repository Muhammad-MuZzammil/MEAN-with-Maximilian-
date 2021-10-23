import { StandardRestrictionGridComponent } from 'app/modules/setup/components/standard-restriction/standard-restriction-grid/standard-restriction-grid.component';

export interface DealDistributionRequest {
  sysSeq: number;

  trxSysSeq: number;

  trxPbSysSeq: number;

  trxAmdSysSeq: number;

  trxPbAmdSysSeq: number;

  usrSysSeq: number;

  rqstDate: string;

  rqstType: number;

  nominalPcnt: number;

  nominalAmt: number;

  coverType: number;

  incdntDlIndctr: number;

  isPulledBack: number;

  isCmptd: number;

  dealTypeCode: string;

  dealTypeName: string;

  remarks: string;

  dlTypeSysSeq: number;

  balAmount: number;

  transContrRefNo: string;

  balAmountCv: number;

  name: string;
}
