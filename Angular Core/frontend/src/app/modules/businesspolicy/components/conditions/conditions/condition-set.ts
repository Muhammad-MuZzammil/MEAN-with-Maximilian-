import { Injectable } from '@angular/core';

import { TaskConstant } from 'app/modules/common/enums-constants/task-const.const';

import { formatMessage } from 'devextreme/localization';

export class ConditionSet {
  sysSeq: number;
  parentSysSeq: number;
  condOperator: string;
  isExclusive: number;
  condDescr: number;
}

export class ConditionGrid {
  sysSeq: number;
  condDescr: number;
}

@Injectable({
  providedIn: 'root'
})
export class ConditionSetPriv {
  childActionsList: any;
  childActionsListDefault: any;

  constructor() {
    this.childActionsList = [
      { prvValue: -9999, val: this.corrLocalize(TaskConstant.BACK) },
      { prvValue: -1, val: this.corrLocalize(TaskConstant.CLEAR) },
      { prvValue: 860, val: this.corrLocalize(TaskConstant.UPDATE) },
      // { prvValue: 850, val: this.corrLocalize(TaskConstant.VERIFY) },
      { prvValue: 830, val: this.corrLocalize(TaskConstant.DELETE) }
    ];
    this.childActionsListDefault = [
      { prvValue: -9999, val: this.corrLocalize(TaskConstant.BACK) },
      { prvValue: 820, val: this.corrLocalize(TaskConstant.SAVE) },
      { prvValue: -1, val: this.corrLocalize(TaskConstant.CLEAR) }
    ];
  }
  corrLocalize = key => {
    // //commentRemoved(key);
    // //commentRemoved(formatMessage(key, ''));

    return formatMessage(key, '');
  };
}
