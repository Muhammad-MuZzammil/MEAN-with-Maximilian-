import { StatusModel } from 'app/modules/common/models/status';

export interface CU {
  sysSeq: number;
  cuCode: string;
  cuName: string;
  leSysSeq: number;
  leCode: string;
  leName: string;
  status: number;
  versionNo: number;
  statusModel: StatusModel;
  statusDescr: string;
}
