import { StatusModel } from 'app/modules/common/models/status';

export interface RiskRatingTier {
    sysSeq: number;
    rrtCode: string;
    rrtName: string;
    status: number;
    versionNo: number;
    statusModel: StatusModel;
}
