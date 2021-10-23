import { Component, OnInit, ComponentFactoryResolver } from '@angular/core';
import { LookupComponent } from 'app/modules/common/components/CoreScripts/lookup.component';
import { NgRedux, select } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { DataService } from 'app/appstore/data.service';
import { FormBuilder, Validators } from '@angular/forms';
import { CommentDTO } from '../comment';

@Component({
  selector: 'corr-insert-comment',
  templateUrl: './insert-comment.component.html'
})
export class InsertCommentComponent extends LookupComponent<CommentDTO>
  implements OnInit {
  // observable to get user custom detail
  @select(['userData', 'userDetailData']) userData$;
  @select(['transaction', 'TransactionDealInfo']) dealInfo$;
  @select(['common', 'csDetailData']) detailDS$;
  @select(['common', 'errormsg']) $errorMsg: any;
  @select(['common', 'selectComment']) commentData$;
  @select(['common', 'csChildDetailData']) childDetailDS$;
  submitted = false;
  private userIdFromStore: any; // this is userId From User Custom detail
  private userNameFromStore: any; // this is userName From User Custom detail
  private radioGroupCommentType: any; // this stores the comment types in array to render to the screen
  private toggleCommentType = 1; // *ngIf Variable to show select-box or not
  private commentForm: any; // variable to store the form, just like gDetailForm in other objects
  private commentDetail = new Object() as CommentDTO; // variable to store the values, just like gDetailDS in other objects
  private gCommentDS: {};
  obsDetailDS: any;
  private errorSubscriber: any;
  private gCommentSelected: any; // stores the comment which is selected from the select-box
  operationActionType: any;
  gDetailDS: any;

  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    private formBuilder: FormBuilder,
    public route: ActivatedRoute,
    public dataService: DataService
  ) {
    super(
      store,
      commonActions,
      componentFactoryResolver,
      router,
      route,
      'Insert Comments'
    );
    this.dynamicLookupVisible = true;
    this.gDetailDS = this.gModelObject;
    this.obsDetailDS = this.detailDS$.subscribe(dataoriginal => {
      const data = dataoriginal[dataoriginal.length - 1];
      // //commentRemoved(data);
      if (data !== null) {
        this.gDetailDS = data;
        this.store.dispatch<any>(
          this.commonActions.setInputData('versionNo', data.versionNo)
        );

        // this.gActionSelected = TaskConstant.EMPTY;
        // this.gActionDS = this.getSelectActions(data.status);
        // ////commentRemoved>' + data.status);
        // this.initializeDataSet();
      }
    });
  }

  ngOnInit() {
    //   debugger
    //   //commentRemoved(this.commentForm.value,"form data")
    //   this.childDetailDS$.subscribe(data => {
    //     this.gDetailDS = data;
    //     //commentRemoved(data, 'dataaa');

    //   for (const key in data) {
    //     this.commentForm.controls[key].setValue(data[key]);
    //   }
    // });
    let commentData = this.childDetailDS$.subscribe(data => {
      //commentRemoved(data, 'dataaa');
      for (const key in data) {
        if (this.commentForm && this.commentForm.controls[key])
          this.commentForm.controls[key].setValue(data[key]);
      }
    });

    this.userData$.subscribe((data: { name: any; sysSeq: any }) => {
      this.commentDetail.commentUserName = data.name;
      this.commentDetail.commentUserSysSeq = data.sysSeq;

      // let dealData = this.store.getState().common.operationDealData;
    });
    // debugger;
    this.operationActionType = this.store.getState().common.operationActionType;
    //commentRemoved(this.operationActionType, 'decccc');

    switch (this.store.getState().common.inputData.InsComtType) {
      case 'T':
      case 'TA':
        let transactionData = this.store.getState().common.inputData
          .TransactionData;
        console.log(
          'transactionData ',
          this.store.getState().common.inputData.TransactionData
        );
        this.commentDetail.parentDealSysSeq = transactionData.sysSeq;
        this.commentDetail.parentDealStatus = transactionData.status;
        this.commentDetail.parentDealStatusDescr = transactionData.statusDescr;
        this.commentDetail.parentDealType = transactionData.trxType;
        this.commentDetail.commentStatus = transactionData.status;
        break;

      case 'PB':
      case 'PBA':
        let partBoughtData = this.store.getState().common.inputData
          .partBoughtData;
        console.log(
          'partbought data ',
          this.store.getState().common.inputData.partBoughtData
        );
        this.commentDetail.parentDealSysSeq = partBoughtData.sysSeq;
        this.commentDetail.parentDealStatusDescr = partBoughtData.statusDescr;
        this.commentDetail.parentDealStatus = partBoughtData.status;
        this.commentDetail.commentStatus = partBoughtData.status;
        this.commentDetail.parentDealType = partBoughtData.trxType;
        break;

      case 'D':
        let distData = this.store.getState().common.inputData.distributionData;
        this.dealInfo$.subscribe(dealData => {
          this.commentDetail.parentDealSysSeq = dealData.sysSeq;
          this.commentDetail.parentDealStatusDescr = dealData.statusDescr;
          this.commentDetail.parentDealStatus = dealData.status;
        });
        this.commentDetail.parentDealType = distData.prntDlType;
        this.commentDetail.childDealStatus = distData.status;
        this.commentDetail.childDealType = 'D';
        this.commentDetail.childDealSysSeq = distData.sysSeq;
        this.commentDetail.childDealStatusDescr = distData.statusDescr;
        this.commentDetail.commentStatus = distData.status;
        break;

      default:
        break;
    }

    this.radioGroupCommentType = this.getCommentType();
    this.dataService.getCommentDetail('/standardcomment').subscribe(data => {
      this.gCommentDS = data.corrdata;
    });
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

  setStandardComment = (value: any) => {
    this.commentForm.controls['sysSeq'].setValue(value.selectedItem.sysSeq);
    this.commentForm.controls['commentText'].setValue(this.gCommentSelected);
  };

  checkCommentType = (event: any) => {
    if (event.value === 0) {
      this.commentForm.controls['commentText'].setValue('');
      this.commentForm.controls['commentText'].setValue(this.gCommentSelected);
    }

    this.toggleCommentType = this.commentForm.controls['commentType'].value;
  };
  cancelRecord = () => {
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
        isDetached: this.gDetailDS.isDetached ? this.gDetailDS.isDetached : 0
      },
      longData: {
        leSysSeq: this.gDetailDS.leSysSeq,
        sysSeq: this.gDetailDS.sysSeq,
        prntDealSysSeq: prntDealSysSeq,
        secStatus: this.gDetailDS.secStatus,
        lstActnStatus: this.gDetailDS.lstActnStatus
          ? this.gDetailDS.lstActnStatus
          : 0
      }
    };

    this.store.dispatch<any>(
      this.commonActions.cancelRecord(data, this.constructor)
    );
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  };

  /**This is chnage status from awaiting permission to decline deal*/
  declineDeal = () => {
    let data = {
      stringData: {},
      intData: {},

      longData: {
        sysSeq: this.gDetailDS.sysSeq,
        secStatus: this.gDetailDS.secStatus,
        status: this.gDetailDS.status
      }
    };

    this.store.dispatch<any>(
      this.commonActions.declineDealRecord(data, this.constructor)
    );
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  };

  decline = () => {
    let data = {
      stringData: {},
      intData: {
        versionNo: this.gDetailDS.versionNo ? this.gDetailDS.versionNo : 0
      },
      longData: {
        leSysSeq: this.gDetailDS.leSysSeq,
        sysSeq: this.gDetailDS.sysSeq,
        secStatus: this.gDetailDS.secStatus,
        lstActnStatus: this.gDetailDS.lstActnStatus
          ? this.gDetailDS.lstActnStatus
          : 0
      }
    };

    this.store.dispatch<any>(
      this.commonActions.declineRecord(data, this.constructor)
    );
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  };

  onSubmit = (event: any) => {
    // debugger;
    this.submitted = true;
    if (this.commentForm.invalid) {
      return;
    }

    //commentRemoved(this.operationActionType, 'Onsubmit commit');
    this.operationActionType = this.store.getState().common.operationActionType;
    //commentRemoved(this.operationActionType, 'On commit');
    if (this.operationActionType === 'Decline') {
      // debugger;
      ////commentRemoved
      this.decline();
      this.store.dispatch<any>(
        this.commonActions.setInputData('isMoveToGrid', true)
      );
      // this.$errorMsg.subscribe(msg => {
      //   if (msg != null) {
      //     // debugger;
      //     if (msg.toLowerCase().includes('successfully')) {
      //       this.store.dispatch<any>(this.commonActions.setLoadVisible(true));

      //       this.showGrid();

      //       this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
      //     }
      //     //else ////commentRemoved!');
      //   }
      // });
      this.store.dispatch(this.commonActions.setOperationActionType(''));
    }
    if (this.operationActionType === 'CancelRecord') {
      ////commentRemoved
      this.cancelRecord();
      this.store.dispatch<any>(
        this.commonActions.setInputData('isMoveToGrid', true)
      );
      this.store.dispatch(this.commonActions.setOperationActionType(''));
    }
    if (this.operationActionType === 'Deal_Decline_Action') {
      this.declineDeal();
      this.store.dispatch<any>(
        this.commonActions.setInputData('isMoveToGrid', true)
      );
      this.store.dispatch(this.commonActions.setOperationActionType(''));
    }

    this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
    this.commentDetail = this.commentForm.value;
    this.commentDetail.commentType = this.commentDetail.commentType ? 1 : 0;
    this.commentDetail.commentTimeStamp = new Date();

    this.dataService
      .addData('/comment/', this.commentDetail)
      .toPromise()
      .then(() => {
        this.store.dispatch<any>(this.commonActions.getCommentLookupGrid());
      });
    this.commentForm.controls['commentText'].setValue('');
    // this.update();
    this.submitted = false;
    this.store.dispatch(this.commonActions.setOperationActionType(''));
    this.closePopup();
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  };

  update = () => {
    this.gDetailDS = this.store.getState().common.inputData.dataTrx;

    this.store.dispatch<any>(
      this.commonActions.updateRecord(this.gDetailDS, this.constructor)
    );
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  };

  getCommentType = (): any => {
    return [
      { id: 0, text: 'Insert Standard Comments' },
      { id: 1, text: 'Insert Manual Comments' }
    ];
  };

  ngAfterViewInit(): void {
    // debugger
    //commentRemoved(this.commentForm.value, 'form data');
    //commentRemoved(this.commentForm.controls);
  }

  get f() {
    return this.commentForm.controls;
  }

  ngOnDestroy() {
    if (this.errorSubscriber) {
      this.errorSubscriber.unsubscribe();
    }
    super.ngOnDestroy();
  }

  /**
   * @summary In initializeDataSet() method user can create detail form using FormBuilder and construct a new FormGroup
   * instance. gDetailForm is a gernalized dataForm of insert comment object. The FormBuilder provides
   * syntactic sugar that shortens creating instances of a FormControl, FormGroup, or FormArray. It reduces the
   * amount of boilerplate needed to build complex forms
   */
  initializeDataSet = () => {
    this.commentForm = this.formBuilder.group({
      sysSeq: [this.commentDetail.sysSeq || ''],

      commentText: [this.commentDetail.commentText || '', Validators.required],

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

      commentStatus: [this.commentDetail.commentStatus || '']
    });
  };
}
