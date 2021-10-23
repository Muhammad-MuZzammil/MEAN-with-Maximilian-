import { Injectable } from '@angular/core';

import { formatMessage } from 'devextreme/localization';
import { TaskConstant } from 'app/modules/common/enums-constants/task-const.const';

export class ConditionSetLookup {
  sysSeq: number;
  parentSysSeq: number;
  condOperator: string;
  isExclusive: number;
  condDescr: number;
  cummAlloc: number;
  cummAllocCV: number;
  whereClause: number;
}

export class ConditionLookupGrid {
  sysSeq: number;
  parentSysSeq: number;
  condDescr: number;
  isExclusive: number;
  condOperator: string;
  condSetName: string;

  utlzAmtCV: number;
  blkAmtCV: number;
  submitAmtCV: number;
  allocationAmt: number;
  allocationAmtCV: number;
  availAmtCV: any;

  code: string;
  codeValueSysSeq: number;
  codeValue: string;
  codeValueDesc: string;
}

@Injectable({
  providedIn: 'root'
})
export class ConditionSetLookupPriv {
  childActionsList: any;
  childActionsListDefault: any;

  constructor() {
    this.childActionsList = [
      { prvValue: 860, val: this.corrLocalize(TaskConstant.UPDATE) },
      // { prvValue: 850, val: this.corrLocalize(TaskConstant.VERIFY) },
      { prvValue: 830, val: this.corrLocalize(TaskConstant.DELETE) }
    ];
    this.childActionsListDefault = [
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
