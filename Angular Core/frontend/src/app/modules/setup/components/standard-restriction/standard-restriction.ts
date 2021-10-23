import { StatusModel } from 'app/modules/common/models/status';

export interface StandardRestriction {
    sysSeq: number;
    standardRestrictionCode: string;
    standardRestrictionName: string;
    standardRestrictionDescription: string;
    standardRestrictionType: number;
    status: number;
    versionNo: number;
    statusDescr: string;
    siteSysSeq: number;
    siteCode: string;
    siteName: string;
    statusModel: StatusModel;
}