import {
  Component,
  OnInit,
  OnDestroy,
  ComponentFactoryResolver
} from '@angular/core';

import { NgRedux, select } from '@angular-redux/store';

import { Router, ActivatedRoute } from '@angular/router';
import { FormBuilder, Validators } from '@angular/forms';
import { DecimalPipe } from '@angular/common';

import { DetailComponent } from 'app/modules/common/components/CoreScripts/detail.component';
import { CommonActions } from 'app/appstore/common/common.actions';
import { DialogService } from 'app/modules/common/services/dialog.service';
import { TaskConstant } from 'app/modules/common/enums-constants/task-const.const';

import { concat } from 'rxjs/operators';

import { CurrencyLookupComponent } from 'app/modules/setup/components/currency/currency-lookup/currency-lookup.component';
import { ComponentItem } from 'app/modules/common/components/Host/component-host-item';

import { SystemParameters } from '../system-parameters';
import { CurrencyDirectiveFunctions } from '../../../../common/directives/currency-directive-functions';
import { SysparamsActions } from 'app/appstore/sysparams/sysparams.actions';
@Component({
  selector: 'corr-system-parameters-detail',
  templateUrl: './system-parameters-detail.component.html'
})
export class SystemParametersDetailComponent
  extends DetailComponent<SystemParameters>
  implements OnInit, OnDestroy {
  @select(['sysParams', 'sysParamsDetailData']) sysParams$;

  textModeValue = 'ALPHA';
  tenorCalRule: any;
  cuIdentifyBasis: any;
  localActions: any;
  systemParamValues: any = {};
  tenorType: any;
  basisForTransValueDate: any;
  basisForDistValueDate: any;
  basisForTransAmendValueDate: any;
  basisForDistAmendValueDate: any;
  defaultVOADateForDealBasedOn: any;
  defaultVOADateForInquirryBasedOn: any;
  validityOfApprovalDaysForDealOptions: any;
  validityofApprovalDaysForOpenEndedInquiriesOptions: any;
  validityofApprovalDaysForOpenEndedDealsOptions: any;
  defaultScreenAfterLogON: any;
  // linesDecimalDigits: any;
  // dealsDecimalDigits: any;
  // feeBPSDecimalDigits: any;
  tenorNonRiskCountryOptions: any;
  maxTenorOptions: any;
  userLanguage: any;
  showLinesAmountIn: any;
  userTheme: any;
  authenticationType: any;
  tenorTypeValue: any;
  validityofApprovalDaysForOpenEndedInquiriesOptionsValue: any;
  validityofApprovalDaysForOpenEndedDealsOptionsValue: any;
  tenorNonRiskCountryOptionsValue: any;
  lookupControlsMAp = {};
  sbcTargetControls: any;
  sbcTargetFields: any;

  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public route: ActivatedRoute,
    private decimalPipe: DecimalPipe,
    public dialogService: DialogService,
    private formBuilder: FormBuilder,
    private currencyDirectiveFunctions: CurrencyDirectiveFunctions,
    public sysparamsActions: SysparamsActions
  ) {
    super(store, commonActions, componentFactoryResolver, router, route);
    this.gObjName = 'SystemParameters';

    this.sysParams$.subscribe(data => {
      // this.gActionDS = this.getSelectActions(data.status);
      // this.localActions = this.gActionDS.filter(n => n.prvValue !== -9999);

      this.gDetailDS = new Object() as SystemParameters;
      this.gActionDS = [];
      this.initializeDataSet();

      if (data && data.sysSeq) {
        this.gDetailDS = data;
        this.store.dispatch<any>(
          this.commonActions.setInputData('versionNo', data.versionNo)
        );

        this.gActionSelected = TaskConstant.EMPTY;
        let currentStatus = data.status;
        if (data.secStatus) {
          currentStatus = data.secStatus;
        }

        this.gActionDS = this.getSelectActions(currentStatus);

        this.localActions = this.gActionDS.filter(n => n.prvValue !== -9999);

        this.initializeDataSet();
      }
    });
    // this.obsDetailDS = this.detailDS$.subscribe(data => {
    //   // debugger;
    //   this.gActionDS = this.getSelectActions(data.status);
    //   this.localActions = this.gActionDS.filter(n => n.prvValue !== -9999);
    // });
  }

  ngOnInit() {
    this.route.params.subscribe(params => {
      this.setInputData('sysSeq', 1);
      this.setInputData('actionUrl', '/sysparams');
    });
    //commentRemoved(this.gActionDS);
    this.initializeDataSet();
    this.getDetailSysParm();
    //  this.store.dispatch<any>(this.sysparamsActions.getDetail());
    this.tenorTypeValue = this.checkValue('tenorType');
    this.validityofApprovalDaysForOpenEndedInquiriesOptionsValue = this.checkValue(
      'validityofApprovalDaysForOpenEndedInquiriesOptions'
    );
    this.validityofApprovalDaysForOpenEndedDealsOptionsValue = this.checkValue(
      'validityofApprovalDaysForOpenEndedDealsOptions'
    );
    this.tenorNonRiskCountryOptionsValue = this.checkValue(
      'tenorNonRiskCountryOptions'
    );
    //this.tenorCalRule = this.getTenorCalRule();
    //this.cuIdentifyBasis = this.getCUIdentifyBasis();
    //this.disableTenorFields();
    //this.set_is_saf_enbl();
    //this.set_is_oe_lmt_enbl();
    this.tenorType = this.getTenorType();
    this.basisForTransValueDate = this.getBasisForTransValueDate();
    this.basisForDistValueDate = this.getbasisForDistValueDateType();
    this.basisForTransAmendValueDate = this.getbasisForTransAmendValueDateType();
    this.basisForDistAmendValueDate = this.getbasisForDistAmendValueDateType();
    this.defaultVOADateForDealBasedOn = this.getdefaultVOADateForDealBasedOnType();
    this.defaultVOADateForInquirryBasedOn = this.getdefaultVOADateForInquirryBasedOnType();
    this.validityOfApprovalDaysForDealOptions = this.getvalidityOfApprovalDaysForDealOptionsType();
    this.validityofApprovalDaysForOpenEndedInquiriesOptions = this.getvalidityofApprovalDaysForOpenEndedInquiriesOptionsType();
    this.validityofApprovalDaysForOpenEndedDealsOptions = this.getvalidityofApprovalDaysForOpenEndedDealsOptionsType();
    this.defaultScreenAfterLogON = this.getdefaultScreenAfterLogON();
    // this.linesDecimalDigits = this.getlinesDecimalDigitsType();
    // this.dealsDecimalDigits = this.getdealsDecimalDigitsType();
    // this.feeBPSDecimalDigits = this.getfeeBPSDecimalDigitsType();
    this.tenorNonRiskCountryOptions = this.gettenorNonRiskCountryOptionsType();
    this.maxTenorOptions = this.getmaxTenorOptionsType();
    this.userLanguage = this.getuserLanguageType();
    this.showLinesAmountIn = this.getshowLinesAmountInType();
    this.userTheme = this.getuserThemeType();
    this.authenticationType = this.getauthenticationTypeType();

    this.sbcTargetControls = 'sbc, sbcName, sbcCode, avgRate, status';
    this.sbcTargetFields = 'sysSeq, ccyName, ccyCode, avgRate, status';
    this.lookupControlsMAp['sbcLookup'] = [
      this.sbcTargetControls,
      this.sbcTargetFields
    ];

    this.lookupComponents = [
      new ComponentItem('sbcLookup', CurrencyLookupComponent, {
        lookupUrl: '/currency',
        targetControls: this.sbcTargetControls,
        targetFields: this.sbcTargetFields
      })
    ];
    //  this.removeBackOptionFromActionSelectBox();
    this.store.dispatch<any>(this.commonActions.resetLoadedDetail());
    this.store.dispatch<any>(this.commonActions.releaseAutoAndParentLocks());
  }
  getDetailSysParm = () => {
    this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
    const { sysSeq } = this.store.getState().common.inputData;

    if (this.store.getState().common.inputData.sysSeq !== 0) {
      this.store.dispatch<any>(this.sysparamsActions.getDetail());
    } else {
      this.create();
    }
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  };

  initializeDataSet = () => {
    this.gDetailForm = this.formBuilder.group({
      sysSeq: [this.gDetailDS.sysSeq || -1],
      versionNo: [this.gDetailDS.versionNo || 0],
      status: [this.gDetailDS.status || 0],
      userLanguage: [this.gDetailDS.userLanguage || ''],
      tenor: [this.gDetailDS.tenor || ''],
      tenorType: [this.gDetailDS.tenorType || 0],
      // sbc: [this.gDetailDS.sbc || ''],
      // bbc: [this.gDetailDS.bbc || 0],
      serverGMT: [this.gDetailDS.serverGMT || ''],
      allowSelectionOfCounterParty: [
        this.gDetailDS.allowSelectionOfCounterParty || false
      ],
      allowSelectionOfCustomer: [
        this.gDetailDS.allowSelectionOfCustomer || false
      ],
      isAllowAutoSubmit: [this.gDetailDS.isAllowAutoSubmit || false],
      isAllowDealApprovalAfterLimitExpiry: [
        this.gDetailDS.isAllowDealApprovalAfterLimitExpiry || false
      ],
      restrictDealCancelationIfUnApprovedChildExist: [
        this.gDetailDS.restrictDealCancelationIfUnApprovedChildExist || false
      ],
      showReservationSelectionOnSubmit: [
        this.gDetailDS.showReservationSelectionOnSubmit || false
      ],
      showReservationSelectionOnPendingDeal: [
        this.gDetailDS.showReservationSelectionOnPendingDeal || false
      ],
      showReservationSelectionOnReboundWithReserve: [
        this.gDetailDS.showReservationSelectionOnReboundWithReserve || false
      ],
      showReservationSelectionOnFirstApprove: [
        this.gDetailDS.showReservationSelectionOnFirstApprove || false
      ],
      showReservationSelectionOnApprove: [
        this.gDetailDS.showReservationSelectionOnApprove || false
      ],
      defaultScreenAfterLogON: [this.gDetailDS.defaultScreenAfterLogON || ''],
      noOfRecordsInGrid: [this.gDetailDS.noOfRecordsInGrid || ''],
      defaultDaysForLimitAutoCreation: [
        this.gDetailDS.tenor + '' + this.tenorTypeValue || ''
      ],
      defaultAmountForLimitAutoCreation: [
        (this.gDetailDS.defaultAmountForLimitAutoCreation =
          this.currencyDirectiveFunctions.localizeAmount(
            this.gDetailDS.defaultAmountForLimitAutoCreation,
            5
          ) || '')
      ],
      calculateVOAOnDate: [this.gDetailDS.calculateVOAOnDate || ''],
      isShowValidityOfApprovalOnInquiry: [
        this.gDetailDS.isShowValidityOfApprovalOnInquiry || false
      ],
      isShowApprovalValidityUponApprovalOnDeals: [
        this.gDetailDS.isShowApprovalValidityUponApprovalOnDeals || false
      ],

      validityOfApprovalDaysForIquiries: [
        this.gDetailDS.validityOfApprovalDaysForIquiries || ''
      ],
      defaultVOADateForInquirryBasedOn: [
        this.gDetailDS.defaultVOADateForInquirryBasedOn || ''
      ],
      validityOfApprovalDaysForDeal: [
        this.gDetailDS.validityOfApprovalDaysForDeal || ''
      ],
      validityOfApprovalDaysForDealOptions: [
        this.gDetailDS.validityOfApprovalDaysForDealOptions || ''
      ],
      defaultVOADateForDealBasedOn: [
        this.gDetailDS.defaultVOADateForDealBasedOn || ''
      ],

      validityofApprovalDaysForOpenEndedInquiries: [
        this.gDetailDS.validityofApprovalDaysForOpenEndedInquiries || ''
      ],
      defaultValidityofApprovalDaysForOpenEndedInquiries: [
        this.gDetailDS.validityofApprovalDaysForOpenEndedInquiries +
          '' +
          this.validityofApprovalDaysForOpenEndedInquiriesOptionsValue || ''
      ],
      validityofApprovalDaysForOpenEndedInquiriesOptions: [
        this.gDetailDS.validityofApprovalDaysForOpenEndedInquiriesOptions || ''
      ],

      validityofApprovalDaysForOpenEndedDeals: [
        this.gDetailDS.validityofApprovalDaysForOpenEndedDeals || ''
      ],
      defaultValidityofApprovalDaysForOpenEndedDeals: [
        this.gDetailDS.validityofApprovalDaysForOpenEndedDeals +
          '' +
          this.validityofApprovalDaysForOpenEndedDealsOptionsValue || ''
      ],
      validityofApprovalDaysForOpenEndedDealsOptions: [
        this.gDetailDS.validityofApprovalDaysForOpenEndedDealsOptions || ''
      ],
      dashBoardURL: [this.gDetailDS.dashBoardURL || ''],
      systemLevelThresholdforCustomerLimits: [
        this.gDetailDS.systemLevelThresholdforCustomerLimits || ''
      ],
      systemLevelThresholdforCountryLimits: [
        this.gDetailDS.systemLevelThresholdforCountryLimits || ''
      ],
      isDomainMode: [this.gDetailDS.isDomainMode || false],
      managementReportingURL: [this.gDetailDS.managementReportingURL || ''],
      isAutoBookTransaction: [this.gDetailDS.isAutoBookTransaction || false],
      basisForTransValueDate: [this.gDetailDS.basisForTransValueDate || ''],
      isAutoBookDistribution: [this.gDetailDS.isAutoBookDistribution || false],
      basisForDistValueDate: [this.gDetailDS.basisForDistValueDate || ''],
      allowAutoBookForAmendment: [
        this.gDetailDS.allowAutoBookForAmendment || false
      ],
      basisForTransAmendValueDate: [
        this.gDetailDS.basisForTransAmendValueDate || ''
      ],
      autoBookForDistAmend: [this.gDetailDS.autoBookForDistAmend || false],
      basisForDistAmendValueDate: [
        this.gDetailDS.basisForDistAmendValueDate || ''
      ],
      minLen4GoodOrCommCommentAndApplicantField: [
        this.gDetailDS.minLen4GoodOrCommCommentAndApplicantField || ''
      ],
      hideDeactivatedRecordsFromTheirLookupLists: [
        this.gDetailDS.hideDeactivatedRecordsFromTheirLookupLists || false
      ],

      linesDecimalDigits: [this.gDetailDS.linesDecimalDigits || ''],
      dealsDecimalDigits: [this.gDetailDS.dealsDecimalDigits || ''],
      feeBPSDecimalDigits: [this.gDetailDS.feeBPSDecimalDigits || ''],
      pcntDecimalDigits: [this.gDetailDS.pcntDecimalDigits || ''],
      ccyRateDecimalDigits: [this.gDetailDS.ccyRateDecimalDigits || ''],
      showLinesAmountIn: [this.gDetailDS.showLinesAmountIn || ''],
      restrictAutoLiquidationIfUnApprovedChidExist: [
        this.gDetailDS.restrictAutoLiquidationIfUnApprovedChidExist || false
      ],
      userTheme: [this.gDetailDS.userTheme || ''],
      autoLiquidateAfter: [this.gDetailDS.autoLiquidateAfter || ''],
      autoLiquidateWithDrawDown: [
        this.gDetailDS.autoLiquidateWithDrawDown || false
      ],
      defaultDaysForLimitAutoCreationForNonRiskCountry: [
        this.gDetailDS.tenorNonRiskCountry +
          '' +
          this.tenorNonRiskCountryOptionsValue || ''
      ],
      tenorNonRiskCountry: [this.gDetailDS.tenorNonRiskCountry || ''],
      tenorNonRiskCountryOptions: [
        this.gDetailDS.tenorNonRiskCountryOptions || ''
      ],
      defaultAmountForLimitAutoCreationForNonRiskCountry: [
        this.gDetailDS.defaultAmountForLimitAutoCreationForNonRiskCountry || ''
      ],

      defaultDaysForLimitAutoCreationForNonRiskCustomer: [
        this.gDetailDS.defaultDaysForLimitAutoCreationForNonRiskCustomer || ''
      ],
      defaultAmountForLimitAutoCreationForNonRiskCustomer: [
        this.gDetailDS.defaultAmountForLimitAutoCreationForNonRiskCustomer || ''
      ],
      restrictAmendApprovalIfUnAppPaymentExists: [
        this.gDetailDS.restrictAmendApprovalIfUnAppPaymentExists || false
      ],
      restrictAmendApprovalwhenUnapprovedpaymentexistthatCreateNegativeexposure: [
        this.gDetailDS
          .restrictAmendApprovalwhenUnapprovedpaymentexistthatCreateNegativeexposure ||
          false
      ],
      isRestrictPaymentPostingIfChildGotNegative: [
        this.gDetailDS.isRestrictPaymentPostingIfChildGotNegative || false
      ],
      isRestrictPaymentPostingUponDistributedUnApproveAmend: [
        this.gDetailDS.isRestrictPaymentPostingUponDistributedUnApproveAmend ||
          false
      ],
      isAllowToApproveDealForRestrictedProduct: [
        this.gDetailDS.isAllowToApproveDealForRestrictedProduct || false
      ],
      isSendTransAmendNotificationToDistUnit: [
        this.gDetailDS.isSendTransAmendNotificationToDistUnit || false
      ],
      isDisplaySingleNotificationQueue: [
        this.gDetailDS.isDisplaySingleNotificationQueue || false
      ],
      isAllowAppOfDistAgainstUnAppAmend: [
        this.gDetailDS.isAllowAppOfDistAgainstUnAppAmend || false
      ],
      isAllowUWLimitSetup4CPBranch: [
        this.gDetailDS.isAllowUWLimitSetup4CPBranch || false
      ],
      isAllowUWBankLimitSetup4CPBranch: [
        this.gDetailDS.isAllowUWBankLimitSetup4CPBranch || false
      ],

      isAllowedDealApprovalAfterLimitExpiry: [
        this.gDetailDS.isAllowedDealApprovalAfterLimitExpiry || false
      ],
      displayCooperateCBTypeForReport: [
        this.gDetailDS.displayCooperateCBTypeForReport || false
      ],
      allowUpdateLGDLRSIfMannuallyChangedInDeal: [
        this.gDetailDS.allowUpdateLGDLRSIfMannuallyChangedInDeal || false
      ],
      allowUpdateRWFIfMannuallyChangedInDeal: [
        this.gDetailDS.allowUpdateRWFIfMannuallyChangedInDeal || false
      ],
      isShowOtherInfoTab: [this.gDetailDS.isShowOtherInfoTab || false],
      tolerenceForAmtCompare: [this.gDetailDS.tolerenceForAmtCompare || false],
      maxTenor: [this.gDetailDS.maxTenor || ''],
      maxTenorOptions: [this.gDetailDS.maxTenorOptions || ''],

      isWriteExceptionInDB: [this.gDetailDS.isWriteExceptionInDB || false],
      isWriteExceptionInFile: [this.gDetailDS.isWriteExceptionInFile || false],
      allowHOInSeller: [this.gDetailDS.allowHOInSeller || false],
      allowBOInSeller: [this.gDetailDS.allowBOInSeller || false],
      authenticationType: [this.gDetailDS.authenticationType || false],
      isApplyGreaterOpeningDateBizns: [
        this.gDetailDS.isApplyGreaterOpeningDateBizns || false
      ],
      sbc: [this.gDetailDS.sbc || ''],
      sbcName: [this.gDetailDS.sbcName || '', Validators.required],
      ccyName: [this.gDetailDS.ccyName || ''],
      ccyCode: [this.gDetailDS.ccyCode || ''],
      dueOverDuePrPymnt: [this.gDetailDS.dueOverDuePrPymnt || '']
    });
    this.tenorTypeValue = this.checkValue('tenorType');
    this.validityofApprovalDaysForOpenEndedInquiriesOptionsValue = this.checkValue(
      'validityofApprovalDaysForOpenEndedInquiriesOptions'
    );
    this.validityofApprovalDaysForOpenEndedDealsOptionsValue = this.checkValue(
      'validityofApprovalDaysForOpenEndedDealsOptions'
    );
    this.tenorNonRiskCountryOptionsValue = this.checkValue(
      'tenorNonRiskCountryOptions'
    );
  };

  ShowLookupCurrency = (Id: string) => {
    /** setting the value to property of lookupArgs */
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText:
        // this.gDetailDS.sbcName
        this.gDetailForm.controls['sbcName'].value
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(Id, this.store.getState().common.csLookupObject.lookupArgs);
  };

  onSubmit(e) {
    //commentRemoved(this.gDetailForm.controls['avgRate'].value);

    // let prevValue = this.gDetailForm.controls['rateUnit'].value
    // let test = this.commonActions.convertToSimpleValue(prevValue)
    // this.gDetailForm.controls['rateUnit'].setValue(test);
    // this.gDetailForm.controls['rateUnit'].setValue(prevValue);
    // this.test('avgRate')
    // this.test('sysSeq')
    //While working on this directive you you have to change the Intialize Data Set also it is maked with the chnage please refer
    this.currencyDirectiveFunctions.savePreviousValues(
      'defaultAmountForLimitAutoCreation',

      this.systemParamValues,
      this.gDetailForm
    );
    switch (this.gActionSelected) {
      case this.corrLocalize(TaskConstant.SAVE):
        break;

      case this.corrLocalize(TaskConstant.UPDATE):
        this.submitted = true;
        if (this.gDetailForm.invalid) {
          this.currencyDirectiveFunctions.resetTheValues(
            this.systemParamValues,
            this.gDetailForm
          );
          return;
        }
        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        this.gDetailDS = this.gDetailForm.value;
        console.log('gDetailDS_+_+_+_+_+_+_', this.gDetailDS);
        this.gDetailDS.allowSelectionOfCounterParty = this.gDetailDS
          .allowSelectionOfCounterParty
          ? 1
          : 0;
        this.gDetailDS.allowSelectionOfCustomer = this.gDetailDS
          .allowSelectionOfCustomer
          ? 1
          : 0;
        this.gDetailDS.isAllowAutoSubmit = this.gDetailDS.isAllowAutoSubmit
          ? 1
          : 0;
        this.gDetailDS.restrictDealCancelationIfUnApprovedChildExist = this
          .gDetailDS.restrictDealCancelationIfUnApprovedChildExist
          ? 1
          : 0;
        this.gDetailDS.showReservationSelectionOnSubmit = this.gDetailDS
          .showReservationSelectionOnSubmit
          ? 1
          : 0;
        this.gDetailDS.showReservationSelectionOnPendingDeal = this.gDetailDS
          .showReservationSelectionOnPendingDeal
          ? 1
          : 0;
        this.gDetailDS.showReservationSelectionOnReboundWithReserve = this
          .gDetailDS.showReservationSelectionOnReboundWithReserve
          ? 1
          : 0;
        this.gDetailDS.showReservationSelectionOnFirstApprove = this.gDetailDS
          .showReservationSelectionOnFirstApprove
          ? 1
          : 0;
        this.gDetailDS.showReservationSelectionOnApprove = this.gDetailDS
          .showReservationSelectionOnApprove
          ? 1
          : 0;
        this.gDetailDS.isShowValidityOfApprovalOnInquiry = this.gDetailDS
          .isShowValidityOfApprovalOnInquiry
          ? 1
          : 0;
        this.gDetailDS.isShowApprovalValidityUponApprovalOnDeals = this
          .gDetailDS.isShowApprovalValidityUponApprovalOnDeals
          ? 1
          : 0;
        this.gDetailDS.isDomainMode = this.gDetailDS.isDomainMode ? 1 : 0;
        this.gDetailDS.isAutoBookTransaction = this.gDetailDS
          .isAutoBookTransaction
          ? 1
          : 0;
        this.gDetailDS.isAutoBookDistribution = this.gDetailDS
          .isAutoBookDistribution
          ? 1
          : 0;
        this.gDetailDS.allowAutoBookForAmendment = this.gDetailDS
          .allowAutoBookForAmendment
          ? 1
          : 0;
        this.gDetailDS.autoBookForDistAmend = this.gDetailDS
          .autoBookForDistAmend
          ? 1
          : 0;
        this.gDetailDS.hideDeactivatedRecordsFromTheirLookupLists = this
          .gDetailDS.hideDeactivatedRecordsFromTheirLookupLists
          ? 1
          : 0;
        this.gDetailDS.restrictAutoLiquidationIfUnApprovedChidExist = this
          .gDetailDS.restrictAutoLiquidationIfUnApprovedChidExist
          ? 1
          : 0;
        this.gDetailDS.autoLiquidateWithDrawDown = this.gDetailDS
          .autoLiquidateWithDrawDown
          ? 1
          : 0;
        this.gDetailDS.restrictAmendApprovalIfUnAppPaymentExists = this
          .gDetailDS.restrictAmendApprovalIfUnAppPaymentExists
          ? 1
          : 0;
        this.gDetailDS.restrictAmendApprovalwhenUnapprovedpaymentexistthatCreateNegativeexposure = this
          .gDetailDS
          .restrictAmendApprovalwhenUnapprovedpaymentexistthatCreateNegativeexposure
          ? 1
          : 0;
        this.gDetailDS.isRestrictPaymentPostingIfChildGotNegative = this
          .gDetailDS.isRestrictPaymentPostingIfChildGotNegative
          ? 1
          : 0;
        this.gDetailDS.isRestrictPaymentPostingUponDistributedUnApproveAmend = this
          .gDetailDS.isRestrictPaymentPostingUponDistributedUnApproveAmend
          ? 1
          : 0;
        this.gDetailDS.isAllowToApproveDealForRestrictedProduct = this.gDetailDS
          .isAllowToApproveDealForRestrictedProduct
          ? 1
          : 0;
        this.gDetailDS.isSendTransAmendNotificationToDistUnit = this.gDetailDS
          .isSendTransAmendNotificationToDistUnit
          ? 1
          : 0;
        this.gDetailDS.isDisplaySingleNotificationQueue = this.gDetailDS
          .isDisplaySingleNotificationQueue
          ? 1
          : 0;
        this.gDetailDS.isAllowAppOfDistAgainstUnAppAmend = this.gDetailDS
          .isAllowAppOfDistAgainstUnAppAmend
          ? 1
          : 0;
        this.gDetailDS.isAllowUWLimitSetup4CPBranch = this.gDetailDS
          .isAllowUWLimitSetup4CPBranch
          ? 1
          : 0;
        this.gDetailDS.isAllowUWBankLimitSetup4CPBranch = this.gDetailDS
          .isAllowUWBankLimitSetup4CPBranch
          ? 1
          : 0;
        this.gDetailDS.isAllowedDealApprovalAfterLimitExpiry = this.gDetailDS
          .isAllowedDealApprovalAfterLimitExpiry
          ? 1
          : 0;
        this.gDetailDS.displayCooperateCBTypeForReport = this.gDetailDS
          .displayCooperateCBTypeForReport
          ? 1
          : 0;
        this.gDetailDS.allowUpdateLGDLRSIfMannuallyChangedInDeal = this
          .gDetailDS.allowUpdateLGDLRSIfMannuallyChangedInDeal
          ? 1
          : 0;
        this.gDetailDS.allowUpdateRWFIfMannuallyChangedInDeal = this.gDetailDS
          .allowUpdateRWFIfMannuallyChangedInDeal
          ? 1
          : 0;
        this.gDetailDS.isShowOtherInfoTab = this.gDetailDS.isShowOtherInfoTab
          ? 1
          : 0;
        this.gDetailDS.tolerenceForAmtCompare = this.gDetailDS
          .tolerenceForAmtCompare
          ? 1
          : 0;
        this.gDetailDS.isWriteExceptionInDB = this.gDetailDS
          .isWriteExceptionInDB
          ? 1
          : 0;
        this.gDetailDS.isWriteExceptionInFile = this.gDetailDS
          .isWriteExceptionInFile
          ? 1
          : 0;
        this.gDetailDS.allowHOInSeller = this.gDetailDS.allowHOInSeller ? 1 : 0;
        this.gDetailDS.allowBOInSeller = this.gDetailDS.allowBOInSeller ? 1 : 0;
        this.gDetailDS.authenticationType = this.gDetailDS.authenticationType
          ? 1
          : 0;
        this.gDetailDS.isApplyGreaterOpeningDateBizns = this.gDetailDS
          .isApplyGreaterOpeningDateBizns
          ? 1
          : 0;
        this.gDetailDS.isAllowDealApprovalAfterLimitExpiry = this.gDetailDS
          .isAllowDealApprovalAfterLimitExpiry
          ? 1
          : 0;
        this.sysparamUpdate();
        this.submitted = false;
        break;

      default:
        this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        this.goSelectedAction();
        break;
    }
  }

  getTenorType = (): any => {
    return [
      { id: 0, val: 'Days' },
      { id: 1, val: 'Months' },
      { id: 2, val: 'Years' }
    ];
  };
  getBasisForTransValueDate = (): any => {
    return [
      { id: 0, val: 'Business Date' },
      { id: 1, val: 'Original Opening Date' }
    ];
  };
  getbasisForDistValueDateType = (): any => {
    return [
      { id: 0, val: 'Business Date' },
      { id: 1, val: 'Original Opening Date' }
    ];
  };
  getbasisForTransAmendValueDateType = (): any => {
    return [
      { id: 0, val: 'Business Date' },
      { id: 1, val: 'Original Opening Date' }
    ];
  };
  getbasisForDistAmendValueDateType = (): any => {
    return [
      { id: 0, val: 'Business Date' },
      { id: 1, val: 'Original Opening Date' }
    ];
  };
  getdefaultVOADateForDealBasedOnType = (): any => {
    return [
      { id: 0, val: 'Business Date' },
      { id: 1, val: 'Original Opening Date' }
    ];
  };
  getdefaultVOADateForInquirryBasedOnType = (): any => {
    return [
      { id: 0, val: 'Maturity Date' },
      { id: 1, val: 'No Of Days' }
    ];
  };
  getvalidityOfApprovalDaysForDealOptionsType = (): any => {
    return [
      { id: 0, val: 'Maturity Date' },
      { id: 1, val: 'No Of Days' }
    ];
  };
  getvalidityofApprovalDaysForOpenEndedInquiriesOptionsType = (): any => {
    return [
      { id: 0, val: 'Days' },
      { id: 1, val: 'Months' },
      { id: 2, val: 'Years' }
    ];
  };
  getvalidityofApprovalDaysForOpenEndedDealsOptionsType = (): any => {
    return [
      { id: 0, val: 'Days' },
      { id: 1, val: 'Months' },
      { id: 2, val: 'Years' }
    ];
  };
  getdefaultScreenAfterLogON = (): any => {
    return [
      { id: 0, val: 'Home Page' },
      { id: 1, val: 'Notification Messages' },
      { id: 3, val: 'To Do Message' },
      { id: 4, val: 'Business Intelligence' }
    ];
  };
  // getlinesDecimalDigitsType = (): any => {
  //     return [{ id: 0, val: 'MMM-dd-yyyy' },{ id: 1, val: 'dd-MMM-yyyy' }, { id: 2, val: 'yyyy-MMM-dd' },{ id: 3, val: 'yyyy-dd-MMM' },{ id: 4, val: 'MM-dd-yyyy' },{ id: 5, val: 'dd-MM-yyyy' },{ id: 6, val: 'yyyy-MM-dd' },{ id: 7, val: 'yyyy-dd-MM' }];
  //     };
  // getdealsDecimalDigitsType = (): any => {
  //     return [{ id: 0, val: ',' }, { id: 1, val: '|' },{ id: 2, val: '/' }];
  //     };
  // getfeeBPSDecimalDigitsType = (): any => {
  //     return [
  //     { id: 0, val: '.' },{ id: 1, val: ',' },{ id: 2, val: ':' },{ id: 2, val: '_' },
  //     { id: 2, val: '*' },{ id: 2, val: '!' },{ id: 2, val: '@' },{ id: 2, val: '#' },
  //     { id: 2, val: '$' },{ id: 2, val: '%' },{ id: 2, val: '&' },{ id: 2, val: '?' }];
  //     };
  gettenorNonRiskCountryOptionsType = (): any => {
    return [
      { id: 0, val: 'Days' },
      { id: 1, val: 'Months' },
      { id: 2, val: 'Years' }
    ];
  };
  getmaxTenorOptionsType = (): any => {
    return [
      { id: 0, val: 'Days' },
      { id: 1, val: 'Months' },
      { id: 2, val: 'Years' }
    ];
  };
  getuserLanguageType = (): any => {
    return [
      { id: 0, val: 'English' },
      { id: 1, val: 'Nederlandse' },
      { id: 2, val: 'Español' },
      { id: 3, val: 'Française' },
      { id: 4, val: 'العربية' }
    ];
  };
  getshowLinesAmountInType = (): any => {
    return [
      { id: 0, val: 'System Base Currency' },
      { id: 1, val: 'Second International ' },
      { id: 2, val: 'Currency' }
    ];
  };
  getuserThemeType = (): any => {
    return [
      { id: 0, val: 'Blue' },
      { id: 1, val: 'Gray' },
      { id: 2, val: 'Green' },
      { id: 3, val: 'Orange' }
    ];
  };
  getauthenticationTypeType = (): any => {
    return [
      { id: 0, val: 'GID' },
      { id: 1, val: 'Single Sign on' },
      { id: 2, val: 'LDAP' }
    ];
  };

  checkValue(fName) {
    const var1 = this.gDetailForm.get(fName).value;
    var var2;
    switch (var1) {
      case 0: {
        var2 = 'D';
        break;
      }
      case 1: {
        var2 = 'M';
        break;
      }
      case 2: {
        var2 = 'Y';
        break;
      }
    }
    return var2;
  }

  concatenateValuedefaultDaysForLimitAutoCreation = (e): void => {
    const var1 = this.gDetailForm.get('tenor').value;
    const var2 = this.checkValue('tenorType');
    this.gDetailForm.controls['defaultDaysForLimitAutoCreation'].setValue(
      [var1 || ''] + '' + var2
    );
  };
  concatenateValuedefaultValidityofApprovalDaysForOpenEndedInquiries = (
    e
  ): void => {
    const var1 = this.gDetailForm.get(
      'validityofApprovalDaysForOpenEndedInquiries'
    ).value;
    const var2 = this.checkValue(
      'validityofApprovalDaysForOpenEndedInquiriesOptions'
    );
    this.gDetailForm.controls[
      'defaultValidityofApprovalDaysForOpenEndedInquiries'
    ].setValue([var1 || ''] + '' + var2);
  };
  concatenateValuedefaultValidityofApprovalDaysForOpenEndedDeals = (
    e
  ): void => {
    const var1 = this.gDetailForm.get('validityofApprovalDaysForOpenEndedDeals')
      .value;
    const var2 = this.checkValue(
      'validityofApprovalDaysForOpenEndedDealsOptions'
    );
    this.gDetailForm.controls[
      'defaultValidityofApprovalDaysForOpenEndedDeals'
    ].setValue([var1 || ''] + '' + var2);
  };
  concatenateValuedefaultDaysForLimitAutoCreationForNonRiskCountry = (
    e
  ): void => {
    const var1 = this.gDetailForm.get('tenorNonRiskCountry').value;
    const var2 = this.checkValue('tenorNonRiskCountryOptions');
    this.gDetailForm.controls[
      'defaultDaysForLimitAutoCreationForNonRiskCountry'
    ].setValue([var1 || ''] + '' + var2);
  };

  // getTenorCalRule = (): any => {
  //   return [{ id: 'EXC', val: 'Explicit' }, { id: 'CAL', val: 'Calendar' }];
  // };

  // getCUIdentifyBasis = (): any => {
  //   return [{ id: 0, val: 'Country' }, { id: 1, val: 'Product' }];
  // };

  //  disableTenorFields = () => {
  //   this.gDetailForm.controls['tnr_month_days'].enable();
  //   this.gDetailForm.controls['tnr_year_days'].enable();
  //   if(String(this.gDetailForm.controls['tnr_calc_rule'].value).toUpperCase() === "CAL") {
  //     this.gDetailForm.controls['tnr_month_days'].disable();
  //     this.gDetailForm.controls['tnr_year_days'].disable();
  //   }

  //  }

  // set_is_saf_enbl = (): void => {
  // ////commentRemoved
  //   this.gDetailForm.controls['saf_lmt_tnr'].enable();
  //   this.gDetailForm.controls['is_lnk_dist_saf'].enable();
  //   this.gDetailForm.controls['is_lnk_guar_saf'].enable();
  // //commentRemoved(this.gDetailForm.controls['is_saf_enbl'].value);

  //   if(this.gDetailForm.controls['is_saf_enbl'].value===false) {
  //     ////commentRemoved
  //     this.gDetailForm.controls['is_lnk_dist_saf'].setValue(false);
  //     this.gDetailForm.controls['is_lnk_guar_saf'].setValue(false);
  //     this.gDetailForm.controls['saf_lmt_tnr'].setValue(null);

  //     this.gDetailForm.controls['saf_lmt_tnr'].disable();
  //     this.gDetailForm.controls['is_lnk_dist_saf'].disable();
  //     this.gDetailForm.controls['is_lnk_guar_saf'].disable();

  //   }
  // }

  // set_is_oe_lmt_enbl = (): void => {
  //     ////commentRemoved
  //       this.gDetailForm.controls['def_oe_tnr_days'].enable();

  //       if(this.gDetailForm.controls['is_oe_lmt_enbl'].value===false) {
  //         this.gDetailForm.controls['def_oe_tnr_days'].setValue(0);
  //         this.gDetailForm.controls['def_oe_tnr_days'].disable();
  //       }
  // }

  sysparamUpdate = () => {
    ////commentRemoved
    this.store.dispatch<any>(
      this.sysparamsActions.updateSysParam(this.gDetailDS)
    );
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
    // notify('Updated successfully', 'success', 3000);
  };
}
