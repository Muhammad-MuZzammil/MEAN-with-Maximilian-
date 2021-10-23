import { StatusModel } from 'app/modules/common/models/status';

export interface InterbankRate {
    sysSeq: number;
    intrbnkCode: string;
    intrbnkName: string;
    status: number;
    versionNo: number;
    statusModel: StatusModel;
}