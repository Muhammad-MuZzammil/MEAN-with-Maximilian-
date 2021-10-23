import { StatusModel } from 'app/modules/common/models/status';

export interface ProductType {
  sysSeq: number;
  productTypeCode: string;
  productTypeName: string;
  status: number;
  versionNo: number;
  statusModel: StatusModel;
  statusDescr: string;
  isApplyTenorExt: number;
  noDyzToExtTenor: number;
  isMadtryDealTenorPeriod: number;
}
