import { TaskConstant } from 'app/modules/common/enums-constants/task-const.const';
import { Injectable } from '@angular/core';
import { formatMessage } from 'devextreme/localization';

export class CBLimitReservation {
  sysSeq: number;

  isShare: number;

  lmtShareSysSeq: number;

  isForAllSite: number;

  siteSysSeq: number;

  isLimitCap: number;

  cbLmtDetailSysSeq: number;

  resAmt: string;

  resAmtCV: string;

  resExpireOn: Date;

  shortPurpose: string;

  longPurpose: string;

  restrictionSysSeq: number;

  status: number;

  utlzAmtCV: string;

  blkAmtCV: string;

  mtgAmtCU: number;

  effectvDate: Date;

  rate: string;

  appLmtName: number;

  allocatedCv: string;

  resType: number;

  allocated: string;

  reservationType: number;

  manualRestr: string;

  statusDescr: string;

  applicableLmt: string;

  lmtName: string;

  gpReservation: string;

  reserveLmtFor: string;

  versionNo: number;

  cbLmtVersionNo: number;

  cummAlloc: number;

  cummAllocCV: number;
}

@Injectable({
  providedIn: 'root'
})
export class CblimitReservationPriv {
  childActionsList: any;
  childActionsListDefault: any;

  constructor() {
    this.childActionsList = [
      { prvValue: -9999, val: this.corrLocalize(TaskConstant.BACK) },
      { prvValue: -1, val: this.corrLocalize(TaskConstant.CLEAR) },
      { prvValue: 440, val: this.corrLocalize(TaskConstant.UPDATE) },
      // { prvValue: 480, val: this.corrLocalize(TaskConstant.SAVE) },
      { prvValue: 460, val: this.corrLocalize(TaskConstant.VERIFY) },
      { prvValue: 470, val: this.corrLocalize(TaskConstant.REVERTCHANGES) },
      { prvValue: 450, val: this.corrLocalize(TaskConstant.DELETE) }
    ];
    this.childActionsListDefault = [
      { prvValue: -9999, val: this.corrLocalize(TaskConstant.BACK) },
      { prvValue: -1, val: this.corrLocalize(TaskConstant.CLEAR) },
      { prvValue: 480, val: this.corrLocalize(TaskConstant.SAVE) }
    ];
  }
  corrLocalize = key => {
    // //commentRemoved(key);
    // //commentRemoved(formatMessage(key, ''));

    return formatMessage(key, '');
  };
}
