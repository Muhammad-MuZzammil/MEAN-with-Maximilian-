import {
  Component,
  OnInit,
  AfterViewInit,
  ComponentFactoryResolver,
  ViewChildren,
  QueryList
} from '@angular/core';
import { select, NgRedux } from '@angular-redux/store';
import { FormAndListComponent } from 'app/modules/common/components/CoreScripts/listAndForm';
import { Payment, PaymentPriv } from '../payment';
import { CommonActions } from 'app/appstore/common/common.actions';
import { TransactionActions } from 'app/appstore/transaction/transaction.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { SubtabActions } from 'app/appstore/subtab/subtab.actions';
import { FormBuilder, Validators } from '@angular/forms';
import { DataService } from 'app/appstore/data.service';
import { CurrencyDirectiveFunctions } from 'app/modules/common/directives/currency-directive-functions';
import {
  OperationTypeSysSeqEnums,
  OperationCommonEnums
} from '../../../../../common/enums-constants/operation-common.enums';
import { DatePipe } from '@angular/common';
import notify from 'devextreme/ui/notify';
import { ComponentItem } from 'app/modules/common/components/Host/component-host-item';
import { PaymentsEffectLookupComponent } from '../../payments-effect-lookup/payments-effect-lookup.component';
import { TaskConstant } from 'app/modules/common/enums-constants/task-const.const';
import { AccordianItemComponent } from '../../../../../common/components/accordian-item/accordian-item.component';

