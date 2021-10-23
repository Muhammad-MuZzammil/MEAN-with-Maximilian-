import { StatusModel } from 'app/modules/common/models/status';

export interface CurrencyGrid {
  ccySysSeq: number;
  ccyCode: string;
  ccyName: string;
  avgRate: number;
  buyingRate: number;
  groupCcy: string;
  interfaceCode: string;
  lastProcessedRate: number;
  rateUnit: number;
  sellingRate: number;
  status: number;
  versionNo: number;
  statusModel: StatusModel;
  statusdecr: StatusModel['statusDescr'];
}

export interface Currency {
  sysSeq: number;
  ccyCode: string;
  ccyName: string;
  avgRate: string;
  buyingRate: number;
  groupCcy: string;
  interfaceCode: string;
  lastProcessedRate: number;
  rateUnit: number;
  sellingRate: number;
  status: number;
  versionNo: number;
  statusModel: StatusModel;
  statusdecr: StatusModel['statusDescr'];
}
