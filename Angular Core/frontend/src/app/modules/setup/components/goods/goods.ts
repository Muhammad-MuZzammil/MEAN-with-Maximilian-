import { StatusModel } from 'app/modules/common/models/status';

export interface Goods {
  sysSeq: number;
  gdsCode: string;
  gdsName: string;
  gdsInterfaceCode: string;
  gdsIsRequiredComments: Boolean;
  status: number;
  versionNo: number;
  statusModel: StatusModel;
  statusDescr: string;
}