@Component({
  selector: 'corr-payment-detail',
  templateUrl: './payment-detail.component.html',
  styleUrls: ['./payment-detail.component.scss']
})
export class PaymentDetailComponent extends FormAndListComponent<Payment>
  implements OnInit, AfterViewInit {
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
  @select(['transaction', 'dealScreenCountsData']) dealScreenCountsData$: any;
  dealScreenCountsSubscriber: any;
  directiveValues = [];
  ccyRate: any;
  ccyName: any;
  ccySysSeq: any;
  dealSysSeq: any;
  dealBalanceAmt: any;
  dealBalanceAmtCV: any;
  dealType: any;
  dealExpDate: any;
  isPaid: any = false;
  sysParamsRate: any;
  sysParamsSubscriber: any;
  sysBaseCurrency: any;

  gridDataSubscriber: any;
  hideGrid: any;
  gridListDS: any = new Object() as Payment;

  paymentValues: any = {};
  dealContainerData: any;
  hidePrivlagesList: any;

  dataSubscriber: any;
  prevAmount: any;

  isPayment: any;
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
    public paymentPriv: PaymentPriv,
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
      2010,
      paymentPriv
    );

    this.gObjName = 'payment';
    this.isPayment = true;
    //this.parentUrl = '/transaction/';

    let transData = this.store.getState().transaction.inputData.TransactionData;
    if (transData && transData.isLockByOtherUser === 1) {
      this.isDealLock = true;
      this.gActionList = [
        { prvValue: -9999, val: this.corrLocalize(TaskConstant.BACK) },
        { prvValue: 4, val: this.corrLocalize(TaskConstant.CLEAR) }
      ];
    }
  }

  loadDataChild = e => {
    //commentRemoved(e, 'EVENT');

    if (e.column && e.column.index == 0) {
      let pymntSysSeq = e.row.data.sysSeq;
      let status = e.row.data.status;
      // //commentRemoved("STATUS OF PAYMENT",status);
      this.store.dispatch<any>(
        this.commonActions.setInputData('paymentStatus', status)
      );
      this.store.dispatch<any>(this.commonActions.setLoadVisibleTemp(true));
      this.store.dispatch<any>(
        this.transactionAction.setPaymentEffectLookup(
          '/paymenteffect',
          pymntSysSeq
        )
      );
      this.ShowLookup('paymentEffectsLookup');
    }
  };

  loadDetailData(e) {
    if (e.rowType === 'data' && e.columnIndex === 1) {
      this.loadData(e);
    }
  }

  ngOnDestroy() {
    let dt = {
      show: false
    };

    this.store.dispatch<any>(this.transactionAction.loadDealScreenCounts(null));

    this.store.dispatch<any>(
      this.commonActions.setInputData('PAYMENTDATA', dt)
    );

    if (this.dealScreenCountsSubscriber) {
      this.dealScreenCountsSubscriber.unsubscribe();
    }

    super.ngOnDestroy();
  }

  ngOnInit() {
    this.isPaid = this.store.getState().common.inputData.ISPAID;
    this.dataSubscriber = this.subtabDetailData$.subscribe(data => {
      // this.gformDS = data;
      this.prevAmount = data['paymentAmtCV'];
    });

    this.directiveValues = ['paymentAmt', 'paymentAmtCV'];

    this.hidePrivlagesList = true;

    let data = this.store.getState().transaction.inputData.TransactionData;
    //commentRemoved(data, 'DEALDATA');
    this.ccyRate = data.ccyRate;
    this.ccyName = data.ccyCode;
    this.ccySysSeq = data.ccySysSeq;
    this.dealSysSeq = data.sysSeq;
    this.dealBalanceAmt = this.currencyDirectiveFunctions.convertToSimpleValue(
      data.balAmount
    );
    this.dealBalanceAmtCV = this.currencyDirectiveFunctions.convertToSimpleValue(
      data.balAmountCv
    );

    if (this.ccyName) {
    } else this.ccyName = data.ccyName;

    if (data.trxType) {
      switch (data.trxType) {
        case 'T':
          this.dealType = OperationTypeSysSeqEnums.T;
          this.dealExpDate = data.stDate;
          break;
        case 'PB':
          this.dealType = OperationTypeSysSeqEnums.PB;
          this.dealExpDate = data.purchaseDate;
          break;
      }
    }

    this.sysParamsSubscriber = this.sysParams$.subscribe(data => {
      this.sysBaseCurrency = data.sbcCode;
      this.sysParamsRate = data.avgRate;
    });

    this.lookupComponents = [
      new ComponentItem('paymentEffectsLookup', PaymentsEffectLookupComponent, {
        lookupUrl: '',
        targetControls: '',
        targetFields: ''
      })
    ];

    this.create();
    this.initializeForListDataSet();
    this.getList();
    this.gridDataSubscriber = this.gridData$.subscribe(data => {
      if (data.length != 0) {
        this.hideGrid = true;
      }

      this.gridListDS = data;

      this.calculateAmountValues(data);
    });
  }

  get l() {
    return this.gListDetailForm.controls;
  }

  checkAmount() {
    let amt = this.gListDetailForm.controls['paymentAmtCV'].value;

    if (this.isUpdate) {
      amt = amt - this.prevAmount;
    }

    amt = Number.parseFloat(
      this.currencyDirectiveFunctions.convertToSimpleValue(amt)
    );
    // //commentRemoved(
    //   amt,
    //   this.dealContainerData.amtBeforePaymentCv,
    //   'Amounts Compared'
    // );

    if (amt > this.dealContainerData.amtBeforePaymentCv) {
      notify('Sum of Payment Amount is greater than Deal Balance Amount');
      this.gListDetailForm.controls['paymentAmt'].setValue(0);
      this.gListDetailForm.controls['paymentAmtCV'].setValue(0);
      return;
    }
    if (
      amt + this.dealContainerData.paymentsInProcessCv >
      this.dealContainerData.amtBeforePaymentCv
    ) {
      notify('Sum of Payment Amount is greater than Deal Balance Amount');
      this.gListDetailForm.controls['paymentAmt'].setValue(0);
      this.gListDetailForm.controls['paymentAmtCV'].setValue(0);

      return;
    }

    //if((amt + this.dealContainerData.paymentsInProcess) >   )
  }

  getDetailScreenCounts = () => {
    if (this.dealSysSeq) {
      this.store.dispatch<any>(
        this.transactionAction.getDetailScreenCounts(
          this.dealType == OperationTypeSysSeqEnums.T
            ? OperationCommonEnums.TRANSACTION
            : OperationCommonEnums.PARTICIPATION,
          this.dealSysSeq
        )
      );
    } else {
      return;
    }
  };

  // getBasicInformationAmountValues() {

  // }

  calculateAmountValues(data) {
    this.getDetailScreenCounts();
    if (this.dealScreenCountsSubscriber) {
    } else {
      this.dealScreenCountsSubscriber = this.dealScreenCountsData$.subscribe(
        data => {
          let amt = 0;
          let amtCv = 0;

          if (data) {
            this.dealBalanceAmt = data.balanceAmount;
            this.dealBalanceAmtCV = data.balanceAmountCv;
            amt = data.inProcessPaymentAmount;
            amtCv = data.inProcessPaymentAmountCv;
          } else {
            for (let i = 0; i < data.length; i++) {
              const element = data[i];
              if (element.statusDescr != 'Posted') {
                amt += element['paymentAmt'];
                amtCv += element['paymentAmtCV'];
              }
            }
          }

          let rem = this.dealBalanceAmt - amt;
          let remCv = this.dealBalanceAmtCV - amtCv;

          let show = true;

          let dt = {
            amtBeforePayment: this.dealBalanceAmt,
            amtBeforePaymentCv: this.dealBalanceAmtCV,
            paymentsInProcess: amt,
            paymentsInProcessCv: amtCv,
            amtAfterPayment: rem,
            amtAfterPaymentCv: remCv,
            show: show
          };

          this.dealContainerData = dt;
          //commentRemoved(location.pathname);
          if (data && location.pathname.includes('payment')) {
            this.store.dispatch<any>(
              this.commonActions.setInputData('PAYMENTDATA', dt)
            );
          } else {
            let dt = {
              show: false
            };
            this.store.dispatch<any>(
              this.commonActions.setInputData('PAYMENTDATA', dt)
            );
            this.dealContainerData = dt;
          }
        }
      );
    }
  }

  setValuesToDetail() {
    this.gformDS.dealTypeSysSeq = this.dealType;

    if (this.dealType == 1) this.gformDS.trxSysSeq = this.dealSysSeq;
    else this.gformDS.partBoughtSysSeq = this.dealSysSeq;

    this.gformDS.dealBalanceAmt = this.currencyDirectiveFunctions.convertToSimpleValue(
      this.dealBalanceAmt
    );
    this.gformDS.dealBalanceAmtCV = this.currencyDirectiveFunctions.convertToSimpleValue(
      this.dealBalanceAmtCV
    );
    this.gformDS.ccySysSeq = this.ccySysSeq;
    this.gformDS.ccyRate = this.ccyRate;
    this.gformDS.status = 10;
    this.gformDS.maturitySysSeq = null;
    this.gformDS.isEffectsModified = null;
  }

  onSubmit(e) {
    this.directiveValues.forEach(element => {
      this.currencyDirectiveFunctions.savePreviousValues(
        element,
        this.paymentValues,
        this.gListDetailForm
      );
    });

    switch (e.itemData.prvValue) {
      case -9999:
        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        this.showGrid();
        this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        break;
      case -1:
        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        this.gformDS = this.gListDetailForm.value;
        this.create();
        this.submitted = false;
      case 10:
        if (this.isUpdate === false) {
          this.submitted = true;
          if (this.gListDetailForm.invalid) {
            this.resetValues();
            return;
          }
          this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
          this.gformDS = this.gListDetailForm.value;
          this.setValuesToDetail();

          this.save();
          // this.updateVersionNo();
          this.create();
          // this.resetValues();
          this.submitted = false;
        } else {
        }

        break;
      case 20:
        if (this.isUpdate === true) {
          this.submitted = true;
          if (this.gListDetailForm.invalid) {
            this.resetValues();
            return;
          }

          this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
          this.gformDS = this.gListDetailForm.value;
          this.setValuesToDetail();

          this.update();
          // this.updateVersionNo();
          this.create();

          this.submitted = false;
          // this.resetValues();
        } else {
          notify('select record first', 'warning', 500);
        }
        break;
      case 40:
        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        if (this.isUpdate === true) {
          this.gformDS = this.gListDetailForm.value;
          this.setValuesToDetail();

          this.delete();
          this.create();
          this.submitted = false;
          // this.resetValues();
        } else {
          notify('select record first', 'warning', 500);
        }
        break;
      default:
        break;
    }
  }

  checkDateLessThanCheck = (pFirstDate, pSecondDate) => {
    if (pSecondDate < pFirstDate) return true;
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

  checkPaymentDate() {
    let paymentDate = this.gListDetailForm.controls['paymentDate'].value;

    let str =
      this.dealType == OperationTypeSysSeqEnums.T
        ? 'Original Exposure Date.'
        : 'Original Purchase Date.';

    if (this.checkDateLessThanCheck(this.dealExpDate, paymentDate)) {
      notify(
        'The Payment Date should be >= ' +
          str +
          ' Please update the Payment Date.'
      );
      this.gListDetailForm.controls['paymentDate'].setValue('');
    }
    // //commentRemoved(Date.now,"NOW",paymentDate,"DATE", paymentDate > Date.now )
    if (this.checkDateGreaterThanCurrentCheck(paymentDate)) {
      notify(
        'Payment cannot be saved as its payment date does not meet the required criteria. In order to save the payment,first update the payment date to be => deal exposure date and <= current business date.'
      );
      this.gListDetailForm.controls['paymentDate'].setValue('');
    }
  }

  resetValues() {
    this.currencyDirectiveFunctions.resetTheValues(
      this.paymentValues,
      this.gListDetailForm
    );
  }

  initializeForListDataSet = () => {
    this.gListDetailForm = this.formBuilder.group({
      sysSeq: [this.gformDS.sysSeq || ''],
      paymentRefNo: [this.gformDS.paymentRefNo || ''],
      paymentDate: [
        (this.gformDS.paymentDate = this.datePipe.transform(
          this.gformDS.paymentDate,
          'yyyy-MM-dd'
        )),
        Validators.required
      ],
      paymentAmt: [this.gformDS.paymentAmt || '0', Validators.required],
      paymentAmtCV: [this.gformDS.paymentAmtCV || 0],
      statusDescr: [this.gformDS.statusDescr],
      versionNo: [this.gformDS.versionNo]
    });
  };

  counterValueCalc = () => {
    let controlValue = this.gListDetailForm.controls['paymentAmt'].value;
    controlValue = this.currencyDirectiveFunctions.convertToSimpleValue(
      controlValue
    );
    this.gListDetailForm.controls['paymentAmtCV'].setValue(
      controlValue / this.ccyRate
    );

    this.checkAmount();
  };

  ngAfterViewInit() {}
}
