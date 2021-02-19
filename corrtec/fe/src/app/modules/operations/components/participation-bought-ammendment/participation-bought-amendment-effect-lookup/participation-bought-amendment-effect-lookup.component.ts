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

  @ViewChildren(AccordianItemComponent) accordians: QueryList<
    AccordianItemComponent
  >;
  selectindex = '0'; //accordian variable
  isHidden = true; // accordian variable
  isExpand = false; // accordian variable
  isMultiple = false; // accordian variable
  isCollapsible = false; // accordian variable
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

  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public transactionAction: TransactionActions,
    public route: ActivatedRoute,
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

  ngOnDestroy() {
    if (this.compareData) {
      this.compareData.unsubscribe();
    }

    if (this.gridDetailData) {
      this.gridDetailData.unsubscribe();
    }

    if (this.expGridCompare) {
      this.expGridCompare.unsubscribe();
    }

    super.ngOnDestroy();
  }

  ngAfterViewInit() {
    this.compareData = this.gAmendDetail$.subscribe(data => {
      if (data.length > 0) {
        this.gAmendDetailData = data[0];
        this.ccyName = this.gAmendDetailData.bfCcyCode;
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

    this.expGridCompare = this.dealExposureGridData$.subscribe(data => {
      if (data && data.length > 0) {
        this.dealExposureGridData = data;
        this.dealExposureGridData1 = data;

        let arr1 = [];
        let arr2 = [];
        for (let index = 0; index < this.dealExposureGridData.length; index++) {
          const element = this.dealExposureGridData[index];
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
        }
      }
    });

    this.gridDetailData = this.detailGrid$.subscribe(detailGrid => {
      if (detailGrid.length > 0) {
        this.gridListDS = detailGrid;

        let pbAmndSysSeq = this.gridListDS[0].sysSeq;
        this.ccyCode = this.gridListDS[0].ccyCode;
        this.store.dispatch<any>(
          this.commonActions.getAmendEffectiveDetail(
            OperationCommonEnums.PARTICIPATION_AMD,
            pbAmndSysSeq + this.urlAmndCompare
          )
        );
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

  loadData = (e): void => {};
}
