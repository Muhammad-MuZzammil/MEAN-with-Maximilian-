import { NgRedux, select } from '@angular-redux/store';
import { DatePipe, DecimalPipe } from '@angular/common';
import {
  Component,
  ComponentFactoryResolver,
  OnDestroy,
  OnInit,
  QueryList,
  ViewChildren
} from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { CommonActions } from 'app/appstore/common/common.actions';
import { DataService } from 'app/appstore/data.service';
import { TransactionActions } from 'app/appstore/transaction/transaction.actions';
import { AccordianItemComponent } from 'app/modules/common/components/accordian-item/accordian-item.component';
import { LookupComponent } from 'app/modules/common/components/CoreScripts/lookup.component';
import { CurrencyDirectiveFunctions } from 'app/modules/common/directives/currency-directive-functions';
import { CustomDateFormatService } from 'app/modules/common/directives/custom-date-format.service';
import { OperationCommonEnums } from 'app/modules/common/enums-constants/operation-common.enums';
import { TransactionAmendmentEffects } from 'app/modules/operations/components/common/amendment-effects-lookup/transaction-amendment-effects';
@Component({
  selector: 'corr-amendment-effects-lookup',
  templateUrl: './amendment-effects-lookup.component.html',
  styleUrls: ['./amendment-effects-lookup.component.scss']
})
export class AmendmentEffectsLookupComponent
  extends LookupComponent<TransactionAmendmentEffects>
  implements OnInit, OnDestroy {
  private transAmendEffects: string = 'Transaction Amendment Effects Detail';
  @select(['transaction', 'DistributionDetailGrid']) detailGrid$;
  @select(['common', 'effectiveAmndDetail']) gAmendDetail$;
  @select(['transaction', 'TransactionDealInfo']) dealInfo$;
  @select(['common', 'csDetailData']) detailDS$;
  @select(['transaction', 'DealExposureGrid']) dealExposureGridData$: any;
  @select(['transaction', 'DealAmndExposureGrid'])
  dealAmndExposureGridData$: any;
  @select(['sysParams', 'sysParamsDetailData']) sysParams$: any;

  @ViewChildren(AccordianItemComponent) accordians: QueryList<
    AccordianItemComponent
  >; //accordian variable
  selectindex = '0'; //accordian variable
  isHidden = true; // accordian variable
  isExpand = false; // accordian variable
  isMultiple = true; // accordian variable
  isCollapsible = true; // accordian variable
  boolOffice = false; // accordian variable
  showAccordian = false; // accordian variable
  isShowExposureAccordianItem: boolean;
  private transccyName: any;
  transccyNameAff;
  obsDetailDS: any;
  gridListDS: any;
  obDealInfo: any;
  ccyCode;
  prntSysSeq;
  gAmendDetailData: any;
  private dealExposureGridData: any;
  private dealAmndExposureGridData: any;
  private dealExposureGridDataTemp: any;
  private dealAmndExposureGridDataTemp: any;
  private sysParamsCode: any; // this system based currency code is shown in countervalues
  compareData: any;
  gridDetailData: any;
  expGridCompare: any;
  amndSysSeq1;
  transAmndSysSeq;
  expAmnd: any;
  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public transactionAction: TransactionActions,
    private datePipe: DatePipe,
    private decimalPipe: DecimalPipe,
    public currencyDirectiveFunctions: CurrencyDirectiveFunctions,
    public customDateFormatService: CustomDateFormatService,
    public route: ActivatedRoute,
    public dataService: DataService
  ) {
    super(
      store,
      commonActions,
      componentFactoryResolver,
      router,
      route,
      'Transaction Amendment Effects'
    );
    this.dynamicLookupVisible = true;
  }

  ngOnInit() {
    // console.log("RUN HUA ");
    // this.gAmendDetail$.subscribe(data => {
    //   this.gAmendDetailData = data
    // }
    // );
    // this.detailGrid$.subscribe(detailGrid => {
    //   //
    //   if (detailGrid.length > 0) {
    //     this.gridListDS = detailGrid;
    //     console.log(this.gridListDS, "Grid DAta")
    //     // console.log(this.gridListDS[0].sysSeq,"Grid DAta")
    //     let transAmndSysSeq = this.gridListDS[0].sysSeq
    //     this.store.dispatch<any>(
    //       this.commonActions.getAmendEffectiveDetail('/transactionamendment', transAmndSysSeq + '/abc')
    //     )
    //   }
    //   //   ////commentRemoved
    // });
    // // this.obsDetailDS = this.detailDS$.subscribe(dataoriginal => {
    // //   // //commentRemoved(data);
    // //   const data = dataoriginal[dataoriginal.length - 1];
    // //   console.log('transaction detail ', data);
    // ;
    //   this.prntSysSeq = this.store.getState().transaction.inputData.TransactionData.parentTrxSysSeq;
    //   if (this.prntSysSeq) {
    //     this.store.dispatch<any>(
    //       this.transactionAction.getDistDetailGrid(
    //         OperationCommonEnums.TRANSACTION_AMD,
    //         this.prntSysSeq
    //       )
    //     );
    //   }
    // });
  }
  ngAfterViewInit() {
    console.log('RUN HUA ');

    this.compareData = this.gAmendDetail$.subscribe(data => {
      if (data.length > 0) {
        this.gAmendDetailData = data[0];
        console.log('Comapred data', this.gAmendDetailData);
        this.transccyName = this.gAmendDetailData.bfCcyCode;
        this.transccyNameAff = this.gAmendDetailData.afCcyCode;
      }
    });
    /** Subscribing to system parameters */
    this.sysParams$.subscribe(
      (data: {
        sbcCode: any;
        avgRate: any;
        sbc: any;
        isShowApprovalValidityUponApprovalOnDeals: any;
      }) => {
        this.sysParamsCode = data.sbcCode; // this is ccyName
      }
    );

    this.expAmnd = this.dealAmndExposureGridData$.subscribe(dataAmnd => {
      debugger;
      if (dataAmnd && dataAmnd.length > 0) {
        this.dealAmndExposureGridData = dataAmnd;
        this.dealAmndExposureGridDataTemp = dataAmnd;
        this.compareAndExtract(
          this.dealExposureGridDataTemp,
          this.dealAmndExposureGridDataTemp
        );
        console.log(
          this.dealAmndExposureGridData,
          'Transaction Amendment Exposure Grid Data'
        );
      }
    });

    this.expGridCompare = this.dealExposureGridData$.subscribe(data => {
      console.log(data, data.length, 'TRX EXP ');
      if (data && data.length > 0) {
        this.dealExposureGridData = data;
        this.dealExposureGridDataTemp = data;
        console.log(
          this.dealExposureGridData,
          'Transaction Exposure Grid Data'
        );
        // this.dealExposureGridData1 = data;

        // let i = {
        //   ccyName: null,
        //   countervalue: null,
        //   dealDAASysSeq: 128674,
        //   dealDAActorCode: "ASD420",
        //   dealDAActorName: "ASD420",
        //   dealDAActorTypeCode: "CUST",
        //   dealDAActorTypeName: "Customer (Head Office)",
        //   dealSysSeq: 128161,
        //   exposureAmount: 20000,
        //   exposureAmount2: 454499874000,
        //   exposureAmountCv: -31545,
        //   exposureAmountCv2: 454499874000,
        //   gridHeader: "Customer (Head Office) : ASD420",
        //   isGrossLmt: 0,
        //   limitTypeCode: "CSTOVRALIMITNETSB",
        //   limitTypeName: "Customer Overall - Net Limit",
        //   sysCcyName: null
        // }

        // for(var j =0;j < data.length;j++){
        //   if(j<3){
        //     this.dealExposureGridData1.push(i);
        //     continue;
        //   }

        //   this.dealExposureGridData1.push(this.dealExposureGridData[j]);
        // }
        this.compareAndExtract(
          this.dealExposureGridDataTemp,
          this.dealAmndExposureGridDataTemp
        );
      }
    });
    console.log('Subscribe to detail grid');
    this.gridDetailData = this.detailGrid$.subscribe(detailGrid => {
      //

      if (detailGrid.length > 0) {
        this.gridListDS = detailGrid;
        console.log(this.gridListDS, 'Grid DAta');
        this.gridListDS[0]['isSelected'] = 1;
        // console.log(this.gridListDS[0].sysSeq,"Grid DAta")
        this.transAmndSysSeq = this.gridListDS[0].sysSeq;
        this.getAmndDealExposureGrid();
        this.ccyCode = this.gridListDS[0].ccyCode;
        //
        this.amndCompareCall();
        // this.getDealExposureGrid();
      }
      //   ////commentRemoved
    });

    // this.obsDetailDS = this.detailDS$.subscribe(dataoriginal => {
    //   // //commentRemoved(data);
    //   const data = dataoriginal[dataoriginal.length - 1];
    //   console.log('transaction detail ', data);
    // ;
    this.prntSysSeq = this.store.getState().transaction.inputData.TransactionData.parentTrxSysSeq;
    if (this.prntSysSeq) {
      this.store.dispatch<any>(
        this.transactionAction.getDistDetailGrid(
          OperationCommonEnums.TRANSACTION_AMD,
          this.prntSysSeq
        )
      );
    }
    this.getDealExposureGrid();

    // this.getAmndDealExposureGrid();
  }

  compareAndExtract(trxExp, trxAmndExp) {
    console.log(trxExp, trxAmndExp, 'DATA TO COMPARE');
    if (trxExp && trxAmndExp) {
    } else {
      return;
    }
    let arr1 = [];
    let arr2 = [];
    // console.log(data, 'Exposure Grid Data');
    // ;
    for (let index = 0; index < trxExp.length; index++) {
      const element = trxExp[index];
      // console.log(element,'Element')
      for (const key in element) {
        if (element[key] !== trxAmndExp[index][key]) {
          arr1.push(element);
          arr2.push(trxAmndExp[index]);
          break;
        }
      }
    }
    this.dealExposureGridData = arr1;
    this.dealAmndExposureGridData = arr2;
    if (
      this.dealExposureGridData.length == 0 &&
      this.dealAmndExposureGridData.length == 0
    ) {
      this.isShowExposureAccordianItem = false;
      console.log('false');
    }
    console.log('Arry1', arr1);
    console.log('Arry2', arr2);
  }

  amndCompareCall() {
    this.store.dispatch<any>(
      this.commonActions.getAmendEffectiveDetail(
        '/transactionamendment',
        this.transAmndSysSeq + '/amendCompare'
      )
    );
  }

  /**
   * Get Exposure Grid Here TA
   */
  getAmndDealExposureGrid = () => {
    if (this.transAmndSysSeq) {
      this.store.dispatch<any>(
        this.transactionAction.getAmndDealExposureGrid(
          // change this to TRANSACTION_AMENDMENT
          OperationCommonEnums.TRANSACTION_AMENDMENT,
          this.transAmndSysSeq
        )
      );
    }
  };

  /**
   * Get Exposure Grid Here
   */
  getDealExposureGrid = () => {
    if (this.prntSysSeq) {
      this.store.dispatch<any>(
        this.transactionAction.getDealExposureGrid(
          OperationCommonEnums.TRANSACTION,
          this.prntSysSeq
        )
      );
    }
  };

  loadData = (e): void => {
    //
    console.log('Event detail ', e);
    this.transAmndSysSeq = e.data.sysSeq;
    if (this.transAmndSysSeq != this.amndSysSeq1) {
      this.amndCompareCall();
      this.getAmndDealExposureGrid();
      this.getDealExposureGrid();
    }
    this.amndSysSeq1 = e.data.sysSeq;
    // this.setInputData('sysSeq', e.key.sysSeq);
    // this.store.dispatch<any>(this.commonActions.getDetail(this.constructor));
  };
  setRadioButtons(e) {
    console.log(e);
    console.log(this.gridListDS);
    for (let i = 0; i < this.gridListDS.length; i++) {
      if (e.data.sysSeq === this.gridListDS[i].sysSeq) {
        this.gridListDS[i].isSelected = 1;
      } else {
        this.gridListDS[i].isSelected = 0;
      }
    }
  }

  onRowPrepared(e) {
    // ;
    if (e.rowType === 'data') {
      return e.data.isSelected ? 1 : 0;
    }
  }

  /**
   * The ngOnDestroy function is one of an Angular component's life-cycle methods.
   * A lifecycle hook that is called when a directive, pipe, or service is destroyed.
   * Use for any custom cleanup that needs to occur when the instance is destroyed.
   * This method destroy DetailDataSet and lookuphost, and unsubcribe the NewRecord,
   * DetailDataSet,AutoLookupDataSet and LookupResultSet of detail-component
   */
  ngOnDestroy() {
    console.log('Detail onDestroy');

    this.expAmnd.unsubscribe();
    this.compareData.unsubscribe();
    this.gridDetailData.unsubscribe();
    this.expGridCompare.unsubscribe();
    this.store.dispatch(this.transactionAction.loadAmndDealExposureGrid([]));
    this.store.dispatch(this.transactionAction.loadDealExposureGrid([]));
    this.store.dispatch(this.transactionAction.loadDetailGrid([]));
    super.ngOnDestroy();
  }
}
