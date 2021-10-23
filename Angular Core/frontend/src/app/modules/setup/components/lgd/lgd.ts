import { StatusModel } from 'app/modules/common/models/status';

export interface LGD {
    sysSeq: number;
    lgdCode: string;
    lgdName: string;
    status: number;
    versionNo: number;
    statusModel: StatusModel;
    statusDescr: string;
} 