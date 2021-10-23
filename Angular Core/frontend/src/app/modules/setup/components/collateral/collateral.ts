import { StatusModel } from 'app/modules/common/models/status';
import { TaskConstant } from 'app/modules/common/enums-constants/task-const.const';

export interface CollateralGrid {
  sysSeq: number;
  colCode: string;
  colName: string;
  colInterfaceCode: string;
  colReduceFromTransAmount: number;
  colPercentColAmtToReduceFromTrans: number;
  status: number;
  versionNo: number;
  statusDescr: string;
  statusModel: StatusModel;
}

export interface Collateral {
  sysSeq: number;
  colCode: string;
  colName: string;
  colInterfaceCode: string;
  colReduceFromTransAmount: number;
  colPercentColAmtToReduceFromTrans: number;
  status: number;
  versionNo: number;
  statusModel: StatusModel;
}
