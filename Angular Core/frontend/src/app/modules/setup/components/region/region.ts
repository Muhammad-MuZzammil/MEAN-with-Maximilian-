import { StatusModel } from 'app/modules/common/models/status';

export interface Region {
     sysSeq: number;
     regionCode: string;
     regionName: string;
     statusSysSeq: number;
     statusModel: StatusModel;
     statusDescr: string;

}
