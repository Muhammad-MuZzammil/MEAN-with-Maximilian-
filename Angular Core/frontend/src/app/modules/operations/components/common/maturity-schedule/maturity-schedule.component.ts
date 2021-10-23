import {
  Component,
  OnInit,
  ComponentFactoryResolver,
  ViewChild,
  QueryList,
  ViewChildren
} from '@angular/core';
import { FormAndListComponent } from 'app/modules/common/components/CoreScripts/listAndForm';
import { MaturitySchedule, MaturitySchedulePriv } from './maturity-schedule';
import { CurrencyDirectiveFunctions } from 'app/modules/common/directives/currency-directive-functions';
import { DataService } from 'app/appstore/data.service';
import { FormBuilder, Validators } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { PaymentPriv } from '../payment/payment';
import { SubtabActions } from 'app/appstore/subtab/subtab.actions';
import { DatePipe } from '@angular/common';
import { TransactionActions } from 'app/appstore/transaction/transaction.actions';
import { CommonActions } from 'app/appstore/common/common.actions';
import { NgRedux, select } from '@angular-redux/store';
import { OperationTypeSysSeqEnums } from 'app/modules/common/enums-constants/operation-common.enums';
import notify from 'devextreme/ui/notify';
import { ComponentItem } from 'app/modules/common/components/Host/component-host-item';
import { ProductLookupComponent } from 'app/modules/setup/components/product/product-lookup/product-lookup.component';
import { TabHostDirective } from 'app/modules/common/components/Host/tab-host.directive';
import { DxDataGridComponent } from 'devextreme-angular';
import { TaskConstant } from 'app/modules/common/enums-constants/task-const.const';
import { AccordianItemComponent } from '../../../../common/components/accordian-item/accordian-item.component';

