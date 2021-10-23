import {
  Component,
  OnInit,
  AfterViewInit,
  ComponentFactoryResolver
} from '@angular/core';
import { FormAndListComponent } from 'app/modules/common/components/CoreScripts/listAndForm';
import { select, NgRedux } from '@angular-redux/store';
import {
  TransCollateralReadOnly,
  TransCollateralReadonlyPriv
} from './trans-collateral-readonly';
import { Validators, FormBuilder } from '@angular/forms';
import { CommonActions } from 'app/appstore/common/common.actions';
import { TransCollateralActions } from 'app/appstore/transaction/transCollateral/transCollateral.actions';
import { TransactionActions } from 'app/appstore/transaction/transaction.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { SubtabActions } from 'app/appstore/subtab/subtab.actions';
import { DataService } from 'app/appstore/data.service';
import { CurrencyDirectiveFunctions } from 'app/modules/common/directives/currency-directive-functions';

@Component({
  selector: 'corr-trans-collateral-readonly',
  templateUrl: './trans-collateral-readonly.component.html',
  styleUrls: ['./trans-collateral-readonly.component.scss']
})
export class TransCollateralReadonlyComponent
  extends FormAndListComponent<TransCollateralReadOnly>
  implements OnInit, AfterViewInit {
  @select(['sysParams', 'sysParamsDetailData']) sysParams$;
  @select(['subtab', 'subtabListData']) gridData$;
  @select(['transcollateral', 'submitStatus']) submitStatus$;
  @select(['transaction', 'transDetaillookupData']) trxLookupData$;

  collateralValues: any = {};
  sysParamsSubscriber: any;
  parentDetailDataSubscriber: any;
  gridDataSubscriber: any;
  submitStatusSubscriber: any;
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
  gridListDS: any = new Object() as TransCollateralReadOnly;
  isMandatory: any;
  gLocalListDS: any = new Object() as TransCollateralReadOnly;
  gAddLocalListDS: any = new Object() as TransCollateralReadOnly;
  sysBaseCurrency: any;
  lookupControlsMAp = {};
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
    public transCollateralPriv: TransCollateralReadonlyPriv,
    public route: ActivatedRoute,
    private formBuilder: FormBuilder,
    public dataService: DataService,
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
      transCollateralPriv
    );

    this.gObjName = 'transCollateral';
    this.parentUrl = '/transaction/';
    //this.initializeForListDataSet();
    this.gformDS = {};
  }

  setInputData: (key, value) => void = this.contructAction(
    this.commonActions.setInputData
  );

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
        ////this.initializeForListDataSet();
      }
    });

    this.sysParamsSubscriber = this.sysParams$.subscribe(data => {
      this.sysBaseCurrency = data.sbcCode;
      this.sysParamsRate = data.avgRate;
    });

    this.create();
    //this.initializeForListDataSet();
    this.gridDataSubscriber = this.gridData$.subscribe(data => {
      if (data.length != 0) {
        this.hideGrid = true;
      }
      this.gridListDS = data;
    });
  }

  initializeForListDataSet = () => {
    this.gListDetailForm = this.formBuilder.group({
      /* General accordion fields start here */

      // System Ref. No.
      trxCollSysSeq: [this.gformDS.trxCollSysSeq || ''],
      prntTransactionSysSeq: [
        this.gformDS.prntTransactionSysSeq || this.trxSysSeq
      ],
      // Status
      ccyRate: [this.gformDS.ccyRate || this.ccyRate],

      // Secondary Status

      // Contract Ref. No.
      ccySysSeq: [this.gformDS.ccySysSeq || this.ccySysSeq],

      // Reservation Required(checkbox)
      ccyName: [this.gformDS.ccyName || this.ccyName],

      // TFS / LC Ref. No.
      cltrlAmount: [this.gformDS.cltrlAmount || 0, Validators.required],
      cltrlAmountCv: [this.gformDS.cltrlAmountCv || 0],
      /* General accordion fields end here */

      /* Basic info accordion fields start here */
      /* EnteredByBranch field comes here */

      // Other Ext. Ref. No.
      cltrlPaidAmount: [this.gformDS.cltrlPaidAmount || 0],

      // Site Lookup
      cltrlPcnt: [this.gformDS.cltrlPcnt || 0],
      cltrlSysSeq: [this.gformDS.cltrlSysSeq || ''],
      cltrlCode: [this.gformDS.cltrlCode || '', Validators.required],
      cltrlInformation: [this.gformDS.cltrlInformation || ''],
      // Counter Party Lookup
      cltrlName: [this.gformDS.cltrlName || ''],
      effCltrlAmount: [this.gformDS.effCltrlAmount || 0],
      effCltrlAmountCv: [this.gformDS.effCltrlAmountCv || 0],
      isEffective: [this.gformDS.isEffective || 0],

      // Referer Required(checkbox)
      prevEffCltrlAmt: [this.gformDS.prevEffCltrlAmt || 0],

      // Counter Party Branch Name
      prevEffCltrlAmtCv: [this.gformDS.prevEffCltrlAmtCv || 0]

      /* Other Information accordion fields end here */
    });
  };
  /**
   * This method according to the status of the record
   * disables the entire form OR enables the entire form.
   */
  enableOrDisableFormBasedOnStatus = () => {
    let currentStatus = this.transactionStatus;
    ////commentRemoved

    if (currentStatus < 30) {
      this.hideOrShowLookupButton = true;
      setTimeout(() => this.gListDetailForm.enable());
    }

    if (currentStatus >= 30) {
      this.hideOrShowLookupButton = false;
      setTimeout(() => this.gListDetailForm.disable());
    }
  };

  /**
   * A lifecycle hook that is called after Angular has fully initialized a component's view.
   * Define an ngAfterViewInit() method to handle any additional initialization tasks.
   */

  ngAfterViewInit() {
    this.trxLookupData$.subscribe(trxData => {
      if (trxData != '') {
        //  this.this.gformDS  = trxData;

        this.store.dispatch(
          this.transactionAction.setInputData('TransactionData', trxData)
        );
        ////commentRemoved
        let data = this.store.getState().transaction.inputData.TransactionData;
        ////commentRemoved>>>> Collateral Trans Data:', data);
        this.ccyRate = data.ccyRate;
        this.ccyName = data.ccyCode;
        if (this.ccyName === undefined || this.ccyName === '')
          this.ccyName = data.ccyName;

        this.trxSysSeq = data.sysSeq;
        this.ccySysSeq = data.ccySysSeq;
        this.trxAmount = data.balAmountCv;
        this.transactionStatus = data.status;

        this.store.dispatch<any>(
          this.transCollateralActions.getList(
            this.parentUrl,
            '/collateral',
            this.store.getState().transaction.inputData.TransactionData.sysSeq
          )
        );
        this.getCollateralAndGuarantorAmount();
        this.enableOrDisableFormBasedOnStatus();
      }
    });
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

    super.ngOnDestroy();
  }

  /**
   * Setting the value to property of lookupArgs.
   * Note we are sending the respective Name to detail component @method ShowLookup .
   * @param {id} contains the lookup name
   */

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
    //this.initializeForListDataSet();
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

    this.store.dispatch<any>(
      this.transCollateralActions.deleteRecord(
        currentRecord[0].sysSeq,
        this.gformDS.prntLmtVersionNo,
        parentUrl
      )
    );
    // notify('Deleted successfully', 'success', 3000);

    // //this.initializeForListDataSet();
    this.create();
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  };

  resetValues() {
    this.currencyDirectiveFunctions.resetTheValues(
      this.collateralValues,
      this.gListDetailForm
    );
  }

  checkZeroAndIsEffective(amount, trxAmount) {
    if (amount > trxAmount) {
      this.resetValues();
      alert('Applicable Amount cannot be > Transaction Amount');
      return true;
    }
    if (amount === 0 && this.gListDetailForm.controls['isEffective'].value) {
      this.resetValues();
      alert('The Amount entered must be greater than 0');
      return true;
    }
  }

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
    this.Calculate();
  };

  getSelectActions = (): any => {};

  /**
   * Loads the data to collaterals grid
   */

  loadData = (e): void => {
    this.isUpdate = true;
    this.isSave = false;
    // this.gformDS = e.key;
    this.toggleList = true;
    this.store.dispatch<any>(
      this.transCollateralActions.getDetail(
        e.key.trxCollSysSeq,
        this.parentUrl,
        'collateral',
        this.trxSysSeq
      )
    );
  };

  /**
   * This method is used to calclate counterValues for amounts and
   * respective percantages or vice versa
   */

  cltrlCountervalueCal = (o: string) => {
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
      this.gListDetailForm.controls[o].setValue(0);
      this.cltrlCountervalueCal(o);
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
}
