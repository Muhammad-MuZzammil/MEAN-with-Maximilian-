import {
  Component,
  OnInit,
  ComponentFactoryResolver,
  ViewChild
} from '@angular/core';

import { NgRedux, select } from '@angular-redux/store';

import { Router, ActivatedRoute } from '@angular/router';
import { FormBuilder, Validators } from '@angular/forms';
import { DatePipe } from '@angular/common';

import { LookupComponent } from 'app/modules/common/components/CoreScripts/lookup.component';
import { CommonActions } from 'app/appstore/common/common.actions';
import { DataService } from 'app/appstore/data.service';

import { CommentDTO } from '../comment';
import { ComponentItem } from 'app/modules/common/components/Host/component-host-item';
import { DynamicLookupComponent } from 'app/modules/common/components/Lookups/dynamic-lookup.component';
import { LookupHostDirective } from 'app/modules/common/components/Host/lookup-host.directive';
import { LimitExcessViolationComponent } from '../../limit-excess-violation/limit-excess-violation.component';
import { debug } from 'util';
import { Distribution } from '../../../distribution/distribution';
import { Transaction } from '../../../transaction/transaction';
import { ParticipationBought } from '../../../participation-bought/participation-bought';

@Component({
  selector: 'corr-rebound-request-popup',
  templateUrl: './rebound-request-popup.component.html',
  styleUrls: ['./rebound-request-popup.component.scss'],
  providers: [DatePipe]
})
export class ReboundRequestPopupComponent extends LookupComponent<CommentDTO>
  implements OnInit {
  @select(['transaction', 'TransactionDealInfo']) dealInfo$;
  @select(['common', 'csDetailData']) detailDS$;
  @select(['common', 'errormsg']) $errorMsg: any;
  @select(['userData', 'userDetailData']) userData$;
  @select(['common', 'csDetailData']) gBasicInfoDS$;
  @select(['common', 'limitExceptionWindow']) limitExceptionWindow$;
  @ViewChild(LookupHostDirective) lookupHost: LookupHostDirective;
  @select(['common', 'clearHostReference']) clearHostRefer$;
  private commentDetail = new Object() as CommentDTO; // variable to store the values, just like gDetailDS in other objects
  private ReboundForm: any; // variable to store the form, just like gDetailForm in other objects
  rdMinDate: any = new Date();
  gBasicInfoDS: any;
  private limitExceptionWindowSubscriber: any;
  gDetailDS: any;
  obsDetailDS: any;
  ctrlValidationError = {};
  lookupComponents: ComponentItem[];
  hideShowLookup = false;
  lookupData: any;
  showHideReservelimit: any;
  ctrlIsValid: any;
  private errorSubscriber: any;
  submitted: boolean = false;
  isChecked: boolean = false;
  isChanged: boolean = false;
  isReserved: boolean = false;
  isReadOnly = false;
  transactionData;
  partBoughtData;
  distData;
  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    public componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    private formBuilder: FormBuilder,
    public route: ActivatedRoute,
    public dataService: DataService,
    private datePipe: DatePipe
  ) {
    super(
      store,
      commonActions,
      componentFactoryResolver,
      router,
      route,
      'Rebound Request'
    );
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
    // debugger;
    this.gBasicInfoDS = {};
    this.gBasicInfoDS$.subscribe(dataoriginal => {
      const data = dataoriginal[dataoriginal.length - 1];
      if (data !== null) {
        this.gBasicInfoDS = data;
      }
    });
  }
  ngOnInit() {
    this.distData = new Object() as Distribution;
    this.transactionData = new Object() as Transaction;
    this.partBoughtData = new Object() as ParticipationBought;
    this.store.dispatch<any>(this.commonActions.showLookup());
    this.userData$.subscribe((data: { name: any; sysSeq: any }) => {
      this.commentDetail.commentUserName = data.name;
      this.commentDetail.commentUserSysSeq = data.sysSeq;

      // let dealData = this.store.getState().common.operationDealData;
    });
    // Clear reference of Lookup Fix ref Bug #749

    this.inputLookupData$ = this.store.subscribe(() => {
      this.dynamicLookupVisible = this.store.getState().common.isShowLookup;
      //  ////commentRemoved
      this.gInputData.lookupUrl = this.store.getState().common.csLookupObject.lookupUrl;
    });
    this.showHideReservelimit = false;
    switch (this.store.getState().common.inputData.InsComtType) {
      case 'T':
        this.transactionData = this.store.getState().common.inputData.TransactionData;
        this.commentDetail.parentDealSysSeq = this.transactionData.sysSeq;
        this.commentDetail.parentDealStatus = this.transactionData.status;
        this.commentDetail.parentDealStatusDescr = this.transactionData.statusDescr;
        this.commentDetail.parentDealType = this.transactionData.trxType;
        // this.commentDetail.checkReserve = this.transactionData.isResrvLmt;
        break;

      case 'PB':
        this.partBoughtData = this.store.getState().common.inputData.partBoughtData;
        this.commentDetail.parentDealSysSeq = this.partBoughtData.sysSeq;
        this.commentDetail.parentDealStatusDescr = this.partBoughtData.statusDescr;
        this.commentDetail.parentDealStatus = this.partBoughtData.status;
        this.commentDetail.parentDealType = 'PB';
        break;

      case 'D':
        // debugger;
        this.distData = this.store.getState().common.inputData.distributionData;
        this.dealInfo$.subscribe(dealData => {
          this.commentDetail.parentDealSysSeq = dealData.sysSeq;
          this.commentDetail.parentDealStatusDescr = dealData.statusDescr;
          this.commentDetail.parentDealStatus = dealData.status;
          this.commentDetail.parentDealType = this.distData.prntDlType;
        });
        this.commentDetail.parentDealType = this.distData.prntDlType;
        this.commentDetail.childDealStatus = this.distData.status;
        this.commentDetail.childDealType = 'D';
        this.commentDetail.childDealSysSeq = this.distData.sysSeq;
        this.commentDetail.childDealStatusDescr = this.distData.statusDescr;
        break;

      default:
        break;
    }

    this.lookupComponents = [
      new ComponentItem('limitExcess', LimitExcessViolationComponent, {
        lookupUrl: '',
        targetControls: '',
        targetFields: ''
      })
    ];
    this.initializeDataSet();
    // console.log(this.distData,'distribution data')
    // debugger
    if (this.transactionData.isResrvLmt === 1) {
      // debugger;
      this.commentDetail.checkReserve = true;
      this.isReadOnly = true;
      this.commentDetail.reserveTimeStamp = this.transactionData.resrvLmtUpto;
      this.isReserved = true;
    } else if (this.partBoughtData.isResrvLmt === 1) {
      this.commentDetail.checkReserve = true;
      this.isReadOnly = true;
      this.commentDetail.reserveTimeStamp = this.partBoughtData.resrvLmtUpto;
      this.isReserved = true;
    } else if (this.distData.isResrvLmt === 1) {
      // debugger
      this.commentDetail.checkReserve = true;
      this.isReadOnly = true;
      this.commentDetail.reserveTimeStamp = this.distData.resrvLmtUpTo;
      this.gBasicInfoDS.contrRefNo = this.distData.distRefNo;
      this.isReserved = true;
    }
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

  /** A function that is executed after the widget's value is changed.
   * To process a new form item value, you need to handle the fieldDataChanged event.
   * @param {e} information about the event that caused the function's execution.
   */

  rebound = () => {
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
      this.commonActions.reboundRecord(data, this.constructor)
    );
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  };

  reboundReserveLimit = () => {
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
      },
      reserveTimeStamp: this.ReboundForm.get('reserveTimeStamp').value,
      resrvSelected: true,
      statusDescr: this.distData.statusDescr
    };

    this.store.dispatch<any>(
      this.commonActions.reboundWithReserveRecord(data, this.constructor)
    );
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
    this.store.dispatch<any>(this.commonActions.loadedChildDetail(data));

    // console.log(data,'Data')
  };
  get f() {
    return this.ReboundForm.controls;
  }
  onChange() {
    this.isChecked = false;

    this.submitted = false;
  }

  cancel() {
    ////commentRemoved
    this.closePopup();
  }

  onSubmit(event) {
    if (this.ReboundForm.invalid) {
      this.submitted = true;
      if (!this.ReboundForm.get('reserveTimeStamp').value) {
        this.isChecked = true;
      }
      return;
    }

    if (this.isReserved) {
      // debugger
      this.rebound();
      this.store.dispatch<any>(
        this.commonActions.setInputData('isMoveToGrid', true)
      );
      this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
      this.commentReq();
      this.closePopup();
    }

    ////commentRemoved('reserveTimeStamp').value);
    if (this.commentDetail.checkReserve && this.isReserved === false) {
      if (this.ReboundForm.get('reserveTimeStamp').value) {
        this.isChecked = false;
        ////commentRemoved
        // debugger
        this.reboundReserveLimit();
        this.store.dispatch<any>(
          this.commonActions.setInputData('isMoveToGrid', true)
        );
        this.$errorMsg.subscribe(msg => {
          let isMoveToGrid = this.store.getState().common.inputData
            .isMoveToGrid;
          if (msg != null) {
            if (msg.includes('successfully')) {
              // this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
              // this.showGrid();
              // this.store.dispatch<any>(
              //   this.commonActions.setLoadVisible(false)
              // );
              // this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
              this.commentReq();
              //this.closePopup();
            } else if (msg.includes('exception')) {
              // debugger

              this.store.dispatch<any>(
                this.commonActions.setInputData('isMoveToGrid', false)
              );
              // this.closePopup();
              this.getExcessViolationWindow();
            }
          }
        });
        // this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        this.commentReq();
        //  this.closePopup();
      } else {
        ////commentRemoved
        this.isChecked = true;
        return;
      }
    } else {
      // only rebound
      ////commentRemoved
      this.rebound();
      this.store.dispatch<any>(
        this.commonActions.setInputData('isMoveToGrid', true)
      );
      this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
      this.commentReq();
      this.closePopup();
    }
  }
  closePopup() {
    super.closePopup();
    this.ngOnDestroy();
  }
  commentReq() {
    this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
    this.commentDetail = this.ReboundForm.value;
    this.commentDetail.commentType = this.commentDetail.commentType ? 1 : 0;
    this.commentDetail.commentTimeStamp = new Date();

    this.dataService
      .addData('/comment/', this.commentDetail)
      .toPromise()
      .then(() => {
        this.store.dispatch<any>(this.commonActions.getCommentLookupGrid());
      });
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  }
  initializeDataSet = () => {
    this.ReboundForm = this.formBuilder.group({
      sysSeq: [this.commentDetail.sysSeq || ''],

      commentText: [this.commentDetail.commentText || ''],

      commentType: [this.commentDetail.commentType || 1],

      commentUserName: [this.commentDetail.commentUserName || ''],

      commentUserSysSeq: [this.commentDetail.commentUserSysSeq || ''],

      parentDealType: [this.commentDetail.parentDealType || ''],

      parentDealStatus: [this.commentDetail.parentDealStatus || ''],

      parentDealStatusDescr: [this.commentDetail.parentDealStatusDescr || ''],

      parentDealSysSeq: [this.commentDetail.parentDealSysSeq || ''],

      childDealType: [this.commentDetail.childDealType || ''],

      childDealStatus: [this.commentDetail.childDealStatus || ''],

      childDealStatusDescr: [this.commentDetail.childDealStatusDescr || ''],

      childDealSysSeq: [this.commentDetail.childDealSysSeq || ''],

      siteCode: [this.commentDetail.siteCode || ''],

      checkReserve: [this.commentDetail.checkReserve || false],

      reserveTimeStamp: [
        (this.commentDetail.reserveTimeStamp = this.datePipe.transform(
          this.commentDetail.reserveTimeStamp,
          'yyyy-MM-dd'
        ))
      ]
      // Validators.required
      // reserveLimit : [this.commentDetail.]
    });
  };
  setcheckReserve = (e): void => {
    //commentRemoved(e.value, 'Checkkk');
    this.commentDetail.checkReserve = e.value ? true : false;
  };
  getExcessViolationWindow = () => {
    this.limitExceptionWindowSubscriber = this.limitExceptionWindow$.subscribe(
      data => {
        //  debugger
        if (data === null) {
          return;
        }
        if (data.msg.includes('successfully')) {
          return;
        } else if (data.data.limitCheckWindowDto !== null) {
          this.store.dispatch<any>(
            this.commonActions.setInputData('LimitExcessData', data)
          );
          this.store.dispatch<any>(
            this.commonActions.setInputData('IsLimitAcces', true)
          );
          this.ShowLookupLimitExcess('limitExcess');
        }
      }
    );
  };

  ngOnDestroy() {
    if (this.errorSubscriber) {
      this.errorSubscriber.unsubscribe();
    }
    super.ngOnDestroy();
  }

  ShowLookupLimitExcess = (Id: string) => {
    console.log('showlookup');
    this.store.dispatch<any>(
      this.commonActions.setLookupParamData(
        'violationLookupUrl',
        '/transaction/' + this.store.getState().common.inputData.sysSeq
      )
    );

    this.ShowLookup(Id, this.store.getState().common.csLookupObject.lookupArgs);
  };

  ShowLookup = (lookupId: string, lookupArgs: any = {}) => {
    const lookupIndex = this.lookupComponents.findIndex(element => {
      return element.componentId === lookupId;
    });

    this.loadLookupComponent(lookupIndex, lookupArgs);
  };

  loadLookupComponent = (clickIndex, lookupArgs: any = {}) => {
    // debugger
    const componentItem = this.lookupComponents[clickIndex];
    const componentObject =
      componentItem.component === null
        ? DynamicLookupComponent
        : componentItem.component;
    const componentFactory = this.componentFactoryResolver.resolveComponentFactory(
      componentObject
    );
    ////commentRemoved=>>', this.lookupHost);
    const viewContainerRef = this.lookupHost.viewContainerRef;
    viewContainerRef.clear();

    const componentRef = viewContainerRef.createComponent(componentFactory);
    this.gDynamicComponents.push(viewContainerRef);

    // this.appState.setInputLookupData('actionUrl', componentItem.data.actionUrl);
    // this.SetCommonStoreObject('LookupParams', 'csLookupParamsObject', 'lookupUrl', componentItem.data.actionUrl);
    this.store.dispatch<any>(
      this.commonActions.setLookupParamData(
        'lookupResultSet',
        'lookupResultSet'
      )
    );
    this.store.dispatch<any>(
      this.commonActions.setLookupParamData(
        'additionalUrl',
        componentItem.data.additionalUrl
      )
    );
    this.store.dispatch<any>(
      this.commonActions.setLookupParamData(
        'ConditionObjUrl',
        componentItem.data.ConditionObjUrl
      )
    );
    this.store.dispatch<any>(
      this.commonActions.setLookupParamData(
        'lookupUrl',
        componentItem.data.lookupUrl
      )
    );
    this.store.dispatch<any>(
      this.commonActions.setLookupParamData(
        'commentUrl',
        componentItem.data.commentUrl
      )
    );

    this.store.dispatch<any>(
      this.commonActions.setLookupParamData(
        'targetControls',
        componentItem.data.targetControls
      )
    );
    this.store.dispatch<any>(
      this.commonActions.setLookupParamData(
        'targetFields',
        componentItem.data.targetFields
      )
    );
    this.store.dispatch<any>(
      this.commonActions.setLookupParamData('lookupArgs', lookupArgs)
    );
  };
}
