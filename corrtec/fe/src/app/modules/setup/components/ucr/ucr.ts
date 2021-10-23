import { StatusModel } from 'app/modules/common/models/status';

export interface UCR {
  sysSeq: number;
  ucrCode: string;
  ucrDescr: string;
  ucrRate: number;
  ucrMoodyRating: string;
  ucrSpRating: string;
  status: number;
  statusDescr: string;
  versionNo: number;
  statusModel: StatusModel;
  ucrAppForModelList: UCRappForDto[];
}
export interface UCRappForDto {
  sysSeq: number;
  tblID: number;
  ucrSysSeq: number;
  isChecked: number;
}
