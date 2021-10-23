import {
  Component,
  OnInit,
  ComponentFactoryResolver,
  ViewChild
} from '@angular/core';

import { NgRedux, select } from '@angular-redux/store';

import { Router, ActivatedRoute } from '@angular/router';
import { FormBuilder, Validators } from '@angular/forms';
import { DatePipe, DecimalPipe } from '@angular/common';

import { DetailComponent } from 'app/modules/common/components/CoreScripts/detail.component';
import { CommonActions } from 'app/appstore/common/common.actions';
import { DialogService } from 'app/modules/common/services/dialog.service';
import { SubtabActions } from 'app/appstore/subtab/subtab.actions';
import { ComponentItem } from 'app/modules/common/components/Host/component-host-item';
import { CurrencyLookupComponent } from 'app/modules/setup/components/currency/currency-lookup/currency-lookup.component';
import { CounterpartyLookupComponent } from 'app/modules/setup/components/counterparty/counterparty-lookup/counterparty-lookup.component';
import { TaskConstant } from 'app/modules/common/enums-constants/task-const.const';
import { CurrencyDirectiveFunctions } from 'app/modules/common/directives/currency-directive-functions';

import { AgreementDetail } from '../agreementLimitDetail';
import { DxDataGridComponent } from 'devextreme-angular';
import { AccordianItemComponent } from 'app/modules/common/components/accordian-item/accordian-item.component';