@Component({
  selector: 'corr-maturity-schedule',
  templateUrl: './maturity-schedule.component.html',
  styleUrls: ['./maturity-schedule.component.scss']
})
export class MaturityScheduleComponent
  extends FormAndListComponent<MaturitySchedule>
  implements OnInit {
  @ViewChildren(AccordianItemComponent) accordians: QueryList<
    AccordianItemComponent
  >; //accordian variable
  selectindex = '0'; //accordian variable
  isHidden = true;
  isExpand = false;
  isMultiple = true;
  isCollapsible = true;

  @select(['sysParams', 'sysParamsDetailData']) sysParams$;
  @select(['common', 'csDetailData']) parentDetailData$;
  @select(['subtab', 'subtabListData']) gridData$;
  @ViewChild('dxDataList') dxDataList: DxDataGridComponent;
  private productTargetControls: any;
  private productTargetFields: any;
  private lookupControlsMAp = {};
  dropDownData: any;

  directiveValues = [];
  ccyRate: any;
  ccyName: any;
  ccySysSeq: any;
  dealSysSeq: any;
  dealBalanceAmt: any;
  dealBalAmnt: any;
  dealBalanceAmtCV: any;
  dealBalAmntCV: any;
  dealType: any;
  dealExpDate: any;
  dealMatDate: any;

  sysParamsRate: any;
  sysParamsSubscriber: any;
  sysBaseCurrency: any;
  hideOrShowLookupButton: any;
  gridDataSubscriber: any;
  hideGrid: any = false;
  gridListDS: any = new Object() as MaturitySchedule;
  isDrawDownRequired: any;
  paymentValues: any = {};
  dealContainerData: any;
  hidePrivlagesList: any;
  isPaid: any = false;
  dataSubscriber: any;
  prevAmount: any;
  defaultValue: any = 'Draw Down';
  isPayment: any;
  maturityType: any;
  isRiskReduction: any;
  gActionList: any;
  isDealLock = false;

  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    public transactionAction: TransactionActions,
    public componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    private datePipe: DatePipe,
    public subtabActions: SubtabActions,
    public maturitySchedulePriv: MaturitySchedulePriv,
    public route: ActivatedRoute,
    private formBuilder: FormBuilder,
    public dataService: DataService,
    public currencyDirectiveFunctions: CurrencyDirectiveFunctions
  ) {
    super(
      store,
      commonActions,
      subtabActions,
      componentFactoryResolver,
      router,
      route,
      4060,
      maturitySchedulePriv
    );
    this.selectindex = '0';

    let transData = this.store.getState().transaction.inputData.TransactionData;
    if (transData && transData.isLockByOtherUser === 1) {
      debugger;
      this.isDealLock = true;
      this.gActionList = [
        { prvValue: -9999, val: this.corrLocalize(TaskConstant.BACK) },
        { prvValue: 4, val: this.corrLocalize(TaskConstant.CLEAR) }
      ];
    }

    this.gObjName = 'maturityschedule';
    this.dropDownData = [
      { id: 0, val: 'Draw Down' },
      { id: 1, val: 'Risk Reduction' }
    ];
    this.maturityType = 0;
    this.defaultValue = 'Draw Down';

    // this.isPayment = true;
    //this.parentUrl = '/transaction/';
    // const { actionUrl, sysSeq } = getState().common.inputData;
    //   const { listsysSeq } = getState().common.inputData;
  }

  ngOnInit() {
    debugger;
    this.isPaid = this.store.getState().common.inputData.ISPAID;

    this.productTargetControls = 'prodSysSeq, productCode, productName';
    this.productTargetFields = 'sysSeq, productCode, productName';
    this.lookupControlsMAp['productLookup'] = [
      this.productTargetControls,
      this.productTargetFields
    ];

    this.directiveValues = ['riskAmt', 'riskAmtCV'];

    this.hidePrivlagesList = true;

    let data = this.store.getState().transaction.inputData.TransactionData;

    if (data.isBidDeal == 1) {
      this.maturityType = 1;
      this.isRiskReduction = true;
      this.dropDownData = [
        // { id: 0, val: 'Draw Down' },
        { id: 1, val: 'Risk Reduction' }
      ];
    } else {
      this.isRiskReduction = null;
    }

    console.log(data, 'DEALDATA');
    this.ccyRate = data.ccyRate;
    this.ccyName = data.ccyCode;
    this.ccySysSeq = data.ccySysSeq;
    this.dealSysSeq = data.sysSeq;
    this.dealBalanceAmt = data.balAmount;
    this.dealBalAmnt = this.currencyDirectiveFunctions.localizeAmount(
      this.dealBalanceAmt,
      2
    );
    this.dealBalanceAmtCV = data.balAmountCv;
    this.dealBalAmntCV = this.currencyDirectiveFunctions.localizeAmount(
      this.dealBalanceAmtCV,
      2
    );

    if (this.ccyName) {
    } else this.ccyName = data.ccyName;

    if (data.trxType) {
      switch (data.trxType) {
        case 'T':
          this.dealType = OperationTypeSysSeqEnums.T;
          this.dealExpDate = data.stDate;
          this.dealMatDate = data.matDate;
          break;
        case 'PB':
          this.dealType = OperationTypeSysSeqEnums.PB;
          this.dealExpDate = data.purchaseDate;
          this.dealMatDate = data.purchaseMatDate;
          break;
      }
    }

    this.sysParamsSubscriber = this.sysParams$.subscribe(data => {
      this.sysBaseCurrency = data.sbcCode;
      this.sysParamsRate = data.avgRate;
    });

    this.lookupComponents = [
      new ComponentItem('productLookup', ProductLookupComponent, {
        lookupUrl: '/product',
        targetControls: this.productTargetControls,
        targetFields: this.productTargetFields
      })
    ];

    this.create();
    this.gformDS.maturityType = 0;
    this.initializeForListDataSet();
    this.getList();
    this.gridDataSubscriber = this.gridData$.subscribe(data => {
      if (data.length == 0) {
        this.hideGrid = true;
      } else {
        this.hideGrid = false;
      }
      this.gridListDS = data;
      let amnts;
      if ((amnts = this.store.getState().common.inputData.dealAmounts)) {
        this.dealBalanceAmt = amnts[0];
        this.dealBalAmnt = this.currencyDirectiveFunctions.localizeAmount(
          this.dealBalanceAmt,
          2
        );
        this.dealBalanceAmtCV = amnts[1];
        this.dealBalAmntCV = this.currencyDirectiveFunctions.localizeAmount(
          this.dealBalanceAmtCV,
          2
        );
      }
    });
  }

  getChileSelectActions(statusOfData) {
    debugger;
    if ([200, 960].includes(statusOfData)) {
      return [
        { prvValue: -9999, val: this.corrLocalize(TaskConstant.BACK) },
        { prvValue: -1, val: this.corrLocalize(TaskConstant.CLEAR) }
      ];
    }

    if (this.gformDS.sysSeq) return super.getChileSelectActions(590);

    return super.getChileSelectActions(undefined);
  }

  get l() {
    return this.gListDetailForm.controls;
  }

  // loadDataChild = e => {
  //   //commentRemoved(e, 'EVENT');

  //   if (e.column && e.column.index == 0) {
  //     // let pymntSysSeq = e.row.data.sysSeq;
  //     // let status = e.row.data.status;
  //     // //commentRemoved("STATUS OF PAYMENT",status);

  //   } else {
  //     this.loadData(e);
  //   }
  // };

  loadDataChild = e => {
    //commentRemoved(e, 'EVENT');
    if (e.column && e.column.index == 0) {
      let pymntSysSeq = e.row.data.sysSeq;
      // this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
      this.store.dispatch<any>(
        this.commonActions.setInputData('subtabversionNo', e.row.data.versionNo)
      );
      // this.store.dispatch<any>(
      //   this.commonActions.setInputData('sysSeq', e.row.data.sysSeq)
      // );
      this.store.dispatch<any>(
        this.commonActions.setInputData('actionUrl', '/maturityschedule')
      );
      this.store.dispatch<any>(
        this.subtabActions.deleteRecord(pymntSysSeq, e.row.data.versionNo)
      );
    }
  };

  loadChildData(e) {
    if (e.rowType === 'data' && e.columnIndex === 1) {
      this.loadData(e);
    }
  }

  checkSavingValidations() {
    let confrimRequired = [];

    let DDRequired = ['valueDate', 'productCode'];
    ////commentRemoved
    if (this.gformDS.maturityType == 0) {
      confrimRequired = [...confrimRequired, ...DDRequired];
    }

    for (let i = 0; i < confrimRequired.length; i++) {
      const element = confrimRequired[i];
      let v = this.gListDetailForm.controls[element].value;
      if (v) {
      } else {
        ////commentRemoved> ', element);
        return true;
      }
    }

    //commentRemoved(confrimRequired, 'REQUIRED VALUES');
    return false;
  }

  onSubmit(e) {
    this.directiveValues.forEach(element => {
      this.currencyDirectiveFunctions.savePreviousValues(
        element,
        this.paymentValues,
        this.gListDetailForm
      );
    });

    this.submitted = true;

    switch (e.itemData.prvValue) {
      case -9999:
        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        this.showGrid();
        this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        break;
      case -1:
        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        this.gformDS = this.gListDetailForm.value;
        this.submitted = false;
        this.create();
        break;
      case 1300:
        if (this.isUpdate === false) {
          this.submitted = true;
          if (this.gListDetailForm.invalid) {
            this.resetValues();
            return;
          }
          this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
          this.gformDS = this.gListDetailForm.value;
          this.setValuesToDetail();
          if (this.checkSavingValidations() || this.checkAmountValidations()) {
            this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
            return;
          }
          this.save();
          // this.updateVersionNo();
          this.create();
          // this.resetValues();
          this.submitted = false;
        } else {
        }

        break;
      case 1310:
        if (this.isUpdate === true) {
          this.submitted = true;
          if (this.gListDetailForm.invalid) {
            this.resetValues();
            return;
          }

          this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
          this.gformDS = this.gListDetailForm.value;
          this.setValuesToDetail();
          if (this.checkSavingValidations() || this.checkAmountValidations()) {
            this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
            return;
          }
          this.update();
          // this.updateVersionNo();
          this.create();

          this.submitted = false;
          // this.resetValues();
        } else {
          notify('select record first', 'warning', 500);
        }
        break;
      case 1350:
        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        if (this.isUpdate === true) {
          this.gformDS = this.gListDetailForm.value;
          this.setValuesToDetail();

          this.paymentRecieved();

          // this.create();
          this.submitted = false;
          this.resetValues();
        } else {
          notify('select record first', 'warning', 500);
        }
        break;
      default:
        break;
    }
  }

  checkAmountValidations() {
    if (this.gListDetailForm.controls['riskAmt'].value == 0) {
      notify(
        'Payment amount cannot be <= 0. Please provide a payment amount > 0'
      );
      return true;
    }

    return false;
  }

  paymentRecieved() {
    this.dataService
      .addData('/maturityschedule/paymentrecieved', this.gformDS)
      .subscribe(
        data => {
          //commentRemoved(data, 'MSG');
          notify(data.msg, 'success', 500);
          this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
          this.gformDS = new Object() as MaturitySchedule;
          this.gformDS.maturityType = 0;
          this.getList();
          this.initializeForListDataSet();
        },
        err => {
          this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
          notify('Something went wrong...');
        }
      );
  }

  checkDateLessThanCheck = (pFirstDate, pSecondDate) => {
    if (pSecondDate < pFirstDate) return true;
    return false;
  };
  checkDateGreaterThanCheck = (pFirstDate, pSecondDate) => {
    if (pSecondDate > pFirstDate) return true;
    return false;
  };
  checkDateGreaterThanCurrentCheck = pFirstDate => {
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

    if (new Date(pFirstDate) > CurrentBusinessDate) return true;
    return false;
  };

  valueDateChange() {
    let matDate = this.gListDetailForm.controls['maturityDate'].value;
    let valueDate = this.gListDetailForm.controls['valueDate'].value;
    //commentRemoved(valueDate, this.dealExpDate, matDate, this.dealMatDate);
    if (this.checkDateGreaterThanCheck(this.dealMatDate, valueDate)) {
      notify(
        'Value Date CANNOT be < Deal Exposure Date. Please update the Value date.'
      );
      this.gListDetailForm.controls['valueDate'].setValue('');
      return;
    }
    if (this.checkDateGreaterThanCheck(matDate, valueDate)) {
      notify(
        'Value Date CANNOT be >= Maturity Date. Please update the Value or Maturity date.'
      );
      this.gListDetailForm.controls['valueDate'].setValue('');
      return;
    }
    if (this.checkDateLessThanCheck(this.dealExpDate, valueDate)) {
      notify(
        'Value Date CANNOT be < Deal Exposure Date. Please update the Value date.'
      );
      this.gListDetailForm.controls['valueDate'].setValue('');
      return;
    }
  }

  matueDateChange() {
    let matDate = this.gListDetailForm.controls['maturityDate'].value;
    let valueDate = this.gListDetailForm.controls['valueDate'].value;
    let graceDays = this.gListDetailForm.controls['graceDays'].value;
    //commentRemoved(valueDate, this.dealExpDate, matDate, this.dealMatDate);
    let yes = false;
    if ((yes = this.checkDateGreaterThanCheck(this.dealMatDate, matDate))) {
      notify(
        'Maturity Date CANNOT be > Deal Maturity Date. Please update the Maturity date.'
      );
    } else if ((yes = this.checkDateGreaterThanCheck(matDate, valueDate))) {
      notify(
        'Value Date CANNOT be >= Maturity Date. Please update the Value or Maturity date.'
      );
    } else if ((yes = this.checkDateLessThanCheck(this.dealExpDate, matDate))) {
      notify(
        'Maturity Date CANNOT be < Deal Exposure Date. Please update the Maturity date.'
      );
    }

    if (!yes) {
      let add = 0;
      if (graceDays) {
        add = graceDays;
      }
      let newmatDate = new Date(
        new Date(matDate).valueOf() + add * 24 * 60 * 60 * 1000
      );
      //commentRemoved(matDate.valueOf() + add, matDate.valueOf(), add, 'VALUES');
      this.gListDetailForm.controls['expPaymentDate'].setValue(
        this.datePipe.transform(newmatDate, 'yyyy-MM-dd')
      );
      // this.gListDetailForm.controls['expPaymentDate'].setValue();
      return;
    }

    this.gListDetailForm.controls['maturityDate'].setValue('');
    this.gListDetailForm.controls['expPaymentDate'].setValue('0');
    this.gListDetailForm.controls['graceDays'].setValue('0');
    return;
  }

  graceDaysChange() {
    let controlValue = this.gListDetailForm.controls['maturityDate'].value;
    if (controlValue) {
      this.matueDateChange();
    } else {
      notify('Maturity Date must be entered.');
      this.gListDetailForm.controls['graceDays'].setValue(0);
    }
  }

  counterValueCalc = () => {
    let controlValue = this.currencyDirectiveFunctions.convertToSimpleValue(
      this.gListDetailForm.controls['riskAmt'].value
    );

    if (controlValue && controlValue > 0) {
      controlValue = this.currencyDirectiveFunctions.convertToSimpleValue(
        controlValue
      );
      this.gListDetailForm.controls['riskAmtCV'].setValue(
        controlValue / this.ccyRate
      );
    } else {
      this.gListDetailForm.controls['riskAmtCV'].setValue(0);
      notify(
        'Payment amount cannot be <= 0. Please provide a payment amount > 0'
      );
    }
  };

  resetValues() {
    this.currencyDirectiveFunctions.resetTheValues(
      this.paymentValues,
      this.gListDetailForm
    );
  }

  setValuesToDetail() {
    this.gformDS.dealTypeSysSeq = this.dealType;

    if (this.dealType == 1) this.gformDS.trxSysSeq = this.dealSysSeq;
    else this.gformDS.partBoughtSysSeq = this.dealSysSeq;

    console.log(this.gformDS.maturityType, 'MAT TYPE');
    console.log(this.gListDetailForm.controls['maturityType'].value);
    // this.gformDS.dealBalanceAmt = this.dealBalanceAmt;
    // this.gformDS.dealBalanceAmtCV = this.dealBalanceAmtCV;
    this.gformDS.ccySysSeq = this.ccySysSeq;
    this.gformDS.ccyRate = this.ccyRate;
    this.gformDS.status = 10;
    this.gformDS.versionNo = 0;
    // this.gformDS.maturitySysSeq = null;
    // this.gformDS.isEffectsModified = null;
  }

  updateDropDown(e) {
    //commentRemoved(e, 'EVENT');
    this.gformDS.maturityType = e.value;
    this.gListDetailForm.controls['maturityType'].setValue(e.value);
    this.isRiskReduction = false;
    if (e.value == 1) {
      this.gformDS.prodSysSeq = null;
      this.gformDS.productCode = null;
      this.gformDS.productName = null;
      this.gformDS.valueDate = null;
      this.gListDetailForm.controls['valueDate'].setValue(null);
      this.gformDS.expPaymentDate = null;
      this.gformDS.graceDays = null;
      this.isRiskReduction = true;
    }
  }

  initializeForListDataSet = () => {
    this.gListDetailForm = this.formBuilder.group({
      sysSeq: [this.gformDS.sysSeq || ''],
      seqNo: [this.gformDS.seqNo || ''],
      maturityType: [this.gformDS.maturityType || this.maturityType],
      graceDays: [this.gformDS.graceDays || 0],
      maturityRefNo: [this.gformDS.maturityRefNo || '', Validators.required],
      valueDate: [
        (this.gformDS.valueDate = this.datePipe.transform(
          this.gformDS.valueDate
            ? this.gformDS.valueDate
            : new Date(Date.now()),
          'yyyy-MM-dd'
        ))
      ],
      maturityDate: [
        (this.gformDS.maturityDate = this.datePipe.transform(
          this.gformDS.maturityDate,
          'yyyy-MM-dd'
        )),
        Validators.required
      ],
      expPaymentDate: [
        (this.gformDS.expPaymentDate = this.datePipe.transform(
          this.gformDS.expPaymentDate,
          'yyyy-MM-dd'
        ))
      ],
      riskAmt: [this.gformDS.riskAmt || '0', Validators.required],
      riskAmtCV: [this.gformDS.riskAmt || 0],
      prodSysSeq: [this.gformDS.prodSysSeq || 0],
      productCode: [this.gformDS.productCode || ''],
      productName: [this.gformDS.productName || ''],
      comments: [this.gformDS.comments || ''],
      statusDescr: [this.gformDS.statusDescr],
      versionNo: [this.gformDS.versionNo]
    });
    if (this.gformDS.maturityType)
      this.updateDropDown({ value: this.gformDS.maturityType });
    else this.updateDropDown({ value: this.maturityType });

    this.enableOrDisableFormBasedOnStatus(this.gformDS.status);
  };

  enableOrDisableFormBasedOnStatus = status => {
    let currentStatus = status;
    ////commentRemoved

    if (currentStatus) {
      if (currentStatus < 30) {
        this.hideOrShowLookupButton = true;
        setTimeout(() => this.gListDetailForm.enable());
      } else if (currentStatus >= 30) {
        this.hideOrShowLookupButton = false;
        setTimeout(() => this.gListDetailForm.disable());
      }
    } else {
      this.hideOrShowLookupButton = true;
      setTimeout(() => this.gListDetailForm.enable());
    }
  };

  ShowLookupProduct = (Id: string) => {
    /** setting the value to property of lookupArgs */
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.gListDetailForm.controls['productName'].value
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(Id, this.store.getState().common.csLookupObject.lookupArgs);
  };
}
