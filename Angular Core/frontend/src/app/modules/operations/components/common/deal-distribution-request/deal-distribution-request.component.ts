import {
  Component,
  OnInit,
  ComponentFactoryResolver,
  ViewChildren,
  QueryList
} from '@angular/core';
import { DealDistributionRequest } from './deal-distribution-request';
import { DetailComponent } from 'app/modules/common/components/CoreScripts/detail.component';
import { NgRedux, select } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { DialogService } from 'app/modules/common/services/dialog.service';
import { DatePipe, DecimalPipe } from '@angular/common';
import { TransactionActions } from 'app/appstore/transaction/transaction.actions';
import { CurrencyDirectiveFunctions } from 'app/modules/common/directives/currency-directive-functions';
import { AccordianItemComponent } from 'app/modules/common/components/accordian-item/accordian-item.component';

@Component({
  selector: 'corr-deal-distribution-request',
  templateUrl: './deal-distribution-request.component.html',
  styleUrls: ['./deal-distribution-request.component.scss']
})
export class DealDistributionRequestComponent
  extends DetailComponent<DealDistributionRequest>
  implements OnInit {
  /**Deal Distribution Request Data */
  @select(['transaction', 'dealDistReqData']) dealDistRequest$: any;
  @select(['userData', 'userDetailData']) userData$: any;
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
  gDealDistReq: any;
  gDealDistReqForm: FormGroup;
  riskCoverList: any;
  reqstTypeList: any;
  counterCcyCode: any;
  CcyCode: any;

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
    public currencyDirectiveFunctions: CurrencyDirectiveFunctions
  ) {
    super(store, commonActions, componentFactoryResolver, router, route);

    this.gObjName = 'DEALDISTREQUEST';
    this.gDealDistReq = {};
    this.dealDistRequest$.subscribe(data => {
      if (data != undefined || data != null) {
        if (data.length != 0) this.gDealDistReq = data;
      }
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
          this.CcyCode = transData.ccyName;
          this.gDealDistReq.transContrRefNo = transData.contrRefNo;
        } else if (transData.trxType == 'PB') {
          this.gDealDistReq.dlTypeSysSeq = 3;
          this.gDealDistReq.trxPbSysSeq = transData.sysSeq;
          this.gDealDistReq.balAmount = transData.balAmount;
          this.gDealDistReq.balAmountCv = transData.balAmountCv;
          this.gDealDistReq.incdntDlIndctr = transData.incdntDlIndctr;
          this.CcyCode = transData.ccyName;
          this.gDealDistReq.transContrRefNo = transData.contrRefNo;
        }

        let dlDistReqstSysSeq = this.gDealDistReq.sysSeq;
        console.log(this.gDealDistReq.sysSeq, this.gDealDistReq, 'REQUEST');
        this.store.dispatch<any>(
          this.commonActions.setInputData(
            'dlDistReqstSysSeq',
            dlDistReqstSysSeq
          )
        );
      }

      this.initializeDataSet();
      this.calculateNominalAmt();
      // //commentRemoved('gDealDistReq:',this.gDealDistReq)
    });
  }

  ngOnInit() {
    this.sysParams$.subscribe(paramdata => {
      this.counterCcyCode = paramdata.sbcCode;
    });
    this.riskCoverList = this.getRiskCoverList();
    this.reqstTypeList = this.getRequestTypeList();
  }

  initializeDataSet = () => {
    this.gDetailForm = this.formBuilder.group({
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
        )) || null
      ],
      rqstType: [this.gDealDistReq.rqstType],
      nominalPcnt: [
        (this.gDealDistReq.nominalPcnt = this.currencyDirectiveFunctions.localizeAmount(
          this.gDealDistReq.nominalPcnt,
          10
        ))
      ],
      cc: [this.gDealDistReq.nominalAmt || ''],
      coverType: [this.gDealDistReq.coverType],
      isPulledBack: [this.gDealDistReq.isPulledBack || 0],

      isCmptd: [this.gDealDistReq.isCmptd || 0],
      dealTypeCode: [this.gDealDistReq.dealTypeCode || ''],
      dealTypeName: [this.gDealDistReq.dealTypeName || ''],
      remarks: [this.gDealDistReq.remarks || ''],
      dlTypeSysSeq: [this.gDealDistReq.dlTypeSysSeq || ''],
      balAmount: [
        (this.gDealDistReq.balAmount = this.currencyDirectiveFunctions.localizeAmount(
          this.gDealDistReq.balAmount,
          2
        ))
      ],

      balAmountCv: [
        (this.gDealDistReq.balAmountCv = this.currencyDirectiveFunctions.localizeAmount(
          this.gDealDistReq.balAmountCv,
          2
        ))
      ],
      name: [this.gDealDistReq.name || ''],
      nominalAmt: [this.gDealDistReq.nominalAmt]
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

  //Nominal Amount Calculation from balAmt & nominalPct
  calculateNominalAmt() {
    let balAmt = this.currencyDirectiveFunctions.convertToSimpleValue(
      this.gDetailForm.controls['balAmountCv'].value
    );
    let nominalPct = this.currencyDirectiveFunctions.convertToSimpleValue(
      this.gDetailForm.controls['nominalPcnt'].value
    );
    let nominalAmt = (balAmt * nominalPct) / 100;
    this.gDetailForm.controls['nominalAmt'].setValue(
      this.currencyDirectiveFunctions.localizeAmount(nominalAmt, 2)
    );
  }
}
