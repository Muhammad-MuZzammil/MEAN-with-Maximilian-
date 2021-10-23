import { StatusModel } from 'app/modules/common/models/status';

export interface SiteModel {

    sysSeq: number,
    siteCode: string;
    siteName: string;
    countrySysSeq: number;
    address: string;
    statusModel: StatusModel

}
