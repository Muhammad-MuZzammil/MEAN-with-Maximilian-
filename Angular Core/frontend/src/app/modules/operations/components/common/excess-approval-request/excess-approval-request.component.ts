import { Component, OnInit, ComponentFactoryResolver } from '@angular/core';
import { CoreComponent } from 'app/modules/common/components/CoreScripts/core.component';
import { NgRedux, select } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { ExcessApprovalRequest } from './excess-approval-request';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { DataService } from 'app/appstore/data.service';
import { DatePipe, DecimalPipe } from '@angular/common';
import { CurrencyDirectiveFunctions } from 'app/modules/common/directives/currency-directive-functions';

@Component({
  selector: 'corr-excess-approval-request',
  templateUrl: './excess-approval-request.component.html',
  styleUrls: ['./excess-approval-request.component.scss'],
  providers: [DatePipe]
})
export class ExcessApprovalRequestComponent extends CoreComponent
  implements OnInit {
  @select(['sysParams', 'sysParamsDetailData']) sysParams$;
  @select(['userData', 'userDetailData']) userData$;
  @select(['transaction', 'TransactionDealInfo']) dealInfo$;
  @select(['common', 'csChildDetailData']) childDetailDS$;

  dynamicLookupVisible;
  lookupTitle;
  inputLookupData$;
  private transValuesChangeFromDirective = {};
  excessApprovalRequestForm: FormGroup;
  excessApprovalRequestFormDS: any;
  submitted;
  excessRqstTypeList: any;
  incidentialDealIndicatorList: any;

  sysCurrency;
  parentcurrency;

  excessRqstTypereadOnly;

  currentDate = new Date();

  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    public router: Router,
    public activatedRoute: ActivatedRoute,
    public componentFactoryResolver: ComponentFactoryResolver,
    public route: ActivatedRoute,
    private formBuilder: FormBuilder,
    private dataService: DataService,
    private decimalPipe: DecimalPipe,
    public currencyDirectiveFunctions: CurrencyDirectiveFunctions,
    private datePipe: DatePipe
  ) {
    super(store, router, activatedRoute, commonActions);
    this.OnInitCond();
  }

  ngOnInit() {
    ////commentRemoved
    this.lookupTitle = 'Excess Approval Request';

    this.store.dispatch<any>(this.commonActions.showLookup());

    this.inputLookupData$ = this.store.subscribe(() => {
      this.dynamicLookupVisible = this.store.getState().common.isShowLookup;
    });

    this.create();
  }

  OnInitCond = () => {
    setTimeout(() => {
      this.ngOnInit();
    }, 0);
  };

  closePopupCond() {
    ////commentRemoved
    this.store.dispatch<any>(this.commonActions.hideLookup());
  }

  initializeexcessAppReqFormDataSet = () => {
    this.excessApprovalRequestForm = this.formBuilder.group({
      sysSeq: [this.excessApprovalRequestFormDS.sysSeq || ''],
      dlTypeSysSeq: [this.excessApprovalRequestFormDS.dlTypeSysSeq || ''],
      trxSysSeq: [this.excessApprovalRequestFormDS.trxSysSeq || ''],
      trxAmdSysSeq: [this.excessApprovalRequestFormDS.trxAmdSysSeq || ''],
      trxPbSysSeq: [this.excessApprovalRequestFormDS.trxPbSysSeq || ''],
      trxPbAmdSysSeq: [this.excessApprovalRequestFormDS.trxPbAmdSysSeq || ''],
      trxDistSysSeq: [this.excessApprovalRequestFormDS.trxDistSysSeq || ''],
      commentText: [
        this.excessApprovalRequestFormDS.commentText || '',
        Validators.required
      ],
      status: [this.excessApprovalRequestFormDS.status || ''],
      // (this.gDetailDS.createDate = this.datePipe.transform(
      //   this.gDetailDS.createDate,
      //   'yyyy-MM-dd'
      // )) || this.datePipe.transform(this.minDate, 'yyyy-MM-dd')
      rqstDate: [
        (this.excessApprovalRequestFormDS.rqstDate = this.datePipe.transform(
          this.excessApprovalRequestFormDS.rqstDate,
          'yyyy-MM-dd'
        )) || this.datePipe.transform(this.currentDate, 'yyyy-MM-dd')
      ],
      excessFor: [this.excessApprovalRequestFormDS.excessFor || ''],
      excessRqstType: [this.excessApprovalRequestFormDS.excessRqstType || 1],
      balAmount: [
        (this.excessApprovalRequestFormDS.balAmount =
          this.currencyDirectiveFunctions.localizeAmount(
            this.excessApprovalRequestFormDS.balAmount,
            5
          ) || '0'),
        Validators.required
      ],
      balAmountCv: [
        (this.excessApprovalRequestFormDS.balAmountCv =
          this.currencyDirectiveFunctions.localizeAmount(
            this.excessApprovalRequestFormDS.balAmountCv,
            5
          ) || '0'),
        Validators.required
      ],
      dealTypeCode: [this.excessApprovalRequestFormDS.dealTypeCode || ''],
      dealTypeName: [this.excessApprovalRequestFormDS.dealTypeName || ''],
      systemRefNo: [this.excessApprovalRequestFormDS.systemRefNo || ''],
      incidentialDealIndicator: [
        this.excessApprovalRequestFormDS.incidentialDealIndicator || ''
      ],
      commentType: [this.excessApprovalRequestFormDS.commentType || 1],
      commentUserSysSeq: [
        this.excessApprovalRequestFormDS.commentUserSysSeq || ''
      ],
      commentUserName: [this.excessApprovalRequestFormDS.commentUserName || ''],
      parentDealType: [this.excessApprovalRequestFormDS.parentDealType || ''],
      parentDealStatus: [
        this.excessApprovalRequestFormDS.parentDealStatus || ''
      ],
      parentDealStatusDescr: [
        this.excessApprovalRequestFormDS.parentDealStatusDescr || ''
      ],
      parentDealSysSeq: [
        this.excessApprovalRequestFormDS.parentDealSysSeq || ''
      ],
      commentStatus: [this.excessApprovalRequestFormDS.commentStatus || ''],
      siteCode: [this.excessApprovalRequestFormDS.siteCode || ''],
      childDealType: [this.excessApprovalRequestFormDS.childDealType || ''],
      childDealStatus: [this.excessApprovalRequestFormDS.childDealStatus || ''],
      childDealStatusDescr: [
        this.excessApprovalRequestFormDS.childDealStatusDescr || ''
      ],
      childDealSysSeq: [this.excessApprovalRequestFormDS.childDealSysSeq || ''],
      commentTimeStamp: [
        (this.excessApprovalRequestFormDS.commentTimeStamp = this.datePipe.transform(
          this.excessApprovalRequestFormDS.commentTimeStamp,
          'yyyy-MM-dd'
        )) || this.datePipe.transform(this.currentDate, 'yyyy-MM-dd')
      ]
    });
  };

  create() {
    // this.excessRqstTypereadOnly = false;
    this.submitted = false;
    this.excessApprovalRequestFormDS = new Object() as ExcessApprovalRequest;

    const ParentData = this.store.getState().common.inputData.TransactionData;
    //commentRemoved(ParentData);
    this.userData$.subscribe((data: { name: any; sysSeq: any }) => {
      this.excessApprovalRequestFormDS.commentUserName = data.name;
      this.excessApprovalRequestFormDS.commentUserSysSeq = data.sysSeq;

      // let dealData = this.store.getState().common.operationDealData;
    });

    this.sysParams$.subscribe(paramdata => {
      this.parentcurrency = paramdata.sbcCode;
    });
    //debugger;
    if (ParentData !== undefined || ParentData !== null) {
      this.excessApprovalRequestFormDS.systemRefNo = ParentData.sysSeq;
      this.excessApprovalRequestFormDS.balAmount = ParentData.balAmount;
      this.excessApprovalRequestFormDS.balAmountCv = ParentData.balAmountCv;
      this.excessApprovalRequestFormDS.incidentialDealIndicator =
        ParentData.incdntDlIndctr;

      this.excessApprovalRequestFormDS.dealTypeCode = ParentData.trxType;

      this.sysCurrency = ParentData.ccyName;
      // debugger;
      if (ParentData.trxType === 'T' || ParentData.trxType === 'TA') {
        this.excessApprovalRequestFormDS.dealTypeName = 'Transaction';
        this.excessApprovalRequestFormDS.dealTypeCode = ParentData.trxType; //'T';
        if (ParentData.trxType === 'T') {
          this.excessApprovalRequestFormDS.trxSysSeq = ParentData.sysSeq;
          this.excessApprovalRequestFormDS.dlTypeSysSeq = 1;
        } else {
          this.excessApprovalRequestFormDS.trxAmdSysSeq = ParentData.sysSeq;
          this.excessApprovalRequestFormDS.dlTypeSysSeq = 2;
          this.excessApprovalRequestFormDS.dealTypeName =
            this.excessApprovalRequestFormDS.dealTypeName + ' Amendment';
        }

        this.excessApprovalRequestFormDS.parentDealSysSeq = ParentData.sysSeq;
        this.excessApprovalRequestFormDS.parentDealStatus = ParentData.status;
        this.excessApprovalRequestFormDS.parentDealStatusDescr =
          ParentData.statusDescr;
        this.excessApprovalRequestFormDS.parentDealType = ParentData.trxType;
        this.excessApprovalRequestFormDS.commentStatus = ParentData.status;
      } else if (
        ParentData.trxType === 'PB' ||
        ParentData.trxType === 'P' ||
        ParentData.trxType === 'PBA'
      ) {
        // debugger;
        this.excessApprovalRequestFormDS.dealTypeName = 'PartBought';
        if (ParentData.trxType === 'PB') {
          this.excessApprovalRequestFormDS.dlTypeSysSeq = 3;
          this.excessApprovalRequestFormDS.dealTypeCode = 'PB';
          this.excessApprovalRequestFormDS.trxPbSysSeq = ParentData.sysSeq;
        } else {
          this.excessApprovalRequestFormDS.dlTypeSysSeq = 4;
          this.excessApprovalRequestFormDS.dealTypeCode = 'PBA';
          this.excessApprovalRequestFormDS.dealTypeName =
            this.excessApprovalRequestFormDS.dealTypeName + ' Amendment';
          this.excessApprovalRequestFormDS.trxPbAmdSysSeq = ParentData.sysSeq;
        }

        // this.excessApprovalRequestFormDS.dealTypeName = 'PartBought';
        // this.excessApprovalRequestFormDS.dealTypeCode = 'PB';

        this.excessApprovalRequestFormDS.parentDealSysSeq = ParentData.sysSeq;
        this.excessApprovalRequestFormDS.parentDealStatusDescr =
          ParentData.statusDescr;
        this.excessApprovalRequestFormDS.parentDealStatus = ParentData.status;
        this.excessApprovalRequestFormDS.commentStatus = ParentData.status;
        this.excessApprovalRequestFormDS.parentDealType = 'PB';
      }
    }

    if (this.excessApprovalRequestFormDS.incidentialDealIndicator === 2) {
      this.excessApprovalRequestFormDS.excessRqstType = 2;
      this.excessRqstTypereadOnly = true;
    } else if (
      this.excessApprovalRequestFormDS.incidentialDealIndicator === 3
    ) {
      this.excessApprovalRequestFormDS.excessRqstType = 3;
      this.excessRqstTypereadOnly = true;
    } else {
      this.excessRqstTypereadOnly = false;
    }

    this.excessRqstTypeList = this.getExcessRqstTypeList();
    this.incidentialDealIndicatorList = this.getIncidentialDealIndicatorList();
    this.excessApprovalRequestFormDS.commentType = this
      .excessApprovalRequestFormDS.commentType
      ? 1
      : 0;
    // this.excessApprovalRequestFormDS.commentTimeStamp = this.excessApprovalRequestFormDS.rqstDate

    this.initializeexcessAppReqFormDataSet();
  }

  getExcessRqstTypeList = (): any => {
    return [
      { id: 1, val: 'Comprehensive' },
      { id: 2, val: 'Country / Cross Border' },
      { id: 3, val: 'Customer / Commercial' }
    ];
  };

  getIncidentialDealIndicatorList = (): any => {
    return [
      { id: 1, val: 'Comprehensive' },
      { id: 2, val: 'Country / Cross Border' },
      { id: 3, val: 'Customer / Commercial' },
      { id: 4, val: 'None' }
    ];
  };

  onSubmit(e) {
    this.submitted = true;
    //debugger;
    let values = ['balAmount', 'balAmountCv'];

    values.forEach(element => {
      this.currencyDirectiveFunctions.savePreviousValues(
        element,
        this.transValuesChangeFromDirective,
        this.excessApprovalRequestForm
      );
    });

    if (this.excessApprovalRequestForm.invalid) {
      return;
    }

    if (this.excessApprovalRequestForm.controls['excessRqstType'].value === 3) {
      this.excessApprovalRequestForm.controls['excessFor'].setValue('1020');
    } else if (
      this.excessApprovalRequestForm.controls['excessRqstType'].value === 2
    ) {
      this.excessApprovalRequestForm.controls['excessFor'].setValue('1010');
    }

    this.excessApprovalRequestFormDS = this.excessApprovalRequestForm.value;

    this.store.dispatch<any>(
      this.commonActions.excessapprovalRequestAdd(
        this.excessApprovalRequestFormDS
      )
    );

    this.submitted = false;
    // return this.dataService
    //   .addData(
    //   '/transaction/approveexcessrequest',
    //     this.excessApprovalRequestFormDS
    //   )
    //   .subscribe((data: any) => {});
  }

  get ex() {
    return this.excessApprovalRequestForm.controls;
  }

  cancel() {}
}
