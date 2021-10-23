import { Injectable } from '@angular/core';
import { TaskConstant } from 'app/modules/common/enums-constants/task-const.const';
import { formatMessage } from 'devextreme/localization';

export class CtrylimitInfo {
  sysSeq: number;

  ctryLmtSysSeq: number;

  ctryLmtVersionNo: number;

  lmtTypeSysSeq: number;

  lmtTypeCode;

  lmtTypeName;

  accountNo: number;

  secLmtTypeSysSeq: number;

  secLmtTypeCode;

  secLmtTypeName;

  thersholdPercnt: number;

  ccySysSeq: number;

  ccyCode;

  ccyName;

  isLmtShared: number;

  gfid;

  shareLmtOptions: number;

  lmtKey: number;

  hierarchy: number;

  hierarchyList: string;

  code;

  codeValue;

  codeValueDesc;

  codeValueSysSeq;

  lmtEntitySysSeq: number;

  thersholdType: number;

  totalSharedAmt: number;

  totalSharedAmtCV: number;

  versionNo: number;

  status: number;

  statusDescr;
}

@Injectable({
  providedIn: 'root'
})
export class CtrylimitinfoPriv {
  childActionsList: any;
  childActionsListDefault: any;

  constructor() {
    this.childActionsList = [
      { prvValue: -9999, val: this.corrLocalize(TaskConstant.BACK) },
      { prvValue: -1, val: this.corrLocalize(TaskConstant.CLEAR) },
      { prvValue: 570, val: this.corrLocalize(TaskConstant.DELETE) },
      // { prvValue: 590, val: this.corrLocalize(TaskConstant.REVERTCHANGES) },
      //{ prvValue: 600, val: this.corrLocalize(TaskConstant.SAVE) },
      { prvValue: 560, val: this.corrLocalize(TaskConstant.UPDATE) }
      // { prvValue: 240, val: this.corrLocalize(TaskConstant.VERIFY) }
    ];
    this.childActionsListDefault = [
      { prvValue: -9999, val: this.corrLocalize(TaskConstant.BACK) },
      { prvValue: -1, val: this.corrLocalize(TaskConstant.CLEAR) },
      { prvValue: 600, val: this.corrLocalize(TaskConstant.SAVE) }
    ];
  }
  corrLocalize = key => {
    // //commentRemoved(key);
    // //commentRemoved(formatMessage(key, ''));

    return formatMessage(key, '');
  };
}
