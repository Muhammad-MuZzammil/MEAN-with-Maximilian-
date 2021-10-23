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

import { DynamicLookupComponent } from 'app/modules/common/components/Lookups/dynamic-lookup.component';
import { ComponentItem } from 'app/modules/common/components/Host/component-host-item';
import { LookupHostDirective } from 'app/modules/common/components/Host/lookup-host.directive';
import { CurrencyDirectiveFunctions } from 'app/modules/common/directives/currency-directive-functions';

@Component({
  selector: 'corr-view-appbene-comment',
  templateUrl: './view-appbene-comment.component.html',
  styleUrls: ['./view-appbene-comment.component.scss']
})
export class ViewAppbeneCommentComponent extends CoreComponent
  implements OnInit {
  @select(['common', 'csDetailData']) detailDS$;
  @select(['common', 'errormsg']) $errorMsg: any;
  @ViewChild(LookupHostDirective) lookupHost: LookupHostDirective;
  gDetailDS: any;
  lookupData: any;
  obsDetailDS: any;
  dynamicLookupVisible: boolean;
  hideShowLookup = false;
  lookupComponents: ComponentItem[];
  msgSubscriber: any;
  trxData: any;
  beneComments;
  appComments;
  isBeneComment: boolean = false;
  isAppComment: boolean = false;
  operationActionType: any;
  private errorSubscriber: any;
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
    this.dynamicLookupVisible = true;
    this.gDetailDS = this.gModelObject;
    this.obsDetailDS = this.detailDS$.subscribe(dataoriginal => {
      // //commentRemoved(data);
      const data = dataoriginal[dataoriginal.length - 1];
      if (data) {
        this.gDetailDS = data;
        this.store.dispatch<any>(
          this.commonActions.setInputData('versionNo', data.versionNo)
        );
      }
    });
  }

  ngOnInit() {
    this.dynamicLookupVisible = true;
    this.trxData = this.store.getState().transaction.inputData.TransactionData;
    console.log(this.trxData, 'TRX data');
    this.beneComments = this.trxData.beneComments;
    this.appComments = this.trxData.appComments;
    if (this.trxData.beneComments) {
      console.log('Bene hai ');
      this.isBeneComment = true;
    }
    if (this.trxData.appComments) {
      console.log('app hai ');
      this.isAppComment = true;
    }
    this.operationActionType = this.store.getState().common.operationActionType;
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

  submit = () => {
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
        versionNo: this.gDetailDS.versionNo ? this.gDetailDS.versionNo : 0,
        isBidDeal: this.gDetailDS.isBidDeal ? this.gDetailDS.isBidDeal : 0
      },
      longData: {
        leSysSeq: this.gDetailDS.leSysSeq,
        sysSeq: this.gDetailDS.sysSeq,
        bidTrxSysSeq: this.gDetailDS.bidTrxSysSeq
          ? this.gDetailDS.bidTrxSysSeq
          : null,
        prntDealSysSeq: prntDealSysSeq,
        trxSysSeq: prntDealSysSeq,
        secStatus: this.gDetailDS.secStatus,
        lstActnStatus: this.gDetailDS.lstActnStatus
          ? this.gDetailDS.lstActnStatus
          : 0
      }
    };

    this.store.dispatch<any>(
      this.commonActions.submitRecord(data, this.constructor)
    );
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  };

  resubmit = () => {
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
        versionNo: this.gDetailDS.versionNo ? this.gDetailDS.versionNo : 0,
        isBidDeal: this.gDetailDS.isBidDeal ? this.gDetailDS.isBidDeal : 0
      },
      longData: {
        leSysSeq: this.gDetailDS.leSysSeq,
        sysSeq: this.gDetailDS.sysSeq,
        bidTrxSysSeq: this.gDetailDS.bidTrxSysSeq
          ? this.gDetailDS.bidTrxSysSeq
          : null,
        prntDealSysSeq: prntDealSysSeq,
        trxSysSeq: prntDealSysSeq,
        secStatus: this.gDetailDS.secStatus,
        lstActnStatus: this.gDetailDS.lstActnStatus
          ? this.gDetailDS.lstActnStatus
          : 0
      }
    };

    this.store.dispatch<any>(
      this.commonActions.resubmitRecord(data, this.constructor)
    );
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  };

  closePopupCond() {
    ////commentRemoved
    this.store.dispatch<any>(this.commonActions.hideLookup());
  }

  onSubmit = e => {
    this.operationActionType = this.store.getState().common.operationActionType;
    //commentRemoved(this.operationActionType, 'On commit');
    if (this.operationActionType === 'Submit') {
      this.submit();
      this.dynamicLookupVisible = false;
      this.store.dispatch<any>(
        this.commonActions.setInputData('isMoveToGrid', true)
      );
      this.store.dispatch(this.commonActions.setOperationActionType(''));
    }
    if (this.operationActionType === 'ReSubmit') {
      this.resubmit();
      this.dynamicLookupVisible = false;
      this.store.dispatch<any>(
        this.commonActions.setInputData('isMoveToGrid', true)
      );
      this.store.dispatch(this.commonActions.setOperationActionType(''));
    }
    if (e !== undefined && e === 'close-popup') {
      this.store.dispatch(this.commonActions.setOperationActionType(''));

      this.dynamicLookupVisible = false;
    }
  };

  ngOnDestroy() {
    if (this.errorSubscriber) {
      this.errorSubscriber.unsubscribe();
    }
    super.ngOnDestroy();
  }
}
