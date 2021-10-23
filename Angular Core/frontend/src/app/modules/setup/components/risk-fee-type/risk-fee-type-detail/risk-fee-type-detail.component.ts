import {
  Component,
  OnInit,
  OnDestroy,
  ViewChild,
  ComponentFactoryResolver
} from '@angular/core';

import { NgRedux, select } from '@angular-redux/store';

import { Router, ActivatedRoute } from '@angular/router';
import { Validators, FormControl, FormBuilder } from '@angular/forms';
import { DecimalPipe } from '@angular/common';

import { DxDataGridComponent } from 'devextreme-angular';

import { TaskConstant } from 'app/modules/common/enums-constants/task-const.const';
import { regExpressions } from 'app/modules/common/enums-constants/regular-expression.const';

import { RiskFeeType } from '../risk-fee-type';
import { CurrencyLookupComponent } from '../../currency/currency-lookup/currency-lookup.component';
import { CurrencyDirectiveFunctions } from '../../../../common/directives/currency-directive-functions';
import { DialogService } from '../../../../common/services/dialog.service';
import { CommonActions } from '../../../../../appstore/common/common.actions';
import { DetailComponent } from '../../../../common/components/CoreScripts/detail.component';
import { ComponentItem } from '../../../../common/components/Host/component-host-item';