@Component({
  selector: 'corr-agreement-limit-detail',
  templateUrl: './agreement-limit-detail.component.html',
  styleUrls: ['./agreement-limit-detail.component.scss'],
  providers: [DatePipe]
})
export class AgreementLimitDetailComponent
  extends DetailComponent<AgreementDetail>
  implements OnInit {
  @select(['sysParams', 'sysParamsDetailData']) sysParams$;

  directiveValues: any;
  agreementLimitVlauesChange: any = {};

  customValidation: boolean;

  sysBaseCurrencySys: any;
  sysBaseCurrencyCode: any;
  sysBaseCurrencyRate: any;
  // work for accordian
  selectindex = '0'; //accordian variable
  isShowAccordianItem: boolean = false;
  isHidden = true; // accordian variable
  isExpand = false; // accordian variable
  isMultiple = false; // accordian variable
  isCollapsible = false; // accordian variable
  boolOffice = false; // accordian variable
  showAccordian = false; // accordian variable
  // work for accordian
  @select(['common', 'isNewRecord']) isNewRecord$;
  @ViewChild(DxDataGridComponent) dataGrid: DxDataGridComponent;
  // work for accordian

  minDate = new Date();

  agreementPriorityList: any;
  agreementPriorityNoList: any;
  dealUpTenorTypeList: any;
  feeBasisList: any;
  dealsinAgreementList: any;

  lookupControlsMAp = {};

  ccyTargetControls;
  ccyTargetFields;

  minExposureCcyTargetControls;
  minExposureCcyTargetFields;

  brokerCounterPartyTargetControls;
  brokerCounterPartyTargetFields;

  ErrorForCreationDateValidation = {
    isError: false,
    message: ''
  };

  ErrorForReviewDateValidation = {
    isError: false,
    message: ''
  };

  ErrorFoExpiryDateValidation = {
    isError: false,
    message: ''
  };

  ErrorForEffectiveDateValidation = {
    isError: false,
    message: ''
  };

  ErrorForinvstBankShareTotalCalc = {
    isError: false,
    message: ''
  };

  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public route: ActivatedRoute,
    public dialogService: DialogService,
    private formBuilder: FormBuilder,
    public subtabActions: SubtabActions,
    private datePipe: DatePipe,
    private currencyDirectiveFunctions: CurrencyDirectiveFunctions,
    private decimalPipe: DecimalPipe
  ) {
    super(store, commonActions, componentFactoryResolver, router, route);
    this.gObjName = 'agreementlimit';
    //work for accordian
    this.isNewRecord$.subscribe(data => {
      if (data) {
        this.hideAccordians();
        this.createBubbleBar();
      } else {
        this.showAccordians();
      }
    });
  }
  //work for accordian
  accordiansCreateNew() {
    setTimeout(() => {
      console.log(this.accordians, 'this.accordians');
      this.store.dispatch(
        this.commonActions.setInputData('accordianItemObj', this.accordians)
      );

      this.accordianCreateNew(
        new Object() as AccordianItemComponent,
        'createNew',
        '1'
      );
      // this.accordianClick(this.accordians.first,'createNew')
      // this.accordianCreateNew(new Object() as AccordianItemComponent,'resetAccordianCards',"1")
    }, 100);
  }
  //work for accordian
  ngAfterViewInit(): void {
    // debugger;
    //work for accordian

    this.createBubbleBar();
  }

  ngOnInit() {
    this.directiveValues = [
      'agreementAmount',
      'agreementAmountCV',
      'agreementCcyRate',
      'minExposureAmt',
      'minExposureCcyRate',
      'minExposureAmtCV',
      'globalInternalAmount',
      'globalInternalAmountCV',
      'invstrShare',
      'bankSharePcnt',
      'appFeeBPS'
    ];
    this.gDetailDS = new Object() as AgreementDetail;
    this.initializeDataSet();
    this.getDetail();

    this.agreementPriorityList = this.getagreementPriorityList();
    this.agreementPriorityNoList = this.getagreementPriorityNoList();
    this.dealUpTenorTypeList = this.getdealUpTenorTypeList();
    this.feeBasisList = this.getfeeBasisList();
    this.dealsinAgreementList = this.getdealsinAgreementList();

    this.minExposureCcyTargetControls =
      'minExposureCcy, minExposureCcyCode, minExposureCcyRate';
    this.minExposureCcyTargetFields = 'sysSeq, ccyCode, avgRate';
    this.lookupControlsMAp['minExpCcy'] = [
      this.minExposureCcyTargetControls,
      this.minExposureCcyTargetFields
    ];

    this.ccyTargetControls = 'agreementCcy, agreementCcyCode, agreementCcyRate';
    this.ccyTargetFields = 'sysSeq, ccyCode, avgRate';
    this.lookupControlsMAp['ccy'] = [
      this.ccyTargetControls,
      this.ccyTargetFields
    ];

    this.brokerCounterPartyTargetControls = 'brockBank, brockCode';
    this.brokerCounterPartyTargetFields = 'sysSeq, cbname';
    this.lookupControlsMAp['counterParty'] = [
      this.brokerCounterPartyTargetControls,
      this.brokerCounterPartyTargetFields
    ];

    this.lookupComponents = [
      new ComponentItem('ccy', CurrencyLookupComponent, {
        lookupUrl: '/currency',
        targetControls: this.ccyTargetControls,
        targetFields: this.ccyTargetFields
      }),
      new ComponentItem('minExpCcy', CurrencyLookupComponent, {
        lookupUrl: '/currency',
        targetControls: this.minExposureCcyTargetControls,
        targetFields: this.minExposureCcyTargetFields
      }),
      new ComponentItem('counterParty', CounterpartyLookupComponent, {
        lookupUrl: '/counterparty',
        targetControls: this.brokerCounterPartyTargetControls,
        targetFields: this.brokerCounterPartyTargetFields
      })
    ];

    this.sysParams$.subscribe(data => {
      this.sysBaseCurrencySys = data.sbc;
      this.sysBaseCurrencyCode = data.sbcCode;
      this.sysBaseCurrencyRate = this.currencyDirectiveFunctions.localizeAmount(
        data.avgRate,
        2
      );
    });
  }

  initializeDataSet = () => {
    this.gDetailForm = this.formBuilder.group({
      sysSeq: [this.gDetailDS.sysSeq || 0],
      agreementCode: [
        this.gDetailDS.agreementCode || '',
        [Validators.required, Validators.max(16)]
      ],
      agreementName: [this.gDetailDS.agreementName || ''],
      status: [this.gDetailDS.status || ''],
      statusDescr: [this.gDetailDS.statusDescr || ''],
      versionNo: [this.gDetailDS.versionNo || ''],
      prodType: [this.gDetailDS.prodType || 1],
      prodTypeName: ['Contingent Risk Agreement'],
      createDate: [
        (this.gDetailDS.createDate = this.datePipe.transform(
          this.gDetailDS.createDate,
          'yyyy-MM-dd'
        )) || this.datePipe.transform(this.minDate, 'yyyy-MM-dd'),
        Validators.required
      ],
      effectiveDate: [
        (this.gDetailDS.effectiveDate = this.datePipe.transform(
          this.gDetailDS.effectiveDate,
          'yyyy-MM-dd'
        )) || '',
        Validators.required
      ],
      agreementPriority: [this.gDetailDS.agreementPriority || 1],
      agreementCcy: [this.gDetailDS.agreementCcy || '', Validators.required],
      agreementCcyCode: [
        this.gDetailDS.agreementCcyCode || '',
        Validators.required
      ],
      agreementAmount: [
        this.currencyDirectiveFunctions.localizeAmount(
          this.gDetailDS.agreementAmount,
          2
        ) || '',
        Validators.required
      ],
      agreementAmountCV: [
        this.currencyDirectiveFunctions.localizeAmount(
          this.gDetailDS.agreementAmountCV,
          2
        ) || ''
      ],
      globalInternalAmount: [
        this.currencyDirectiveFunctions.localizeAmount(
          this.gDetailDS.globalInternalAmount,
          2
        ) || '',
        Validators.required
      ],
      globalInternalAmountCV: [
        this.currencyDirectiveFunctions.localizeAmount(
          this.gDetailDS.globalInternalAmountCV,
          2
        ) || ''
      ],
      reviewDate: [
        (this.gDetailDS.reviewDate = this.datePipe.transform(
          this.gDetailDS.reviewDate,
          'yyyy-MM-dd'
        )) || '',
        Validators.required
      ],
      agreementPriorityNo: [this.gDetailDS.agreementPriorityNo || 5],
      agreementCcyRate: [
        this.currencyDirectiveFunctions.localizeAmount(
          this.gDetailDS.agreementCcyRate,
          2
        ) || ''
      ],
      dealUpTenor: [this.gDetailDS.dealUpTenor || 1057],
      dealUpTenorType: [this.gDetailDS.dealUpTenorType || 'Months'],
      minExposureAmt: [
        this.currencyDirectiveFunctions.localizeAmount(
          this.gDetailDS.minExposureAmt,
          2
        ) || '',
        Validators.required
      ],
      minExposureCcy: [this.gDetailDS.minExposureCcy || ''],
      minExposureCcyCode: [
        this.gDetailDS.minExposureCcyCode || '',
        Validators.required
      ],
      minExposureCcyRate: [
        this.currencyDirectiveFunctions.localizeAmount(
          this.gDetailDS.minExposureCcyRate,
          2
        ) || ''
      ],
      minExposureAmtCV: [
        this.currencyDirectiveFunctions.localizeAmount(
          this.gDetailDS.minExposureAmtCV,
          2
        ) || ''
      ],
      bankSharePcnt: [this.gDetailDS.bankSharePcnt || ''],
      feeBasis: [this.gDetailDS.feeBasis || ''],

      expiryDate: [
        (this.gDetailDS.expiryDate = this.datePipe.transform(
          this.gDetailDS.expiryDate,
          'yyyy-MM-dd'
        )) || '',
        Validators.required
      ],

      brockBank: [this.gDetailDS.brockBank || ''],
      brockLocation: [this.gDetailDS.brockLocation || ''],
      brockEmail: [this.gDetailDS.brockEmail || ''],
      brockAddrss: [this.gDetailDS.brockAddrss || ''],
      brockPhone: [this.gDetailDS.brockPhone || ''],

      invstrShare: [this.gDetailDS.invstrShare || '', Validators.required],
      appFeeBPS: [this.gDetailDS.appFeeBPS || '', Validators.required],
      brockCode: [this.gDetailDS.brockCode || ''],

      notifyInvestorNoOfDays: [this.gDetailDS.notifyInvestorNoOfDays || ''],
      genNoteAfterNoOfDays: [this.gDetailDS.genNoteAfterNoOfDays || ''],

      adminComments: [this.gDetailDS.adminComments || ''],
      genRestrictions: [this.gDetailDS.genRestrictions || ''],
      excepRestrictions: [this.gDetailDS.excepRestrictions || ''],

      brockComments: [this.gDetailDS.brockComments || ''],
      dealAgreement: [this.gDetailDS.dealAgreement || '']
    });
  };

  create = () => {
    this.customValidation = false;
    this.customvalidityCheckinit();
    this.store.dispatch<any>(this.commonActions.isNewRecord(true));
    this.gDetailDS = new Object() as AgreementDetail;
    this.initializeDataSet();
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
    this.sysParams$.subscribe(data => {
      this.sysBaseCurrencySys = data.sbc;
      this.sysBaseCurrencyCode = data.sbcCode;
      this.sysBaseCurrencyRate = data.avgRate;

      this.gDetailForm.controls['agreementCcy'].setValue(data.sbc);
      this.gDetailForm.controls['agreementCcyCode'].setValue(data.sbcCode);
      this.gDetailForm.controls['agreementCcyRate'].setValue(data.avgRate);

      this.gDetailForm.controls['minExposureCcy'].setValue(data.sbc);
      this.gDetailForm.controls['minExposureCcyCode'].setValue(data.sbcCode);
      this.gDetailForm.controls['minExposureCcyRate'].setValue(data.avgRate);
    });
    this.gDetailForm.controls['dealAgreement'].setValue(1);
    this.gDetailForm.controls['feeBasis'].setValue(1);
  };

  getagreementPriorityList = (): any => {
    return [
      { id: 1, val: 'High' },
      { id: 2, val: 'Medium' },
      { id: 3, val: 'Low' }
    ];
  };

  getagreementPriorityNoList = (): any => {
    return [
      { id: 1, val: '1' },
      { id: 2, val: '2' },
      { id: 3, val: '3' },
      { id: 4, val: '4' },
      { id: 5, val: '5' }
    ];
  };

  ShowLookupccy = (lookupId: string) => {
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.gDetailForm.controls['agreementCcyCode'].value
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(
      lookupId,
      this.store.getState().common.csLookupObject.lookupArgs
    );
  };

  showAutolookupCcy = (lookupId: string, e) => {
    this.store.getState().common.csAutoLookupParams.lookupArgs = {
      lookupUrl: lookupId
    };
    this.getlookupData(
      this.store.getState().common.csAutoLookupParams.lookupArgs,
      e
    );
  };

  reviewDateValidation = () => {
    if (this.gDetailForm.controls['reviewDate'].value !== '') {
      let isError2 = false;

      if (this.gDetailForm.controls['createDate'].value !== '') {
        if (
          this.gDetailForm.controls['reviewDate'].value <=
          this.gDetailForm.controls['createDate'].value
        ) {
          isError2 = true;
        }
      }

      if (this.gDetailForm.controls['expiryDate'].value !== '') {
        if (
          this.gDetailForm.controls['reviewDate'].value >
          this.gDetailForm.controls['expiryDate'].value
        ) {
          isError2 = true;
        }
      }

      if (isError2 == true) {
        this.ErrorForReviewDateValidation = {
          isError: true,
          message:
            'Review Date must be greater than Created Date of the Agreement and less than Expiry Date'
        };
      } else {
        this.ErrorForReviewDateValidation = {
          isError: false,
          message: ''
        };
      }
    }
  };

  expiryDateValidation = () => {
    if (this.gDetailForm.controls['expiryDate'].value !== '') {
      let isError3 = false;

      if (this.gDetailForm.controls['createDate'].value !== '') {
        if (
          this.gDetailForm.controls['expiryDate'].value <=
          this.gDetailForm.controls['createDate'].value
        ) {
          isError3 = true;
        }
      }

      if (this.gDetailForm.controls['reviewDate'].value !== '') {
        if (
          this.gDetailForm.controls['expiryDate'].value <=
          this.gDetailForm.controls['reviewDate'].value
        ) {
          isError3 = true;
        }
      }

      if (this.gDetailForm.controls['effectiveDate'].value !== '') {
        if (
          this.gDetailForm.controls['expiryDate'].value <
          this.gDetailForm.controls['effectiveDate'].value
        ) {
          isError3 = true;
        }
      }

      if (isError3 == true) {
        this.ErrorFoExpiryDateValidation = {
          isError: true,
          message:
            'Expiry Date must be greater than Review Date of the Agreement and Effective Date'
        };
      } else {
        this.ErrorFoExpiryDateValidation = {
          isError: false,
          message: ''
        };
      }
    }
  };

  effectiveDateValidation = () => {
    if (this.gDetailForm.controls['effectiveDate'].value !== '') {
      let isError4 = false;

      if (this.gDetailForm.controls['createDate'].value !== '') {
        if (
          this.gDetailForm.controls['effectiveDate'].value <
          this.gDetailForm.controls['createDate'].value
        ) {
          isError4 = true;
        }
      }

      if (this.gDetailForm.controls['expiryDate'].value !== '') {
        if (
          this.gDetailForm.controls['effectiveDate'].value >
          this.gDetailForm.controls['expiryDate'].value
        ) {
          isError4 = true;
        }
      }

      if (isError4 == true) {
        this.ErrorForEffectiveDateValidation = {
          isError: true,
          message:
            'Effective Date must be greater or equal to Creation Date and less than or equal to Expiry Date of the Agreement'
        };
      } else {
        this.ErrorForEffectiveDateValidation = {
          isError: false,
          message: ''
        };
      }
    }
  };

  createDateValidation() {
    if (this.gDetailForm.controls['createDate'].value !== '') {
      let isError5 = false;

      if (this.gDetailForm.controls['createDate'].value !== '') {
        if (
          this.gDetailForm.controls['createDate'].value <
          this.datePipe.transform(this.minDate, 'yyyy-MM-dd')
        ) {
          isError5 = true;
        }
      }

      if (isError5 == true) {
        this.ErrorForCreationDateValidation = {
          isError: true,
          message:
            'Creation Date must be greater or equal to current Business Date '
        };
      } else {
        this.ErrorForCreationDateValidation = {
          isError: false,
          message: ''
        };
      }
    }
  }

  AgreementCVcalc() {
    this.gDetailForm.controls['agreementAmountCV'].setValue(
      this.currencyDirectiveFunctions.localizeAmount(
        this.currencyDirectiveFunctions.convertToSimpleValue(
          this.gDetailForm.controls['agreementAmount'].value
        ) / this.gDetailForm.controls['agreementCcyRate'].value,
        2
      )
    );
  }

  internalAgreementCVcalc() {
    this.gDetailForm.controls['globalInternalAmountCV'].setValue(
      this.currencyDirectiveFunctions.localizeAmount(
        this.currencyDirectiveFunctions.convertToSimpleValue(
          this.gDetailForm.controls['globalInternalAmount'].value
        ) / this.gDetailForm.controls['agreementCcyRate'].value,
        2
      )
    );
  }

  getdealUpTenorTypeList = (): any => {
    return [
      { id: 'Days', val: 'Days' },
      { id: 'Months', val: 'Months' },
      { id: 'Years', val: 'Years' }
    ];
  };

  agreementccyBydefault = () => {
    ////commentRemoved
    this.gDetailForm.controls['minExposureCcy'].setValue(
      this.gDetailForm.controls['agreementCcy'].value
    );
    this.gDetailForm.controls['minExposureCcyCode'].setValue(
      this.gDetailForm.controls['agreementCcyCode'].value
    );
    this.gDetailForm.controls['minExposureCcyRate'].setValue(
      this.gDetailForm.controls['agreementCcyRate'].value
    );
  };

  ShowLookupminExposureCcy = (lookupId: string) => {
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.gDetailForm.controls['minExposureCcyCode'].value
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(
      lookupId,
      this.store.getState().common.csLookupObject.lookupArgs
    );
  };

  ShowLookupCounterParty = (lookupId: string) => {
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.gDetailForm.controls['brockCode'].value
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(
      lookupId,
      this.store.getState().common.csLookupObject.lookupArgs
    );
  };

  minExposureAmtCVcalc() {
    this.gDetailForm.controls['minExposureAmtCV'].setValue(
      this.currencyDirectiveFunctions.localizeAmount(
        this.gDetailForm.controls['minExposureAmt'].value /
          this.gDetailForm.controls['minExposureCcyRate'].value,
        2
      )
    );
  }

  invstBankShareTotalCalc() {
    this.ErrorForinvstBankShareTotalCalc = {
      isError: false,
      message: ''
    };
    if (
      this.gDetailForm.controls['invstrShare'].value +
        this.gDetailForm.controls['bankSharePcnt'].value >
      100
    ) {
      this.ErrorForinvstBankShareTotalCalc = {
        isError: true,
        message:
          'Sum of Investor Share % and Bank Share % should be less than or equal to 100'
      };
    }
  }

  getfeeBasisList = (): any => {
    return [
      { id: 1, val: 'Fee Sharing' },
      {
        id: 2,
        val:
          'Exposure Amount (of Distribution in case of contingent and Exposure of Transaction in case of syndicated loan)Exposure Amount (of Distribution in case of contingent and Exposure of Transaction in case of syndicated loan)Exposure Amount (of Distribution in case of contingent and Exposure of Transaction in case of syndicated loan)Exposure Amount (of Distribution in case of contingent and Exposure of Transaction in case of syndicated loan)Exposure Amount (of Distribution in case of contingent and Exposure of Transaction in case of syndicated loan)'
      }
      //  ,
      // { id: 3, val: 'Percentage of Actual Available Limits ' },
      // { id: 4, val: 'Percentage of Outstanding (Utilized Amount)' }
    ];
  };

  getdealsinAgreementList = (): any => {
    return [
      { id: 1, val: 'Constant' },
      { id: 2, val: 'Random' }
    ];
  };

  onSubmit(e) {
    let values = [
      'agreementAmount',
      'agreementAmountCV',
      'agreementCcyRate',
      'minExposureAmt',
      'minExposureCcyRate',
      'minExposureAmtCV',
      'globalInternalAmount',
      'globalInternalAmountCV',
      'invstrShare',
      'bankSharePcnt',
      'appFeeBPS'
    ];

    values.forEach(element => {
      this.currencyDirectiveFunctions.savePreviousValues(
        element,
        this.agreementLimitVlauesChange,
        this.gDetailForm
      );
    });

    this.store.dispatch<any>(this.commonActions.errormsg(null));

    this.validityCheck();

    if (e !== undefined && e === 'save') {
      this.submitted = true;
      if (this.gDetailForm.invalid) {
        this.resetValues();

        return;
      }
      if (this.customValidation === true) {
        this.resetValues();

        return;
      }

      this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
      this.gDetailDS = this.gDetailForm.value;

      //work for accordian
      this.showAccordians();
      this.save();

      this.submitted = false;

      this.resetValues();

      return;
    }

    //commentRemoved(this.gActionSelected);
    switch (this.gActionSelected) {
      case this.corrLocalize(TaskConstant.SAVE):
        this.submitted = true;
        if (this.gDetailForm.invalid) {
          this.resetValues();

          return;
        }
        if (this.customValidation === true) {
          this.resetValues();

          return;
        }
        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        this.gDetailDS = this.gDetailForm.value;

        //work for accordian
        this.showAccordians();
        this.save();
        this.submitted = false;

        break;
      case this.corrLocalize(TaskConstant.CREATENEW):
        this.selectindex = '0';
        this.hideAccordians();
        ////commentRemoved>> In create');
        this.create();
        this.accordiansCreateNew();
        this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        break;

      case this.corrLocalize(TaskConstant.REFRESH):
        this.submitted = false;
        if (this.gDetailForm.invalid) {
          this.resetValues();

          return;
        }
        if (this.customValidation === true) {
          this.resetValues();

          return;
        }
        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        this.gDetailDS = this.gDetailForm.value;
        this.getDetail();

        this.submitted = false;

        break;

      case this.corrLocalize(TaskConstant.UPDATE):
        this.submitted = true;
        if (this.gDetailForm.invalid) {
          this.resetValues();

          return;
        }

        if (this.customValidation === true) {
          this.resetValues();

          return;
        }
        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        this.gDetailDS = this.gDetailForm.value;
        this.update();
        this.submitted = false;
        //this.collapseAccordion();
        break;

      default:
        this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        this.resetValues();

        this.goSelectedAction();
        break;
    }
    this.resetValues();
  }

  //work for accordian
  hideAccordians() {
    if (this.dataGrid && this.dataGrid.instance) {
      this.dataGrid.instance.refresh();
    }
    // this.hideExposureAccordionBasedOnStatus = true;
    this.isShowAccordianItem = true;
  }
  //work for accordian
  showAccordians() {
    if (this.dataGrid && this.dataGrid.instance) {
      this.dataGrid.instance.refresh();
    }
    // this.hideExposureAccordionBasedOnStatus = false;
    this.isShowAccordianItem = false;

    this.selectindex = '0';
  }
  validityCheck() {
    if (
      this.ErrorForCreationDateValidation.isError === true ||
      this.ErrorForReviewDateValidation.isError === true ||
      this.ErrorFoExpiryDateValidation.isError === true ||
      this.ErrorForEffectiveDateValidation.isError === true ||
      this.ErrorForinvstBankShareTotalCalc.isError === true
    ) {
      // //commentRemoved(
      //   this.ErrorForCreationDateValidation.isError,

      //   this.ErrorForReviewDateValidation.isError,

      //   this.ErrorFoExpiryDateValidation.isError,

      //   this.ErrorForEffectiveDateValidation.isError,

      //   this.ErrorForinvstBankShareTotalCalc.isError
      // );

      this.customValidation = true;
    } else {
      this.customValidation = false;
    }
  }

  customvalidityCheckinit() {
    this.ErrorForCreationDateValidation = {
      isError: false,
      message: ''
    };

    this.ErrorForReviewDateValidation = {
      isError: false,
      message: ''
    };

    this.ErrorFoExpiryDateValidation = {
      isError: false,
      message: ''
    };
    this.ErrorForEffectiveDateValidation = {
      isError: false,
      message: ''
    };

    this.ErrorForinvstBankShareTotalCalc = {
      isError: false,
      message: ''
    };
  }

  cancel = () => {
    this.submitted = false;
    this.customvalidityCheckinit();
    this.store.dispatch<any>(this.commonActions.errormsg(null));
    if (this.gIsNew) {
      this.store.dispatch<any>(this.commonActions.isNewRecord(false));
      // this.gIsNew = false;

      const firstSysSeq = this.getFirstSysSeq();

      if (firstSysSeq === 0) {
        this.store.dispatch<any>(this.commonActions.isNewRecord(true));
        this.showGrid();
        this.store.dispatch<any>(this.commonActions.isNewRecord(false));
      } else {
        this.store.dispatch<any>(
          this.commonActions.setInputData('sysSeq', firstSysSeq)
        );
        this.getDetail();
      }
    }
    //work for accordian
    this.showAccordians();
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  };
  resetValues() {
    this.currencyDirectiveFunctions.resetTheValues(
      this.agreementLimitVlauesChange,
      this.gDetailForm
    );
  }
}
