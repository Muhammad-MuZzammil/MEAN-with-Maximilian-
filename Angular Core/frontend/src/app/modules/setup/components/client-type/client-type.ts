import { StatusModel } from 'app/modules/common/models/status';

export interface ClientType {
  sysSeq: number;
  ctCode: string;
  ctName: string;
  status: number;
  version: number;
  statusModel: StatusModel;
}
