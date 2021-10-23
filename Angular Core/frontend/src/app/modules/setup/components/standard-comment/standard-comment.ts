import { StatusModel } from 'app/modules/common/models/status';

export interface StandardComment {
    sysSeq: number;
    standardCommentCode: string;
    standardCommentHeading: string;
    standardCommentDescription: string;
    standardCommentType: string;
    status: number;
    versionNo: number;
    statusDescr: string;
    siteSysSeq: number;
    siteCode: string;
    siteName: string;
    statusModel: StatusModel;
}