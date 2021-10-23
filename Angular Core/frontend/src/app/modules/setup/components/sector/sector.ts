import { StatusModel } from 'app/modules/common/models/status';

export interface SECTOR {
    sysSeq: number;
    sectorCode: string;
    sectorName: string;
    status: number;
    versionNo: number;
    statusDescr: string;
}