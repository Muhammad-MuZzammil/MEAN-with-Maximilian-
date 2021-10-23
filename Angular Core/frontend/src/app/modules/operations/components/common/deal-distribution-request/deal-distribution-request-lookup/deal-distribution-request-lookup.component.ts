import {
  Component,
  OnInit,
  ViewChild,
  ComponentFactoryResolver
} from '@angular/core';
import { LookupComponent } from 'app/modules/common/components/CoreScripts/lookup.component';
import { DealDistributionRequest } from '../deal-distribution-request';
import { DxScrollViewComponent } from 'devextreme-angular';
import { NgRedux, select } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { DataService } from 'app/appstore/data.service';
import { FormGroup, FormBuilder, Validators } from '@angular/forms';
import { DatePipe } from '@angular/common';
import { CurrencyDirectiveFunctions } from 'app/modules/common/directives/currency-directive-functions';

@Component({
  selector: 'corr-deal-distribution-request-lookup',
  templateUrl: './deal-distribution-request-lookup.component.html',
  styleUrls: ['./deal-distribution-request-lookup.component.scss'],
  providers: [DatePipe]
})
export class DealDistributionRequestLookupComponent
  extends LookupComponent<DealDistributionRequest>
  implements OnInit {
  @ViewChild(DxScrollViewComponent) scrollView: DxScrollViewComponent;
  /** userDetailData Observable contains User Custom Details data */
  @select(['userData', 'userDetailData']) userData$: any;
  @select(['sysParams', 'sysParamsDetailData']) sysParams$;
  private gDealDistReq = new Object() as DealDistributionRequest;

  coverTypereadOnly;

  gDealDistReqForm: any;
  riskCoverList: any;
  reqstTypeList: any;
  incidentalDeal: any;
  counterCcyCode: any;
  CcyCode: any;
  transContrRefNo: any;
  private dlDistReqValuesChangeFromDirective = {};
  private submitDate: Date = new Date();
  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public route: ActivatedRoute,
    public dataService: DataService,
    private formBuilder: FormBuilder,
    private datePipe: DatePipe,
    public currencyDirectiveFunctions: CurrencyDirectiveFunctions
  ) {
    super(
      store,
      commonActions,
      componentFactoryResolver,
      router,
      route,
      'DlDistReq Lookup'
    );
  }

  ngOnInit() {
    super.ngOnInit();
    this.userData$.subscribe(data => {
      this.gDealDistReq.usrSysSeq = data.sysSeq;
      this.gDealDistReq.name = data.name;
    });
    this.incidentalDeal = this.getIncidentalDeal();
    this.riskCoverList = this.getRiskCoverList();
    this.reqstTypeList = this.getRequestTypeList();

    this.sysParams$.subscribe(paramdata => {
      this.counterCcyCode = paramdata.sbcCode;
    });
    let dType = this.store.getState().common.inputData.dealType;
    let transData = this.store.getState().common.inputData.TransactionData;

    if (transData != undefined || transData != null) {
      ////commentRemoved<<<Deal Type:', transData.trxType);
      if (transData.trxType == 'T') {
        this.gDealDistReq.dlTypeSysSeq = 1;
        this.gDealDistReq.trxSysSeq = transData.sysSeq;
        this.gDealDistReq.balAmount = transData.balAmount;
        this.gDealDistReq.balAmountCv = transData.balAmountCv;
        this.gDealDistReq.incdntDlIndctr = transData.incdntDlIndctr;
        this.gDealDistReq.coverType = transData.incdntDlIndctr;
        this.CcyCode = transData.ccyName;
        this.gDealDistReq.transContrRefNo = transData.contrRefNo;
      } else if (transData.trxType == 'PB') {
        this.gDealDistReq.dlTypeSysSeq = 3;
        this.gDealDistReq.trxPbSysSeq = transData.sysSeq;
        this.gDealDistReq.balAmount = transData.balAmount;
        this.gDealDistReq.balAmountCv = transData.balAmountCv;
        this.gDealDistReq.incdntDlIndctr = transData.incdntDlIndctr;
        this.gDealDistReq.coverType = transData.incdntDlIndctr;
        this.CcyCode = transData.ccyName;
        this.gDealDistReq.transContrRefNo = transData.contrRefNo;
      }
      if (transData.trxType == 'TA') {
        this.gDealDistReq.dlTypeSysSeq = 2;
        this.gDealDistReq.trxAmdSysSeq = transData.sysSeq;
        this.gDealDistReq.balAmount = transData.balAmount;
        this.gDealDistReq.balAmountCv = transData.balAmountCv;
        this.gDealDistReq.incdntDlIndctr = transData.incdntDlIndctr;
        this.gDealDistReq.coverType = transData.incdntDlIndctr;
        this.CcyCode = transData.ccyName;
        this.gDealDistReq.transContrRefNo = transData.contrRefNo;
      } else if (transData.trxType == 'PBA') {
        this.gDealDistReq.dlTypeSysSeq = 4;
        this.gDealDistReq.trxPbAmdSysSeq = transData.sysSeq;
        this.gDealDistReq.balAmount = transData.balAmount;
        this.gDealDistReq.balAmountCv = transData.balAmountCv;
        this.gDealDistReq.incdntDlIndctr = transData.incdntDlIndctr;
        this.gDealDistReq.coverType = transData.incdntDlIndctr;
        this.CcyCode = transData.ccyName;
        this.gDealDistReq.transContrRefNo = transData.contrRefNo;
      }
    }

    this.gDealDistReq.dealTypeCode = transData.trxType;

    if (this.gDealDistReq.incdntDlIndctr === 2) {
      this.gDealDistReq.coverType = 2;
      this.coverTypereadOnly = true;
    } else if (this.gDealDistReq.incdntDlIndctr === 3) {
      this.gDealDistReq.coverType = 3;
      this.coverTypereadOnly = true;
    } else {
      this.coverTypereadOnly = false;
    }

    this.initializeDataSet();
  }

  initializeDataSet = () => {
    this.gDealDistReqForm = this.formBuilder.group({
      sysSeq: [this.gDealDistReq.sysSeq || ''],
      trxSysSeq: [this.gDealDistReq.trxSysSeq || ''],
      trxPbSysSeq: [this.gDealDistReq.trxPbSysSeq || ''],
      trxAmdSysSeq: [this.gDealDistReq.trxAmdSysSeq],
      trxPbAmdSysSeq: [this.gDealDistReq.trxPbAmdSysSeq || ''],
      usrSysSeq: [this.gDealDistReq.usrSysSeq || ''],
      rqstDate: [
        (this.gDealDistReq.rqstDate = this.datePipe.transform(
          this.gDealDistReq.rqstDate,
          'yyyy-MM-dd'
        )) ||
          this.datePipe.transform(
            this.submitDate.getFullYear() +
              '-' +
              (this.submitDate.getMonth() + 1) +
              '-' +
              this.submitDate.getDate(),
            'yyyy-MM-dd'
          )
      ],
      rqstType: [this.gDealDistReq.rqstType || 0],
      nominalPcnt: [this.gDealDistReq.nominalPcnt || '', Validators.required],
      cc: [this.gDealDistReq.nominalAmt || ''],
      coverType: [this.gDealDistReq.coverType || 0],
      isPulledBack: [this.gDealDistReq.isPulledBack],

      isCmptd: [this.gDealDistReq.isCmptd || ''],
      dealTypeCode: [this.gDealDistReq.dealTypeCode || ''],
      dealTypeName: [this.gDealDistReq.dealTypeName || ''],
      remarks: [this.gDealDistReq.remarks || ''],
      dlTypeSysSeq: [this.gDealDistReq.dlTypeSysSeq || ''],
      balAmount: [this.gDealDistReq.balAmount || ''],

      balAmountCv: [this.gDealDistReq.balAmountCv || ''],
      name: [this.gDealDistReq.name || ''],
      nominalAmt: [this.gDealDistReq.nominalAmt],
      transContRefNo: [this.gDealDistReq.transContrRefNo],
      incdntDlIndctr: [this.gDealDistReq.incdntDlIndctr]
    });
  };

  /**
   * getRiskCoverList contains all Risk coverage select box values
   */
  getRiskCoverList = (): any => {
    return [
      { id: 1, val: 'Comprehensive' },
      { id: 2, val: 'Country / Cross Border' },
      { id: 3, val: 'Customer / Commercial' },
      { id: 4, val: 'None' }
    ];
  };
  /**
   * getRequestTypeList contains all Deal DIstRequest Type select box values
   */
  getRequestTypeList = (): any => {
    return [
      { id: 0, val: 'Recommended' },
      { id: 1, val: 'Required' }
    ];
  };

  /**
   * get Incidental Deal of Transaction
   */
  getIncidentalDeal = (): any => {
    return [
      { id: 1, val: 'Comprehensive' },
      { id: 2, val: 'Country / Cross Border' },
      { id: 3, val: 'Customer / Commercial' },
      { id: 4, val: 'None' }
    ];
  };

  //Nominal Amount Calculation from balAmt & nominalPct
  calculateNominalAmt() {
    let balAmt = this.currencyDirectiveFunctions.convertToSimpleValue(
      this.gDealDistReqForm.controls['balAmountCv'].value
    );
    let nominalPct = this.currencyDirectiveFunctions.convertToSimpleValue(
      this.gDealDistReqForm.controls['nominalPcnt'].value
    );
    let nominalAmt = (balAmt * nominalPct) / 100;
    this.gDealDistReqForm.controls['nominalAmt'].setValue(nominalAmt);
  }

  //This function will calculate percentage from nominal amount
  calculatePercentage() {
    let balAmt = this.currencyDirectiveFunctions.convertToSimpleValue(
      this.gDealDistReqForm.controls['balAmountCv'].value
    );
    let nominalAmt = this.currencyDirectiveFunctions.convertToSimpleValue(
      this.gDealDistReqForm.controls['nominalAmt'].value
    );
    let mdPercentage = (nominalAmt / balAmt) * 100;
    this.gDealDistReqForm.controls['nominalPcnt'].setValue(mdPercentage);
  }

  onSubmit(e: string) {
    let values = ['balAmount', 'balAmountCv', 'nominalPcnt', 'nominalAmt'];
    values.forEach(element => {
      this.currencyDirectiveFunctions.savePreviousValues(
        element,
        this.dlDistReqValuesChangeFromDirective,
        this.gDealDistReqForm
      );
    });

    if (e !== undefined && e === 'save') {
      if (this.gDealDistReqForm.invalid) {
        return;
      }
      this.gDealDistReq = this.gDealDistReqForm.value;
      ////commentRemoved<<add dist Req', this.gDealDistReq);
      this.store.dispatch<any>(
        this.commonActions.addDlDistReqRecord(this.gDealDistReq)
      );
      this.currencyDirectiveFunctions.resetTheValues(
        this.dlDistReqValuesChangeFromDirective,
        this.gDealDistReqForm
      );
      // values.forEach(element => {
      //   this.currencyDirectiveFunctions.savePreviousValues(
      //     element,
      //     this.dlDistReqValuesChangeFromDirective,
      //     this.gDealDistReqForm
      //   );
      // });
      this.noSelectionclosePopup(e);
      // this.store.dispatch<any>(this.commonActions.addDlDistReqRecord(this.gDealDistReq));
    }
  }
}
