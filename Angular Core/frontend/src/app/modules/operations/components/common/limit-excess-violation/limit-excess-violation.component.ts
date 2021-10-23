import {
  Component,
  OnInit,
  ComponentFactoryResolver,
  OnDestroy,
  ViewChild
} from '@angular/core';
import { NgRedux, select, dispatch } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { LookupComponent } from 'app/modules/common/components/CoreScripts/lookup.component';
import { DataService } from 'app/appstore/data.service';
import { TransactionActions } from 'app/appstore/transaction/transaction.actions';
import { LimitExcessViolationDto } from './limit-excess-violation-dto';
import { DxDataGridComponent } from 'devextreme-angular';
import { CoreComponent } from 'app/modules/common/components/CoreScripts/core.component';
import { DetailComponent } from 'app/modules/common/components/CoreScripts/detail.component';
import { ComponentItem } from 'app/modules/common/components/Host/component-host-item';
import { DynamicLookupComponent } from 'app/modules/common/components/Lookups/dynamic-lookup.component';
import { LookupHostDirective } from 'app/modules/common/components/Host/lookup-host.directive';
import { RestrictionLookupComponent } from '../restriction-lookup/restriction-lookup.component';
import { CommitedLookupComponent } from '../commited-lookup/commited-lookup.component';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { OverrideInfoDto } from '../dto/override-info-dto';
import { ExcessApprovalRequestComponent } from '../excess-approval-request/excess-approval-request.component';
import {
  CurrencyDirectiveFunctions,
  localizeData
} from 'app/modules/common/directives/currency-directive-functions';
import { ApprovedExceptionsComponent } from '../approved-exceptions/approved-exceptions.component';
import ArrayStore from 'devextreme/data/array_store';
import DataSource from 'devextreme/data/data_source';
import { DecimalPipe } from '@angular/common';

