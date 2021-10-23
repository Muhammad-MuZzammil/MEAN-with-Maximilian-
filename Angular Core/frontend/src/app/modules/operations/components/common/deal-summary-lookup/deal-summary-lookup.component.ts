import { Component, OnInit, ComponentFactoryResolver } from '@angular/core';
import { LookupComponent } from 'app/modules/common/components/CoreScripts/lookup.component';
import { NgRedux, select } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { TransactionActions } from 'app/appstore/transaction/transaction.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { DataService } from 'app/appstore/data.service';
import {
  localizeDetailData,
  CurrencyDirectiveFunctions
} from 'app/modules/common/directives/currency-directive-functions';
import { DecimalPipe } from '@angular/common';
import { TableEnums } from 'app/modules/common/enums-constants/table-enum.enum';

@Component({
  selector: 'corr-deal-summary-lookup',
  templateUrl: './deal-summary-lookup.component.html',
  styleUrls: ['./deal-summary-lookup.component.scss'],
  providers: [DecimalPipe]
})
export class DealSummaryLookupComponent extends LookupComponent<any>
  implements OnInit {
  @select(['sysParams', 'sysParamsDetailData']) sysParams$: any;
  @select(['common', 'csDetailData']) transactionDetailDS$: any;
  @select(['transaction', 'dealScreenCountsData']) dealScreenCountsData$: any;

  bidData: any;
  sysParamsCode: any;
  trxCurrencyCode: any;
  amountValues: any;
  localizeData: any;
  detailData: any;
  bidDataForRiskReduction: any;
  bidAmountData: any;
  private dealScreenCountsSubscriber: any;
  localizedZero: any;
  showNA: any;

  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    public transactionActions: TransactionActions,
    componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public activatedRoute: ActivatedRoute,
    public dataService: DataService,
    public decimalPipe: DecimalPipe,
    public currencyDirectiveFunctions: CurrencyDirectiveFunctions
  ) {
    super(
      store,
      commonActions,
      componentFactoryResolver,
      router,
      activatedRoute
    );
    this.localizeData = localizeDetailData;
  }

  ngOnInit() {
    this.localizedZero = this.currencyDirectiveFunctions.localizeAmount(0, 2);
    this.showNA = this.localizedZero;

    /** Subscribing to system parameters */
    this.sysParams$.subscribe((data: { sbcCode: any }) => {
      this.sysParamsCode = data.sbcCode;
    });

    /** Subscribing to transaction store */
    this.transactionDetailDS$.subscribe(dataoriginal => {
      const data = dataoriginal[dataoriginal.length - 1];

      this.trxCurrencyCode = data.ccyName;
    });
    this.dynamicLookupVisible = true;
    this.getBidSummary();
    super.ngOnInit();

    this.amountValues = [
      'linkedCreditDealAmount',
      'linkedCreditDealAmountCv',
      'inProcessCreditDealAmount',
      'inProcessCreditDealAmountCv',
      'postedPaymentAmount',
      'postedPaymentAmountCv',
      'balanceAmount',
      'balanceAmountCv',
      'riskReduction',
      'purchaseAmount',
      'purchaseAmountCv',
      'amount',
      'amountCv'
    ];
  }

  ngOnDestroy() {
    if (this.dealScreenCountsSubscriber) {
      this.dealScreenCountsSubscriber.unsubscribe();
    }
  }

  getBidSummary = () => {
    let sysSeq = this.store.getState().common.inputData.bidTrxSysSeq;
    let bidDistSysSeq = this.store.getState().common.inputData.bidTrxDistSysSeq;
    let trxType = this.store.getState().common.inputData.trxType;
    let tableId = this.store.getState().common.inputData.tableId;

    if (trxType === 'T') {
      this.dataService
        .getDetail('/transaction/bidsummary', sysSeq)
        .subscribe(data => {
          if (data.corrdata) {
            this.bidAmountData = this.localizeData(data.corrdata, {
              bidInprocessAmount: 2,
              bidInprocessAmountCv: 2,
              bidDetchAmount: 2,
              bidDetchAmountCv: 2,
              maxTrxAmount: 2,
              maxTrxAmountCv: 2,
              postedPaymentAmount: 2,
              postedPaymentAmountCv: 2,
              bidBalanceAmount: 2,
              bidBalanceAmountCv: 2,
              bidRiskReductionAmount: 2,
              bidRiskReductionAmountCv: 2
            });
          }
        });
    } else if (trxType === 'PB') {
      this.dataService
        .getDetail('/partbought/bidsummary', sysSeq)
        .subscribe(data => {
          if (data.corrdata) {
            this.bidAmountData = this.localizeData(data.corrdata, {
              bidInprocessAmount: 2,
              bidInprocessAmountCv: 2,
              bidDetchAmount: 2,
              bidDetchAmountCv: 2,
              purchaseAmount: 2,
              purchaseAmountCv: 2,
              postedPaymentAmount: 2,
              postedPaymentAmountCv: 2,
              bidBalanceAmount: 2,
              bidBalanceAmountCv: 2,
              bidRiskReductionAmount: 2,
              bidRiskReductionAmountCv: 2
            });
          }
        });
    } else if (trxType === 'D') {
      this.dataService
        .getDetail('/distribution/bidsummary', bidDistSysSeq)
        .subscribe(data => {
          if (data.corrdata) {
            this.bidAmountData = this.localizeData(data.corrdata, {
              bidInprocessAmount: 2,
              bidInprocessAmountCv: 2,
              bidDetchAmount: 2,
              bidDetchAmountCv: 2,
              amount: 2,
              amountCv: 2,
              postedPaymentAmount: 2,
              postedPaymentAmountCv: 2,
              bidBalanceAmount: 2,
              bidBalanceAmountCv: 2,
              bidRiskReductionAmount: 2,
              bidRiskReductionAmountCv: 2
            });
          }
        });
    }
  };
}
