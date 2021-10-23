import { TaskConstant } from './../../../../common/enums-constants/task-const.const';
import { CommonActions } from './../../../../../appstore/common/common.actions';

import { FormBuilder, Validators } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';

import { NgRedux, select } from '@angular-redux/store';
import { ListDetailComponent } from './../../../../common/components/CoreScripts/list-detail.component';
import {
  Component,
  OnInit,
  ComponentFactoryResolver,
  ViewChild,
  AfterViewInit,
  ViewChildren,
  QueryList
} from '@angular/core';
import {
  CurrencyDirectiveFunctions,
  localizeDetailData
} from '../../../../common/directives/currency-directive-functions';
import { Router } from '@angular/router';
import { DetailComponent } from '../../../../common/components/CoreScripts/detail.component';
import { ComponentItem } from '../../../../common/components/Host/component-host-item';
import { CollateralLookupComponent } from '../../../../setup/components/collateral/collateral-lookup/collateral-lookup.component';
import { LookupHostDirective } from '../../../../common/components/Host/lookup-host.directive';
import { FormAndListComponent } from '../../../../common/components/CoreScripts/listAndForm';
import { SubtabActions } from '../../../../../appstore/subtab/subtab.actions';
import { CblimitSharingPriv } from '../../../../limits/component/cblimit/cblimitsharing';
import { DataService } from 'app/appstore/data.service';
import notify from 'devextreme/ui/notify';
import { TransCollateralActions } from 'app/appstore/transaction/transCollateral/transCollateral.actions';
import { TransactionActions } from 'app/appstore/transaction/transaction.actions';
import { DecimalPipe } from '@angular/common';
import { AccordianItemComponent } from '../../../../common/components/accordian-item/accordian-item.component';
import {
  TransactionAmendCollateral,
  TransAmendCollateralPriv
} from '../transaction-amend-collateral';

