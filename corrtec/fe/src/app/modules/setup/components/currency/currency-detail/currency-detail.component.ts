import {
  Component,
  enableProdMode,
  OnInit,
  ComponentFactoryResolver,
  OnDestroy
} from '@angular/core';

import { DetailComponent } from '../../../../common/components/CoreScripts/detail.component';
import { Currency } from '../currency';
import { CurrencyLookupComponent } from '../currency-lookup/currency-lookup.component';

import { ComponentItem } from '../../../../common/components/Host/component-host-item';
import { Router, ActivatedRoute } from '@angular/router';
import { NgRedux, select } from '@angular-redux/store';

import { DialogService } from '../../../../common/services/dialog.service';
import { CommonActions } from 'app/appstore/common/common.actions';
import { FormBuilder, Validators } from '@angular/forms';
import { regExpressions } from 'app/modules/common/enums-constants/regular-expression.const';
import {
  DecimalPipe,
  getLocaleNumberFormat,
  NumberFormatStyle
} from '@angular/common';
// import value from '*.json';
import {
  CurrencyDirectiveFunctions,
  localizeDetailData
} from 'app/modules/common/directives/currency-directive-functions';
import { TaskConstant } from 'app/modules/common/enums-constants/task-const.const';
import { DealCommonComponent } from 'app/modules/operations/components/common/deal-common.component';

// if (!/localhost/.test(document.location.host)) {
//   enableProdMode();
// }

