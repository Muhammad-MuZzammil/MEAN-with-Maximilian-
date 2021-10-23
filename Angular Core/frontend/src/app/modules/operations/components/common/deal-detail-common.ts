import { NgRedux } from '@angular-redux/store';
import { DatePipe, DecimalPipe } from '@angular/common';
import { ComponentFactoryResolver, OnDestroy, OnInit } from '@angular/core';
// import { FormBuilder } from "@angular/forms";
import { ActivatedRoute, Router } from '@angular/router';
import { CommonActions } from 'app/appstore/common/common.actions';
import { DataService } from 'app/appstore/data.service';
import { MenuActions } from 'app/appstore/menu/menu.actions';
import { TransactionActions } from 'app/appstore/transaction/transaction.actions';
import { DetailComponent } from 'app/modules/common/components/CoreScripts/detail.component';
import { CurrencyDirectiveFunctions } from 'app/modules/common/directives/currency-directive-functions';
import {
  DealTypeEnums,
  OperationTypeEnums,
  OperationTypeSysSeqEnums
} from 'app/modules/common/enums-constants/operation-common.enums';
import { DialogService } from 'app/modules/common/services/dialog.service';
import { DealCommonComponent } from './deal-common.component';
import { confirm, custom } from 'devextreme/ui/dialog';

