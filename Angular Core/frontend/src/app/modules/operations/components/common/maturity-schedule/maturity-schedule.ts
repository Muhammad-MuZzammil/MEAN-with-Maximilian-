import { Injectable } from '@angular/core';
import { formatMessage } from 'devextreme/localization';
import { TaskConstant } from 'app/modules/common/enums-constants/task-const.const';

export interface MaturitySchedule {
  sysSeq: Number;
  maturityRefNo: String;
  maturityType: Number;
  seqNo: Number;
  trxSysSeq: Number;
  partBoughtSysSeq: Number;
  dealTypeSysSeq: Number;
  dealTypeCode: String;
  ccySysSeq: Number;
  ccyRate: Number;
  riskAmt: Number;
  riskAmtCV: Number;
  maturityDate: Date;
  comments: String;
  graceDays: Number;
  prodSysSeq: Number;
  valueDate: Date;
  expPaymentDate: Date;
  status: Number;
  versionNo: Number;
  statusDescr: String;
  productCode: String;
  productName: String;
}

@Injectable({
  providedIn: 'root'
})
export class MaturitySchedulePriv {
  childActionsList: any;
  childActionsListDefault: any;

  constructor() {
    this.childActionsList = [
      { prvValue: -9999, val: this.corrLocalize(TaskConstant.BACK) },
      { prvValue: -1, val: this.corrLocalize(TaskConstant.CLEAR) },
      { prvValue: 1310, val: this.corrLocalize(TaskConstant.UPDATE) },
      { prvValue: 1350, val: this.corrLocalize(TaskConstant.PAYMENT_RECIEVED) }
    ];
    this.childActionsListDefault = [
      { prvValue: -9999, val: this.corrLocalize(TaskConstant.BACK) },
      { prvValue: 1300, val: this.corrLocalize(TaskConstant.SAVE) },
      { prvValue: -1, val: this.corrLocalize(TaskConstant.CLEAR) }
    ];
  }

  corrLocalize = key => {
    // //commentRemoved(key);
    // //commentRemoved(formatMessage(key, ''));

    return formatMessage(key, '');
  };
}
