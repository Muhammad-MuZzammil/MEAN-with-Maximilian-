import { CU } from './cu';
import { StatusModel } from 'app/modules/common/models/status';

export interface Country {
  sysSeq: number;
  ctryCode: string;
  ctryName: string;
  interfaceCode: string;
  weekEnd1: number;
  weekEnd2: number;
  gMT: string;
  dayLightSaving: boolean;
  isReferrerRequired: boolean;
  uCRReviewDate: Date;
  isRiskCountry: boolean;
  srcScore: number;
  rank: string;
  status: number;
  statusDescr: string;
  versionNo: number;

  relationManager: number;
  accountManager: number;
  relationManagerName: string;
  accountManagerName: string;

  controllingUnitsList: ControllingUnits[];
  statusModel: StatusModel;
  ucrSysSeq: number;
  ucrDescr: string;

  ctryRiskType: string;
}

export interface ControllingUnits {
  sysSeq: number;
  cuCode: string;
  cuName: number;
  leName: string;
}
