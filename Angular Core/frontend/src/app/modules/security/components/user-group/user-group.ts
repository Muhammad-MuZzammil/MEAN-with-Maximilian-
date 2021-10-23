import { StatusModel } from 'app/modules/common/models/status';

export interface UserGroup {
  sysSeq: number;
  groupCode: string;
  groupName: string;
  siteSysSeq: number;
  siteCode: string;
  policySysSeq: number;
  policyName: string;
  isReflectChanges: number;
  isStmGnt: number;
  groupType: number;
  status: number;
  versionNo: number;
  statusDescr: string;
}
