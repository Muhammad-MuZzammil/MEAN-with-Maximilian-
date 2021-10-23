import { StatusModel } from 'app/modules/common/models/status';

export interface Industry {
    sysSeq: number;
    indCode: string;
    indName: string;
    status: number;
    versionNo: number;
    statusModel: StatusModel;

}
