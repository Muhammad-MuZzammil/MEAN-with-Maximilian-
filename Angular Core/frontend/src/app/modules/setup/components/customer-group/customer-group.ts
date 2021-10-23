import { StatusModel } from 'app/modules/common/models/status';

export interface CustomerGroup {
  sysSeq: number;
  customerGroupCode: string;
  customerGroupName: string;
  status: number;
  versionNo: number;
  statusModel: StatusModel;
  statusDescr: string;
}