@Component({
  selector: 'corr-currency-detail',
  templateUrl: './currency-detail-rx.component.html',
  styleUrls: [],
  providers: [DecimalPipe]
})
export class CurrencyDetailComponent extends DetailComponent<Currency>
  implements OnInit, OnDestroy {
  id: number;
  currencyValues: any = {};
  errorUnitRate: boolean;
  ccyTargetControls: any;
  collapsed = false;
  detailLocalizeAmountMap = {};

  lookupControlsMAp = {};

  ccyTargetFields: any;
  countDots: number;
  lookupDS: any;
  decimalSymbol: string = '.';
  calcCurncy: string;
  calcCurncy1: string;
  distributionValues: any = {};
  //digitGroupingSymbol:string;
  @select(['sysParams', 'sysParamsDetailData']) sysParams$;
  localizeDetailData: any;
  textModeValue = 'ALPHA';
  values: string;
  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    private formBuilder: FormBuilder,
    public route: ActivatedRoute,
    public dealCommon: DealCommonComponent,
    public dialogService: DialogService,
    private decimalPipe: DecimalPipe,
    public currencyDirectiveFunctions: CurrencyDirectiveFunctions
  ) {
    super(store, commonActions, componentFactoryResolver, router, route);
    this.localizeDetailData = localizeDetailData.bind(this);
    this.gObjName = 'Currency';
    // let a = '1000';
    // let b = '0.11';
    // // this.digitGroupingSymbol = Number.parseFloat(a).toLocaleString()[1];
    // // this.decimalSymbol = Number.parseFloat(b).toLocaleString()[1];
    // this.digitGroupingSymbol = '.'
    // this.decimalSymbol = ","
  }
  /**The ngOnInit function is one of an Angular component's life-cycle methods. Life cycle methods (or hooks) in Angular components allow you to run a piece of code at
   * different stages of the life of a component.
   * The ngOnInit method is called shortly after the component is created.
   * This method cantains some specific code of currency-detail-component like initialize default variables,
   * lookup components, initialize reactive form dataset or fill detail etc.
   *
   */
  ngOnInit() {
    this.gDetailDS = {};
    this.ccyTargetControls = 'gCcNAme,groupCcy';
    this.ccyTargetFields = 'ccyName,ccyCode';
    this.lookupControlsMAp['GroupCcy'] = [
      this.ccyTargetControls,
      this.ccyTargetFields
    ];
    this.errorUnitRate = false;
    this.countDots = 0;

    this.sysParams$.subscribe(data => {
      //  //commentRemoved(data);
      //    //commentRemoved( data.currencyModel.avgRate);
      ////commentRemoved(data.avgRate);
      this.calcCurncy = data.avgRate + ' ' + data.sbcCode;
      this.calcCurncy1 = data.sbcCode;
      //commentRemoved(this.calcCurncy + 'cccccccccccccccc');
      //commentRemoved(this.calcCurncy1 + 'cccccccccccccccc11111111');
    });

    this.lookupComponents = [
      new ComponentItem('GroupCcy', CurrencyLookupComponent, {
        lookupUrl: '/currency',
        targetControls: this.ccyTargetControls,
        targetFields: this.ccyTargetFields
      }) // This should be Group Ccy Lookup
    ];

    this.getDetail();
    this.initializeDataSet();
    // this.gActionDS = this.getSelectActions();

    // Reading with snapshot but it will create problem because don't reload component it only changes route
    // params because we read from the initial snapshot and so we don’t have access to the update routed params.

    // const routeParams = this.route.snapshot.params.id;

    // Reading route params via subscribe
    // this.route.params.subscribe((rParams) => {
    //     this.id = rParams.id;
    //     });
  }

  ValidateDealCcy = e => {
    if (e.component._options.value === 0) {
      this.ctrlValidationError = { message: 'Custom Error Message' };
      this.ctrlIsValid = false;
      return;
    }

    this.ctrlValidationError = { message: '' };
    this.ctrlIsValid = true;
    return;
  };

  updateGroupCcyInfo = e => {
    // this.filterAutoLookup(e.value, '/currency')
  };

  // onSubmit(e) {
  //   //commentRemoved(this.gDetailForm.controls['avgRate'].value);

  //   // let prevValue = this.gDetailForm.controls['rateUnit'].value
  //   // let test = this.commonActions.convertToSimpleValue(prevValue)
  //   // this.gDetailForm.controls['rateUnit'].setValue(test);
  //   // this.gDetailForm.controls['rateUnit'].setValue(prevValue);
  //   // this.test('avgRate')
  //   // this.test('sysSeq')
  //   //While working on this directive you you have to change the Intialize Data Set also it is maked with the chnage please refer
  //   this.commonActions.savePreviousValues(
  //     'rateUnit',
  //     this.currencyValues,
  //     this.gDetailForm
  //   );
  //   super.onSubmit(e);
  //   this.commonActions.resetTheValues(this.currencyValues, this.gDetailForm);

  //   // //commentRemoved(this.gIsNew);
  //   // if (
  //   //   !this.gIsNew ||
  //   //   (this.gIsNew && this.gDetailForm.invalid && this.submitted)
  //   // )
  //   // if (this.gIsNew) {
  //   //   if (this.gDetailForm.invalid && this.submitted)
  //   //     this.commonActions.resetTheValues(this.currencyValues, this.gDetailForm);
  //   // }
  //   // else
  //   //   this.commonActions.resetTheValues(this.currencyValues, this.gDetailForm);
  // }
  /**
   * In initializeDataSet() method user can create detail form using FormBuilder and construct a new FormGroup
   * instance. gDetailForm is a gernalized dataForm of current object detail component. The FormBuilder provides
   * syntactic sugar that shortens creating instances of a FormControl, FormGroup, or FormArray. It reduces the
   * amount of boilerplate needed to build complex forms
   */
  initializeDataSet = () => {
    if (this.gDetailDS.sysSeq) {
      this.setMap();
      this.gDetailDS = this.localizeDetailData(
        this.gDetailDS,
        this.detailLocalizeAmountMap
      );
    }
    // if (this.gDetailDS.rateUnit && this.gDetailDS.rateUnit.toString().includes(','))
    // this.gDetailDS.rateUnit = ''

    this.gDetailForm = this.formBuilder.group({
      sysSeq: [this.gDetailDS.sysSeq || ''],
      ccyCode: [
        this.gDetailDS.ccyCode || '',
        [
          Validators.required,
          Validators.pattern(regExpressions.alphaPattern),
          Validators.minLength(3),
          Validators.maxLength(3)
        ]
      ],
      ccyName: [
        this.gDetailDS.ccyName || '',
        [Validators.required, Validators.maxLength(35)]
      ],
      interfaceCode: [
        this.gDetailDS.interfaceCode || '',
        Validators.maxLength(16)
      ],
      avgRate: [this.gDetailDS.avgRate || 0, Validators.required],
      buyingRate: [this.gDetailDS.buyingRate || 1],
      groupCcy: [this.gDetailDS.groupCcy || null],
      // gCcNAme: [this.gDetailDS.gCcNAme||''],
      lastProcessedRate: [this.gDetailDS.lastProcessedRate || ''],
      rateUnit: [
        (this.gDetailDS.rateUnit =
          this.decimalPipe.transform(this.gDetailDS.rateUnit, '1.2-2') ||
          '1.00'), //this.decimalPipe.transform(1, '1.2-4') we will send empty intead of default value
        Validators.required
      ],
      sellingRate: [this.gDetailDS.sellingRate || 1.0],
      status: [this.gDetailDS.status || ''],
      versionNo: [this.gDetailDS.versionNo || ''],
      statusDescr: [
        (this.gDetailDS.statusModel && this.gDetailDS.statusModel.statusDescr
          ? this.gDetailDS.statusModel.statusDescr
          : null) || ''
      ]
    });
  };

  /**
   * Setting the value to property of lookupArgs.
   * Note we are sending the code from currency detail component.
   * @param {id} contains the lookup name
   * In other methods we are sending the name only.
   */
  ShowLookupCurrency = (Id: string) => {
    this.store.getState().common.csLookupObject.lookupArgs = {
      // here the code is being set in lookupArgs object.
      searchedText: this.gDetailForm.controls['groupCcy'].value
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(Id, this.store.getState().common.csLookupObject.lookupArgs);
  };

  transform(val: string, ...args: any[]) {
    const format = args[0] ? '1.0-2' : '1.0-0';
    return this.decimalPipe.transform(val, format);
  }
  prevValue = '';
  isDecimal: boolean = false;

  Round() {
    // let value = this.gDetailForm.controls['rateUnit'].value.split(',').join('');
    // this.gDetailForm.controls['rateUnit'].setValue(this.decimalPipe.transform(value,"1.2-2"));
  }

  IncludeCommas() {
    // let decimalSymbol = '.';
    // let digitGroupingSymbol = ',';
    // let a = '1000';
    // let b = '0.11';
    // digitGroupingSymbol = Number.parseFloat(a).toLocaleString()[1];
    // decimalSymbol = Number.parseFloat(b).toLocaleString()[1];
    // //commentRemoved(digitGroupingSymbol, decimalSymbol, '---->');
    // let value = this.gDetailForm.controls['rateUnit'].value;
    // value = value.split(digitGroupingSymbol).join('');
    // let lastIndexValue = value[value.length - 1];
    // if (lastIndexValue == decimalSymbol) {
    //   if (value.substr(0, value.length - 1).includes(decimalSymbol)) {
    //     value = value.substr(0, value.length - 1);
    //     //commentRemoved(value);
    //     value = this.decimalPipe.transform(value, '1.0-6');
    //     this.gDetailForm.controls['rateUnit'].setValue(value);
    //   }
    //   ////commentRemoved(value.substr(0,value.length-1));
    //   return;
    // }
    // value = value.replace(decimalSymbol, '.');
    // let isNumber = /^\d+$/.test(value.replace('.', ''));
    // //commentRemoved(isNumber, 'Number', value);
    // if (!isNumber) {
    //   //commentRemoved(isNumber, 'Number');
    //   this.gDetailForm.controls['rateUnit'].setValue(this.prevValue);
    //   return;
    // }
    // value = this.decimalPipe.transform(value, '1.0-6');
    // if (value.toString().includes('.')) {
    //   value = value.split(',').join(digitGroupingSymbol);
    //   let lastIndex = value.lastIndexOf('.');
    //   value =
    //     value.substr(0, lastIndex) +
    //     decimalSymbol +
    //     value.substr(lastIndex + 1);
    // } else value = value.split(',').join(digitGroupingSymbol);
    // //commentRemoved(value);
    // this.gDetailForm.controls['rateUnit'].setValue(value);
    // this.prevValue = value;
  }

  numberWithCommas(x, d) {
    return x.toString().replace(/\B(?=(\d{3})+(?!\d))/g, d);
  }
  formatNumber = n => {
    return n.replace('/D/g', '').replace('/B(?=(d{3})+(?!d))/g', ',');
  };

  toggleRateError = e => {
    //commentRemoved(this.gDetailForm.controls['avgRate'].value);
    if (e.keyCode !== undefined || e.target.value !== '') {
      e.target.value = parseFloat(e.target.value).toFixed(4);
    }
  };

  inputAllow = e => {
    this.values = e.target.value;
    const miKeyCode = e.target.value.charCodeAt(this.values.length - 1);
    if (
      miKeyCode === 33 ||
      miKeyCode === 34 ||
      miKeyCode === 35 ||
      miKeyCode === 36 ||
      miKeyCode === 37 ||
      miKeyCode === 38 ||
      miKeyCode === 39 ||
      miKeyCode === 40 ||
      miKeyCode === 41 ||
      miKeyCode === 42 ||
      miKeyCode === 43 ||
      miKeyCode === 44 ||
      miKeyCode === 45 ||
      miKeyCode === 47 ||
      miKeyCode === 58 ||
      miKeyCode === 59 ||
      miKeyCode === 60 ||
      miKeyCode === 61 ||
      miKeyCode === 62 ||
      miKeyCode === 63 ||
      miKeyCode === 64 ||
      miKeyCode === 91 ||
      miKeyCode === 92 ||
      miKeyCode === 93 ||
      miKeyCode === 94 ||
      miKeyCode === 95 ||
      miKeyCode === 96 ||
      miKeyCode === 123 ||
      miKeyCode === 124 ||
      miKeyCode === 125 ||
      miKeyCode === 126 ||
      (miKeyCode >= 65 && miKeyCode <= 90) ||
      (miKeyCode >= 97 && miKeyCode <= 122)
    ) {
      // //commentRemoved( "After Slice"+this.values.slice(0,this.values.length-1))
      e.target.value = this.values.slice(0, this.values.length - 1);
      e.target.value = parseFloat(e.target.value).toFixed(4);
      this.values = e.target.value;
    }
  };

  testtoggle = () => {
    const regexpNumber = new RegExp('^[0-9]+[.]{0,1}[0-9]*$');

    if (this.values !== undefined || this.values != null) {
      if (regexpNumber.test(this.values) === false) {
        this.errorUnitRate = true;
      } else {
        this.errorUnitRate = false;
      }
    } else {
      this.errorUnitRate = false;
    }
  };

  inputCurrency = e => {
    if (e.keyCode === 69) {
      e.target.value = '';
    }
    if (e.keyCode === 110) {
      this.countDots += 1;
      if (this.countDots > 1) {
        e.target.value = '';
        this.countDots = 0;
      }
    }
  };

  /**A onSubmit function that is executed After form submit event is occured.
   * check if the data is valid and perfomes desired event
   * @param {e}
   */

  onSubmit(e) {
    let values = ['avgRate'];
    values.forEach(element => {
      this.currencyDirectiveFunctions.savePreviousValues(
        element,
        this.distributionValues,
        this.gDetailForm
      );
    });

    this.store.dispatch<any>(this.commonActions.errormsg(null));
    //commentRemoved(e, 'submit--->');

    if (e !== undefined && e === 'save') {
      this.submitted = true;
      if (this.gDetailForm.invalid) {
        return;
      }
      this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
      this.gDetailDS = this.gDetailForm.value;
      ////commentRemoved(this.gDetailDS);

      if (this.gDetailDS.avgRate < 0.0001) {
        return;
      }
      this.save();
      //this.collapseAccordion();
      this.submitted = false;
      this.currencyDirectiveFunctions.resetTheValues(
        this.distributionValues,
        this.gDetailForm
      );
      return;
    }

    // //commentRemoved(this.gActionSelected);
    switch (this.gActionSelected) {
      // dispatch(this.errormsg('Client-side error occured.'));

      case this.corrLocalize(TaskConstant.SAVE):
        this.submitted = true;
        if (this.gDetailForm.invalid) {
          //  this.expandAccordion();
          return;
        }
        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        this.gDetailDS = this.gDetailForm.value;
        if (this.gDetailDS.avgRate < 0.0001) {
          return;
        }
        this.save();
        this.submitted = false;
        //this.collapseAccordion();
        this.currencyDirectiveFunctions.resetTheValues(
          this.distributionValues,
          this.gDetailForm
        );
        break;

      case this.corrLocalize(TaskConstant.REFRESH):
        this.submitted = false;
        if (this.gDetailForm.invalid) {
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
          //this.expandAccordion();
          return;
        }
        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        this.gDetailDS = this.gDetailForm.value;
        if (this.gDetailDS.avgRate < 0.0001) {
          return;
        }
        this.update();
        this.submitted = false;
        //this.collapseAccordion();
        this.currencyDirectiveFunctions.resetTheValues(
          this.distributionValues,
          this.gDetailForm
        );
        break;

      default:
        this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        this.goSelectedAction();
        this.currencyDirectiveFunctions.resetTheValues(
          this.distributionValues,
          this.gDetailForm
        );
        break;
    }
  }
  setMap() {
    this.detailLocalizeAmountMap = {
      avgRate: 4
    };
  }

  counterValueCalc_CurrencyChange() {
    let values = ['avgRate'];

    values.forEach(element => {
      if (element.toLowerCase().includes('cv')) {
        console.log(element, element.replace('Cv', ''), 'KEYCV,KEY');

        // this.currencyDirectiveFunctions.localizeAmount(
        this.gDetailForm.controls[element].setValue(
          this.currencyDirectiveFunctions.localizeAmount(
            this.dealCommon.calculateCounterValues(
              this.currencyDirectiveFunctions.convertToSimpleValue(
                this.gDetailForm.controls[element.replace('Cv', '')].value
              ),
              this.currencyDirectiveFunctions.convertToSimpleValue(
                this.gDetailForm.controls['ccyRate'].value
              )
            ),
            2
          )
        );
        // , 2)
      }
    });

    values.forEach(element => {
      if (element.toLowerCase().includes('cntrval')) {
        console.log(element, element.replace('Cntrval', ''), 'KEYCV,KEY2');

        // this.currencyDirectiveFunctions.localizeAmount(
        this.gDetailForm.controls[element].setValue(
          this.currencyDirectiveFunctions.localizeAmount(
            this.dealCommon.calculateCounterValues(
              this.currencyDirectiveFunctions.convertToSimpleValue(
                this.gDetailForm.controls[element.replace('Cntrval', '')].value
              ),
              this.currencyDirectiveFunctions.convertToSimpleValue(
                this.gDetailForm.controls['ccyRate'].value
              )
            ),
            2
          )
        );
        // , 2)
      }
    });
  }
  checkAvgRate() {
    let avgRate = this.gDetailForm.controls['avgRate'].value;

    if (avgRate < 0.0001) {
      this.ErrorForCcyAvgRate = {
        isError: true,
        message: this.corrLocalize('checkAvgRate')
      };
    } else {
      this.ErrorForCcyAvgRate = {
        isError: false,
        message: ''
      };
    }
  }
  public ErrorForCcyAvgRate = {
    isError: false,
    message: ''
  };
}
