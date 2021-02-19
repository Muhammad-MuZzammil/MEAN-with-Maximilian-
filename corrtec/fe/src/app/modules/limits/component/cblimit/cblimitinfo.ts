import { TaskConstant } from 'app/modules/common/enums-constants/task-const.const';
import { Injectable } from '@angular/core';
import { formatMessage } from 'devextreme/localization';

export interface Cblimitinfo {
  // ---------------------------------CB LIMIT INFO-----------------------------------
  sysSeq: number;
  cbLmtSysSeq: number;
  lmtTypeSysSeq: number;
  lmtTypeCode: string;
  lmtTypeName: string;
  accountNo: string;
  secLmtTypeSysSeq: number;
  secLmtTypeCode: string;
  secLmtTypeName: string;
  thersholdPercnt: number;
  ccySysSeq: number;
  ccyCode: string;
  ccyName: string;
  isLmtShared: number;
  gfid: string;
  shareLmtOptions: number;
  lmtKey: string;
  hierarchy: number;
  hierarchyList: string;
  code: string;
  codeValue: string;
  codeValueDesc: string;
  codeValueSysSeq: string;
  thersholdType: number;
  lmtEntitySysSeq: number;
  totalSharedAmt: number;
  totalSharedAmtCV: number;
  cbLmtVersionNo: number;
  status: number;
  statusDescr: string;
  versionNo: number;
  expireOn: Date;
}

@Injectable({
  providedIn: 'root'
})
export class CblimitinfoPriv {
  childActionsList: any;
  childActionsListDefault: any;

  constructor() {
    this.childActionsList = [
      { prvValue: -9999, val: this.corrLocalize(TaskConstant.BACK) },
      { prvValue: -1, val: this.corrLocalize(TaskConstant.CLEAR) },
      { prvValue: 570, val: this.corrLocalize(TaskConstant.DELETE) },
      { prvValue: 560, val: this.corrLocalize(TaskConstant.UPDATE) }
      // { prvValue: 590, val: this.corrLocalize(TaskConstant.REVERTCHANGES) },
      //  { prvValue: 600, val: this.corrLocalize(TaskConstant.SAVE) }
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
