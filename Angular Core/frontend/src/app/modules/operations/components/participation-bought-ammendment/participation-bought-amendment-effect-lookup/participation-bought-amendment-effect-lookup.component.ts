import { NgRedux, select } from '@angular-redux/store';
import {
  Component,
  OnInit,
  OnDestroy,
  ComponentFactoryResolver,
  QueryList,
  ViewChildren
} from '@angular/core';
import { Router, ActivatedRoute } from '@angular/router';
import { CommonActions } from 'app/appstore/common/common.actions';
import { DataService } from 'app/appstore/data.service';
import { TransactionActions } from 'app/appstore/transaction/transaction.actions';
import { AccordianItemComponent } from 'app/modules/common/components/accordian-item/accordian-item.component';
import { LookupComponent } from 'app/modules/common/components/CoreScripts/lookup.component';
import { CurrencyDirectiveFunctions } from 'app/modules/common/directives/currency-directive-functions';
import { OperationCommonEnums } from 'app/modules/common/enums-constants/operation-common.enums';

@Component({
  selector: 'corr-participation-bought-amendment-effect-lookup',
  templateUrl: './participation-bought-amendment-effect-lookup.component.html'
})
export class ParticipationBoughtAmendmentEffectLookupComponent
  extends LookupComponent<any>
  implements OnInit, OnDestroy {
  private readonly urlAmndCompare: string = '/amendCompare';
  public PbAmendEffects: string =
    'Participation Bought Amendment Effects Detail';

  @select(['transaction', 'DistributionDetailGrid']) detailGrid$;
  @select(['common', 'effectiveAmndDetail']) gAmendDetail$;
  @select(['transaction', 'TransactionDealInfo']) dealInfo$;
  @select(['common', 'csDetailData']) detailDS$;
  @select(['sysParams', 'sysParamsDetailData']) sysParams$: any;
  @select(['transaction', 'DealExposureGrid']) dealExposureGridData$: any;
  @select(['transaction', 'DealAmndExposureGrid'])
  dealAmndExposureGridData$: any;

  @ViewChildren(AccordianItemComponent) accordians: QueryList<
    AccordianItemComponent
  >;
  selectindex = '0'; //accordian variable
  isHidden = true; // accordian variable
  isExpand = false; // accordian variable
  isMultiple = true; // accordian variable
  isCollapsible = true; // accordian variable
  boolOffice = false; // accordian variable
  showAccordian = false; // accordian variable
  obsDetailDS: any;
  gridListDS: any;
  obDealInfo: any;
  parentPbSysSeq: any;
  gAmendDetailData: any;
  compareData: any;
  gridDetailData: any;
  ccyName: any;
  sysParamsCode: any;
  ccyCode: any;
  expGridCompare: any;
  dealExposureGridData: any;
  dealExposureGridData1: any;
  isShowExposureAccordianItem: boolean;
  amndSysSeq1: any;
  transccyNameAff: any;
  dealAmndExposureGridData: any;
  dealAmndExposureGridDataTemp: any;
  private dealExposureGridDataTemp: any;
  expAmnd: any;
  transccyName: any;
  pbAmndSysSeq: any;

  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public transactionAction: TransactionActions,
    public route: ActivatedRoute,
    public currencyDirectiveFunctions: CurrencyDirectiveFunctions,
    public dataService: DataService
  ) {
    super(
      store,
      commonActions,
      componentFactoryResolver,
      router,
      route,
      'Participation Bought Amendment Effects'
    );
    this.dynamicLookupVisible = true;
  }

  ngOnInit() {}

  ngOnDestroy() {
    this.expAmnd.unsubscribe();
    this.compareData.unsubscribe();
    this.gridDetailData.unsubscribe();
    this.expGridCompare.unsubscribe();
    this.store.dispatch(this.transactionAction.loadAmndDealExposureGrid([]));
    this.store.dispatch(this.transactionAction.loadDealExposureGrid([]));
    this.store.dispatch(this.transactionAction.loadDetailGrid([]));
    super.ngOnDestroy();
  }

  ngAfterViewInit() {
    this.compareData = this.gAmendDetail$.subscribe(data => {
      if (data.length > 0) {
        this.gAmendDetailData = data[0];
        this.transccyName = this.gAmendDetailData.bfCcyCode;
        this.transccyNameAff = this.gAmendDetailData.afCcyCode;
      }
    });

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
      if (dataAmnd && dataAmnd.length > 0) {
        this.dealAmndExposureGridData = dataAmnd;
        this.dealAmndExposureGridDataTemp = dataAmnd;
        this.compareAndExtract(
          this.dealExposureGridDataTemp,
          this.dealAmndExposureGridDataTemp
        );
      }
    });

    this.expGridCompare = this.dealExposureGridData$.subscribe(dataAmnd => {
      if (dataAmnd && dataAmnd.length > 0) {
        this.dealAmndExposureGridData = dataAmnd;
        this.dealAmndExposureGridDataTemp = dataAmnd;
        this.compareAndExtract(
          this.dealExposureGridDataTemp,
          this.dealAmndExposureGridDataTemp
        );
      }
    });

    this.gridDetailData = this.detailGrid$.subscribe(detailGrid => {
      if (detailGrid.length > 0) {
        this.gridListDS = detailGrid;

        this.gridListDS[0]['isSelected'] = 1;

        this.pbAmndSysSeq = this.gridListDS[0].sysSeq;
        this.getAmndDealExposureGrid();
        this.ccyCode = this.gridListDS[0].ccyCode;

        this.amndCompareCall();
      }
    });

    this.parentPbSysSeq = this.store.getState().transaction.inputData.TransactionData.parentPbSysSeq;

    if (this.parentPbSysSeq) {
      this.store.dispatch<any>(
        this.transactionAction.getDistDetailGrid(
          OperationCommonEnums.PARTICIPATION_AMD,
          this.parentPbSysSeq
        )
      );
    }
    this.getDealExposureGrid();
  }

  compareAndExtract(trxExp, trxAmndExp) {
    if (trxExp && trxAmndExp) {
    } else {
      return;
    }
    let arr1 = [];
    let arr2 = [];

    for (let index = 0; index < trxExp.length; index++) {
      const element = trxExp[index];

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
    }
  }

  amndCompareCall() {
    this.store.dispatch<any>(
      this.commonActions.getAmendEffectiveDetail(
        '/partboughtammendment',
        this.pbAmndSysSeq + '/amendCompare'
      )
    );
  }

  /**
   * Get Exposure Grid Here TA
   */
  getAmndDealExposureGrid = () => {
    if (this.pbAmndSysSeq) {
      this.store.dispatch<any>(
        this.transactionAction.getAmndDealExposureGrid(
          OperationCommonEnums.PARTICIPATION_AMD,
          this.pbAmndSysSeq
        )
      );
    }
  };

  getDealExposureGrid = () => {
    if (this.parentPbSysSeq) {
      this.store.dispatch<any>(
        this.transactionAction.getDealExposureGrid(
          OperationCommonEnums.PARTICIPATION,
          this.parentPbSysSeq
        )
      );
    }
  };

  loadData = (e): void => {
    this.pbAmndSysSeq = e.data.sysSeq;
    if (this.pbAmndSysSeq != this.amndSysSeq1) {
      this.amndCompareCall();
      this.getAmndDealExposureGrid();
      this.getDealExposureGrid();
    }
    this.amndSysSeq1 = e.data.sysSeq;
  };

  setRadioButtons(e) {
    for (let i = 0; i < this.gridListDS.length; i++) {
      if (e.data.sysSeq === this.gridListDS[i].sysSeq) {
        this.gridListDS[i].isSelected = 1;
      } else {
        this.gridListDS[i].isSelected = 0;
      }
    }
  }

  onRowPrepared(e) {
    if (e.rowType === 'data') {
      return e.data.isSelected ? 1 : 0;
    }
  }
}