export class DealDetailCommon<T> extends DetailComponent<T>
  implements OnInit, OnDestroy {
  dealCommon: DealCommonComponent;
  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public route: ActivatedRoute,
    public transactionAction: TransactionActions,

    public dialogService: DialogService,
    // private formBuilder: FormBuilder,
    // private datePipe: DatePipe,
    public dataService: DataService,
    // public dealCommon: DealCommonComponent,
    public currencyDirectiveFunctions: CurrencyDirectiveFunctions,
    public menuActions: MenuActions
  ) {
    super(store, commonActions, componentFactoryResolver, router, route);
  }

  dealSubmit() {
    this.submitted = true;
    if (this.gDetailForm.invalid) {
      this.resetValues();
      return;
    }
    this.gDetailDS = this.gDetailForm.value;
    let psDealType = this.gDetailDS.trxType;
    // debugger;
    if (
      psDealType === DealTypeEnums.T ||
      psDealType === DealTypeEnums.TA ||
      psDealType === DealTypeEnums.PB ||
      psDealType === DealTypeEnums.PBA
    ) {
      if (this.gDetailDS.appComments || this.gDetailDS.beneComments) {
        this.store.dispatch(
          this.commonActions.setOperationActionType('Submit')
        );
        this.showAppBeneCommentWindow('App/BeneCommentWindow');
        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
      } else {
        this.submit();
        this.store.dispatch<any>(
          this.commonActions.setInputData('isMoveToGrid', true)
        );
      }
    } else {
      this.submit();
      this.store.dispatch<any>(
        this.commonActions.setInputData('isMoveToGrid', true)
      );
    }
    this.store.dispatch<any>(
      this.commonActions.setInputData('isMoveToGrid', true)
    );
    this.submitted = false;
  }

  dealResubmit() {
    this.gDetailDS = this.gDetailForm.value;

    let psDealType = this.gDetailDS.trxType;

    if (
      psDealType === DealTypeEnums.T ||
      psDealType === DealTypeEnums.TA ||
      psDealType === DealTypeEnums.PB ||
      psDealType === DealTypeEnums.PBA
    ) {
      if (this.gDetailDS.appComments || this.gDetailDS.beneComments) {
        this.store.dispatch(
          this.commonActions.setOperationActionType('ReSubmit')
        );
        this.showAppBeneCommentWindow('App/BeneCommentWindow');
        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
      } else {
        this.resubmit();
        this.store.dispatch<any>(
          this.commonActions.setInputData('isMoveToGrid', true)
        );
      }
    } else {
      this.resubmit();
      this.store.dispatch<any>(
        this.commonActions.setInputData('isMoveToGrid', true)
      );
    }
    this.store.dispatch<any>(
      this.commonActions.setInputData('isMoveToGrid', true)
    );
    this.submitted = false;
  }

  dealPullBack() {
    this.submitted = true;
    if (this.gDetailForm.invalid) {
      this.resetValues();
      return;
    }
    this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
    this.gDetailDS = this.gDetailForm.value;
    this.pullBack();

    this.store.dispatch<any>(
      this.commonActions.setInputData('isMoveToGrid', true)
    );
    this.submitted = false;
  }

  dealUnbound() {
    this.submitted = true;
    if (this.gDetailForm.invalid) {
      this.resetValues();
      return;
    }

    this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
    this.gDetailDS = this.gDetailForm.value;
    if (this.gDetailDS.status === 850) {
      // 850 -> Rebounded and Reserve
      this.unboundConfirmationPopup();
    } else {
      this.unbound();
    }

    this.store.dispatch<any>(
      this.commonActions.setInputData('isMoveToGrid', true)
    );
    this.submitted = false;
  }

  dealDecline(psDealType) {
    this.submitted = true;
    if (this.gDetailForm.invalid) {
      this.resetValues();
      return;
    }
    this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
    // debugger;
    if (
      psDealType === DealTypeEnums.T ||
      psDealType === DealTypeEnums.TA ||
      psDealType === DealTypeEnums.PB ||
      psDealType === DealTypeEnums.PBA
    ) {
      this.store.dispatch(
        this.commonActions.setInputData('InsComtType', psDealType)
      );
      this.viewCommentShowLookup('viewCommentWindow');
      this.store.dispatch(this.commonActions.setOperationActionType('Decline'));
    } else {
      this.decline();
      this.store.dispatch<any>(
        this.commonActions.setInputData('isMoveToGrid', true)
      );
    }
    this.submitted = false;
  }

  dealRebound() {
    this.submitted = true;
    if (this.gDetailForm.invalid) {
      this.resetValues();
      return;
    }

    let dealType = this.gDetailForm.controls['trxType'].value;

    this.store.dispatch(
      this.commonActions.setInputData('InsComtType', dealType)
    );

    // TODO: insertCommentShowLookup, viewCommentShowLookup Revisit
    if (dealType === DealTypeEnums.T || dealType === DealTypeEnums.TA) {
      this.insertCommentShowLookup('reboundCommentWindow');
    }

    if (
      dealType === DealTypeEnums.PB ||
      dealType === DealTypeEnums.PBA ||
      dealType === DealTypeEnums.D ||
      dealType === DealTypeEnums.DA
    ) {
      this.viewCommentShowLookup('reboundCommentWindow');
    }
    this.store.dispatch<any>(
      this.commonActions.setInputData('isMoveToGrid', true)
    );
    this.submitted = false;
  }

  dealComment() {
    this.gDetailDS = this.gDetailForm.value;
    this.store.dispatch(
      this.commonActions.setInputData('InsComtType', this.gDetailDS.trxType)
    );
    this.insertCommentShowLookup('viewCommentWindow');
  }

  dealUnReserveLimit() {
    this.submitted = true;
    if (this.gDetailForm.invalid) {
      this.resetValues();
      return;
    }
    this.unReserveLimitconfirmationPopup();
    this.submitted = false;
  }

  dealReserveLimit() {
    this.submitted = true;
    if (this.gDetailForm.invalid) {
      this.resetValues();
      return;
    }
    this.confirmationPopup();
  }

  dealBook() {
    this.submitted = true;
    if (this.gDetailForm.invalid) {
      this.resetValues();
      //  this.expandAccordion();
      return;
    }

    // this.bidOrCredit = this.gDetailForm.controls['isBidDeal'].value;
    // if (this.bidOrCredit === 1) {
    if (this.gDetailForm.controls['isBidDeal'].value === 1) {
      this.book();
    } else {
      this.showValueDateWindow('valueDate');
    }
    // this.showValueDateWindow('valueDate');
    this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
    this.gDetailDS = this.gDetailForm.value;
    // this.book();
    this.store.dispatch<any>(
      this.commonActions.setInputData('isMoveToGrid', true)
    );
    this.submitted = false;
  }

  showValueDateWindow = id => {
    this.ShowLookup(id);
  };

  confirmationPopup() {
    let result = confirm('Are you sure you want to perform this action?', '');
    result.then(dialogResult => {
      if (dialogResult) {
        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        this.gDetailDS = this.gDetailForm.value;

        this.reserveLimit();

        this.store.dispatch<any>(
          this.commonActions.setInputData('isMoveToGrid', true)
        );
        this.submitted = false;
      }
    });
  }

  unReserveLimitconfirmationPopup() {
    let result = confirm('Are you sure you want to perform this action?', '');
    result.then(dialogResult => {
      if (dialogResult) {
        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        this.gDetailDS = this.gDetailForm.value;
        this.unReserve();
        this.store.dispatch<any>(
          this.commonActions.setInputData('isMoveToGrid', true)
        );
        this.submitted = false;
      }
    });
  }

  requestExcessApproval = (lookupId: string) => {
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: ''
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(
      lookupId,
      this.store.getState().common.csLookupObject.lookupArgs
    );
  };

  DeclineExcessApprovalRequest(trxType) {
    let data = {
      stringData: {},
      intData: {},
      longData: {
        sysSeq: this.gDetailDS.sysSeq,
        status: this.gDetailDS.status,
        secStatus: this.gDetailDS.secStatus,
        dealType: trxType
      }
    };
    this.store.dispatch<any>(
      this.commonActions.ExcesApprovalApprovDecline(
        '/declineexcessapproval',
        data
      )
    );
  }

  ApproveExcessApprovalRequest(trxType) {
    let excessFor;
    if (
      this.store.getState().menu.currentFldrKey ==
        'operationsExcessApprovalRequestCountryTransaction' ||
      this.store.getState().menu.currentFldrKey ==
        'operationsExcessApprovalRequestCountryPartBought'
    ) {
      excessFor = 1010;
    }
    if (
      this.store.getState().menu.currentFldrKey ==
        'operationsExcessApprovalRequestCustomerTransaction' ||
      this.store.getState().menu.currentFldrKey ==
        'operationsExcessApprovalRequestCustomerPartBought'
    ) {
      excessFor = 1020;
    }

    let data = {
      stringData: {},
      intData: {
        excessFor: excessFor
      },
      longData: {
        sysSeq: this.gDetailDS.sysSeq,
        status: this.gDetailDS.status,
        secStatus: this.gDetailDS.secStatus,
        dealType: trxType
      }
    };
    this.store.dispatch<any>(
      this.commonActions.ExcesApprovalApprovDecline(
        '/approveexcessrequest',
        data
      )
    );
  }

  pullbackExcessApprovalRequest(trxType) {
    let data = {
      stringData: {},
      intData: {},
      longData: {
        sysSeq: this.gDetailDS.sysSeq,
        status: this.gDetailDS.status,
        secStatus: this.gDetailDS.secStatus,
        dealType: trxType
      }
    };

    this.store.dispatch<any>(
      this.commonActions.ExcesApprovalApprovDecline(
        '/pullbackexcessapproval',
        data
      )
    );
  }

  dealMatured() {
    this.submitted = true;
    if (this.gDetailForm.invalid) {
      this.resetValues();
      return;
    }

    this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
    this.gDetailDS = this.gDetailForm.value;
    this.matured();

    this.store.dispatch<any>(
      this.commonActions.setInputData('isMoveToGrid', true)
    );
    this.submitted = false;
  }

  dealCancelRecord(psDealTypeenm) {
    this.submitted = true;
    if (this.gDetailForm.invalid) {
      this.resetValues();
      return;
    }
    this.store.dispatch(
      this.commonActions.setInputData('InsComtType', psDealTypeenm)
    );
    this.viewCommentShowLookup('viewCommentWindow');
    this.store.dispatch(
      this.commonActions.setOperationActionType('CancelRecord')
    );

    // this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
    // this.gDetailDS = this.gDetailForm.value;
    // this.cancelRecord();
    this.submitted = false;
  }

  showAppBeneCommentWindow(ptype) {}

  insertCommentShowLookup(psCommentWindow) {}

  resetValues() {}

  viewCommentShowLookup(psCommentWindow) {}

  unboundConfirmationPopup() {
    let result = confirm(
      'Limits were reserved / blocked for this deal. Do you wish to unreserve / unblock the limits as well?',
      ''
    );
    this.gDetailDS = this.gDetailForm.value;
    result.then(dialogResult => {
      if (dialogResult) {
      } else {
        this.gDetailDS.isResrvLmt = 0;
      }
      this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
      this.unbound();
      this.store.dispatch<any>(
        this.commonActions.setInputData('isMoveToGrid', true)
      );
      this.submitted = false;
    });
  }

  submit = () => {
    let prntDealSysSeq = null;
    if (this.gDetailDS.prntDlType) {
      prntDealSysSeq = this.gDetailDS.trxPbSysSeq
        ? this.gDetailDS.trxPbSysSeq
        : this.gDetailDS.trxSysSeq;
    }
    let data = {
      stringData: {
        prntDlType: this.gDetailDS.prntDlType ? this.gDetailDS.prntDlType : null
      },
      intData: {
        versionNo: this.gDetailDS.versionNo ? this.gDetailDS.versionNo : 0,
        isBidDeal: this.gDetailDS.isBidDeal ? this.gDetailDS.isBidDeal : 0
      },
      longData: {
        leSysSeq: this.gDetailDS.leSysSeq,
        sysSeq: this.gDetailDS.sysSeq,
        bidTrxSysSeq: this.gDetailDS.bidTrxSysSeq
          ? this.gDetailDS.bidTrxSysSeq
          : null,
        prntDealSysSeq: prntDealSysSeq,
        trxSysSeq: prntDealSysSeq,
        secStatus: this.gDetailDS.secStatus,
        lstActnStatus: this.gDetailDS.lstActnStatus
          ? this.gDetailDS.lstActnStatus
          : 0
      }
    };

    this.store.dispatch<any>(
      this.commonActions.submitRecord(data, this.constructor)
    );
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  };

  resubmit = () => {
    let prntDealSysSeq = null;
    if (this.gDetailDS.prntDlType) {
      prntDealSysSeq = this.gDetailDS.trxPbSysSeq
        ? this.gDetailDS.trxPbSysSeq
        : this.gDetailDS.trxSysSeq;
    }
    let data = {
      stringData: {
        prntDlType: this.gDetailDS.prntDlType ? this.gDetailDS.prntDlType : null
      },
      intData: {
        versionNo: this.gDetailDS.versionNo ? this.gDetailDS.versionNo : 0,
        isBidDeal: this.gDetailDS.isBidDeal ? this.gDetailDS.isBidDeal : 0
      },
      longData: {
        leSysSeq: this.gDetailDS.leSysSeq,
        sysSeq: this.gDetailDS.sysSeq,
        bidTrxSysSeq: this.gDetailDS.bidTrxSysSeq
          ? this.gDetailDS.bidTrxSysSeq
          : null,
        prntDealSysSeq: prntDealSysSeq,
        trxSysSeq: prntDealSysSeq,
        secStatus: this.gDetailDS.secStatus,
        lstActnStatus: this.gDetailDS.lstActnStatus
          ? this.gDetailDS.lstActnStatus
          : 0
      }
    };

    this.store.dispatch<any>(
      this.commonActions.resubmitRecord(data, this.constructor)
    );
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  };

  pullBack = () => {
    let prntDealSysSeq = null;
    if (this.gDetailDS.prntDlType) {
      prntDealSysSeq = this.gDetailDS.trxPbSysSeq
        ? this.gDetailDS.trxPbSysSeq
        : this.gDetailDS.trxSysSeq;
    }
    let data = {
      stringData: {
        prntDlType: this.gDetailDS.prntDlType ? this.gDetailDS.prntDlType : null
      },
      intData: {
        versionNo: this.gDetailDS.versionNo ? this.gDetailDS.versionNo : 0
      },
      longData: {
        leSysSeq: this.gDetailDS.leSysSeq,
        sysSeq: this.gDetailDS.sysSeq,
        prntDealSysSeq: prntDealSysSeq,
        trxSysSeq: prntDealSysSeq,
        secStatus: this.gDetailDS.secStatus,
        lstActnStatus: this.gDetailDS.lstActnStatus
          ? this.gDetailDS.lstActnStatus
          : 0
      }
    };
    this.store.dispatch<any>(
      this.commonActions.pullBackRecord(data, this.constructor)
    );
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  };

  /**
   * this is action change status to decline
   */

  decline = () => {
    let prntDealSysSeq = null;
    if (this.gDetailDS.prntDlType) {
      prntDealSysSeq = this.gDetailDS.trxPbSysSeq
        ? this.gDetailDS.trxPbSysSeq
        : this.gDetailDS.trxSysSeq;
    }
    let data = {
      stringData: {
        prntDlType: this.gDetailDS.prntDlType ? this.gDetailDS.prntDlType : null
      },
      intData: {
        versionNo: this.gDetailDS.versionNo ? this.gDetailDS.versionNo : 0
      },
      longData: {
        leSysSeq: this.gDetailDS.leSysSeq,
        sysSeq: this.gDetailDS.sysSeq,
        prntDealSysSeq: prntDealSysSeq,
        trxSysSeq: prntDealSysSeq,
        secStatus: this.gDetailDS.secStatus,
        lstActnStatus: this.gDetailDS.lstActnStatus
          ? this.gDetailDS.lstActnStatus
          : 0
      }
    };

    this.store.dispatch<any>(
      this.commonActions.declineRecord(data, this.constructor)
    );
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  };

  unbound = () => {
    let prntDealSysSeq = null;
    if (this.gDetailDS.prntDlType) {
      prntDealSysSeq = this.gDetailDS.trxPbSysSeq
        ? this.gDetailDS.trxPbSysSeq
        : this.gDetailDS.trxSysSeq;
    }
    let data = {
      stringData: {
        prntDlType: this.gDetailDS.prntDlType ? this.gDetailDS.prntDlType : null
      },
      intData: {
        versionNo: this.gDetailDS.versionNo ? this.gDetailDS.versionNo : 0,
        isResrvLmt: this.gDetailDS.isResrvLmt
      },
      longData: {
        leSysSeq: this.gDetailDS.leSysSeq,
        sysSeq: this.gDetailDS.sysSeq,
        prntDealSysSeq: prntDealSysSeq,
        trxSysSeq: prntDealSysSeq,
        secStatus: this.gDetailDS.secStatus,
        lstActnStatus: this.gDetailDS.lstActnStatus
          ? this.gDetailDS.lstActnStatus
          : 0
      }
    };

    this.store.dispatch<any>(
      this.commonActions.unboundRecord(data, this.constructor)
    );
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  };

  rebound = () => {
    let prntDealSysSeq = null;
    if (this.gDetailDS.prntDlType) {
      prntDealSysSeq = this.gDetailDS.trxPbSysSeq
        ? this.gDetailDS.trxPbSysSeq
        : this.gDetailDS.trxSysSeq;
    }
    let data = {
      stringData: {
        prntDlType: this.gDetailDS.prntDlType ? this.gDetailDS.prntDlType : null
      },
      intData: {
        versionNo: this.gDetailDS.versionNo ? this.gDetailDS.versionNo : 0
      },
      longData: {
        leSysSeq: this.gDetailDS.leSysSeq,
        sysSeq: this.gDetailDS.sysSeq,
        prntDealSysSeq: prntDealSysSeq,
        trxSysSeq: prntDealSysSeq,
        secStatus: this.gDetailDS.secStatus,
        lstActnStatus: this.gDetailDS.lstActnStatus
          ? this.gDetailDS.lstActnStatus
          : 0
      }
    };

    this.store.dispatch<any>(
      this.commonActions.reboundRecord(data, this.constructor)
    );
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  };

  unReserve = () => {
    let prntDealSysSeq = null;
    if (this.gDetailDS.prntDlType) {
      prntDealSysSeq = this.gDetailDS.trxPbSysSeq
        ? this.gDetailDS.trxPbSysSeq
        : this.gDetailDS.trxSysSeq;
    }
    let data = {
      stringData: {
        prntDlType: this.gDetailDS.prntDlType ? this.gDetailDS.prntDlType : null
      },
      intData: {
        versionNo: this.gDetailDS.versionNo ? this.gDetailDS.versionNo : 0
      },
      longData: {
        leSysSeq: this.gDetailDS.leSysSeq,
        sysSeq: this.gDetailDS.sysSeq,
        prntDealSysSeq: prntDealSysSeq,
        trxSysSeq: prntDealSysSeq,
        secStatus: this.gDetailDS.secStatus,
        lstActnStatus: this.gDetailDS.lstActnStatus
          ? this.gDetailDS.lstActnStatus
          : 0
      }
    };

    this.store.dispatch<any>(
      this.commonActions.unreserveRecord(data, this.constructor)
    );
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  };

  permitDeal = () => {
    let data = {
      stringData: {},
      intData: {
        versionNo: this.gDetailDS.versionNo
      },

      longData: {
        sysSeq: this.gDetailDS.sysSeq,
        secStatus: this.gDetailDS.secStatus,
        status: this.gDetailDS.status
      }
    };

    this.store.dispatch<any>(
      this.commonActions.permitRecord(data, this.constructor)
    );
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  };

  /**Release Manual lock  */
  releaseManualLock = () => {
    let data = {
      stringData: {},
      intData: {
        status: this.gDetailDS.status,
        lockId: this.gDetailDS.lockId
      },
      longData: {
        sysSeq: this.gDetailDS.sysSeq,
        secStatus: this.gDetailDS.secStatus
      }
    };
    this.store.dispatch<any>(
      this.commonActions.releaseDealLock(data, this.constructor)
    );
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  };
  /**This is chnage status from awaiting permission to decline deal*/
  declineDeal = () => {
    let data = {
      stringData: {},
      intData: {},

      longData: {
        sysSeq: this.gDetailDS.sysSeq,
        secStatus: this.gDetailDS.secStatus,
        status: this.gDetailDS.status
      }
    };

    this.store.dispatch<any>(
      this.commonActions.declineDealRecord(data, this.constructor)
    );
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  };

  book = () => {
    let prntDealSysSeq = null;
    if (this.gDetailDS.prntDlType) {
      prntDealSysSeq = this.gDetailDS.trxPbSysSeq
        ? this.gDetailDS.trxPbSysSeq
        : this.gDetailDS.trxSysSeq;
    }
    let data = {
      stringData: {
        prntDlType: this.gDetailDS.prntDlType ? this.gDetailDS.prntDlType : null
      },
      intData: {
        versionNo: this.gDetailDS.versionNo ? this.gDetailDS.versionNo : 0
      },
      longData: {
        leSysSeq: this.gDetailDS.leSysSeq,
        sysSeq: this.gDetailDS.sysSeq,
        prntDealSysSeq: prntDealSysSeq,
        trxSysSeq: prntDealSysSeq,
        secStatus: this.gDetailDS.secStatus,
        lstActnStatus: this.gDetailDS.lstActnStatus
          ? this.gDetailDS.lstActnStatus
          : 0
      }
    };

    this.store.dispatch<any>(
      this.commonActions.bookRecord(data, this.constructor)
    );
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  };

  approve = () => {
    let prntDealSysSeq = null;
    if (this.gDetailDS.prntDlType) {
      prntDealSysSeq = this.gDetailDS.trxPbSysSeq
        ? this.gDetailDS.trxPbSysSeq
        : this.gDetailDS.trxSysSeq;
    } else {
      if (this.gDetailDS.isBidDeal === 0)
        prntDealSysSeq = this.gDetailDS.bidTrxSysSeq;
    }

    let data = {
      stringData: {
        prntDlType: this.gDetailDS.prntDlType ? this.gDetailDS.prntDlType : null
      },
      intData: {
        versionNo: this.gDetailDS.versionNo ? this.gDetailDS.versionNo : 0,
        isBidDeal: this.gDetailDS.isBidDeal ? this.gDetailDS.isBidDeal : 0
      },
      longData: {
        leSysSeq: this.gDetailDS.leSysSeq,
        sysSeq: this.gDetailDS.sysSeq,
        prntDealSysSeq: prntDealSysSeq,
        trxSysSeq: prntDealSysSeq,
        secStatus: this.gDetailDS.secStatus,
        lstActnStatus: this.gDetailDS.lstActnStatus
          ? this.gDetailDS.lstActnStatus
          : 0
      },
      resrvSelected: false,
      statusDescr: this.gDetailDS.statusDescr
    };

    this.store.dispatch<any>(
      this.commonActions.approveRecord(data, this.constructor)
    );
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  };

  cancelRecord = () => {
    let prntDealSysSeq = null;
    if (this.gDetailDS.prntDlType) {
      prntDealSysSeq = this.gDetailDS.trxPbSysSeq
        ? this.gDetailDS.trxPbSysSeq
        : this.gDetailDS.trxSysSeq;
    }
    let data = {
      stringData: {
        prntDlType: this.gDetailDS.prntDlType ? this.gDetailDS.prntDlType : null
      },
      intData: {
        versionNo: this.gDetailDS.versionNo ? this.gDetailDS.versionNo : 0,
        isDetached: this.gDetailDS.isDetached ? this.gDetailDS.isDetached : 0
      },
      longData: {
        leSysSeq: this.gDetailDS.leSysSeq,
        sysSeq: this.gDetailDS.sysSeq,
        prntDealSysSeq: prntDealSysSeq,
        trxSysSeq: prntDealSysSeq,
        secStatus: this.gDetailDS.secStatus,
        lstActnStatus: this.gDetailDS.lstActnStatus
          ? this.gDetailDS.lstActnStatus
          : 0
      }
    };

    this.store.dispatch<any>(
      this.commonActions.cancelRecord(data, this.constructor)
    );
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  };
  matured = () => {
    let prntDealSysSeq = null;
    let prntDealTypeSysSeq = this.gDetailDS.trxType == 'T' ? 1 : 3;
    if (this.gDetailDS.prntDlType) {
      prntDealSysSeq = this.gDetailDS.trxPbSysSeq
        ? this.gDetailDS.trxPbSysSeq
        : this.gDetailDS.trxSysSeq;
    }
    let data = {
      stringData: {
        prntDlType: this.gDetailDS.prntDlType ? this.gDetailDS.prntDlType : null
      },
      intData: {
        versionNo: this.gDetailDS.versionNo ? this.gDetailDS.versionNo : 0
      },
      longData: {
        leSysSeq: this.gDetailDS.leSysSeq,
        sysSeq: this.gDetailDS.sysSeq,
        prntDealSysSeq: prntDealSysSeq,
        trxSysSeq: prntDealSysSeq,
        dealTypeSysSeq: prntDealTypeSysSeq,
        secStatus: this.gDetailDS.secStatus,
        lstActnStatus: this.gDetailDS.lstActnStatus
          ? this.gDetailDS.lstActnStatus
          : 0
      }
    };
    this.store.dispatch<any>(
      this.commonActions.maturedRecord(data, this.constructor)
    );
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  };

  pullbackDlDistReq = trxType => {
    let data = {
      stringData: {},
      intData: {
        status: this.gDetailDS.status
      },
      longData: {
        sysSeq: this.gDetailDS.sysSeq,
        secStatus: this.gDetailDS.secStatus,
        dealType: trxType
      }
    };

    this.store.dispatch<any>(
      this.commonActions.pullbackDlDistReqRecord(data, this.constructor)
    );
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  };
  releaseDlDistReq = trxType => {
    let data = {
      stringData: {},
      intData: {},
      longData: {
        sysSeq: this.gDetailDS.sysSeq,
        secStatus: this.gDetailDS.secStatus,
        status: this.gDetailDS.status,
        dealType: trxType
      }
    };

    this.store.dispatch<any>(
      this.commonActions.releaseDlDistReqRecord(data, this.constructor)
    );
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  };

  rejectDlDistReq = trxType => {
    let data = {
      stringData: {},
      intData: {},
      longData: {
        sysSeq: this.gDetailDS.sysSeq,
        secStatus: this.gDetailDS.secStatus,
        status: this.gDetailDS.status,
        dealType: trxType
      }
    };

    this.store.dispatch<any>(
      this.commonActions.rejectDlDistReqRecord(data, this.constructor)
    );
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  };
  reserveLimit = () => {
    let prntDealSysSeq = null;
    if (this.gDetailDS.prntDlType) {
      prntDealSysSeq = this.gDetailDS.trxPbSysSeq
        ? this.gDetailDS.trxPbSysSeq
        : this.gDetailDS.trxSysSeq;
    }
    let data = {
      stringData: {
        prntDlType: this.gDetailDS.prntDlType ? this.gDetailDS.prntDlType : null
      },
      intData: {
        versionNo: this.gDetailDS.versionNo ? this.gDetailDS.versionNo : 0
      },
      longData: {
        leSysSeq: this.gDetailDS.leSysSeq,
        sysSeq: this.gDetailDS.sysSeq,
        prntDealSysSeq: prntDealSysSeq,
        trxSysSeq: prntDealSysSeq,
        secStatus: this.gDetailDS.secStatus,
        lstActnStatus: this.gDetailDS.lstActnStatus
          ? this.gDetailDS.lstActnStatus
          : 0
      }
    };

    this.store.dispatch<any>(
      this.commonActions.reserveLimitRecord(data, this.constructor)
    );
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  };

  reboundReserveLimit = () => {
    let prntDealSysSeq = null;
    if (this.gDetailDS.prntDlType) {
      prntDealSysSeq = this.gDetailDS.trxPbSysSeq
        ? this.gDetailDS.trxPbSysSeq
        : this.gDetailDS.trxSysSeq;
    }
    let data = {
      stringData: {
        prntDlType: this.gDetailDS.prntDlType ? this.gDetailDS.prntDlType : null
      },
      intData: {
        versionNo: this.gDetailDS.versionNo ? this.gDetailDS.versionNo : 0
      },
      longData: {
        leSysSeq: this.gDetailDS.leSysSeq,
        sysSeq: this.gDetailDS.sysSeq,
        prntDealSysSeq: prntDealSysSeq,
        trxSysSeq: prntDealSysSeq,
        secStatus: this.gDetailDS.secStatus,
        lstActnStatus: this.gDetailDS.lstActnStatus
          ? this.gDetailDS.lstActnStatus
          : 0
      }
    };

    this.store.dispatch<any>(
      this.commonActions.reboundWithReserveRecord(data, this.constructor)
    );
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  };
  unboundwithReserve = () => {
    let prntDealSysSeq = null;
    if (this.gDetailDS.prntDlType) {
      prntDealSysSeq = this.gDetailDS.trxPbSysSeq
        ? this.gDetailDS.trxPbSysSeq
        : this.gDetailDS.trxSysSeq;
    }
    let data = {
      stringData: {
        prntDlType: this.gDetailDS.prntDlType ? this.gDetailDS.prntDlType : null
      },
      intData: {
        versionNo: this.gDetailDS.versionNo ? this.gDetailDS.versionNo : 0
      },
      longData: {
        leSysSeq: this.gDetailDS.leSysSeq,
        sysSeq: this.gDetailDS.sysSeq,
        prntDealSysSeq: prntDealSysSeq,
        trxSysSeq: prntDealSysSeq,
        secStatus: this.gDetailDS.secStatus,
        lstActnStatus: this.gDetailDS.lstActnStatus
          ? this.gDetailDS.lstActnStatus
          : 0
      }
    };

    this.store.dispatch<any>(
      this.commonActions.unboundRecord(data, this.constructor)
    );
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  };

  rollBack = () => {
    let prntDealSysSeq = null;
    if (this.gDetailDS.prntDlType) {
      prntDealSysSeq = this.gDetailDS.trxPbSysSeq
        ? this.gDetailDS.trxPbSysSeq
        : this.gDetailDS.trxSysSeq;
    }
    let data = {
      stringData: {
        prntDlType: this.gDetailDS.prntDlType ? this.gDetailDS.prntDlType : null
      },
      intData: {
        versionNo: this.gDetailDS.versionNo ? this.gDetailDS.versionNo : 0
      },
      longData: {
        leSysSeq: this.gDetailDS.leSysSeq,
        sysSeq: this.gDetailDS.sysSeq,
        prntDealSysSeq: prntDealSysSeq,
        trxSysSeq: prntDealSysSeq,
        secStatus: this.gDetailDS.secStatus,
        lstActnStatus: this.gDetailDS.lstActnStatus
          ? this.gDetailDS.lstActnStatus
          : 0
      }
    };

    this.store.dispatch<any>(
      this.commonActions.rollbackRecord(data, this.constructor)
    );
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  };
}