@Component({
  selector: 'corr-risk-fee-type-detail',
  templateUrl: './risk-fee-type-detail-rx.component.html',
  styleUrls: ['./risk-fee-type-detail.component.scss'],
  providers: [DecimalPipe]
})
export class RiskFeeTypeDetailComponent extends DetailComponent<RiskFeeType>
  implements OnInit, OnDestroy {
  @select(['sysParams', 'sysParamsDetailData']) sysParams$;
  @ViewChild('dxDGCU') dataGridCU: DxDataGridComponent;

  ModeId: number;
  IncmId: number;

  id: number;
  selectedValue: number;
  feeValues: any = {};
  feecategoryList: any;
  feeCodeList: any;
  invoiceFeeUponList: any;
  incomeBookinList: any;
  invoicingPeriodList: any;
  ApplyFeeOfList: any;
  FeePayableByList: any;
  feeApplicableAtList: any;

  ccyTargetControls: any;
  ccyTargetFields: any;

  objName: string;
  objLookupName: string;
  textModeValue = 'ALPHA';

  keys: any = [];

  /**The constructor is feature of Typescript class, which is called when class is instantiated. 
*Constructor is used to create new instance of a class. It can’t be used to decide 
*when Angular has finished the initialization of component. In Angular, constructor can be 
*used to initialize the fields and angular DI [Dependency Injection] looks for 
*constructor parameters to find providers and resolve dependencies and passes them as 
*constructor arguments.
* @param {store} store store holds the whole state tree of your application. 
* The only way to change the state inside it is to dispatch an action on it.
 * It's what you'll inject into your Angular application as a service

* @param {commonActions} commonActions are payloads of information that send data from your application to your store against any actions. 
* They are the only source to cache data / fetch in store. 

* @param {componentFactoryResolver} componentFactoryResolver simple registry that maps Components to generated
* ComponentFactory classes that can be used to create instances of components.

* @param {router} router is an optional service that presents a particular component view
* for a given URL. It is not part of the Angular core. It is in its own library package, 
* @angular/router

* @param {activatedRoute} activatedRoute carries the information about a route linked to a component 
* loaded into the Angular app template.

*@param {DialogService}The DialogService is an Angular service that provides API calls 
*which are used to create Dialog instances dynamically.
*This means that the service helps create Dialog instances from TypeScript based on user 
*interactions and without the need to define the component in a template.
*
*@param {FormBuilder} Creates an AbstractControl from a user-specified configuration.
*The FormBuilder provides syntactic sugar that shortens creating instances of a FormControl, FormGroup, or FormArray. 
*It reduces the amount of boilerplate needed to build complex forms.
*
  Super
 * @param {store}
 * @param {commonActions} 
 * @param {activatedRoute} 
 * @param {router} 
 * @param {route} 
 */

  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public route: ActivatedRoute,
    public dialogService: DialogService,
    private formBuilder: FormBuilder,
    private decimalPipe: DecimalPipe,
    private currencyDirectiveFunctions: CurrencyDirectiveFunctions
  ) {
    super(store, commonActions, componentFactoryResolver, router, route);

    this.objName = 'RiskFeeType';
  }

  /**The ngOnInit function is one of an Angular component's life-cycle methods.
   * Life cycle methods (or hooks) in Angular components allow you to run a piece of code at
   * different stages of the life of a component.
   * The ngOnInit method is called shortly after the component is created.
   * This method cantains some specific code of RiskFeeType-detail-component like initialize default variables,
   * lookup components, initialize reactive form dataset or fill detail etc.
   */

  ngOnInit() {
    // this.sysParams$.subscribe(data => {
    //   //  //commentRemoved(data);
    //   //    //commentRemoved( data.currencyModel.avgRate);
    //   ////commentRemoved(data.avgRate);
    //   this.calcCurncy = data.avgRate + ' ' + data.sbcCode;
    //   this.calcCurncy1 = data.sbcCode;
    // });
    this.gDetailDS = {};
    this.ccyTargetControls = 'ccySysSeq ,ccyCode,ccyName,status';
    this.ccyTargetFields = 'sysSeq, ccyCode, ccyName, status';

    this.lookupComponents = [
      new ComponentItem('ccyLookup', CurrencyLookupComponent, {
        lookupUrl: '/currency',
        targetControls: this.ccyTargetControls,
        targetFields: this.ccyTargetFields
      })
    ];
    this.getDetail();
    this.initializeDataSet();

    this.feecategoryList = this.getfeecategoryList();
    this.feeCodeList = this.getfeeCodeList();
    this.invoiceFeeUponList = this.getinvoiceFeeUponList();
    this.incomeBookinList = this.getincomeBookinList();
    this.invoicingPeriodList = this.getinvoicingPeriodList(
      this.ModeId,
      this.IncmId
    );
    this.ApplyFeeOfList = this.getApplyFeeOfList();
    this.FeePayableByList = this.getFeePayableByList();
    this.feeApplicableAtList = this.getfeeApplicableAtList();

    // this.getDetail();
    // this.initializeDataSet();

    // this.gDetailDS.isAllInTypeFee = 0;
    // this.gDetailDS.isInterestFee = 0;
    // this.gDetailDS.isApplyBPSSpread = 0;
    // this.gDetailDS.isAllowSharing = 0;
    // this.gDetailDS.isFeeStartB4DealDate = 0;
  }

  /* Hadi Test
   */
  // test(){
  //   //commentRemoved("test")
  //   document.querySelector("#minBps")["value"] = "111111";
  // }
  /*
   * --- END ---
   */

  /**
   * In initializeDataSet() method user can create detail form using FormBuilder and construct a new FormGroup
   * instance. gDetailForm is a gernalized dataForm of RiskFeeType object detail component. The FormBuilder provides
   * syntactic sugar that shortens creating instances of a FormControl, FormGroup, or FormArray. It reduces the
   * amount of boilerplate needed to build complex forms
   */

  initializeDataSet = () => {
    ////commentRemoved
    this.gDetailForm = this.formBuilder.group({
      sysSeq: [this.gDetailDS.sysSeq || ''],
      riskFeeTypeCode: [
        this.gDetailDS.riskFeeTypeCode || '',
        [
          Validators.required,
          Validators.maxLength(16),
          Validators.pattern(regExpressions.alphaPattern)
        ]
      ],
      riskFeeTypeName: [
        this.gDetailDS.riskFeeTypeName || '',
        [Validators.required, Validators.maxLength(35)]
      ],

      interfaceCode: [
        this.gDetailDS.interfaceCode || '',
        [
          Validators.maxLength(50),
          Validators.pattern(this.regExpressions.AlpNumMand)
        ]
      ],

      status: [this.gDetailDS.status || ''],
      statusDescr: [this.gDetailDS.statusDescr || ''],
      // statusDescr: new FormControl({
      //   value: this.gDetailDS.statusDescr || '',
      //   disabled: true
      // }),
      versionNo: [this.gDetailDS.versionNo || ''],
      isMandatory: [this.gDetailDS.isMandatory || ''],
      isInterestFee: [this.gDetailDS.isInterestFee || 0],
      isAllInTypeFee: [this.gDetailDS.isAllInTypeFee || 0],
      risktype: [this.gDetailDS.risktype || 1, Validators.required],
      feeCode: [this.gDetailDS.feeCode || 1],
      isApplyBPSSpread: [this.gDetailDS.isApplyBPSSpread || 0],
      minBps: [
        (this.gDetailDS.minBps =
          this.currencyDirectiveFunctions.localizeAmount(
            this.gDetailDS.minBps,
            5
          ) || '0'),
        Validators.required
      ],

      maxBps: [
        (this.gDetailDS.maxBps =
          this.currencyDirectiveFunctions.localizeAmount(
            this.gDetailDS.maxBps,
            5
          ) || '0')
      ],
      aimAchieveBps: [
        (this.gDetailDS.aimAchieveBps =
          this.currencyDirectiveFunctions.localizeAmount(
            this.gDetailDS.aimAchieveBps,
            5
          ) || '0')
      ],
      minDolarAmount: [
        (this.gDetailDS.minDolarAmount =
          this.currencyDirectiveFunctions.localizeAmount(
            this.gDetailDS.minDolarAmount,
            5
          ) || '0')
      ],
      maxFeeAmount: [
        (this.gDetailDS.maxFeeAmount =
          this.currencyDirectiveFunctions.localizeAmount(
            this.gDetailDS.maxFeeAmount,
            5
          ) || '0')
      ],
      aimAchieveAmount: [
        (this.gDetailDS.aimAchieveAmount =
          this.currencyDirectiveFunctions.localizeAmount(
            this.gDetailDS.aimAchieveAmount,
            5
          ) || '0')
      ],
      invoiceFeeUpon: [this.gDetailDS.invoiceFeeUpon || 1, Validators.required],
      incomeBookin: [this.gDetailDS.incomeBookin || 1, Validators.required],
      invoicingPeriod: [this.gDetailDS.invoicingPeriod || 7],
      applyFeeOf: [this.gDetailDS.applyFeeOf || 1, Validators.required],
      feePayableBy: [this.gDetailDS.feePayableBy || 1, Validators.required],
      feeApplicableAt: [this.gDetailDS.feeApplicableAt || 1],
      isAllowSharing: [this.gDetailDS.isAllowSharing || 0],
      isFeeStartB4DealDate: [this.gDetailDS.isFeeStartB4DealDate || 1],
      ccySysSeq: [this.gDetailDS.ccySysSeq || ''],
      ccyCode: [this.gDetailDS.ccyCode || '', Validators.required]
    });

    this.ModeId = 1;
    this.IncmId = 1;
  };

  /**A create function is executed When perform create new action.
   * this function provide us to create the new record and initialized the dataset
   * with its default value based on privilege.
   */

  create = () => {
    this.store.dispatch<any>(this.commonActions.isNewRecord(true));
    // this.gIsNew = true;
    this.gDetailDS = new Object() as RiskFeeType;

    this.sysParams$.subscribe(data => {
      //commentRemoved(data);
      this.gDetailDS.ccySysSeq = data.sbc;
      this.gDetailDS.ccyCode = data.sbcCode;
    });

    this.initializeDataSet();

    // this.gDetailDS.rateUnit = 1;
  };

  /**A onSubmit function that is executed After form submit event is occured.
   * check if the data is valid and perfomes desired event
   * @param {e}
   */

  onSubmit(e) {
    ////commentRemoved(this.gDetailForm.controls['avgRate'].value);

    // let prevValue = this.gDetailForm.controls['rateUnit'].value
    // let test = this.commonActions.convertToSimpleValue(prevValue)
    // this.gDetailForm.controls['rateUnit'].setValue(test);
    // this.gDetailForm.controls['rateUnit'].setValue(prevValue);
    // this.test('avgRate')
    // this.test('sysSeq')
    //While working on this directive you you have to change the Intialize Data Set also it is maked with the chnage please refer
    this.commonActions.savePreviousValues(
      'minBps',
      this.feeValues,
      this.gDetailForm
    );
    this.commonActions.savePreviousValues(
      'maxBps',
      this.feeValues,
      this.gDetailForm
    );
    this.commonActions.savePreviousValues(
      'aimAchieveBps',
      this.feeValues,
      this.gDetailForm
    );
    this.commonActions.savePreviousValues(
      'minDolarAmount',
      this.feeValues,
      this.gDetailForm
    );
    this.commonActions.savePreviousValues(
      'maxFeeAmount',
      this.feeValues,
      this.gDetailForm
    );
    this.commonActions.savePreviousValues(
      'aimAchieveAmount',
      this.feeValues,
      this.gDetailForm
    );

    // //commentRemoved(this.gIsNew);
    // if (
    //   !this.gIsNew ||
    //   (this.gIsNew && this.gDetailForm.invalid && this.submitted)
    // )
    // if (this.gIsNew) {
    //   if (this.gDetailForm.invalid && this.submitted)
    //     this.commonActions.resetTheValues(this.currencyValues, this.gDetailForm);
    // }
    // else
    //   this.commonActions.resetTheValues(this.currencyValues, this.gDetailForm);

    if (e !== undefined && e === 'save') {
      this.submitted = true;
      if (this.gDetailForm.invalid) {
        this.commonActions.resetTheValues(this.feeValues, this.gDetailForm);
        return;
      }
      this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
      this.gDetailDS = this.gDetailForm.value;

      this.gDetailDS.isFeeStartB4DealDate = this.gDetailDS.isFeeStartB4DealDate
        ? 1
        : 0;
      this.gDetailDS.isAllowSharing = this.gDetailDS.isAllowSharing ? 1 : 0;
      this.gDetailDS.isApplyBPSSpread = this.gDetailDS.isApplyBPSSpread ? 1 : 0;
      this.gDetailDS.isInterestFee = this.gDetailDS.isInterestFee ? 1 : 0;
      this.gDetailDS.isAllInTypeFee = this.gDetailDS.isAllInTypeFee ? 1 : 0;

      this.save();
      this.submitted = false;
      return;
    }
    switch (this.gActionSelected) {
      case this.corrLocalize(TaskConstant.SAVE):
        this.submitted = true;
        if (this.gDetailForm.invalid) {
          this.commonActions.resetTheValues(this.feeValues, this.gDetailForm);
          return;
        }
        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        this.gDetailDS = this.gDetailForm.value;
        this.gDetailDS.isFeeStartB4DealDate = this.gDetailDS
          .isFeeStartB4DealDate
          ? 1
          : 0;
        this.gDetailDS.isAllowSharing = this.gDetailDS.isAllowSharing ? 1 : 0;
        this.gDetailDS.isApplyBPSSpread = this.gDetailDS.isApplyBPSSpread
          ? 1
          : 0;
        this.gDetailDS.isInterestFee = this.gDetailDS.isInterestFee ? 1 : 0;
        this.gDetailDS.isAllInTypeFee = this.gDetailDS.isAllInTypeFee ? 1 : 0;

        this.save();
        this.submitted = false;
        break;

      case this.corrLocalize(TaskConstant.UPDATE):
        this.submitted = true;
        if (this.gDetailForm.invalid) {
          this.commonActions.resetTheValues(this.feeValues, this.gDetailForm);
          return;
        }
        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        this.gDetailDS = this.gDetailForm.value;

        this.gDetailDS.isFeeStartB4DealDate = this.gDetailDS
          .isFeeStartB4DealDate
          ? 1
          : 0;
        this.gDetailDS.isAllowSharing = this.gDetailDS.isAllowSharing ? 1 : 0;
        this.gDetailDS.isApplyBPSSpread = this.gDetailDS.isApplyBPSSpread
          ? 1
          : 0;
        this.gDetailDS.isInterestFee = this.gDetailDS.isInterestFee ? 1 : 0;
        this.gDetailDS.isAllInTypeFee = this.gDetailDS.isAllInTypeFee ? 1 : 0;

        this.update();
        this.submitted = false;
        break;

      default:
        this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        this.goSelectedAction();
        break;
    }
  }

  // create = () => {
  //   this.gIsNew = true;
  //   this.gDetailDS = new Object() as RiskFeeType;

  //   // this.store.dispatch<any>(this.countryActions.getControllingUnitsList())

  //   // this.store.select(['country', 'controllingUnitsList']).subscribe((data) => {
  //   this.store.select(['riskFeeType']).subscribe(data => {
  //     // this.gDetailDS.controllingUnitsList = data;

  //     /* this.gridControllingUnitDS = new ArrayStore({
  //           data: this.gDetailDS.controllingUnitsList,*/
  //     key: 'sysSeq';
  //     // });
  //   });
  // };

  /**
   * Setting the value to property of lookupArgs.
   * Note we are sending the code from RiskFeeType detail component.
   * @param {id} contains the lookup name
   * In other methods we are sending the name only.
   */

  ShowLookupCurrency = (Id: string) => {
    /** setting the value to property of lookupArgs */
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.gDetailForm.controls['ccyCode'].value
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(Id, this.store.getState().common.csLookupObject.lookupArgs);
  };

  FDependentCombo = (e): void => {
    this.ModeId = e.value;
    this.invoicingPeriodList = this.getinvoicingPeriodList(
      e.value,
      this.IncmId
    );
    ////commentRemoved
  };

  SDependentCombo = (e): void => {
    this.IncmId = e.value;

    this.invoicingPeriodList = this.getinvoicingPeriodList(
      this.ModeId,
      e.value
    );
    ////commentRemoved
  };

  /**
   * Data source of feecategoryList
   */

  getfeecategoryList = (): any => {
    return [{ id: 1, val: 'Risk Fee' }];
  };

  /**
   * Data source of feeCodeList
   */

  getfeeCodeList = (): any => {
    return [
      { id: 1, val: 'Actual / 360 ( Per Annum )' },
      { id: 2, val: 'Actual / 365 ( Per Annum )' },
      { id: 3, val: 'Actual Per Semi-Annum' },
      { id: 4, val: 'Actual Per Quarter' },
      { id: 5, val: 'Actual Per Month' },
      { id: 6, val: 'Straigth Discount' },
      { id: 7, val: 'Simple Discount-to-Yield' },
      { id: 8, val: 'Discount-to-Yield (Annually Compounded)' },
      { id: 9, val: 'Discount-to-Yield (Semi-Annually Compounded)' },
      { id: 10, val: 'Flat Amount Fee' },
      { id: 11, val: 'Flat Amount Per Annum' },
      { id: 12, val: 'Flat Amount Per Semi-Annum' },
      { id: 13, val: 'Flat Amount Per Quarter' },
      { id: 14, val: 'Flat Amount Per Month' },
      { id: 15, val: 'Actual Per Bi-Month' },
      { id: 16, val: 'Flat Per Bi-Month' },
      { id: 17, val: 'Flat Basis' },
      { id: 18, val: 'Flat Per Annum Basis' },
      { id: 19, val: 'Flat Per Semi-Annum Basis' },
      { id: 20, val: 'Flat Per Quarter Basis' },
      { id: 21, val: 'Flat Per Month Basis' },
      { id: 22, val: 'Flat Per Bi-Month Basis' },
      { id: 23, val: 'Per Period' }
    ];
  };

  /**
   * Data source of invoiceFeeUponList
   */

  getinvoiceFeeUponList = (): any => {
    return [
      { id: 1, val: 'UpFront' },
      { id: 2, val: 'Start Of Period' },
      { id: 3, val: 'End Of Period' },
      { id: 4, val: 'At Maturity' },
      { id: 5, val: 'At Payment Posting' }
    ];
  };

  /**
   * Data source of incomeBookinList
   */

  getincomeBookinList = (): any => {
    return [
      { id: 1, val: 'Income Account' },
      { id: 2, val: 'Sundry Account' }
    ];
  };

  /**
   * Data source of invoicingPeriodList
   *
   * @param {ModeId, IncmId}
   */

  getinvoicingPeriodList = (ModeId, IncmId): any => {
    ////commentRemoved
    ////commentRemoved

    if (
      (ModeId === 1 && IncmId === 1) ||
      ModeId === 4 ||
      (ModeId === 5 && IncmId === 1)
    ) {
      return [{ id: 7, val: 'N/A' }];
    } else {
      return [
        { id: 1, val: 'Annually' },
        { id: 2, val: 'Semi-Annually' },
        { id: 3, val: 'Quarterly' },
        { id: 4, val: 'Monthly' },
        { id: 5, val: 'Bi-Weekly' },
        { id: 6, val: 'Weekly' }
      ];
    }
  };

  /**
   * Data source of ApplyFeeOfList
   */

  getApplyFeeOfList = (): any => {
    return [
      { id: 1, val: 'Deal Currency' },
      { id: 2, val: 'System Base Currency' }
    ];
  };

  /**
   * Data source of FeePayableByList
   */

  getFeePayableByList = (): any => {
    return [
      { id: 1, val: 'Applicant' },
      { id: 2, val: 'Beneficiary' },
      { id: 3, val: 'Both' }
    ];
  };

  /**
   * Data source of feeApplicableAtList
   */

  getfeeApplicableAtList = (): any => {
    return [
      { id: 1, val: 'Trans. (T)' },
      { id: 2, val: 'P. Bought (PB)' }
    ];
  };

  AllInTypeFee = (e): void => {
    this.gDetailDS.isAllInTypeFee = e.value ? 1 : 0;
  };

  InterestFee = (e): void => {
    this.gDetailDS.isInterestFee = e.value ? 1 : 0;

    //commentRemoved(this.gDetailDS.isInterestFee);
  };

  ApplyBPSSpread = (e): void => {
    this.gDetailDS.isApplyBPSSpread = e.value ? 1 : 0;

    //commentRemoved(this.gDetailDS.isApplyBPSSpread);
  };

  AllowSharing = (e): void => {
    this.gDetailDS.isAllowSharing = e.value ? 1 : 0;

    //commentRemoved(this.gDetailDS.isAllowSharing);
  };

  FeeStartB4DealDate = (e): void => {
    this.gDetailDS.isFeeStartB4DealDate = e.value ? 1 : 0;

    //commentRemoved(this.gDetailDS.isFeeStartB4DealDate);
  };
}
