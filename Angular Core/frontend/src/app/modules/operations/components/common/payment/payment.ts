import { Injectable } from '@angular/core';
import { formatMessage } from 'devextreme/localization';
import { TaskConstant } from 'app/modules/common/enums-constants/task-const.const';

export interface Payment {
  sysSeq: Number;
  paymentRefNo: String;

  dealTypeCode: String;
  dealTypeSysSeq: Number;

  paymentAmt: Number;
  paymentAmtCV: Number;
  paymentDate: Date;

  trxSysSeq: Number;
  partBoughtSysSeq: Number;
  dealBalanceAmt: Number;
  dealBalanceAmtCV: Number;

  ccySysSeq: Number;
  ccyRate: Number;

  maturitySysSeq: Number;
  isEffectsModified: Number;

  status: Number;
  statusDescr: String;

  versionNo: Number;
}
@Injectable({
  providedIn: 'root'
})
export class PaymentPriv {
  childActionsList: any;
  childActionsListDefault: any;

  constructor() {
    this.childActionsList = [
      { prvValue: -9999, val: this.corrLocalize(TaskConstant.BACK) },
      { prvValue: -1, val: this.corrLocalize(TaskConstant.CLEAR) },
      { prvValue: 20, val: this.corrLocalize(TaskConstant.UPDATE) },
      { prvValue: 40, val: this.corrLocalize(TaskConstant.DELETE) }
    ];
    this.childActionsListDefault = [
      { prvValue: -9999, val: this.corrLocalize(TaskConstant.BACK) },
      { prvValue: 10, val: this.corrLocalize(TaskConstant.SAVE) },
      { prvValue: -1, val: this.corrLocalize(TaskConstant.CLEAR) }
    ];
  }

  corrLocalize = key => {
    // //commentRemoved(key);
    // //commentRemoved(formatMessage(key, ''));

    return formatMessage(key, '');
  };
}