@Component({
  selector: 'corr-transaction-amend-collateral-detail',
  templateUrl: './transaction-amend-collateral-detail.component.html',
  providers: [DecimalPipe]
})
export class TransactionAmendmentCollateralDetailComponent
  extends FormAndListComponent<TransactionAmendCollateral>
  implements OnInit, AfterViewInit {
  @ViewChildren(AccordianItemComponent) accordians: QueryList<
    AccordianItemComponent
  >; //accordian variable
  selectindex = '0'; //accordian variable
  isHidden = true;
  isExpand = false;
  isMultiple = true;
  isCollapsible = true;
  @select(['sysParams', 'sysParamsDetailData']) sysParams$;
  @select(['common', 'csDetailData']) parentDetailData$;
  @select(['subtab', 'subtabListData']) gridData$;
  @select(['transcollateral', 'submitStatus']) submitStatus$;
  private localizeDetailData: any;
  private localizedZero: any;
  detailLocalizeAmountMap = {};
  collateralValues: any = {};
  sysParamsSubscriber: any;
  parentDetailDataSubscriber: any;
  gridDataSubscriber: any;
  submitStatusSubscriber: any;
  effectiveCollateralReadOnly: any;
  effectiveCollateralCvReadOnly: any;
  /** Lookup Target Controls & Fields */
  private collateralTargetControls: any;
  private collateralTargetFields: any;
  ccySysSeq: any;
  ccyRate: any;
  ccyName: any;
  trxSysSeq: any;
  trxAmount: any;
  transactionStatus: any;
  gActionDS: any;
  gActionList: any;
  isDealLock = false;
  sysParamsRate: any;
  submitted = false;
  IsEffective: false;
  id: number;
  totalAmount: number;
  private hideOrShowLookupButton: boolean;
  hidePrivlagesList = true;

  //----------

  directiveValues: any;

  //
  toggleList = false;
  isSave: boolean;
  isUpdate: boolean;
  toogleResType = true;
  hideGrid = false;
  isChecked = false;
  isCheckedtemp = true;
  //----------

  j: number;
  //isUpdate: boolean;
  isInterestFee: any;
  gridListDS: any = new Object() as TransactionAmendCollateral;
  isMandatory: any;
  gLocalListDS: any = new Object() as TransactionAmendCollateral;
  gAddLocalListDS: any = new Object() as TransactionAmendCollateral;
  sysBaseCurrency: any;
  lookupControlsMAp = {};
  amendmentMode: any;
  isIncreased: boolean;
  /**The constructor is feature of Typescript class, which is called when class is instantiated. 
    *Constructor is used to create new instance of a class. It can’t be used to decide 
    *when Angular has finished the initialization of component. In Angular, constructor can be 
    *used to initialize the fields and angular DI [Dependency Injection] looks for 
    *constructor parameters to find providers and resolve dependencies and passes them as 
    *constructor arguments.
    * @param {store} store store holds the whole state tree of your application. 
    * The only way to change the state inside it is to dispatch an action on it.
     * It's what you'll inject into your Angular application as a service
    
    * @param {commonActions} commonActions are payloads of information that send data from your application to your store against any actions. 
    * They are the only source to cache data / fetch in store. 
    
    * @param {TransCollateralActions} transCollateralActions are payloads of information that send data from your application to your store against any actions. 
    * They are the only source to cache data / fetch in store. 
    
    * @param {TransactionAction} transactionAction are payloads of information that send data from your application to your store against any actions. 
    * They are the only source to cache data / fetch in store. 
    
    * @param {componentFactoryResolver} componentFactoryResolver simple registry that maps Components to generated
    * ComponentFactory classes that can be used to create instances of components.
    
    * @param {router} router is an optional service that presents a particular component view
    * for a given URL. It is not part of the Angular core. It is in its own library package, 
    * @angular/router
    
    * @param {activatedRoute} activatedRoute carries the information about a route linked to a component 
    * loaded into the Angular app template.
    
    *@param {DatePipe} datePipe used to transform dates and date formats
    
    *@param {DialogService} DialogService is an Angular service that provides API calls 
    *which are used to create Dialog instances dynamically.
    *This means that the service helps create Dialog instances from TypeScript based on user 
    *interactions and without the need to define the component in a template.
    *
    *@param {FormBuilder} Creates an AbstractControl from a user-specified configuration.
    *The FormBuilder provides syntactic sugar that shortens creating instances of a FormControl, FormGroup, or FormArray. 
    *It reduces the amount of boilerplate needed to build complex forms.
    *
      Super
     * @param {store}
     * @param {commonActions} 
     * @param {activatedRoute} 
     * @param {router} 
     * @param {route} 
     */

  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    public transCollateralActions: TransCollateralActions,
    public transactionAction: TransactionActions,
    public componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public subtabActions: SubtabActions,
    public transAmendCollateralPriv: TransAmendCollateralPriv,
    public route: ActivatedRoute,
    private formBuilder: FormBuilder,
    public dataService: DataService,
    public decimalPipe: DecimalPipe,
    public currencyDirectiveFunctions: CurrencyDirectiveFunctions
  ) {
    super(
      store,
      commonActions,
      subtabActions,
      componentFactoryResolver,
      router,
      route,
      2010,
      transAmendCollateralPriv
    );
    this.localizeDetailData = localizeDetailData.bind(this);
    this.localizedZero = this.currencyDirectiveFunctions.localizeAmount(0, 2);
    this.gObjName = 'transCollateral';
    this.parentUrl = '/transactionamendment/';
    let transData = this.store.getState().transaction.inputData.TransactionData;
    if (transData && transData.isLockByOtherUser === 1) {
      this.isDealLock = true;
      this.gActionList = [
        { prvValue: -9999, val: this.corrLocalize(TaskConstant.BACK) },
        { prvValue: 4, val: this.corrLocalize(TaskConstant.CLEAR) }
      ];
    }
    this.sortAction(this.gActionDS);
  }

  setInputData: (key, value) => void = this.contructAction(
    this.commonActions.setInputData
  );

  setReadOnlyValues() {
    setTimeout(() => {
      this.effectiveCollateralReadOnly = this.currencyDirectiveFunctions.localizeAmount(
        this.gListDetailForm.controls['effCltrlAmount'].value,
        2
      );
      this.effectiveCollateralCvReadOnly = this.currencyDirectiveFunctions.localizeAmount(
        this.gListDetailForm.controls['effCltrlAmountCv'].value,
        2
      );
      this.gListDetailForm.controls['effCltrlAmount'].setValue(
        this.effectiveCollateralReadOnly
      );
      this.gListDetailForm.controls['effCltrlAmountCv'].setValue(
        this.effectiveCollateralCvReadOnly
      );
    }, 0);
    // if(this.effectiveCollateralReadOnly == 0)
    // {
    //   this.effectiveCollateralReadOnly = this.currencyDirectiveFunctions.localizeAmount( this.gListDetailForm.controls['effCltrlAmount'].value,2);
    //   this.effectiveCollateralCvReadOnly = this.currencyDirectiveFunctions.localizeAmount(this.gListDetailForm.controls['effCltrlAmountCv'].value,2);
    // }
  }

  /**
   * used to get the version No of Transaction from store
   */

  getVersionNo() {
    return this.store.getState().transaction.inputData.TransactionData.status;
  }

  /**
   * this method is used to get maintain the version control between
   * Transaction and TransGuarantor
   */

  updateVersionNo() {
    let prevData = this.store.getState().transaction.inputData.TransactionData;
    // //commentRemoved(prevData.versionNo, '!');
    prevData.versionNo = prevData.versionNo + 1;
    // //commentRemoved(prevData.versionNo, '!!');

    this.store.dispatch<any>(
      this.transactionAction.setInputData('TransactionData', prevData)
    );
  }

  /**The ngOnInit function is one of an Angular component's life-cycle methods.
   * Life cycle methods (or hooks) in Angular components allow you to run a piece of code at
   * different stages of the life of a component.
   * The ngOnInit method is called shortly after the component is created.
   * This method cantains some specific code of RiskFeeType-detail-component like initialize default variables,
   * lookup components, initialize reactive form dataset or fill detail etc.
   */

  ngOnInit() {
    this.directiveValues = [
      'cltrlAmount',
      'cltrlAmountCv',
      'effCltrlAmount',
      'effCltrlAmountCv'
    ];
    this.store.dispatch<any>(
      this.commonActions.setInputData('isAccordionOpen', -1)
    );
    if (
      this.store.getState().common.inputData.TranslookupCollateralHide !=
        undefined &&
      !this.store.getState().common.inputData.TranslookupCollateralHide
    ) {
      this.hidePrivlagesList = this.store.getState().common.inputData.TranslookupCollateralHide;
      this.setInputData('TranslookupCollateralHide', true);
    }

    this.submitStatusSubscriber = this.submitStatus$.subscribe(data => {
      // //commentRemoved(data);
      // ////commentRemoved
      if (data.includes('successColl')) {
        // //commentRemoved(data, 'SubmitStatus');
        //    ;
        this.store.dispatch(this.transCollateralActions.setSubmitStatus(''));
        this.updateVersionNo();
        this.gformDS = {};
        this.initializeForListDataSet();
      }
    });

    let data = this.store.getState().transaction.inputData.TransactionData;

    this.ccyRate = data.ccyRate;
    this.ccyName = data.ccyCode;
    if (this.ccyName === undefined || this.ccyName === '')
      this.ccyName = data.ccyName;

    this.trxSysSeq = data.sysSeq;
    this.ccySysSeq = data.ccySysSeq;
    this.trxAmount = this.currencyDirectiveFunctions.convertToSimpleValue(
      data.balAmountCv
    );
    this.transactionStatus = data.status;

    this.sysParamsSubscriber = this.sysParams$.subscribe(data => {
      this.sysBaseCurrency = data.sbcCode;
      this.sysParamsRate = data.avgRate;
    });

    this.collateralTargetControls =
      'cltrlSysSeq, cltrlName, cltrlCode, isEffective';
    this.collateralTargetFields =
      'sysSeq, colName, colCode, colReduceFromTransAmount';
    this.lookupControlsMAp['collateral'] = [
      this.collateralTargetControls,
      this.collateralTargetFields
    ];
    this.lookupComponents = [
      new ComponentItem('collateral', CollateralLookupComponent, {
        lookupUrl: '/collateral',
        targetControls: this.collateralTargetControls,
        targetFields: this.collateralTargetFields
      })
    ];

    this.collateralcreate();
    this.initializeForListDataSet();
    this.gridDataSubscriber = this.gridData$.subscribe(data => {
      if (data.length != 0) {
        this.hideGrid = true;
      }
      this.gridListDS = data;
    });
  }

  collateralcreate = () => {
    this.create();
    let statuses = [10, 410, 400];
    if (statuses.includes(this.transactionStatus)) {
    } else {
      this.gActionDS = this.getChileSelectActions(this.transactionStatus);
      // this.manageActions();
      ////commentRemoved=>', this.gActionDS);
    }
  };

  /**
   * This method according to the status of the record
   * disables the entire form OR enables the entire form.
   */
  enableOrDisableFormBasedOnStatus = () => {
    let currentStatus = this.transactionStatus;
    ////commentRemoved

    if (currentStatus < 30 || [410, 400].includes(currentStatus)) {
      this.hideOrShowLookupButton = true;
      setTimeout(() => this.gListDetailForm.enable());
    } else if (currentStatus >= 30) {
      this.hideOrShowLookupButton = false;
      setTimeout(() => this.gListDetailForm.disable());
    }
  };

  /**
   * A lifecycle hook that is called after Angular has fully initialized a component's view.
   * Define an ngAfterViewInit() method to handle any additional initialization tasks.
   */

  ngAfterViewInit() {
    if (
      this.store.getState().common.inputData.newWindowSysSeq != undefined &&
      this.store.getState().common.inputData.newWindowSysSeq != ''
    ) {
      this.store.dispatch<any>(
        this.transCollateralActions.getList(
          this.parentUrl,
          '/collateral',
          this.store.getState().common.inputData.newWindowSysSeq
        )
      );
    } else {
      this.store.dispatch<any>(
        this.transCollateralActions.getList(this.parentUrl)
      );
    }
  }

  /** The ngOnDestroy function is one of an Angular component's life-cycle methods.
   *A lifecycle hook that is called when a directive, pipe, or service is destroyed.
   *Use for any custom cleanup that needs to occur when the instance is destroyed.
   *This method destroy DetailDataSet and lookuphost, and unsubcribe the NewRecord,
   * DetailDataSet,AutoLookupDataSet and LookupResultSet of detail-component
   */

  ngOnDestroy() {
    this.setInputData('listsysSeq', '');
    this.store.dispatch(
      this.transCollateralActions.setInputData('parentUrl', '')
    );
    if (this.sysParamsSubscriber) this.sysParamsSubscriber.unsubscribe();
    if (this.gridDataSubscriber) this.gridDataSubscriber.unsubscribe();
    if (this.parentDetailDataSubscriber)
      this.parentDetailDataSubscriber.unsubscribe();
    if (this.submitStatusSubscriber) this.submitStatusSubscriber.unsubscribe();
    this.isDealLock = false;
    super.ngOnDestroy();
  }

  /**
   * Setting the value to property of lookupArgs.
   * Note we are sending the respective Name to detail component @method ShowLookup .
   * @param {id} contains the lookup name
   */

  ShowLookupCollateral = (Id: string) => {
    /** setting the value to property of lookupArgs */
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.gListDetailForm.controls['cltrlName'].value
    };

    this.ShowLookup(
      Id,
      this.store.getState().transcollateral.csLookupObject.lookupArgs
    );
  };

  // showAutolookup = (lookupId: string, e) => {
  //   this.store.getState().common.csAutoLookupParams.lookupArgs = {
  //     lookupUrl: lookupId
  //   };
  //   this.getlookupData(
  //     this.store.getState().common.csAutoLookupParams.lookupArgs,
  //     e
  //   );
  // };

  /**
   * used to get the sum of collateral and guarantor effectiveAmountCv's
   */

  getCollateralAndGuarantorAmount() {
    if (
      this.trxSysSeq !== '' &&
      this.trxSysSeq !== undefined &&
      this.trxSysSeq !== 0
    )
      this.dataService
        .getCollateralAndGuarantorAmount('/transaction', this.trxSysSeq)
        .subscribe(data => {
          this.totalAmount = data.data;
          this.store.dispatch<any>(
            this.transCollateralActions.setInputData(
              'CollateralGurantourAmountSum',
              data.data
            )
          );
        });
  }

  setMap() {
    this.detailLocalizeAmountMap = {
      cltrlAmount: 2,
      cltrlAmountCv: 2,
      cltrlPaidAmount: 2,
      cltrlPaidAmountCv: 2,
      effCltrlAmount: 2,
      effCltrlAmountCv: 2
    };
  }

  /**
   * In initializeForListDataSet() method user can create detail form using FormBuilder and construct a new FormGroup
   * instance. gDetailForm is a gernalized dataForm of RiskFeeType object detail component. The FormBuilder provides
   * syntactic sugar that shortens creating instances of a FormControl, FormGroup, or FormArray. It reduces the
   * amount of boilerplate needed to build complex forms
   */

  initializeForListDataSet = () => {
    if (this.gformDS.trxAmdCollSysSeq) {
      this.setMap();
      this.gformDS = this.localizeDetailData(
        this.gformDS,
        this.detailLocalizeAmountMap
      );
    }

    this.gListDetailForm = this.formBuilder.group({
      /* General accordion fields start here */

      // System Ref. No.
      trxAmdCollSysSeq: [this.gformDS.trxAmdCollSysSeq || ''],
      prntTransactionAmdSysSeq: [
        this.gformDS.prntTransactionAmdSysSeq || this.trxSysSeq
      ],
      amendmentMode: [this.gformDS.amendmentMode || 1],
      amendmentModeAmount: [
        this.gformDS.amendmentModeAmount || this.localizedZero
      ],
      amendmentModeAmountCv: [
        this.gformDS.amendmentModeAmountCv || this.localizedZero
      ],
      // Status
      ccyRate: [this.gformDS.ccyRate || this.ccyRate],

      // Secondary Status

      // Contract Ref. No.
      ccySysSeq: [this.gformDS.ccySysSeq || this.ccySysSeq],

      // Reservation Required(checkbox)
      ccyName: [this.gformDS.ccyName || this.ccyName],

      // TFS / LC Ref. No.
      cltrlAmount: [
        this.gformDS.cltrlAmount || this.localizedZero,
        Validators.required
      ],
      cltrlAmountCv: [this.gformDS.cltrlAmountCv || this.localizedZero],
      /* General accordion fields end here */

      /* Basic info accordion fields start here */
      /* EnteredByBranch field comes here */

      // Other Ext. Ref. No.
      cltrlPaidAmount: [this.gformDS.cltrlPaidAmount || this.localizedZero],
      cltrlPaidAmountCv: [this.gformDS.cltrlPaidAmountCv || this.localizedZero],
      // Site Lookup
      cltrlPcnt: [this.gformDS.cltrlPcnt || 0],
      cltrlSysSeq: [this.gformDS.cltrlSysSeq || ''],
      cltrlCode: [this.gformDS.cltrlCode || '', Validators.required],
      cltrlInformation: [this.gformDS.cltrlInformation || ''],
      // Counter Party Lookup
      cltrlName: [this.gformDS.cltrlName || ''],
      effCltrlAmount: [this.gformDS.effCltrlAmount || this.localizedZero],
      effCltrlAmountCv: [this.gformDS.effCltrlAmountCv || this.localizedZero],
      isEffective: [this.gformDS.isEffective || 0],

      // Referer Required(checkbox)
      prevEffCltrlAmt: [this.gformDS.prevEffCltrlAmt || this.localizedZero],

      // Counter Party Branch Name
      prevEffCltrlAmtCv: [this.gformDS.prevEffCltrlAmtCv || this.localizedZero]

      /* Other Information accordion fields end here */
    });

    this.IsEffective = this.gListDetailForm.controls['isEffective'].value;
    this.amendmentMode = this.getAmendmentMode();
    this.setReadOnlyValues();
    this.getCollateralAndGuarantorAmount();
    this.enableOrDisableFormBasedOnStatus();
  };

  /**This action is enable after performing Create New / Modify action.
   * this function provide to Save the record
   *
   */

  save = (parentUrl = '') => {
    // this.store.dispatch<any>(this.commonActions.addRecord(this.gformDS));
    // //commentRemoved(parentUrl, 'Testttt');
    this.store.dispatch<any>(
      this.transCollateralActions.addRecord(this.gformDS, parentUrl)
    );

    // this.store.dispatch<any>(
    //   this.commonActions.addChildRecord(this.gformDS)
    // );
    this.initializeForListDataSet();
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
    // this.gListDS = null;
  };

  /**This action is enable after performing  Modify / verified action.
   * this function provide  to Update the record
   */

  update = (parentUrl = '') => {
    //   ;
    this.store.dispatch<any>(
      this.transCollateralActions.updateRecord(this.gformDS, parentUrl)
    );
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
    // notify('Updated successfully', 'success', 3000);
  };

  /**This action is enable after performing Create New / Modify action.
   * this function provide  to Delete the record
   */

  delete = (parentUrl = '') => {
    const currentRecord = this.dxDataList.instance.getSelectedRowsData();
    if (
      currentRecord === null ||
      currentRecord === undefined ||
      currentRecord[0] === undefined
    ) {
      return;
    }
    // //commentRemoved(
    //   currentRecord[0].sysSeq,
    //   this.gformDS.prntLmtVersionNo,
    //   parentUrl
    // );
    // //commentRemoved(
    //   this.gformDS.trxCollSysSeq,
    //   'SYSSEQ',
    //   this.gformDS.prntLmtVersionNo,
    //   'transaction/'
    // );

    this.store.dispatch<any>(
      this.transCollateralActions.deleteRecord(
        this.gformDS.trxAmdCollSysSeq,
        this.gformDS.prntLmtVersionNo,
        parentUrl
      )
    );
    // notify('Deleted successfully', 'success', 3000);

    // this.initializeForListDataSet();
    this.create();
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  };

  resetValues() {
    this.currencyDirectiveFunctions.resetTheValues(
      this.collateralValues,
      this.gListDetailForm
    );
  }

  checkZeroAndIsEffective(balAmount, amount, trxAmount) {
    if (balAmount == 0) {
      this.resetValues();
      notify('The Amount entered must be greater than 0');
      return true;
    }
    if (amount > trxAmount) {
      this.resetValues();
      notify('Applicable Amount cannot be > Transaction Amount');
      return true;
    }
    if (amount === 0 && this.gListDetailForm.controls['isEffective'].value) {
      this.resetValues();
      notify('The Amount entered must be greater than 0');
      return true;
    }
  }

  /**A onSubmit function that is executed After form submit event is occured.
   * check if the data is valid and perfomes desired event
   * @param {e}
   */

  onSubmit(e) {
    let balAmount = Number.parseFloat(
      this.currencyDirectiveFunctions.convertToSimpleValue(
        this.gListDetailForm.controls['cltrlAmount'].value
      )
    );

    let amount = Number.parseFloat(
      this.currencyDirectiveFunctions.convertToSimpleValue(
        this.gListDetailForm.controls['effCltrlAmountCv'].value
      )
    );

    let values = [
      'cltrlAmount',
      'cltrlAmountCv',
      'effCltrlAmount',
      'effCltrlAmountCv'
    ];
    values.forEach(element => {
      this.currencyDirectiveFunctions.savePreviousValues(
        element,
        this.collateralValues,
        this.gListDetailForm
      );
    });
    //Subract entered amount + totalAmount from trxAmount

    let subractedAmount = this.trxAmount - this.totalAmount;
    // //commentRemoved(this.totalAmount, subractedAmount);
    switch (e.itemData.prvValue) {
      case -9999:
        //   this.gLocalListDS = this.gListDetailForm.value;

        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        this.showGrid();
        this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        break;

      case 20:
        if (this.isUpdate === true) {
          if (balAmount <= 0) {
            notify('no value specified for applicable amount');
            return;
          }

          this.submitted = true;
          if (this.gListDetailForm.invalid) {
            this.resetValues();
            return;
          }
          this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
          subractedAmount += this.gformDS.effCltrlAmountCv;

          if (this.checkZeroAndIsEffective(balAmount, amount, this.trxAmount)) {
            this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
            return;
          }

          this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
          if (
            this.trxAmount <
            amount + this.totalAmount - this.gformDS.effCltrlAmountCv
          ) {
            this.resetValues();
            alert(
              'The Amount entered is not valid , you can try amount upto ' +
                subractedAmount
            );
            this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
            return;
          }

          this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
          this.gformDS = this.gListDetailForm.value;

          this.update(this.parentUrl);
          // this.updateVersionNo();
          this.create();
          this.submitted = false;
          this.resetValues();
        } else {
          notify('select record first', 'warning', 500);
        }
        break;

      case 10:
        if (this.isUpdate === false) {
          this.submitted = true;
          if (this.gListDetailForm.invalid) {
            this.resetValues();
            return;
          }

          if (balAmount <= 0) {
            notify('no value specified for applicable amount');
            return;
          }

          this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
          if (this.checkZeroAndIsEffective(balAmount, amount, this.trxAmount)) {
            this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
            return;
          }

          this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
          if (this.trxAmount < amount + this.totalAmount) {
            this.resetValues();
            alert(
              'The Amount entered is not valid , you can try amount upto ' +
                subractedAmount
            );
            this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
            return;
          }
          this.store.dispatch<any>(this.commonActions.setLoadVisible(true));

          this.gformDS = this.gListDetailForm.value;
          this.gformDS.isEffective = this.gformDS.isEffective ? 1 : 0;
          this.save(this.parentUrl);
          // this.updateVersionNo();
          this.create();
          this.resetValues();
          this.submitted = false;
        } else {
          notify('Existing record', 'success', 3000);
        }
        break;

      case -1:
        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        this.gformDS = this.gListDetailForm.value;

        this.collateralcreate();
        break;

      case 40:
        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        if (this.isUpdate === true) {
          this.gformDS = this.gListDetailForm.value;

          this.delete();
          this.create();
          this.resetValues();
        } else {
        }
        break;

      default:
        this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        this.gActionDS = this.getChileSelectActions(this.transactionStatus);
        // this.manageActions();
        ////commentRemoved=>', this.gActionDS);

        break;
    }
  }

  // manageActions()
  // {
  //   if(![10,410].includes(this.transactionStatus))
  //       {
  //         let i = -1;
  //         for (let index = 0; index < this.gActionDS.length; index++) {
  //           const element = this.gActionDS[index];
  //           if(element['val'] == TaskConstant.SAVE)
  //           {
  //             i = index;
  //             break;
  //           }

  //         }
  //         if(i != -1)
  //         this.gActionDS.splice(i,1);
  //       }
  // }

  /**
   * This method is used to calclate counterValues for amounts and
   * respective percantages or vice versa
   */

  counterValueCalc = (controlName: string) => {
    let controlValue = this.gListDetailForm.controls[controlName].value;
    controlValue = this.currencyDirectiveFunctions.convertToSimpleValue(
      controlValue
    );

    if (
      this.ccyRate === null ||
      this.ccyRate === undefined ||
      this.ccyRate === 0
    ) {
      const ccySysSeq = this.gListDetailForm.controls['ccySysSeq'].value;

      this.dataService.getDetail('/currency', ccySysSeq).subscribe(data => {
        this.ccyRate.setValue(data.avgRate);
        this.ccyName = data.ccyName;
      });
      this.gListDetailForm.controls[controlName + 'Cv'].setValue(
        controlValue / this.ccyRate
      );
    } else {
      this.gListDetailForm.controls[controlName + 'Cv'].setValue(
        controlValue / this.ccyRate
      );
    }

    this.gListDetailForm.controls[controlName + 'Cv'].setValue(
      this.currencyDirectiveFunctions.localizeAmount(
        controlValue / this.ccyRate,
        2
      )
    );

    this.Calculate();
  };

  getSelectActions = (): any => {};

  getAmendmentMode = () => {
    return [
      { id: 0, val: 'Decrease By' },
      { id: 1, val: 'Increase By' }
    ];
  };

  /**
   * Loads the data to collaterals grid
   */

  loadData = (e): void => {
    this.isUpdate = true;
    this.isSave = false;
    // this.gformDS = e.key;
    this.toggleList = true;
    if (
      this.store.getState().common.inputData.newWindowSysSeq != undefined &&
      this.store.getState().common.inputData.newWindowSysSeq != ''
    ) {
      this.store.dispatch<any>(
        this.transCollateralActions.getDetail(
          e.key.trxAmdCollSysSeq,
          this.parentUrl,
          'collateral/',
          this.store.getState().common.inputData.newWindowSysSeq
        )
      );
    } else {
      this.store.dispatch<any>(
        this.transCollateralActions.getDetail(
          e.key.trxAmdCollSysSeq,
          this.parentUrl
        )
      );
    }
    // this.gActionDS = [
    //   { prvValue: -9999, val: TaskConstant.BACK },
    //   { prvValue: 560, val: TaskConstant.UPDATE },
    //   { prvValue: -1, val: TaskConstant.CLEAR },
    //   { prvValue: 570, val: TaskConstant.DELETE }
    // ];
    this.initializeForListDataSet();
  };

  /**
   * This method is used to calclate counterValues for amounts and
   * respective percantages or vice versa
   */

  cltrlCountervalueCal = (o: string) => {
    if (this.gListDetailForm.controls['cltrlAmount'].value) {
    } else {
      this.gListDetailForm.controls[o].setValue(0);
      return;
    }

    this.gListDetailForm.controls[o + 'Cv'].setValue(
      this.currencyDirectiveFunctions.convertToSimpleValue(
        this.gListDetailForm.controls[o].value
      ) / this.sysParamsRate
    );

    let per =
      (this.currencyDirectiveFunctions.convertToSimpleValue(
        this.gListDetailForm.controls[o].value
      ) *
        100) /
      this.currencyDirectiveFunctions.convertToSimpleValue(
        this.gListDetailForm.controls['cltrlAmount'].value
      );
    if (per <= 100) this.gListDetailForm.controls['cltrlPcnt'].setValue(per);
    else {
      notify('Value is greater than Amount');
      this.gListDetailForm.controls[o].setValue(0);
      // this.cltrlCountervalueCal(o);
    }
    this.Calculate();
  };

  /**
   * this method is used to limit the percenatge control to maximum 100
   */

  limit = () => {
    let v = this.gListDetailForm.controls['cltrlPcnt'].value;

    if (v > 100) {
      this.gListDetailForm.controls['cltrlPcnt'].setValue(100);
    }
  };
  // A(event) {
  //   let x = document.getElementsByClassName('form-control-plaintext');
  //   let y = x[0].attributes['class'].nodeValue;
  //   x[0].attributes['class'].nodeValue =
  //     x[0].attributes['class'].nodeValue + ' test';
  //   y = x[0].attributes['class'].nodeValue;
  //   x[0].attributes['class'].nodeValue = x[0].attributes[
  //     'class'
  //   ].nodeValue.replace('test', '');
  //   y = x[0].attributes['class'].nodeValue;
  // }

  /**
   * Rounds of the num to the specified decimal places
   * @param num
   * @param places
   */

  RoundOff(num, places) {
    var multiplier = Math.pow(10, places);
    return Math.round(num * multiplier) / multiplier;
  }

  /**
   * Calculate @member effCltrlAmount from the actual @member cltrlAmount
   * by using @member cltrlPcnt
   */

  Calculate = () => {
    setTimeout(() => {
      this.gListDetailForm.controls['effCltrlAmount'].setValue(
        this.currencyDirectiveFunctions.convertToSimpleValue(
          this.gListDetailForm.controls['cltrlAmount'].value
        ) *
          (this.gListDetailForm.controls['cltrlPcnt'].value / 100)
      );

      this.gListDetailForm.controls['effCltrlAmountCv'].setValue(
        this.currencyDirectiveFunctions.convertToSimpleValue(
          this.gListDetailForm.controls['effCltrlAmount'].value
        ) / this.ccyRate
      );

      this.setReadOnlyValues();
    }, 0);

    // if(this.trxAmount < this.totalAmount + amount)
    // {
    //   let maxPer = (  subractedAmount * 100 ) / this.gListDetailForm.controls['cltrlAmountCv'].value;
    //   if(this.RoundOff(maxPer,3) <= 0)
    //     alert("Amount enetered is greater than Transaction Amount , try an Amount upto  " + subractedAmount)
    //     this.gListDetailForm.controls['cltrlAmount'].setValue(0);
    //     this.counterValueCalc('cltrlAmount');
    //   }else{
    //   alert("The Per you entered will exceed the Transaction Amount , try a Percentage upto " + maxPer);
    //   this.gListDetailForm.controls['cltrlPcnt'].setValue(0);
    //   }

    //   this.Calculate();

    // }
  };

  /**
   * Toggle between either isEffective form control is checked or not
   * this effects the effCltrlAmount
   * if checked the value will be calculated
   * else it will be 0
   */

  isEffective = () => {
    const id = this.gListDetailForm.controls['isEffective'].value;
    this.IsEffective = id;
    if (!this.IsEffective) {
      this.gListDetailForm.controls['cltrlPcnt'].setValue(0);
      this.Calculate();
    }
  };

  amendMode = event => {};

  calculate(value) {
    let acctualAmnt = Number.parseFloat(
      this.currencyDirectiveFunctions.convertToSimpleValue(
        this.store.getState().transcollateral.transCollateralDetailData
          .effCltrlAmount
      )
    );
    let newAmmModeAmnt = 0;
    if (value < acctualAmnt) {
      this.gListDetailForm.controls['amendmentMode'].setValue(0);
      newAmmModeAmnt = acctualAmnt - value;
    } else {
      this.gListDetailForm.controls['amendmentMode'].setValue(1);
      newAmmModeAmnt = value - acctualAmnt;
    }
    this.calculateCounterValue('amendmentModeAmount', newAmmModeAmnt);
    this.calculateCounterValue('effCltrlAmount', value);
    this.effectiveCollateralCvReadOnly = this.getCounterValue(value);
    newAmmModeAmnt = this.currencyDirectiveFunctions.localizeAmount(
      newAmmModeAmnt,
      2
    );
    value = this.currencyDirectiveFunctions.localizeAmount(value, 2);
    this.gListDetailForm.controls['amendmentModeAmount'].setValue(
      newAmmModeAmnt
    );
    this.gListDetailForm.controls['effCltrlAmount'].setValue(value);
    this.effectiveCollateralReadOnly = value;
    // this.gListDetailForm.controls['amendmentModeAmount'].setValue(newAmmModeAmnt);
  }

  amendModeCalculation(controlName) {
    let acctualAmnt = Number.parseFloat(
      this.currencyDirectiveFunctions.convertToSimpleValue(
        this.store.getState().transcollateral.transCollateralDetailData
          .effCltrlAmount
      )
    );

    let effCltrlAmount = Number.parseFloat(
      this.currencyDirectiveFunctions.convertToSimpleValue(
        this.gListDetailForm.controls['effCltrlAmount'].value
      )
    );

    let cltrlAmount = Number.parseFloat(
      this.currencyDirectiveFunctions.convertToSimpleValue(
        this.gListDetailForm.controls['cltrlAmount'].value
      )
    );
    let amendmentModeAmount = Number.parseFloat(
      this.currencyDirectiveFunctions.convertToSimpleValue(
        this.gListDetailForm.controls['amendmentModeAmount'].value
      )
    );
    let amendmentMode = this.gListDetailForm.controls['amendmentMode'].value;
    let newAmount = 0;

    if (
      controlName == 'amendmentModeAmount' ||
      controlName == 'amendmentMode'
    ) {
      if (amendmentMode == 0) {
        if (acctualAmnt <= amendmentModeAmount) {
          notify('amount cannot be less than equal to 0');
          this.gListDetailForm.controls['amendmentModeAmount'].setValue(0);
          this.amendModeCalculation('amendmentModeAmount');
          return;
        }
        newAmount = acctualAmnt - amendmentModeAmount;
      } else {
        newAmount = acctualAmnt + amendmentModeAmount;
      }

      console.log('Mode :' + amendmentMode + ' NEW AMOUNT :' + newAmount);

      if (newAmount > cltrlAmount) {
        notify('amount cannot be greater than cltrl amount');
        this.gListDetailForm.controls['amendmentModeAmount'].setValue(0);
        this.amendModeCalculation('amendmentModeAmount');
        return;
      }
      effCltrlAmount = newAmount;
      this.effectiveCollateralCvReadOnly = this.getCounterValue(newAmount);
      this.calculateCounterValue('effCltrlAmount', newAmount);
      this.calculateCounterValue('amendmentModeAmount', amendmentModeAmount);
      newAmount = this.currencyDirectiveFunctions.localizeAmount(newAmount, 2);
      this.gListDetailForm.controls['effCltrlAmount'].setValue(newAmount);
      this.effectiveCollateralReadOnly = newAmount;
      // effCltrlAmount = newAmount;
    } else if (controlName == 'effCltrlAmount') {
      this.calculate(effCltrlAmount);
    }

    let prcnt = (effCltrlAmount * 100) / cltrlAmount;
    this.gListDetailForm.controls['cltrlPcnt'].setValue(
      this.currencyDirectiveFunctions.localizeAmount(prcnt, 8)
    );
  }

  amendColAmountAndPrcntChange = () => {
    let cltrlAmount = Number.parseFloat(
      this.currencyDirectiveFunctions.convertToSimpleValue(
        this.gListDetailForm.controls['cltrlAmount'].value
      )
    );
    let appPercent = this.gListDetailForm.controls['cltrlPcnt'].value;

    let effectiveAmount = (cltrlAmount * appPercent) / 100;

    console.log('VALUE : ' + effectiveAmount);
    this.calculate(effectiveAmount);
    this.calculateCounterValue('cltrlAmount', cltrlAmount);
  };

  calculateCounterValue(fieldName, value) {
    this.gListDetailForm.controls[fieldName + 'Cv'].setValue(
      this.currencyDirectiveFunctions.localizeAmount(value * this.ccyRate, 2)
    );
  }
  getCounterValue(value) {
    return this.currencyDirectiveFunctions.localizeAmount(
      value * this.ccyRate,
      2
    );
  }
}