@Component({
  selector: 'corr-limit-excess-violation',
  templateUrl: './limit-excess-violation.component.html',
  styles: [
    `
      ::ng-deep .dx-datagrid-group-space {
        width: 20px !important;
        min-width: 20px !important;
      }
    `
  ]
})
export class LimitExcessViolationComponent extends CoreComponent
  implements OnInit {
  dynamicLookupVisibleCond: boolean;
  lookupComponents: ComponentItem[];

  @ViewChild('LimitexceptionRowGrid')
  LimitexceptionRowGrid: DxDataGridComponent;

  @ViewChild(LookupHostDirective) ReslookupHost: LookupHostDirective;

  @select(['sysParams', 'sysParamsDetailData']) sysParams$;
  @select(['common', 'LacListData']) listDS$;
  @select(['common', 'errormsg']) $errorMsg: any;
  @select(['common', 'isShowLookupCond']) isShowLookupCond$: any;
  @select(['common', 'csChildDetailData']) childDetailDS$;

  violationlookupheight;
  violationlookupwidth;
  violationlookupContentheight;
  lookupDS: any;
  localizeData;
  amountValues;
  listSubscriber: any;
  sysParamsSubscriber: any;

  extApproverChecker: boolean = false;
  overrideChecker: boolean = false;
  systemBaseCurrency;
  lookupTitle: any;
  limitCheckDetailWindowDtos: any;
  limitCheckMasterWindowDto: any;
  limitCheckdealViolationSysSeq: any;
  isExpiryDateViolation: any;
  inputLookupData$;
  limitExcessWindowForm: FormGroup;
  submitted: boolean = false;
  overrideInfoDto = new Object() as OverrideInfoDto;
  operationActionType: any;
  msgSubscriber: any;
  reboundWithReserveData;

  LimitExcessViolationData;

  viewApprovedExceptionsButton;

  globalLimitexceptionRow: any = [];
  tenorLimitexceptionRow: any = [];
  tenorLimitexceptionRowSource: any = [];
  amountValuesMasterChild;

  limitCheckDetailWindowDtosLocalized;
  childGrid;

  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    public router: Router,
    public route: ActivatedRoute,
    public componentFactoryResolver: ComponentFactoryResolver,
    public transactionAction: TransactionActions,
    private currencyDirectiveFunctions: CurrencyDirectiveFunctions,
    public dataService: DataService,
    private formBuilder: FormBuilder,
    public decimalPipe: DecimalPipe
  ) {
    super(store, router, route, commonActions);
    this.amountValuesMasterChild = {
      totalAllocation: 2,
      availableReservedAmt: 2,
      blockedAmtCountervalue: 2,
      utilizedAmtCountervalue: 2,
      mitigatedAmtCountervalue: 2,
      availableAmt: 2,
      futureAvailableAmt: 2,
      submitedAmt: 2,
      amountExcess: 2,
      thresholdExcessAmtPercent: 2
    };
    this.OnInitCond();
    this.localizeData = localizeData;

    this.sysParamsSubscriber = this.sysParams$.subscribe(data => {
      this.systemBaseCurrency = '[' + data.sbcCode + ']';
    });
    //debugger
    this.LimitExcessViolationData = this.store.getState().common.inputData.LimitExcessData;

    if (
      this.LimitExcessViolationData.data.limitCheckWindowDto.dealViolationSysSeq
    ) {
      //   debugger
      this.overrideInfoDto = new Object() as OverrideInfoDto;

      this.limitCheckdealViolationSysSeq = this.LimitExcessViolationData.data.limitCheckWindowDto.dealViolationSysSeq;
      this.limitCheckMasterWindowDto = this.LimitExcessViolationData.data.limitCheckWindowDto.limitCheckMasterWindowDto;
      this.limitCheckDetailWindowDtos = this.LimitExcessViolationData.data.limitCheckWindowDto.limitCheckDetailWindowDtos;
      /*-------------------------------------GLOBAL ROW WORKING-------------------------------------------- */

      for (let i = 0; i < this.limitCheckDetailWindowDtos.length; i++) {
        if (
          this.limitCheckDetailWindowDtos[i].thresholdExcessAmtPercent !== 'N/A'
        ) {
          this.limitCheckDetailWindowDtos[
            i
          ].thresholdExcessAmtPercent = parseFloat(
            this.limitCheckDetailWindowDtos[i].thresholdExcessAmtPercent
          );
        }
      }
      if (this.limitCheckDetailWindowDtos) {
        this.limitCheckDetailWindowDtosLocalized = this.localizeData(
          this.limitCheckDetailWindowDtos,
          this.amountValuesMasterChild
        );
      }

      /*___________________________________________________________________________________________________________________/ */

      this.overrideInfoDto.override = this.LimitExcessViolationData.data
        .limitCheckWindowDto.override
        ? this.LimitExcessViolationData.data.limitCheckWindowDto.override
        : 0;
      this.overrideInfoDto.comments = this.LimitExcessViolationData.data
        .limitCheckWindowDto.comments
        ? this.LimitExcessViolationData.data.limitCheckWindowDto.comments
        : null;
      this.overrideInfoDto.extApprover = this.LimitExcessViolationData.data
        .limitCheckWindowDto.extApprover
        ? this.LimitExcessViolationData.data.limitCheckWindowDto.extApprover
        : 0;
      this.overrideInfoDto.externalComments = this.LimitExcessViolationData.data
        .limitCheckWindowDto.externalComments
        ? this.LimitExcessViolationData.data.limitCheckWindowDto
            .externalComments
        : null;
      this.overrideInfoDto.dealViolationSysSeq = this.LimitExcessViolationData.data.limitCheckWindowDto.dealViolationSysSeq;
    }

    // this.limitCheckDetailWindowDtos = this.localizeData(
    //   data,
    //   this.amountValues
    // );
  }

  get IsLimitAcces() {
    let val = this.store.getState().common.inputData.IsLimitAcces;
    return val;
  }

  get f() {
    return this.limitExcessWindowForm.controls;
  }

  getNormalValue(t) {
    return Number.parseFloat(
      this.currencyDirectiveFunctions.convertToSimpleValue(t)
    );
  }

  ngOnDestroy() {
    super.ngOnDestroy();

    if (this.listSubscriber) {
      this.listSubscriber.unsubscribe();
    }

    if (this.sysParamsSubscriber) {
      this.sysParamsSubscriber.unsubscribe();
    }
  }

  ngOnInit() {
    this.childGrid = 0;

    if (this.store.getState().common.operationDealData.secStatus === 640) {
      this.viewApprovedExceptionsButton = false;
    } else {
      this.viewApprovedExceptionsButton = true;
    }

    this.childDetailDS$.subscribe(data => {
      //commentRemoved(data, 'dataaa');
      // console.log(data, 'dataaa')
      this.reboundWithReserveData = data;
    });

    this.amountValues = [
      'totalAllocation',
      'availableReservedAmt',
      'blockedAmtCountervalue',
      'utilizedAmtCountervalue',
      'mitigatedAmtCountervalue',
      'availableAmt',
      'futureAvailableAmt',
      'submitedAmt',
      'amountExcess',
      'thresholdExcessAmtPercent'
    ];

    this.violationlookupheight = window.innerHeight;
    this.violationlookupwidth = window.innerWidth;

    this.violationlookupContentheight = this.violationlookupheight - 110;

    //commentRemoved(this.violationlookupContentheight);

    this.lookupTitle = 'Limit and Portfolio Caps Exceptions';

    this.operationActionType = this.store.getState().common.operationActionType;

    // this.limitCheckDetailWindowDtos = new Object() as LimitExcessViolationDto;
    // this.limitCheckMasterWindowDto = new Object() as LimitExcessViolationDto;

    this.initializeDataSet();

    this.store.dispatch<any>(this.commonActions.showLookupCond());

    // this.inputLookupData$ = this.store.subscribe(() => {
    //   this.dynamicLookupVisibleCond = this.store.getState().common.isShowLookupCond;
    // });

    this.isShowLookupCond$.subscribe(data => {
      this.dynamicLookupVisibleCond = data;
    });

    // this.store.dispatch<any>(
    //   this.commonActions.setInputData('listUrl', '/limitcheck')
    // );

    // this.store.dispatch<any>(this.commonActions.getLimitViolationLookup());

    this.lookupComponents = [
      new ComponentItem('Restriction', RestrictionLookupComponent, {
        lookupUrl: '/limitcheck/restricts/',
        targetControls: '',
        targetFields: ''
      }),
      new ComponentItem('Commited', CommitedLookupComponent, {
        lookupUrl: '/limitcheck/committed/',
        targetControls: '',
        targetFields: ''
      }),
      new ComponentItem('excessAppReq', ExcessApprovalRequestComponent, {
        lookupUrl: '/excessapprovalrequest',
        targetControls: '',
        targetFields: ''
      }),
      new ComponentItem('viewApprExcptns', ApprovedExceptionsComponent, {
        lookupUrl:
          '/limitcheck' +
          this.store.getState().common.inputData.actionUrl +
          '/' +
          this.store.getState().common.inputData.sysSeq +
          '/appviolations',
        targetControls: '',
        targetFields: ''
      })
    ];
  }

  initializeDataSet = () => {
    this.limitExcessWindowForm = this.formBuilder.group({
      override: [this.overrideInfoDto.override || 0],
      comments: [this.overrideInfoDto.comments || null],
      extApprover: [this.overrideInfoDto.extApprover || 1], // 0 means not checked, 1 means checked
      externalComments: [
        this.overrideInfoDto.externalComments || null,
        Validators.required
      ],
      dealViolationSysSeq: [this.overrideInfoDto.dealViolationSysSeq || null]
    });
  };

  enableDisableExternalComments = (e: any) => {
    let extApproverValue = this.limitExcessWindowForm.controls['extApprover']
      .value;

    if (extApproverValue === false) {
      setTimeout(() =>
        this.limitExcessWindowForm.controls['externalComments'].disable()
      );
    } else {
      this.extApproverChecker = true;
      setTimeout(() =>
        this.limitExcessWindowForm.controls['externalComments'].enable()
      );
    }
  };

  makeCommentsRequired = () => {
    let externalApprover = this.limitExcessWindowForm.controls['extApprover']
      .value;

    if (externalApprover) {
      // externalApprover is true meaning check-box is checked
      // make comment field required
      this.limitExcessWindowForm
        .get('externalComments')
        .setValidators([Validators.required]);
      this.limitExcessWindowForm
        .get('externalComments')
        .updateValueAndValidity();
    } else {
      this.limitExcessWindowForm.get('externalComments').clearValidators();
      this.limitExcessWindowForm
        .get('externalComments')
        .updateValueAndValidity();
    }
  };

  update = formData => {
    let dealData = this.store.getState().common.operationDealData;

    let prntDealSysSeq = null;
    if (dealData.prntDlType) {
      prntDealSysSeq = dealData.trxPbSysSeq
        ? dealData.trxPbSysSeq
        : dealData.trxSysSeq;
    } else {
      if (dealData.isBidDeal === 0) prntDealSysSeq = dealData.bidTrxSysSeq;
    }

    formData.override = 1; // whenever the update method runs make isOverride to 1.
    if (formData.extApprover === true) {
      formData.extApprover = 1;
    } else if (formData.extApprover === false) {
      formData.extApprover = 0;
    }

    let data = {
      stringData: {
        prntDlType: dealData.prntDlType ? dealData.prntDlType : null
      },
      intData: {
        versionNo: dealData.versionNo ? dealData.versionNo : 0
      },
      longData: {
        leSysSeq: dealData.leSysSeq,
        sysSeq: dealData.sysSeq,
        prntDealSysSeq: prntDealSysSeq,
        trxSysSeq: prntDealSysSeq,
        secStatus: dealData.secStatus,
        lstActnStatus: dealData.lstActnStatus
      },
      overrideInfoDto: formData,
      appResrvDtos: this.LimitExcessViolationData.data.appResrvDtos,
      reserveTimeStamp: this.reboundWithReserveData.reserveTimeStamp,
      resrvSelected: true,
      statusDescr: dealData.statusDescr
    };

    if (this.operationActionType === 'Approve') {
      //dispatch(this.operationActionType()
      this.operationActionType = '';
      // open validity of approval window here, before approve
      this.store.dispatch<any>(
        this.commonActions.approveRecord(data, this.constructor)
      );

      // if (dealData.status === 570) {
      this.closePopupCond();
      // } else {
      // }
    } else if (this.operationActionType === 'Reserve') {
      // debugger
      this.store.dispatch<any>(
        this.commonActions.reserveLimitRecord(data, this.constructor)
      );
      // debugger
      // if (dealData.status === 620) {
      this.closePopupCond();
      // } else {
      // }

      // this.showGrid();
    } else if (this.operationActionType === 'ReboundWithReserveLimit') {
      this.store.dispatch<any>(
        this.commonActions.reboundWithReserveRecord(data, this.constructor)
      );
      // this.showGrid();
    }

    this.store.dispatch<any>(this.commonActions.setlimitExceptionWindow(null));

    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  };

  delete() {
    this.store.dispatch<any>(
      this.commonActions.deleteLimitExcessWindow(
        this.limitCheckdealViolationSysSeq
      )
    );
    this.closePopupCond();
  }

  decline = () => {
    let operationData = this.store.getState().common.operationDealData;

    let prntDealSysSeq = null;

    if (operationData.prntDlType) {
      prntDealSysSeq = operationData.trxPbSysSeq
        ? operationData.trxPbSysSeq
        : operationData.trxSysSeq;
    }

    let data = {
      stringData: {
        prntDlType: operationData.prntDlType ? operationData.prntDlType : null
      },
      intData: {
        versionNo: operationData.versionNo ? operationData.versionNo : 0
      },
      longData: {
        leSysSeq: operationData.leSysSeq,
        sysSeq: operationData.sysSeq,
        prntDealSysSeq: prntDealSysSeq,
        trxSysSeq: prntDealSysSeq,
        secStatus: operationData.secStatus,
        lstActnStatus: operationData.lstActnStatus
          ? operationData.lstActnStatus
          : 0
      }
    };

    this.store.dispatch<any>(
      this.commonActions.declineAndDeleteViolations(
        data,
        this.limitCheckdealViolationSysSeq,
        this.constructor
      )
    );

    this.closePopupCond();
    // this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  };

  onSubmit = e => {
    if (e !== undefined && e === 'update') {
      this.submitted = true;

      if (this.limitExcessWindowForm.invalid) {
        return;
      }
      this.store.dispatch<any>(
        this.commonActions.setInputData('isMoveToGrid', true)
      );
      this.overrideInfoDto = this.limitExcessWindowForm.value;
      this.update(this.overrideInfoDto);
    }
  };

  OnInitCond = () => {
    setTimeout(() => {
      this.ngOnInit();
    }, 0);
  };

  setDeleteOnClose() {
    if (this.operationActionType === 'Approve') {
      this.operationActionType = '';

      this.decline();
    }

    this.closePopupCond();
  }

  closePopupCond() {
    if (this.operationActionType === 'Approve') {
      this.setDeleteOnClose();
    }
    this.store.dispatch<any>(this.commonActions.setlimitExceptionWindow(null));
    this.store.dispatch<any>(this.commonActions.hideLookupCond());
    this.store.dispatch<any>(this.commonActions.errormsg(''));
  }

  ShowLookup = (lookupId: string, lookupArgs: any = {}) => {
    const lookupIndex = this.lookupComponents.findIndex(element => {
      return element.componentId === lookupId;
    });

    this.loadLookupComponent(lookupIndex, lookupArgs);
  };

  /**Not in use
   * @param {pFilter,pLookupUrl}
   */

  filterAutoLookup = (pFilter, pLookupUrl) => {
    this.store.dispatch<any>(
      this.commonActions.loadAutoLookup({
        filter: pFilter,
        lookupUrl: pLookupUrl
      })
    );
  };

  loadLookupComponent = (clickIndex, lookupArgs: any = {}) => {
    const componentItem = this.lookupComponents[clickIndex];
    const componentObject =
      componentItem.component === null
        ? DynamicLookupComponent
        : componentItem.component;
    const componentFactory = this.componentFactoryResolver.resolveComponentFactory(
      componentObject
    );

    const viewContainerRef = this.ReslookupHost.viewContainerRef;

    viewContainerRef.clear();

    const componentRef = viewContainerRef.createComponent(componentFactory);
    this.gDynamicComponents.push(viewContainerRef);

    this.store.dispatch<any>(this.commonActions.showLookupRes());

    this.store.dispatch<any>(
      this.commonActions.setLookupParamData(
        'lookupUrl',
        componentItem.data.lookupUrl
      )
    );

    this.store.dispatch<any>(
      this.commonActions.setLookupParamData('lookupArgs', lookupArgs)
    );
  };

  expandAll = () => {
    this.LimitexceptionRowGrid.instance.expandAll(1);
  };

  collapseAll = () => {
    this.LimitexceptionRowGrid.instance.collapseAll(1);
  };

  // have in html
  AllCommitedLimitsLookup = () => {
    this.store.dispatch<any>(
      this.commonActions.setLookupParamData(
        'committedLimitLookup',

        this.limitCheckdealViolationSysSeq + '/all'
      )
    );

    // this.store.dispatch<any>(
    //   this.commonActions.setLookupParamData(
    //     'limitCheckdealViolationSysSeq',

    //     this.limitCheckdealViolationSysSeq
    //   )
    // );
    // this.store.dispatch<any>(
    //   this.commonActions.setLookupParamData('lookupUrlComActor', '/all')
    // );
    this.showComLookup('Commited');
  };

  // have in html, working on this
  AllRestrictionsLookup = () => {
    this.store.dispatch<any>(
      this.commonActions.setLookupParamData(
        'CommittedRes',
        this.limitCheckdealViolationSysSeq + '/all'
      )
    );

    // this.store.dispatch<any>(
    //   this.commonActions.setLookupParamData(
    //     'limitCheckdealViolationSysSeq',
    //     this.limitCheckdealViolationSysSeq
    //   )
    // );
    // this.store.dispatch<any>(
    //   this.commonActions.setLookupParamData('lookupUrlResActor', '/all')
    // );
    this.showResLookup('Restriction');
  };

  showCommitedLookup = e => {
    console.log(e);
    this.store.dispatch<any>(
      this.commonActions.setLookupParamData(
        'committedLimitLookup',

        this.limitCheckdealViolationSysSeq +
          '/actor/' +
          e.row.data.items[0].items[0].items[0].items[0].actorTypeSysSeq
      )
    );

    // this.store.dispatch<any>(
    //   this.commonActions.setLookupParamData(
    //     'limitCheckdealViolationSysSeq',
    //     this.limitCheckdealViolationSysSeq
    //   )
    // );
    // this.store.dispatch<any>(
    //   this.commonActions.setLookupParamData(
    //     'lookupUrlComActor',
    //     '/actor/' + e.row.data.items[0].items[0].items[0].actorTypeSysSeq
    //   )
    // );
    this.showComLookup('Commited');
  };

  showComLookup = (lookupId: string) => {
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: ''
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(
      lookupId,
      this.store.getState().common.csLookupObject.lookupArgs
    );
  };

  showRestrictionLookup = e => {
    console.log(e);
    this.store.dispatch<any>(
      this.commonActions.setLookupParamData(
        'CommittedRes',
        this.limitCheckdealViolationSysSeq +
          '/actor/' +
          e.row.data.items[0].items[0].items[0].items[0].actorTypeSysSeq
      )
    );

    ////commentRemoved
    // this.store.dispatch<any>(
    //   this.commonActions.setLookupParamData(
    //     'limitCheckdealViolationSysSeq',
    //     this.limitCheckdealViolationSysSeq
    //   )
    // );
    // this.store.dispatch<any>(
    //   this.commonActions.setLookupParamData(
    //     'lookupUrlResActor',
    //     '/actor/' + e.key.actorTypeSysSeq
    //   )
    // );
    this.showResLookup('Restriction');
  };

  showResLookup = (lookupId: string) => {
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: ''
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(
      lookupId,
      this.store.getState().common.csLookupObject.lookupArgs
    );
  };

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

  viewApprovedExceptions = (lookupId: string) => {
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: ''
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(
      lookupId,
      this.store.getState().common.csLookupObject.lookupArgs
    );
  };

  tenorExcessformat(e) {
    if (e && e !== '0') {
      return e + ' Days';
    } else {
      return null;
    }
  }

  onRowPrepared(e) {
    if (e.rowType === 'group' && e.groupIndex === 0) {
      e.rowElement.style.display = 'none';
    } else if (e.rowType === 'group' && e.groupIndex === 2) {
      e.rowElement.style.display = 'none';
    } else if (e.rowType === 'group' && e.groupIndex === 4) {
      e.rowElement.style.display = 'none';
    }
  }
}
