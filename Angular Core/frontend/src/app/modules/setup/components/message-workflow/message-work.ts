import { TaskConstant } from 'app/modules/common/enums-constants/task-const.const';

import { formatMessage } from 'devextreme/localization';
import { Injectable } from '@angular/core';

export interface Messageworkflow {
  sysSeq: number;
  dealActionSysSeq: number;
  dealTypeSysSeq: number;
  templateCode: string;
  templateDesc: string;
  msgSubject: string;
  msgDetail: string;
  generateEmail: boolean;
  disabled: boolean;
  status: number;
  statusDescr: string;
  versionNo: number;

  dlType: number;
  fromStatus: number;
  toStatus: number;
  fromStatusDescr: string;
  toStatusDescr: String;

  taskId: number;
  taskDesc: string;

  tokenCode: string;
  tokenDescr: string;

  groupSysSeq: number;
  groupCode: string;
  groupDescr: string;

  userSysSeq: number;
  emailAddress: string;
  msgTemplateSysSeq: number;
  groupBased: boolean;
  grpSysSeq: number;
  freeText: boolean;
  userBased: boolean;
}
export interface EmailRecpt {
  sysSeq: number;
  msgTemplateSysSeq: number;
  groupBased: number;
  grpSysSeq: number;
  groupName: string;
  userBased: number;
  userSysSeq: number;
  username: string;
  freeText: number;
  emailAddress: string;
  toAddress: number;
  ccAddress: number;
  bccAddress: number;
  FirstRadioGroup: number;
  SecondRadioGroup: number;
}

@Injectable({
  providedIn: 'root'
})
export class EmailRecptPriv {
  childActionsList: any;
  childActionsListDefault: any;

  constructor() {
    this.childActionsList = [
      { prvValue: -9999, val: this.corrLocalize(TaskConstant.BACK) },

      { prvValue: -1, val: this.corrLocalize(TaskConstant.CLEAR) },
      { prvValue: 5010, val: this.corrLocalize(TaskConstant.UPDATE) },
      { prvValue: 5015, val: this.corrLocalize(TaskConstant.DELETE) }
    ];
    this.childActionsListDefault = [
      { prvValue: -9999, val: this.corrLocalize(TaskConstant.BACK) },
      { prvValue: 5005, val: this.corrLocalize(TaskConstant.SAVE) },
      { prvValue: -1, val: this.corrLocalize(TaskConstant.CLEAR) }
    ];
  }
  corrLocalize = key => {
    // //commentRemoved(key);
    // //commentRemoved(formatMessage(key, ''));

    return formatMessage(key, '');
  };
}
