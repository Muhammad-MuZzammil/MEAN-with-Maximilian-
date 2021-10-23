import { Injectable } from '@angular/core';
import { TaskConstant } from 'app/modules/common/enums-constants/task-const.const';
import { formatMessage } from 'devextreme/localization';

export class ExternalLimitAllocationSetup {
  sysSeq: number;
  agreementSysSeq: number;

  uwSysSeq: number;
  cbCode: string;

  allocationAmt: number;
  allocationAmtCV: number;

  lmtEntity: number;
  limitKey: string;
  limitName: string;
  utilizeAmtCV: number;
  blockAmtCV: number;
  hierarchy: number;
  submitAmtCV: number;
  isAutoCreated: number;

  limitState: string;

  code: string;
  codeValueSysSeq: number;
  codeValue: string;
  codeValueDesc: string;

  parentSysSeq: number;
  availableAmt: number;
  status: string;
  versionNo: string;
}

@Injectable({
  providedIn: 'root'
})
export class ExternallimitPriv {
  childActionsList: any;
  childActionsListDefault: any;

  constructor() {
    this.childActionsList = [
      { prvValue: -9999, val: this.corrLocalize(TaskConstant.BACK) },
      { prvValue: -1, val: this.corrLocalize(TaskConstant.CLEAR) },
      { prvValue: 1080, val: this.corrLocalize(TaskConstant.UPDATE) },
      { prvValue: 1090, val: this.corrLocalize(TaskConstant.DELETE) },
      { prvValue: 2010, val: this.corrLocalize(TaskConstant.VERIFY) },
      { prvValue: 2030, val: this.corrLocalize(TaskConstant.REVERTCHANGES) }
    ];
    this.childActionsListDefault = [
      { prvValue: -9999, val: this.corrLocalize(TaskConstant.BACK) },
      { prvValue: 1070, val: this.corrLocalize(TaskConstant.SAVE) },
      { prvValue: -1, val: this.corrLocalize(TaskConstant.CLEAR) }
    ];
  }
  corrLocalize = key => {
    // //commentRemoved(key);
    // //commentRemoved(formatMessage(key, ''));

    return formatMessage(key, '');
  };
}
