import {
  Component,
  OnInit,
  ComponentFactoryResolver,
  OnDestroy,
  AfterViewInit,
  AfterContentChecked,
  AfterContentInit
} from '@angular/core';
import { LookupComponent } from 'app/modules/common/components/CoreScripts/lookup.component';
import { PaymentEffectsLookup } from './payments-effect-lookup';
import { NgRedux, select } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { TransactionActions } from 'app/appstore/transaction/transaction.actions';
import { DataService } from 'app/appstore/data.service';
import { TabHostDirective } from 'app/modules/common/components/Host/tab-host.directive';
import {
  localizeDetailData,
  CurrencyDirectiveFunctions
} from 'app/modules/common/directives/currency-directive-functions';
import { DecimalPipe } from '@angular/common';
import notify from 'devextreme/ui/notify';
import { SubtabActions } from 'app/appstore/subtab/subtab.actions';
import { custom } from 'devextreme/ui/dialog';

@Component({
  selector: 'corr-payments-effect-lookup',
  templateUrl: './payments-effect-lookup.component.html',
  styleUrls: ['./payments-effect-lookup.component.scss']
})
export class PaymentsEffectLookupComponent
  extends LookupComponent<PaymentEffectsLookup>
  implements
    OnInit,
    OnDestroy,
    AfterViewInit,
    AfterContentInit,
    AfterContentChecked {
  @select(['transaction', 'paymentEffectLookup']) paymentEffectLookupData$: any;
  @select(['sysParams', 'sysParamsDetailData']) sysParams$;
  @select(['common', 'validationmsg']) validationmsg$;
  validationMsg: string = null;
  detailData: any;
  isNotPosted: any;
  paymentStatus: any;
  baseCcyCode: any;
  dataSubscriber: any;
  sysParamsSubscriber: any;
  tfsRefNo: any;
  contrRefNo: any;
  localizeData: any;
  isPaid: any = false;
  isVerified: any = false;
  private values = {};
  amountValues: any;
  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public transactionAction: TransactionActions,
    public subTabActions: SubtabActions,
    public route: ActivatedRoute,
    public dataService: DataService,
    public decimalPipe: DecimalPipe,
    public currencyDirectiveFunctions: CurrencyDirectiveFunctions
  ) {
    super(
      store,
      commonActions,
      componentFactoryResolver,
      router,
      route,
      'Payment Effects'
    );
    this.localizeData = localizeDetailData;
  }

  subscribeData() {
    {
      this.dataSubscriber = this.paymentEffectLookupData$.subscribe(data => {
        //commentRemoved(data, 'DATA -> payment Effect');
        if (data.corrdata) {
          //this.detailData = data.corrdata[0];
          this.detailData = this.localizeData(data.corrdata[0], {
            beforePaymentExpAmt: 2,
            beforePaymentExpAmtCV: 2,
            reduceByAmt: 2,
            reduceByAmtCV: 2,
            afterPaymentExpAmt: 2,
            afterPaymentExpAmtCV: 2,
            dealBalanceAmt: 2,
            dealBalanceAmtCV: 2,
            paymentAmt: 2,
            paymentAmtCV: 2,
            afterDealBalanceAmt: 2,
            afterDealBalanceAmtCV: 2
          });

          console.log(this.detailData, 'DETAIL DATA ...');
          console.log(data.corrdata, 'DETAIL DATA ...');
          this.paymentStatus = this.store.getState().common.inputData.paymentStatus;
          this.isNotPosted = this.paymentStatus != 260;
          if (this.paymentStatus == 30) {
            this.isVerified = true;
          }
          this.lookupDS = data.corrdata;
          console.log(data.corrdata, 'DETAIL DATA ...');
          // console.log(document.getElementById("dealContractRefNo"));
          // console.log(document.getElementById("dealContractRefNo").innerHTML);
          this.store.dispatch<any>(
            this.commonActions.setLoadVisibleTemp(false)
          );
        }
      });
    }
  }

  ngAfterViewInit() {
    // console.log(document.querySelector(".dealContractRefNo"),"DEAL REF SPAN");
    // this.detailData = new Object() as PaymentEffectsLookup;
    // this.lookupDS = [];
    // this.subscribeData();
  }
  ngAfterContentInit() {
    // console.log(document.getElementById('dealContractRefNo'), 1);
    // console.log(document.getElementById('dealContractRefNo').innerHTML, 1);
    // console.log(document.getElementById('dealContractRefNo').outerHTML, 1);
    // console.log(this.detailData, 1);
  }

  ngAfterContentChecked() {
    // if (document.getElementById('dealContractRefNo')) {
    //   console.log(document.getElementById('dealContractRefNo'), 2);
    //   console.log(document.getElementById('dealContractRefNo').innerHTML, 2);
    //   let xxx = document
    //     .getElementById('dealContractRefNo')
    //     .innerHTML.split(':');
    //   console.log(xxx);
    //   if (xxx[1] && xxx[1].trim() != '') {
    //     // debugger;
    //   }
    //   console.log(document.getElementById('dealContractRefNo').outerHTML, 2);
    //   console.log(this.detailData, 2);
    // }
  }

  ngOnInit() {
    super.ngOnInit();
    this.store.dispatch<any>(this.commonActions.setValidationMsg(''));
    this.validationmsg$.subscribe(data => {
      if (data) {
        this.validationMsg = data;
      }
    });
    this.isPaid = this.store.getState().common.inputData.ISPAID;

    this.detailData = new Object() as PaymentEffectsLookup;
    this.lookupDS = [];
    this.subscribeData();
    this.amountValues = [
      'beforePaymentExpAmtCV',
      'reduceByAmtCV',
      'afterPaymentExpAmtCV',
      'beforePaymentExpAmt',
      'reduceByAmt',
      'afterPaymentExpAmt',
      'dealBalanceAmt',
      'dealBalanceAmtCV',
      'paymentAmt',
      'paymentAmtCV',
      'afterDealBalanceAmt',
      'afterDealBalanceAmtCV'
    ];

    this.sysParamsSubscriber = this.sysParams$.subscribe(data => {
      this.baseCcyCode = data.sbcCode;
      // this.sysParamsRate = data.avgRate;
    });
    // this.baseCcyCode = 'USD';
  }

  postPayment(isOverriden?) {
    let url = '/paymenteffect/' + this.detailData.paymentSysSeq + '/post';
    let temp = [];
    // temp = [...this.lookupDS];
    // this.amountValues.forEach(e => {
    //   for (let index = 0; index < this.lookupDS.length; index++) {
    //     temp.push(this.lookupDS[index]);
    //     const element = temp[index];
    //     temp[index][e] = this.currencyDirectiveFunctions.convertToSimpleValue(
    //       element[e]
    //     );
    //   }
    // });

    for (let index = 0; index < this.lookupDS.length; index++) {
      const element = this.lookupDS[index];
      this.amountValues.forEach(e => {
        this.lookupDS[index][
          e
        ] = this.currencyDirectiveFunctions.convertToSimpleValue(element[e]);
      });
    }
    this.store.dispatch<any>(this.commonActions.setLoadVisibleTemp(true));
    //commentRemoved(temp, this.lookupDS, 'DATA');
    let params = {
      isOverriddenDistAmendExists: isOverriden ? true : false
    };
    this.dataService.postWithParams(url, this.lookupDS, params).subscribe(
      data => {
        this.store.dispatch<any>(this.commonActions.setLoadVisibleTemp(false));
        this.closePopup();
        //commentRemoved(data, 'DATA');
        notify(data.msg, 'success', 500);
        // this.corrNotify("HELLO", 'warning', 500);
        this.store.dispatch<any>(this.commonActions.errormsg(data.msg));
        this.store.dispatch<any>(this.subTabActions.getList());
      },
      err => {
        console.log(err, 'NOOOOOOOOOO');
        let apierror = err.error.apierror;
        if (apierror.subErrors) {
          let subError = apierror.subErrors[0].errorCode;
          if (subError === 10) {
            this.ShowDialogBoxOnDistributionAmmendmentExists(apierror.message);
          }
        } else if (apierror.message) {
          this.corrNotify(err.error.apierror.message, 'warning', 3000);
          // notify(err.error.apierror.message, 'warning', 500);
        } else {
          notify('Something went wrong.', 'warning', 500);
        }
        this.store.dispatch<any>(this.commonActions.setLoadVisibleTemp(false));
      }
    );
  }

  closePopup() {
    this.store.dispatch<any>(this.commonActions.setValidationMsg(''));
    super.closePopup();
  }

  deletePayment() {
    this.store.dispatch<any>(this.commonActions.setInputData('versionNo', 0));
    this.store.dispatch<any>(
      this.commonActions.setInputData('sysSeq', this.detailData.paymentSysSeq)
    );
    this.store.dispatch<any>(
      this.commonActions.setInputData('actionUrl', '/payment')
    );
    this.store.dispatch<any>(this.commonActions.deleteRecord());
    this.closePopup();
  }

  cancelPayment() {
    this.dataService
      .post('/paymenteffect/cancel/' + this.detailData.paymentSysSeq, {})
      .subscribe(data => {
        this.closePopup();
        notify(data.msg, 'success', 500);
        this.store.dispatch<any>(this.commonActions.errormsg(data.msg));
        this.store.dispatch<any>(this.subTabActions.getList());
      });
  }

  ngOnDestroy() {
    if (this.dataSubscriber) {
      this.dataSubscriber.unsubscribe();
    }
    super.ngOnDestroy();
  }

  ShowDialogBoxOnDistributionAmmendmentExists(msg) {
    let myDialog = custom({
      title: 'Un Approved Amendments',
      messageHtml: '<p>' + msg + '</p>',
      buttons: [
        {
          text: 'Yes',
          onClick: e => {
            this.postPayment(true);
            myDialog.hide();
            return { buttonText: e.component.option('text') };
          }
        },
        {
          text: 'No',
          onClick: e => {
            this.closePopup();
            return { buttonText: e.component.option('text') };
          }
        }
      ]
    });
    myDialog.show();
  }
}
