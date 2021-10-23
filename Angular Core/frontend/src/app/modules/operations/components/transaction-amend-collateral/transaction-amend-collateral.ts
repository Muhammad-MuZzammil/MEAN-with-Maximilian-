import { TaskConstant } from 'app/modules/common/enums-constants/task-const.const';
import { formatMessage } from 'devextreme/localization';
import { Injectable } from '@angular/core';

export class TransactionAmendCollateral {
  // Auto-Generated, Control--> System Ref. No
  trxAmdCollSysSeq: number;
  prntTransactionAmdSysSeq: number;
  amendmentMode: number;
  amendmentModeAmount: number;
  amendmentModeAmountCv: number;
  // Fetch from store, Control --> Hidden.
  ccyRate: number;

  // Fetch from store, Control --> Hidden.
  ccySysSeq: number;

  //Entered by user
  cltrlInformation: string;
  // Fetch from store, Control --> Hidden.
  ccyName: string;

  // User input, Control --> Amount Collateralized
  cltrlAmount: number;

  // Read-only, Calulate (cltrlAmount / ccyRate)
  // Control --> Countervalue (Next to Amount Collateralized)
  cltrlAmountCv: number;

  // Read-only, Control --> Hidden
  cltrlPaidAmount: number;
  cltrlPaidAmountCv: number;

  // User input, Control --> Applicable Percent
  cltrlPcnt: number;

  // Derived from Collateral Lookup
  // Control --> Hidden
  cltrlSysSeq: number;

  // Derived from Collateral Lookup
  // Control --> Collateral Code
  cltrlCode: string;

  // Derived from Collateral Lookup
  // Control --> Collateral Name
  cltrlName: string;

  // Read-only, Calculate (using cltrlAmount % cltrlPcnt)
  // Control --> Applicable Amount
  effCltrlAmount: number;

  // Read-only, Calculate (using cltrlAmountCv % cltrlPcnt)
  // Control --> Applicable Amount (Countervalue)
  effCltrlAmountCv: number;

  // User input, Control --> Reduce from Trans. Amount
  // Derive from Collateral Lookup
  isEffective: boolean;

  // Control --> Hidden. ss
  prevEffCltrlAmt: number;

  // Control --> Hidden.
  prevEffCltrlAmtCv: number;
}

@Injectable({
  providedIn: 'root'
})
export class TransAmendCollateralPriv {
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
    return formatMessage(key, '');
  };
}
