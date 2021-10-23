import { StatusModel } from 'app/modules/common/models/status';

export interface Policy {
    sysSeq: number;
    policyCode: string;
    policyName: string;
    status: number;
    statusDescr: string;
    versionNo: number;
    statusModel: StatusModel;
}