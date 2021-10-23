import { StatusModel } from 'app/modules/common/models/status';

export interface SmallAmountFacilityLimit {
  sysSeq: number;

  status: number;
  versionNo: number;
  statusModel: StatusModel;
  statusDescr: string;

  leSysSeq: number;

  leCode: string;

  leName: string;

  ccySysSeq: number;

  ccyRate: number;

  ccyCode: string;

  ccyName: string;

  allocAmount: number;

  allocAmountCv: number;

  utlzAmount: number;

  utlzAmountCv: number;

  mtgdAmount: number;

  mtgdAmountCv: number;

  netMtgdAmount: number;

  netMtgdAmountCv: number;

  blkdAmount: number;

  blkdAmountCv: number;

  sbmtAmount: number;

  sbmtAmountCv: number;

  maxDlAmount: number;

  maxDlAmountCv: number;

  perCbCapAmount: number;

  perCbCapAmountCv: number;
}
