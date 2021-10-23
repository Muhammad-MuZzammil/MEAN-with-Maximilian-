import { StatusModel } from 'app/modules/common/models/status';

export interface CounterPartyTier {
  sysSeq: number;
  cptierCode: string;
  cptierName: string;
  status: number;
  versionNo: number;
  statusDescr: string;
  statusModel: StatusModel;
}
