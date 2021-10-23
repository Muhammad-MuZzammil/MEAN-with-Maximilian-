import {
  Component,
  OnInit,
  ComponentFactoryResolver,
  ViewChild
} from '@angular/core';
import { NgRedux, select } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { TransactionActions } from 'app/appstore/transaction/transaction.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { DataService } from 'app/appstore/data.service';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { DatePipe, DecimalPipe } from '@angular/common';
import { CoreComponent } from 'app/modules/common/components/CoreScripts/core.component';
import { DealCommonComponent } from '../deal-common.component';
import { DynamicLookupComponent } from 'app/modules/common/components/Lookups/dynamic-lookup.component';
import { ComponentItem } from 'app/modules/common/components/Host/component-host-item';
import { LookupHostDirective } from 'app/modules/common/components/Host/lookup-host.directive';
import { ValueDate } from '../value-date-lookup/value-date-lookup';
import { CurrencyDirectiveFunctions } from 'app/modules/common/directives/currency-directive-functions';

@Component({
  selector: 'corr-value-date-lookup',
  templateUrl: './value-date-lookup.component.html',
  styleUrls: ['./value-date-lookup.component.scss']
})
export class ValueDateLookupComponent extends CoreComponent implements OnInit {
  @select(['common', 'csDetailData']) detailDS$;
  @select(['common', 'errormsg']) $errorMsg: any;
  @ViewChild(LookupHostDirective) lookupHost: LookupHostDirective;

  dynamicLookupVisible: boolean;

  valueDateForm: FormGroup;
  valueDateFormDS: string;
  gDetailDS: any;
  lookupData: any;
  obsDetailDS: any;
  hideShowLookup = false;
  lookupComponents: ComponentItem[];
  msgSubscriber: any;
  trxData: any;
  operationActionType: any;
  private errorSubscriber: any;
  submitted: boolean;
  private dateValue = new Date();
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
    super(store, router, route, commonActions);
    this.gDetailDS = this.gModelObject;
    this.obsDetailDS = this.detailDS$.subscribe(dataoriginal => {
      // //commentRemoved(data);
      const data = dataoriginal[dataoriginal.length - 1];
      if (data) {
        this.gDetailDS = data;
        this.store.dispatch<any>(
          this.commonActions.setInputData('versionNo', data.versionNo)
        );

        // this.gActionSelected = TaskConstant.EMPTY;
        // this.gActionDS = this.getSelectActions(data.status);
        // ////commentRemoved>' + data.status);
        // this.OnInitCond();
      }
    });
  }

  ngOnInit() {
    this.dynamicLookupVisible = true;
    this.trxData = this.store.getState().transaction.inputData.TransactionData;
    console.log(this.trxData, 'TRX data');
    this.operationActionType = this.store.getState().common.operationActionType;

    this.initializeDataSet();
  }

  moveToGridOnActionPrfrm() {
    this.errorSubscriber = this.$errorMsg.subscribe(msg => {
      if (msg != null) {
        let isMoveToGrid = this.store.getState().common.inputData.isMoveToGrid;

        if (msg.includes('successfully') && isMoveToGrid) {
          //this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
          this.store.dispatch<any>(
            this.commonActions.setInputData('isMoveToGrid', false)
          );

          this.showGrid();
          // this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        }
        //else if (isMoveToGrid && msg.includes('exception')) {
        //   //  debugger;
        //   this.store.dispatch<any>(
        //     this.commonActions.setInputData('isMoveToGrid', false)
        //   );
        //   this.getExcessViolationWindow();
        // }
      }
    });
  }

  get f() {
    return this.valueDateForm.controls;
  }

  initializeDataSet = () => {
    this.valueDateForm = this.formBuilder.group({
      sysSeq: [this.trxData.sysSeq || ''],

      versionNo: [this.trxData.versionNo || 0],
      valueDate: [
        (this.trxData.valueDate =
          this.datePipe.transform(this.trxData.valueDate, 'yyyy-MM-dd') ||
          this.datePipe.transform(
            this.dateValue.getFullYear() +
              '-' +
              (this.dateValue.getMonth() + 1) +
              '-' +
              this.dateValue.getDate(),
            'yyyy-MM-dd'
          )),
        Validators.required
      ]
    });
  };

  book = () => {
    let prntDealSysSeq = null;
    if (this.gDetailDS.prntDlType) {
      prntDealSysSeq = this.gDetailDS.trxPbSysSeq
        ? this.gDetailDS.trxPbSysSeq
        : this.gDetailDS.trxSysSeq;
    }
    let data = {
      stringData: {
        prntDlType: this.gDetailDS.prntDlType ? this.gDetailDS.prntDlType : null
      },
      intData: {
        versionNo: this.gDetailDS.versionNo ? this.gDetailDS.versionNo : 0
      },
      longData: {
        leSysSeq: this.gDetailDS.leSysSeq,
        sysSeq: this.gDetailDS.sysSeq,
        prntDealSysSeq: prntDealSysSeq,
        trxSysSeq: prntDealSysSeq,
        secStatus: this.gDetailDS.secStatus,
        lstActnStatus: this.gDetailDS.lstActnStatus
          ? this.gDetailDS.lstActnStatus
          : 0
      }
    };

    this.store.dispatch<any>(
      this.commonActions.bookRecord(data, this.constructor)
    );
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  };
  onSubmit = e => {
    if (e !== undefined && e === 'save') {
      this.submitted = true;

      if (this.valueDateForm.invalid) {
        return;
      }
      console.log(e, 'submit');
      this.valueDateFormDS = this.valueDateForm.value;
      this.save(this.valueDateFormDS);
      this.dynamicLookupVisible = false;
    } else if (e !== undefined && e === 'close-popup') {
      // debugger;
      this.dynamicLookupVisible = false;
    }
  };
  save = validity_data => {
    console.log(validity_data, 'savemethod');
    // console.log(valueDate, 'save');
    this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
    this.store.dispatch<any>(
      this.commonActions.setInputData('isMoveToGrid', true)
    );
    this.book();
    this.store.dispatch<any>(
      this.commonActions.updateValueDate(validity_data, 'PB')
    );
  };

  closePopupCond() {
    ////commentRemoved
    this.store.dispatch<any>(this.commonActions.hideLookup());
  }

  ngOnDestroy() {
    if (this.errorSubscriber) {
      this.errorSubscriber.unsubscribe();
    }
    super.ngOnDestroy();
  }
}
