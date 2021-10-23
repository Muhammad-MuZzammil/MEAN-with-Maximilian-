import { TaskConstant } from 'app/modules/common/enums-constants/task-const.const';
import { Injectable } from '@angular/core';
import { formatMessage } from 'devextreme/localization';

export interface Cblimitsharing {
  sysSeq: number;

  isShare: number;

  siteSysSeq: number;

  siteName: string;

  isLimitCap: number;

  cbLmtDetailSysSeq: number;

  cbLimitDetailCodeValueDescr: string;

  amount: number;

  amountCV: number;

  reservationType: number;

  versionNo: number;

  status: number;

  statusDescr: string;

  allocationAmt: number;

  allocationAmtCV: number;

  ccyCode: string;

  ccyRate: number;
}

@Injectable({
  providedIn: 'root'
})
export class CblimitSharingPriv {
  childActionsList: any;
  childActionsListDefault: any;

  constructor() {
    this.childActionsList = [
      { prvValue: -9999, val: this.corrLocalize(TaskConstant.BACK) },
      { prvValue: -1, val: this.corrLocalize(TaskConstant.CLEAR) },
      { prvValue: 490, val: this.corrLocalize(TaskConstant.UPDATE) },
      { prvValue: 530, val: this.corrLocalize(TaskConstant.SAVE) },
      { prvValue: 510, val: this.corrLocalize(TaskConstant.VERIFY) },
      { prvValue: 520, val: this.corrLocalize(TaskConstant.REVERTCHANGES) },
      { prvValue: 500, val: this.corrLocalize(TaskConstant.DELETE) }
    ];
    this.childActionsListDefault = [
      { prvValue: -9999, val: this.corrLocalize(TaskConstant.BACK) },
      { prvValue: -1, val: this.corrLocalize(TaskConstant.CLEAR) },
      { prvValue: 530, val: this.corrLocalize(TaskConstant.SAVE) }
    ];
  }
  corrLocalize = key => {
    // //commentRemoved(key);
    // //commentRemoved(formatMessage(key, ''));

    return formatMessage(key, '');
  };
}
