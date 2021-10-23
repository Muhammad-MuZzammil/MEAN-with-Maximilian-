import {
  Component,
  OnInit,
  OnDestroy,
  ComponentFactoryResolver,
  ViewChildren,
  QueryList
} from '@angular/core';
import { DetailComponent } from 'app/modules/common/components/CoreScripts/detail.component';
import { NgRedux, select } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { FormBuilder } from '@angular/forms';
import { DialogService } from 'app/modules/common/services/dialog.service';
import { DealInfo } from './deal-info';
import { ComponentItem } from 'app/modules/common/components/Host/component-host-item';
import { TransactionLookupComponent } from '../../transaction/transaction-lookup/transaction-lookup.component';
import { DatePipe, DecimalPipe } from '@angular/common';
import { ViewMoreDetailComponent } from '../view-more-detail/view-more-detail.component';
import { TransactionActions } from 'app/appstore/transaction/transaction.actions';
import { OperationCommonEnums } from 'app/modules/common/enums-constants/operation-common.enums';
import {
  localizeDetailData,
  CurrencyDirectiveFunctions
} from 'app/modules/common/directives/currency-directive-functions';
import { AccordianItemComponent } from 'app/modules/common/components/accordian-item/accordian-item.component';
@Component({
  selector: 'corr-deal-info',
  templateUrl: './deal-info.component.html',
  styleUrls: ['./deal-info.component.scss'],
  providers: [DatePipe, DecimalPipe]
})
export class DealInfoComponent extends DetailComponent<DealInfo>
  implements OnInit, OnDestroy {
  @select(['transaction', 'TransactionDealInfo']) dealInfo$;
  @select(['transaction', 'isdealType']) isDealType$;
  @select(['transaction', 'DealExposureGrid']) dealExposureGridData$: any;
  @select(['sysParams', 'sysParamsDetailData']) sysParams$;
  @ViewChildren(AccordianItemComponent) accordians: QueryList<
    AccordianItemComponent
  >; //accordian variable
  selectindex = '-1'; //accordian variable
  isHidden = true; // accordian variable
  isExpand = false; // accordian variable
  isMultiple = true; // accordian variable
  isCollapsible = true; // accordian variable
  boolOffice = false; // accordian variable
  showAccordian = false; // accordian variable
  textModeValue = 'ALPHA';

  // TransTargetControls:any;
  // // TransTargetFields:any;
  // gDealDS = new Object() as DealInfo;
  gDealDS: any;
  viewMoreDetailControls: any;
  viewMoreDetailFields: any;
  isDeal: any;
  isDealInfo: boolean;
  nameAccordian;
  exposureAccordian;
  counterCcyCode: any;
  localizeDetailData: any;
  localizeFieldsMap = {};
  /** Deal Exposure Grid Subscriber */
  private dealExposureGridData: any;
  private exposureGridDirectiveValues: any;

  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public route: ActivatedRoute,
    private formBuilder: FormBuilder,
    public dialogService: DialogService,
    private datePipe: DatePipe,
    public transactionAction: TransactionActions,
    public decimalPipe: DecimalPipe,
    public currencyDrectiveFunctions: CurrencyDirectiveFunctions
  ) {
    super(store, commonActions, componentFactoryResolver, router, route);
    this.localizeDetailData = localizeDetailData.bind(this);
    this.gObjName = 'DEALINFO';
    this.localizeFieldsMap = {
      maxTrxAmount: 2,
      maxTrxAmountCv: 2,
      balAmount: 2,
      balAmountCv: 2,
      anulizeFeeBpa: 2,
      anulizeFee: 2,
      anulizeFeeCntrval: 2
    };
  }

  ngOnInit() {
    // this.getDetail();
    /** This array consist of Exposure Grid Amount Fields */
    this.exposureGridDirectiveValues = ['exposureAmount', 'exposureAmountCv'];

    this.isDealType$.subscribe(dealT => {
      debugger;
      this.isDeal = dealT;
      if (this.isDeal == 'T' || this.isDeal == 'TA') {
        this.isDealInfo = true;
      } else {
        this.isDealInfo = false;
      }
    });
    // this.isDeal= this.store.getState().common.inputData.isDealType;

    this.sysParams$.subscribe(paramdata => {
      this.counterCcyCode = paramdata.sbcCode;
    });

    this.dealInfo$.subscribe(data => {
      debugger;
      if (data != null) {
        this.gDealDS = data;
        this.gDealDS = this.localizeDetailData(data, this.localizeFieldsMap);
        this.store.dispatch(
          this.commonActions.setInputData('distPrntStatus', data.status)
        );
        //////commentRemoved
        this.initializeDataSet();
        debugger;
        if (this.isDeal == 'T') {
          this.nameAccordian = this.corrLocalize('transactionInfo');
          this.exposureAccordian = this.corrLocalize('transactionExposure');
          console.log('T');
          this.getDealExposureGrid();
        } else if (this.isDeal == 'TA') {
          this.nameAccordian = this.corrLocalize('transactionAmndInfo');
          this.exposureAccordian = this.corrLocalize('transactionAmndExposure');
          console.log('T');
          this.getAmndDealExposureGrid();
        } else if (this.isDeal == 'PB') {
          this.nameAccordian = this.corrLocalize('partBoughtInfo');
          this.exposureAccordian = this.corrLocalize('partBoughtExposures');
          console.log('PB');
          this.getDealExposureGridPB();
        } else {
          this.nameAccordian = this.corrLocalize('partBoughtAmndInfo');
          this.exposureAccordian = this.corrLocalize('partBoughtAmndExposures');
          console.log('PBA');
          this.getDealExposureGridPartBoughtAmendment();
        }
        this.dealExposureGridData$.subscribe(data => {
          if (data.length !== 0) {
            this.dealExposureGridData = data;
          }
        });

        this.store.dispatch<any>(
          this.transactionAction.setCpAndBranchId(
            this.gDealDS.branchSysSeq,
            this.gDealDS.cpSysSeq
          )
        );
      }
    });
    this.viewMoreDetailControls = '';
    this.viewMoreDetailFields = '';
    this.lookupComponents = [
      // View More Details Link -> Below Counter Party Code
      new ComponentItem('viewMoreDetails', ViewMoreDetailComponent, {
        lookupUrl: '/viewmoredetails',
        targetControls: this.viewMoreDetailControls,
        targetFields: this.viewMoreDetailFields
      })
    ];
    // this.TransTargetControls='tranSysSeq'
    // this.TransTargetFields='sysSeq'

    // this.lookupComponents = [
    //   new ComponentItem('TransactionLookup', TransactionLookupComponent, {
    //     lookupUrl: '/transaction',
    //     targetControls: this.TransTargetControls,
    //     targetFields: this.TransTargetFields
    //   })
    // ];

    // this.ShowLookup('TransactionLookup');

    //  //commentRemoved("Transdata: ",this.store.getState().common.inputData.TransParentData);
  }

  initializeDataSet = () => {
    this.gDetailForm = this.formBuilder.group({
      sysSeq: [this.gDealDS.sysSeq || ''],
      contrRefNo: [this.gDealDS.contrRefNo || ''],
      tfsRefNo: [this.gDealDS.tfsRefNo || ''],
      statusDescr: [this.gDealDS.statusDescr || ''],
      cpName: [this.gDealDS.cpName || ''],
      stDate: [
        (this.gDealDS.stDate = this.datePipe.transform(
          this.gDealDS.stDate,
          'yyyy-MM-dd'
        ))
      ],

      matDate: [
        (this.gDealDS.matDate = this.datePipe.transform(
          this.gDealDS.matDate,
          'yyyy-MM-dd'
        )) || null
      ],
      origStDate: [
        (this.gDealDS.origStDate = this.datePipe.transform(
          this.gDealDS.origStDate,
          'yyyy-MM-dd'
        )) || null
      ],
      valueDate: [
        (this.gDealDS.valueDate = this.datePipe.transform(
          this.gDealDS.valueDate,
          'yyyy-MM-dd'
        )) || null
      ],
      prodName: [this.gDealDS.prodName || ''],
      gdsName: [this.gDealDS.gdsName || ''],
      balAmount: [this.gDealDS.balAmount || ''],
      balAmountCv: [this.gDealDS.balAmountCv || ''],
      isFunded: [this.gDealDS.isFunded || ''],
      prodCategory: [this.gDealDS.prodCategory || ''],
      maxTrxAmount: [this.gDealDS.maxTrxAmount || ''],
      maxTrxAmountCv: [this.gDealDS.maxTrxAmountCv || ''],
      sellerRefNo: [this.gDealDS.sellerRefNo || ''],
      sellerCpSysSeq: [this.gDealDS.sellerCpSysSeq || ''],
      sellerCpCode: [this.gDealDS.sellerCpCode || ''],
      sellerCpName: [this.gDealDS.sellerCpName || ''],
      origPurchaseDate: [
        (this.gDealDS.origPurchaseDate = this.datePipe.transform(
          this.gDealDS.origPurchaseDate,
          'yyyy-MM-dd'
        )) || null
      ],
      purchaseDate: [
        (this.gDealDS.purchaseDate = this.datePipe.transform(
          this.gDealDS.purchaseDate,
          'yyyy-MM-dd'
        )) || null
      ],
      purchaseMatDate: [
        (this.gDealDS.purchaseMatDate = this.datePipe.transform(
          this.gDealDS.purchaseMatDate,
          'yyyy-MM-dd'
        )) || null
      ],
      partBoughtamount: [this.gDealDS.partBoughtamount || ''],
      partBoughtamountCv: [this.gDealDS.partBoughtamountCv || ''],
      partBoughtbalAmount: [this.gDealDS.partBoughtbalAmount || ''],
      partBoughtbalAmountCv: [this.gDealDS.partBoughtbalAmountCv || ''],
      ccySysSeq: [this.gDealDS.ccySysSeq || ''],
      ccyCode: [this.gDealDS.ccyCode || ''],
      ccyRate: [this.gDealDS.ccyRate || ''],
      siteSysSeq: [this.gDealDS.siteSysSeq || ''],
      prntDealType: [this.gDealDS.prntDealType || ''],
      branchSysSeq: [this.gDealDS.branchSysSeq],
      cpSysSeq: [this.gDealDS.cpSysSeq],
      anulizeFeeBpa: [this.gDealDS.anulizeFeeBpa || ''],
      anulizeFee: [this.gDealDS.anulizeFee || ''],
      anulizeFeeCntrval: [this.gDealDS.anulizeFeeCntrval || '']
    });
  };

  /**
   * Get Exposure Grid Here
   */
  getDealExposureGrid = () => {
    debugger;
    if (this.gDealDS.sysSeq != undefined) {
      this.store.dispatch<any>(
        this.transactionAction.getDealExposureGrid(
          OperationCommonEnums.TRANSACTION,
          this.gDealDS.sysSeq
        )
      );
    }
  };

  /**
   * Get Exposure Grid Here TA
   */
  getAmndDealExposureGrid = () => {
    this.store.dispatch<any>(
      this.transactionAction.getDealExposureGrid(
        // change this to TRANSACTION_AMENDMENT
        OperationCommonEnums.TRANSACTION_AMENDMENT,
        this.gDealDS.sysSeq
      )
    );
  };

  /**
   * Get Exposure Grid Here PB
   */
  getDealExposureGridPB = () => {
    if (this.gDealDS.sysSeq != undefined) {
      this.store.dispatch<any>(
        this.transactionAction.getDealExposureGrid(
          OperationCommonEnums.PARTICIPATION,
          this.gDealDS.sysSeq
        )
      );
    }
  };

  /**
   * Get Exposure Grid Here
   */
  getDealExposureGridPartBoughtAmendment = () => {
    debugger;
    if (this.gDealDS.sysSeq != undefined) {
      this.store.dispatch<any>(
        this.transactionAction.getDealExposureGrid(
          OperationCommonEnums.PARTICIPATION_AMD,
          this.gDealDS.sysSeq
        )
      );
    }
  };

  ShowLookupCPView = (lookupId: string) => {
    if (this.isDeal == 'T') {
      this.store.dispatch(this.commonActions.setInputData('dealType', 'T'));
    } else if (this.isDeal == 'PB') {
      this.store.dispatch(this.commonActions.setInputData('dealType', 'PB'));
    }
    this.store.dispatch<any>(
      this.transactionAction.setCpAndBranchId(
        this.gDetailForm.controls['branchSysSeq'].value,
        this.gDetailForm.controls['cpSysSeq'].value
      )
    );
    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(lookupId);
  };

  onRowPrepared(e, des) {
    if (des == 'exposureGrid') {
      if (e.rowType === 'group' && e.groupIndex === 0) {
        e.rowElement.style.display = 'none';
      } else if (e.rowType === 'group' && e.groupIndex === 2) {
        e.rowElement.style.display = 'none';
      }
    }
  }
}
