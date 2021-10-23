import { StatusModel } from 'app/modules/common/models/status';

export interface LegalentityGrid {
    SysSeq: number;
    leCode: string;
    leName: string;
    status: number;
    versionNo: number;

}

export interface Legalentity {
    sysSeq: number;
    leCode: string;
    leName: string;
    status: number;
    versionNo: number;
    statusModel: StatusModel;
    statusDescr: string;
}