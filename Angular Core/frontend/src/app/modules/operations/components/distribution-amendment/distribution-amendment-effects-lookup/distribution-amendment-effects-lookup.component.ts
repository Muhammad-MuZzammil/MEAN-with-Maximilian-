import { DistributionAmendment } from '../distribution-amendment';
import {
  Component,
  OnInit,
  ComponentFactoryResolver,
  OnDestroy,
  ViewChildren,
  QueryList,
  ViewChild
} from '@angular/core';
import { NgRedux, select } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { LookupComponent } from 'app/modules/common/components/CoreScripts/lookup.component';
import { TransactionAmendmentEffects } from 'app/modules/operations/components/common/amendment-effects-lookup/transaction-amendment-effects';
import { DataService } from 'app/appstore/data.service';
import { TransactionActions } from 'app/appstore/transaction/transaction.actions';
import { AccordianItemComponent } from 'app/modules/common/components/accordian-item/accordian-item.component';
import { OperationCommonEnums } from 'app/modules/common/enums-constants/operation-common.enums';
import { DxDataGridComponent } from 'devextreme-angular';
import { DatePipe, DecimalPipe } from '@angular/common';
import { CurrencyDirectiveFunctions } from 'app/modules/common/directives/currency-directive-functions';
import { CustomDateFormatService } from 'app/modules/common/directives/custom-date-format.service';
@Component({
  selector: 'corr-distribution-amendment-effects-lookup',
  templateUrl: './distribution-amendment-effects-lookup.component.html',
  styleUrls: ['./distribution-amendment-effects-lookup.component.scss']
})
export class DistributionAmendmentEffectsLookupComponent
  extends LookupComponent<DistributionAmendment>
  implements OnInit, OnDestroy {
  @select(['transaction', 'DistributionDetailGrid']) detailGrid$;
  @select(['common', 'effectiveAmndDetail']) gAmendDetail$;
  @select(['transaction', 'TransactionDealInfo']) dealInfo$;
  @select(['common', 'csDetailData']) detailDS$;
  @select(['transaction', 'DealExposureGrid']) dealExposureGridData$: any;
  @select(['sysParams', 'sysParamsDetailData']) sysParams$: any;
  @ViewChild(DxDataGridComponent) dataGrid: DxDataGridComponent;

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
  obsDetailDS: any;
  gridListDS: any;
  amndSysSeq1;
  obDealInfo: any;
  ccyCode;
  transccyNameAff;
  prntSysSeq;
  gAmendDetailData: any;
  private dealExposureGridData: any;
  private dealExposureGridData1: any;
  private sysParamsCode: any; // this system based currency code is shown in countervalues
  compareData: any;
  uwCurrentSysSeq;
  gridDetailData: any;
  expGridCompare: any;
  msDisType: any;
  amount: any;
  ccyAndAmount: any;
  effcAmount: any;
  effcAmountCcy: any;
  premAmount: any;
  premAmountCcy: any;
  skimAmount: any;
  skimAmountCcy: any;

  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public transactionAction: TransactionActions,
    public route: ActivatedRoute,
    private datePipe: DatePipe,
    private decimalPipe: DecimalPipe,
    public currencyDirectiveFunctions: CurrencyDirectiveFunctions,
    public customDateFormatService: CustomDateFormatService,
    public dataService: DataService
  ) {
    super(
      store,
      commonActions,
      componentFactoryResolver,
      router,
      route,
      'Distribution Amendment Effects'
    );
    this.dynamicLookupVisible = true;
  }

  ngOnInit() {
    let distddd = this.store.getState().common.csDetailData;
    console.log('disttttt ', distddd[0].trxDistSysSeq);
    this.prntSysSeq = distddd[0].trxDistSysSeq;
  }

  ngAfterViewInit() {
    console.log('RUN HUA ');

    this.compareData = this.gAmendDetail$.subscribe(data => {
      if (data.length > 0) {
        this.gAmendDetailData = data[0];
        console.log('Comapred data', this.gAmendDetailData);
        this.transccyName = this.gAmendDetailData.bfCcyCode;
        this.transccyNameAff = this.gAmendDetailData.afCcyCode;
        this.msDisType = this.gAmendDetailData.bfDistType;
        console.log('Distype data', this.msDisType);
        if (this.msDisType !== 4) {
          this.uwCurrentSysSeq = -1;
        }
        this.distTypeSelection();
        this.getDealExposureGrid();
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

    this.expGridCompare = this.dealExposureGridData$.subscribe(data => {
      if (data && data.length > 0) {
        this.dealExposureGridData = data;
        // this.dealExposureGridData.refreshDataGrid();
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

        let arr1 = [];
        let arr2 = [];
        console.log(data, 'Exposure Grid Data');
        // debugger;
        for (let index = 0; index < this.dealExposureGridData.length; index++) {
          const element = this.dealExposureGridData[index];
          // console.log(element,'Element')
          for (const key in element) {
            if (element[key] !== this.dealExposureGridData1[index][key]) {
              arr1.push(element);
              arr2.push(this.dealExposureGridData1[index]);
              break;
            }
          }
        }
        this.dealExposureGridData = arr1;
        this.dealExposureGridData1 = arr2;
        if (
          this.dealExposureGridData.length == 0 &&
          this.dealExposureGridData1.length == 0
        ) {
          this.isShowExposureAccordianItem = false;
          console.log('false');
        }
        console.log('Arry1', arr1);
        console.log('Arry2', arr2);
      } else {
        this.dealExposureGridData = [];
        // this.dealExposureGridData.refreshDataGrid();
      }
    });
    //   console.log('Subscribe to detail grid');
    this.gridDetailData = this.detailGrid$.subscribe(detailGrid => {
      // debugger

      if (detailGrid.length > 0) {
        this.gridListDS = detailGrid;
        console.log(this.gridListDS, 'Grid DAta');
        console.log(this.gridListDS[0].sysSeq, 'Grid DAta');
        this.gridListDS[0]['isSelected'] = 1;
        let distAmndSysSeq = this.gridListDS[0].sysSeq;
        this.ccyCode = this.gridListDS[0].ccyCode;
        if (distAmndSysSeq) {
          this.store.dispatch<any>(
            this.commonActions.getAmendEffectiveDetail(
              '/distributionamend',
              distAmndSysSeq + '/amendCompare'
            )
          );
        }
      }
      //   ////commentRemoved
    });

    // this.obsDetailDS = this.detailDS$.subscribe(dataoriginal => {
    //   // //commentRemoved(data);
    //   const data = dataoriginal[dataoriginal.length - 1];
    //   console.log('transaction detail ', data);
    // debugger;
    // console.log('dist detail ', this.store.getState().transaction.inputData.TransactionDataDist.trxDistSysSeq);

    // debugger;
    if (this.prntSysSeq) {
      this.store.dispatch<any>(
        this.transactionAction.getDistDetailGrid(
          OperationCommonEnums.DISTRIBUTION_AMD,
          this.prntSysSeq
        )
      );
    }
  }
  /**
   * Get Exposure Grid Here
   */
  getDealExposureGrid = () => {
    // debugger;
    if (this.prntSysSeq && this.uwCurrentSysSeq) {
      this.store.dispatch<any>(
        this.transactionAction.getDistributionExposureGrid(
          OperationCommonEnums.DISTRIBUTION_URL,
          this.prntSysSeq,
          this.uwCurrentSysSeq
        )
      );
    }
  };

  loadData = (e): void => {
    console.log('Event detail ', e);
    let amndSysSeq = e.data.sysSeq;
    if (amndSysSeq != this.amndSysSeq1) {
      this.store.dispatch<any>(
        this.commonActions.getAmendEffectiveDetail(
          '/distributionamend',
          amndSysSeq + '/amendCompare'
        )
      );
    }
    this.amndSysSeq1 = e.data.sysSeq;
    // this.setInputData('sysSeq', e.key.sysSeq);
    // this.store.dispatch<any>(this.commonActions.getDetail(this.constructor));
  };
  refreshDataGrid() {
    this.dataGrid.instance.refresh();
  }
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
    // debugger;
    if (e.rowType === 'data') {
      return e.data.isSelected ? 1 : 0;
    }
  }

  /**
   * This function toogle the value of fields on distributon type selection
   * @param e
   */
  distTypeSelection() {
    console.log('Switch Case ');
    console.log(this.msDisType, 'Switch Case type');

    switch (this.msDisType) {
      case 0:
        this.amount = this.corrLocalize('insuranceAmnt');
        this.ccyAndAmount = this.corrLocalize('insuranceAmntCcy');
        this.effcAmount = this.corrLocalize('effectiveInsuranceAmount');
        this.effcAmountCcy = this.corrLocalize('effectiveInsuranceAmountCcy');
        this.premAmount = this.corrLocalize('insurancePremiumAmount');
        this.premAmountCcy = this.corrLocalize('insurancePremiumAmountCcy');
        this.skimAmount = this.corrLocalize('insuranceSkimAmount');
        this.skimAmountCcy = this.corrLocalize('insuranceSkimAmountCcy');
        console.log('Switch Case Insurance');

        break;

      case 1:
        this.amount = this.corrLocalize('partBoughtAmount');
        this.ccyAndAmount = this.corrLocalize('partBoughtAmountCcy');
        this.effcAmount = this.corrLocalize('effectiveParticipationAmount');
        this.effcAmountCcy = this.corrLocalize(
          'effectiveParticipationAmountCcy'
        );
        this.premAmount = this.corrLocalize('ParticipationPremiumAmount');
        this.premAmountCcy = this.corrLocalize('ParticipationPremiumAmountCcy');
        this.skimAmount = this.corrLocalize('participationSkimAmount');
        this.skimAmountCcy = this.corrLocalize('participationSkimAmountCcy');

        break;

      case 2:
        this.amount = this.corrLocalize('guaranteeAmnt');
        this.ccyAndAmount = this.corrLocalize('guaranteeAmntCcy');
        this.effcAmount = this.corrLocalize('effectiveGuaranteeAmount');
        this.effcAmountCcy = this.corrLocalize('effectiveGuaranteeAmountCcy');
        this.premAmount = this.corrLocalize('guaranteePremiumAmount');
        this.premAmountCcy = this.corrLocalize('guaranteePremiumAmountCcy');
        this.skimAmount = this.corrLocalize('guaranteeSkimAmount');
        this.skimAmountCcy = this.corrLocalize('guaranteeSkimAmountCcy');
        break;

      case 3:
        this.amount = this.corrLocalize('distAmnt');
        this.ccyAndAmount = this.corrLocalize('distAmntCcy');
        this.effcAmount = this.corrLocalize('effectiveDistributionAmount');
        this.effcAmountCcy = this.corrLocalize(
          'effectiveDistributionAmountCcy'
        );
        this.premAmount = this.corrLocalize('distPremiumAmount');
        this.premAmountCcy = this.corrLocalize('distPremiumAmountCcy');
        this.skimAmount = this.corrLocalize('distributionSkimAmount');
        this.skimAmountCcy = this.corrLocalize('distributionSkimAmountCcy');
        break;

      case 5:
        this.amount = this.corrLocalize('insuranceAmnt');
        this.ccyAndAmount = this.corrLocalize('insuranceAmntCcy');
        this.effcAmount = this.corrLocalize('effectiveInsuranceAmount');
        this.effcAmountCcy = this.corrLocalize('effectiveInsuranceAmountCcy');
        this.premAmount = this.corrLocalize('insurancePremiumAmount');
        this.premAmountCcy = this.corrLocalize('insurancePremiumAmountCcy');
        this.skimAmount = this.corrLocalize('insuranceSkimAmount');
        this.skimAmountCcy = this.corrLocalize('insuranceSkimAmountCcy');

        break;
    }
    // debugger;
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

    this.compareData.unsubscribe();
    this.gridDetailData.unsubscribe();
    this.expGridCompare.unsubscribe();

    super.ngOnDestroy();
  }
}
