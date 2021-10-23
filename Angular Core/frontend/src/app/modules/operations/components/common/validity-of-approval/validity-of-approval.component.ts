import {
  Component,
  OnInit,
  ComponentFactoryResolver,
  ViewChild,
  OnDestroy
} from '@angular/core';
import { NgRedux, select } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { TransactionActions } from 'app/appstore/transaction/transaction.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { DataService } from 'app/appstore/data.service';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { DatePipe } from '@angular/common';
import { CoreComponent } from 'app/modules/common/components/CoreScripts/core.component';
import { DealCommonComponent } from '../deal-common.component';
import { DynamicLookupComponent } from 'app/modules/common/components/Lookups/dynamic-lookup.component';
import { ComponentItem } from 'app/modules/common/components/Host/component-host-item';
import { LookupHostDirective } from 'app/modules/common/components/Host/lookup-host.directive';
import { ValidityApprovalDto } from '../dto/validity-approval-dto';
import notify from 'devextreme/ui/notify';

@Component({
  selector: 'corr-validity-of-approval',
  templateUrl: './validity-of-approval.component.html',
  styleUrls: ['./validity-of-approval.component.scss'],
  providers: [DatePipe]
})
export class ValidityOfApprovalComponent extends CoreComponent
  implements OnInit, OnDestroy {
  @select(['common', 'csDetailData']) detailDS$;
  @select(['common', 'errormsg']) $errorMsg: any;
  @select(['common', 'limitExceptionWindow']) limitExceptionWindow$;
  /** sysParamsDetailData Observable contains System parameters data */
  @select(['sysParams', 'sysParamsDetailData']) sysParams$: any;
  @ViewChild(LookupHostDirective) lookupHost: LookupHostDirective;

  @select(['common', 'isSucessValidityOfApprDate']) isSucessValidityOfApprDate$;
  lookupvisibleVOF: boolean;
  validityOfApprovalForm: FormGroup;
  trxData: any;
  validityDays: any;
  gDetailDS: any;
  lookupData: any;
  obsDetailDS: any;
  submitted: boolean = false;
  operationActionType: any;
  hideShowLookup = false;
  validityData: ValidityApprovalDto;
  limitExceptionWindowSubscriber: any;
  private isDays: boolean = true;
  lookupComponents: ComponentItem[];

  /**
   * @summary This variable is to check if any business validation is invalid or valid.
   * if its invalid then CRUD operation won't be performed.
   * if its valid then CRUD operation is performed.
   */
  private bussinessValidationSubmit: boolean;

  private isDate: boolean = false;
  private dateValue = new Date();
  msgSubscriber: any;
  defaultVOADateForDealBasedOn: any;
  validityOfApprovalDaysForDeal: any;
  validityOfApprovalDaysForDealOptions: any;
  getSuccess: any;

  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    public router: Router,
    public route: ActivatedRoute,
    public componentFactoryResolver: ComponentFactoryResolver,
    public transactionAction: TransactionActions,
    public dataService: DataService,
    private datePipe: DatePipe,
    public dealCommon: DealCommonComponent,
    private formBuilderVA: FormBuilder
  ) {
    super(store, router, route, commonActions);
    this.gDetailDS = this.gModelObject;

    this.limitExceptionWindow$.subscribe(data => {
      if (data) {
        if (data.data.limitCheckWindowDto !== null) {
          this.store.dispatch<any>(
            this.commonActions.setInputData('LimitExcessData', data)
          );
          this.store.dispatch<any>(
            this.commonActions.setInputData('IsLimitAcces', true)
          );
          this.ShowLookupLimitExcess('limitExcess');
        }
      }
    });

    this.obsDetailDS = this.detailDS$.subscribe(dataoriginal => {
      const data = dataoriginal[dataoriginal.length - 1];
      if (data) {
        this.gDetailDS = data;
        this.store.dispatch<any>(
          this.commonActions.setInputData('versionNo', data.versionNo)
        );

        // this.gActionSelected = TaskConstant.EMPTY;
        // this.gActionDS = this.getSelectActions(data.status);
        // ////commentRemoved>' + data.status);
        // this.initializeDataSet();
      }
    });

    this.store.subscribe(() => {
      this.lookupvisibleVOF = this.store.getState().common.isshowlookupvof;
    });
  }

  ngOnInit() {
    this.sysParams$.subscribe(data => {
      this.defaultVOADateForDealBasedOn = data.defaultVOADateForDealBasedOn; // business OR exposure, 0 buss, 1 exposure
      this.validityOfApprovalDaysForDeal = data.validityOfApprovalDaysForDeal; // number of days
      this.validityOfApprovalDaysForDealOptions =
        data.validityOfApprovalDaysForDealOptions; // maturity or number of days
    });

    this.store.dispatch<any>(this.commonActions.showLookupVoA());

    this.validityData = new Object() as ValidityApprovalDto;

    this.trxData = this.store.getState().transaction.inputData.TransactionData;
    this.operationActionType = this.store.getState().common.operationActionType;

    this.initializeDataSetVA();
    this.bussinessValidationSubmit = false;
    this.calculateDays();
  }

  ngOnDestroy() {
    if (this.getSuccess) {
      this.getSuccess.unsubscribe();
    }
  }

  calculateDays() {
    let valDate: any;
    let CurrentBusinessDate: any;

    if (
      this.validityOfApprovalDaysForDealOptions === 1 &&
      this.validityOfApprovalDaysForDeal > 0 &&
      this.defaultVOADateForDealBasedOn === 0
    ) {
      this.validityOfApprovalForm.controls['validityDays'].setValue(
        this.validityOfApprovalDaysForDeal
      );
      this.defaultVOADateForDealBasedOn = 3;
    } else {
      valDate = new Date(
        this.validityOfApprovalForm.controls['appValDate'].value
      );

      valDate.setHours(0);
      valDate.setMinutes(0);
      valDate.setSeconds(0);
      valDate.setMilliseconds(0);

      CurrentBusinessDate = new Date();

      CurrentBusinessDate.setHours(0);
      CurrentBusinessDate.setMinutes(0);
      CurrentBusinessDate.setSeconds(0);
      CurrentBusinessDate.setMilliseconds(0);

      const diffTime = Math.abs(valDate - CurrentBusinessDate);
      const diffDays = diffTime / (1000 * 60 * 60 * 24);

      this.validityOfApprovalForm.controls['validityDays'].setValue(diffDays);
    }

    this.validityDateUpdate();
  }

  get f() {
    return this.validityOfApprovalForm.controls;
  }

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

    this.gDetailDS.versionNo = this.gDetailDS.versionNo + 1;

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
      this.commonActions.setInputData('isMoveToGrid', true)
    );
    this.store.dispatch<any>(
      this.commonActions.approveRecord(data, this.constructor)
    );
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  };

  // getExcessViolationWindow = () => {
  //   this.limitExceptionWindowSubscriber = this.limitExceptionWindow$.subscribe(
  //     data => {
  //       if (data === null) {
  //         return;
  //       }
  //       if (data.msg === 'Approved successfully.') {
  //         return;
  //       } else if (data.data.limitCheckWindowDto !== null) {
  //         this.store.dispatch<any>(
  //           this.commonActions.setInputData('IsLimitAcces', true)
  //         );
  //         this.ShowLookupLimitExcess('limitExcess');
  //       }
  //     }
  //   );
  // };

  // getExcessViolationWindow = () => {
  //   // debugger
  //   this.limitExceptionWindowSubscriber = this.limitExceptionWindow$.subscribe(
  //     data => {
  //       if (data === null) {
  //         return;
  //       }

  //       if (data.data.limitCheckWindowDto !== null) {
  //         this.store.dispatch<any>(
  //           this.commonActions.setInputData('IsLimitAcces', true)
  //         );
  //         this.$errorMsg.subscribe(msg => {
  //           if (msg != null) {
  //             // debugger;
  //             if (
  //               msg.includes('successfully') &&
  //               !msg.toLowerCase().includes('mod')
  //             ) {
  //               this.store.dispatch<any>(this.commonActions.errormsg('NULL'));
  //               this.store.dispatch<any>(
  //                 this.commonActions.setLoadVisible(true)
  //               );
  //               this.showGrid();
  //               this.store.dispatch<any>(
  //                 this.commonActions.setLoadVisible(false)
  //               );
  //             }
  //           }
  //         });
  //         this.ShowLookupLimitExcess('limitExcess');
  //       }
  //     }
  //   );
  // };

  ShowLookupLimitExcess = (Id: string) => {
    this.store.dispatch<any>(
      this.commonActions.setLookupParamData(
        'violationLookupUrl',
        '/partbought/' + this.store.getState().common.inputData.sysSeq
      )
    );

    this.ShowLookup(Id, this.store.getState().common.csLookupObject.lookupArgs);
  };

  onSubmit = e => {
    if (e !== undefined && e === 'update') {
      this.submitted = true;

      if (this.validityOfApprovalForm.invalid) {
        return;
      }

      if (
        this.dealCommon.ErrorForApprovalDateCheckByBusinessDate.isError ||
        this.dealCommon.ErrorForApprovalDateCheckByMatDate.isError
      ) {
        // notify(this.corrLocalize('ValidationFailure'));
        // this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        return;
      }

      this.validityData.sysSeq = this.validityOfApprovalForm.controls[
        'sysSeq'
      ].value;
      this.validityData.appValDate = this.validityOfApprovalForm.controls[
        'appValDate'
      ].value;
      this.validityData.versionNo = this.validityOfApprovalForm.controls[
        'versionNo'
      ].value;
      this.validityData.statusDescr = this.validityOfApprovalForm.controls[
        'statusDescr'
      ].value;

      this.update(this.validityData);
    } else if (e !== undefined && e === 'close-popup') {
      this.closePopupVOA();
    }
  };

  isSucessValidityOfApprDate() {
    if (!this.getSuccess) {
      this.getSuccess = this.isSucessValidityOfApprDate$.subscribe(data => {
        if (data === true) {
          this.approve();
        }
      });
    }
  }

  update = approval_data => {
    this.store.dispatch<any>(
      this.commonActions.setIsSucessValidityOfApprDate(false)
    );

    this.operationActionType = this.store.getState().common.operationActionType;
    if (this.operationActionType === 'BidApproved') {
      this.store.dispatch<any>(
        this.commonActions.updateValidityDate(approval_data, 'PB')
      );

      this.isSucessValidityOfApprDate();
      this.closePopupVOA();
    } else {
      this.store.dispatch<any>(
        this.commonActions.updateValidityDate(approval_data)
      );
      this.closePopupVOA();
    }
  };

  initializeDataSetVA = () => {
    if (this.trxData.appValDate) {
      this.trxData.stDate = this.trxData.appValDate;
    }

    this.validityOfApprovalForm = this.formBuilderVA.group({
      sysSeq: [this.trxData.sysSeq || ''],
      matDate: [this.datePipe.transform(this.trxData.matDate, 'yyyy-MM-dd')],
      contrRefNo: [this.trxData.contrRefNo || ''],
      statusDescr: [this.trxData.statusDescr || ''],

      // Days Field
      validityDays: [this.validityDays || 0],
      // Approval date Field
      appValDate: [
        (this.trxData.appValDate =
          this.datePipe.transform(this.trxData.appValDate, 'yyyy-MM-dd') ||
          this.datePipe.transform(
            this.dateValue.getFullYear() +
              '-' +
              (this.dateValue.getMonth() + 1) +
              '-' +
              this.dateValue.getDate(),
            'yyyy-MM-dd'
          )),
        Validators.required
      ],
      versionNo: [this.trxData.versionNo || 0],
      isDays: [this.isDays || ''],
      isDate: [this.isDate || '']
    });
  };

  /** @summary function to toggle checkbox according to their value. */
  DaysRadioButtonCheck() {
    document.getElementById('txtDateEntry').setAttribute('readonly', 'true');

    this.isDays = true;
    this.isDate = false;

    this.validityOfApprovalForm.patchValue({
      isDate: 'false'
    });

    document.getElementById('txtDaysEntry').removeAttribute('readonly');
  }

  /** @summary function to toggle checkbox according to their value. */
  DateRadioButtonCheck() {
    document.getElementById('txtDaysEntry').setAttribute('readonly', 'true');

    this.isDays = false;
    this.isDate = true;

    this.validityOfApprovalForm.patchValue({
      isDays: 'false'
    });

    document.getElementById('txtDateEntry').removeAttribute('readonly');
  }

  validityDateUpdate = () => {
    let validityDate: Date = new Date(
      this.validityOfApprovalForm.controls['appValDate'].value
    );
    let validityDays: number = this.validityOfApprovalForm.controls[
      'validityDays'
    ].value;

    let getDateFormat = new Date();
    let CurrentBusinessDate = new Date(
      this.datePipe.transform(
        getDateFormat.getFullYear() +
          '-' +
          (getDateFormat.getMonth() + 1) +
          '-' +
          getDateFormat.getDate(),
        'yyyy-MM-dd'
      )
    );

    let sum: number = validityDays;

    validityDate = new Date(
      CurrentBusinessDate.valueOf() + sum * 24 * 60 * 60 * 1000
    );

    this.validityOfApprovalForm.controls['appValDate'].setValue(
      this.datePipe.transform(validityDate, 'yyyy-MM-dd')
    );
  };

  validityDaysUpdate = () => {
    this.calculateDays();
  };

  validateApprovalDate_BusinessDate = pValidityDate => {
    let getDateFormat = new Date();
    let CurrentBusinessDate = new Date(
      this.datePipe.transform(
        getDateFormat.getFullYear() +
          '-' +
          (getDateFormat.getMonth() + 1) +
          '-' +
          getDateFormat.getDate(),
        'yyyy-MM-dd'
      )
    );
    let validityDate = this.validityOfApprovalForm.controls[pValidityDate]
      .value;

    if (
      (this.bussinessValidationSubmit = this.dealCommon.checkDateLessThanBusinessDate(
        new Date(validityDate),
        CurrentBusinessDate
      ))
    ) {
      this.dealCommon.ErrorForApprovalDateCheckByBusinessDate.isError = true;
      this.dealCommon.ErrorForApprovalDateCheckByBusinessDate.message =
        "The validity of approval date should be => the Business date but <= the Deal's Maturity Date. Please change the validity of approval days / date to meet this criteria.";
    } else {
      this.dealCommon.ErrorForApprovalDateCheckByBusinessDate.isError = false;
      this.dealCommon.ErrorForApprovalDateCheckByBusinessDate.message = '';
    }
  };

  // validity date cannot be greater than matdate
  validateApprovalDate_matDate = (pValidityDate, pMatDate) => {
    // debugger;
    let validityDate = this.validityOfApprovalForm.controls[pValidityDate]
      .value;
    let matDate = this.validityOfApprovalForm.controls[pMatDate].value;

    if (
      (this.bussinessValidationSubmit = this.dealCommon.checkDateGreaterThanCheck(
        validityDate,
        matDate
      ))
    ) {
      this.dealCommon.ErrorForApprovalDateCheckByMatDate.isError = true;
      this.dealCommon.ErrorForApprovalDateCheckByMatDate.message =
        "The validity of approval date should be => the Business date but <= the Deal's Maturity Date. Please change the validity of approval days / date to meet this criteria.";
    } else {
      this.dealCommon.ErrorForApprovalDateCheckByMatDate.isError = false;
      this.dealCommon.ErrorForApprovalDateCheckByMatDate.message = '';
    }
  };
  /**this method use to perform for displaying loopkup from Lookup Component. when user
  click on any lookup, it takes two parameter (lookupId lookupArgs) and using this
  parameter systems load lookup component.
  * @param {lookupId, lookupArgs}  information about the event that caused the function's execution.
  * @return the lookup component
   */
  ShowLookup = (lookupId: string, lookupArgs: any = {}) => {
    this.hideShowLookup = true;
    this.store.dispatch<any>(
      this.commonActions.forLookupLevel(
        this.store.getState().common.lookupLevel + 1
      )
    );
    ////commentRemoved
    this.lstHideShowLookup[this.lookupLevel] = true;
    let stack = this.store.getState().common.inputData.lookupStack;
    if (stack) {
      stack.push(
        this.lookupLevel + ',D,' + window.location.pathname.split('/').pop()
      );
    } else {
      stack = [];
      stack.push(
        this.lookupLevel + ',D,' + window.location.pathname.split('/').pop()
      );
    }
    //commentRemoved(stack, this.lookupLevel, 'LOOKUPS');
    this.store.dispatch<any>(
      this.commonActions.setInputData('lookupStack', stack)
    );

    setTimeout(() => {
      this.lookupData = '';
      this.store.dispatch<any>(this.commonActions.showLookup());
      const lookupIndex = this.lookupComponents.findIndex(element => {
        return element.componentId === lookupId;
      });

      this.loadLookupComponent(lookupIndex, lookupArgs);
    }, 0);
  };

  /**this method use to perform for displaying lookup from Lookup Component. when user
  click on any lookup, it takes two parameter (clickIndex lookupArgs) and using this
  parameter systems load lookup component.
  * @param {clickIndex, lookupArgs}  information about the event that caused the function's execution.
   */

  loadLookupComponent = (clickIndex, lookupArgs: any = {}) => {
    const componentItem = this.lookupComponents[clickIndex];
    const componentObject =
      componentItem.component === null
        ? DynamicLookupComponent
        : componentItem.component;
    const componentFactory = this.componentFactoryResolver.resolveComponentFactory(
      componentObject
    );
    ////commentRemoved=>>', this.lookupHost);
    const viewContainerRef = this.lookupHost.viewContainerRef;
    viewContainerRef.clear();

    const componentRef = viewContainerRef.createComponent(componentFactory);
    this.gDynamicComponents.push(viewContainerRef);

    // this.appState.setInputLookupData('actionUrl', componentItem.data.actionUrl);
    // this.SetCommonStoreObject('LookupParams', 'csLookupParamsObject', 'lookupUrl', componentItem.data.actionUrl);
    this.store.dispatch<any>(
      this.commonActions.setLookupParamData(
        'lookupResultSet',
        'lookupResultSet'
      )
    );
    this.store.dispatch<any>(
      this.commonActions.setLookupParamData(
        'additionalUrl',
        componentItem.data.additionalUrl
      )
    );
    this.store.dispatch<any>(
      this.commonActions.setLookupParamData(
        'ConditionObjUrl',
        componentItem.data.ConditionObjUrl
      )
    );
    this.store.dispatch<any>(
      this.commonActions.setLookupParamData(
        'lookupUrl',
        componentItem.data.lookupUrl
      )
    );
    this.store.dispatch<any>(
      this.commonActions.setLookupParamData(
        'commentUrl',
        componentItem.data.commentUrl
      )
    );

    this.store.dispatch<any>(
      this.commonActions.setLookupParamData(
        'targetControls',
        componentItem.data.targetControls
      )
    );
    this.store.dispatch<any>(
      this.commonActions.setLookupParamData(
        'targetFields',
        componentItem.data.targetFields
      )
    );
    this.store.dispatch<any>(
      this.commonActions.setLookupParamData('lookupArgs', lookupArgs)
    );
  };

  closePopupVOA() {
    this.store.dispatch<any>(this.commonActions.hideLookupVoA());
  }
}
