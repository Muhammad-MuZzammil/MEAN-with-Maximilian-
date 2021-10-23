import {
  Component,
  OnInit,
  AfterViewInit,
  ComponentFactoryResolver,
  OnDestroy
} from '@angular/core';
import { DetailComponent } from 'app/modules/common/components/CoreScripts/detail.component';
import { TransGuarantorReadOnly } from './trans-guarantor';
import { select, NgRedux } from '@angular-redux/store';
import { ViewMoreDetail } from '../../../common/view-more-detail/view-more-detail';
import { CommonActions } from 'app/appstore/common/common.actions';
import { TransGuarantorActions } from 'app/appstore/transaction/transGuarantor/transGuarantor.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { FormBuilder, Validators, FormGroup } from '@angular/forms';
import { DataService } from 'app/appstore/data.service';
import { DatePipe } from '@angular/common';
import { TransactionActions } from 'app/appstore/transaction/transaction.actions';
import { CurrencyDirectiveFunctions } from 'app/modules/common/directives/currency-directive-functions';
import { ComponentItem } from 'app/modules/common/components/Host/component-host-item';
import { CounterpartyLookupComponent } from 'app/modules/setup/components/counterparty/counterparty-lookup/counterparty-lookup.component';
import { ViewMoreDetailComponent } from '../../../common/view-more-detail/view-more-detail.component';
import { TaskConstant } from 'app/modules/common/enums-constants/task-const.const';
import { formatMessage } from 'devextreme/localization';
import { CbLimitparentComponent } from 'app/modules/common/components/CoreScripts/cb-limitparent.component';

@Component({
  selector: 'corr-trans-guarantor-readonly',
  templateUrl: './trans-guarantor-readonly.component.html',
  styleUrls: ['./trans-guarantor-readonly.component.scss']
})
export class TransGuarantorReadonlyComponent
  extends CbLimitparentComponent<TransGuarantorReadOnly>
  implements OnInit {
  @select(['sysParams', 'sysParamsDetailData']) sysParams$;
  @select(['common', 'csDetailData']) csDetailData$;
  @select(['common', 'inputData']) viewMoreInputChange$;
  @select(['transguarantor', 'submitStatus']) submitStatus$;
  @select(['transaction', 'CpViewMoreData']) cpViewMoreData$;
  @select(['transaction', 'transDetaillookupData']) trxLookupData$;

  gDetailDS1: any;
  gDetailForm1: FormGroup;

  lookupComponents: ComponentItem[];

  sysParamsSubscriber: any;
  submitStatusSubscriber: any;
  private counterPartyTargetControls: any;
  private counterPartyTargetFields: any;
  private viewMoreDetailControls: any;
  private viewMoreDetailFields: any;
  private hideOrShowLookupButton: boolean;
  cpViewMoreData: ViewMoreDetail;
  parentUrl: any;
  ccyRate: any;
  ccyName: any;
  ccySysSeq: any;
  trxSysSeq: any;
  guarCpCode: any;
  guarCpName: any;
  productSysSeq: any;
  isGuarExpiryDate: any;
  totalAmount: any;
  branchSysSeq: any;
  trxBalanceAmount: any;
  isFalse: boolean = false;
  isSameCp: boolean = false;
  isPercect: boolean = true;
  isAmount: boolean = false;
  sysParamsRate: any;
  sysBaseCurrency: any;
  transCurrency: any;
  directiveValues: any;
  guarantorValues = {};
  lookupControlsMAp = {};
  transactionStatus: any;
  hidePrivlgesList = true;
  hideShow: boolean = false;

  formatMessage = formatMessage;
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
  
  * @param {TransGuarantorActions} transGuarantorActions are payloads of information that send data from your application to your store against any actions. 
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
    public transGuarantorActions: TransGuarantorActions,
    public componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public activatedRoute: ActivatedRoute,
    private formBuilder: FormBuilder,
    public dataService: DataService,
    public datePipe: DatePipe,
    public transactionAction: TransactionActions,
    public currencyDirectiveFunctions: CurrencyDirectiveFunctions
  ) {
    super(
      store,
      commonActions,
      componentFactoryResolver,
      router,
      activatedRoute
    );
    this.gDetailDS1 = {};
    this.trxLookupData$.subscribe(trxData => {
      if (trxData != '') {
        //this.gDetailDS1.branchSysSeq = transdata.branchSysSeq;
        this.trxBalanceAmount = trxData.balAmountCv;
        this.ccyRate = trxData.ccyRate;
        this.ccyName = trxData.ccyName;
        this.ccySysSeq = trxData.ccySysSeq;
        this.trxSysSeq = trxData.sysSeq;
        this.productSysSeq = trxData.prodSysSeq;
        this.transactionStatus = trxData.status;
        this.branchSysSeq = trxData.branchSysSeq;

        this.parentUrl = '/transaction/' + trxData.sysSeq + '/guarantor';

        this.dataService
          .getDetail(this.parentUrl, trxData.sysSeq)
          .subscribe((data: any) => {
            ////commentRemoved>>> gauaranter data:', data.corrdata);
            this.gDetailDS1 = data.corrdata;
            this.getCollateralAndGuarantorAmount();
            //   this.getProductDetails();
            this.initializeDataSet();
            this.viewMoreDataMapTogDetailDS1();
          });
      }
    });
  }

  /**The ngOnInit function is one of an Angular component's life-cycle methods.
   * Life cycle methods (or hooks) in Angular components allow you to run a piece of code at
   * different stages of the life of a component.
   * The ngOnInit method is called shortly after the component is created.
   * This method cantains some specific code of RiskFeeType-detail-component like initialize default variables,
   * lookup components, initialize reactive form dataset or fill detail etc.
   */

  ngOnInit() {
    // this.trxBalanceAmount = this.gDetailDS1.amount;
    //   this.ccyRate = this.gDetailDS1.ccyRate;
    //   this.ccyName = this.gDetailDS1.ccyName;
    //   this.ccySysSeq = this.gDetailDS1.ccySysSeq;
    //   this.branchSysSeq = this.gDetailDS1.branchSysSeq;
    //   this.trxSysSeq = this.gDetailDS1.sysSeq;

    this.sysParamsSubscriber = this.sysParams$.subscribe(data => {
      this.sysBaseCurrency = data.sbcCode;
      this.sysParamsRate = data.ccyRate;
    });

    // this.submitStatusSubscriber = this.submitStatus$.subscribe(data => {
    //   // ////commentRemoved
    //   if (data.includes('successGuar')) {
    //     this.store.dispatch(this.transGuarantorActions.setSubmitStatus(''));
    //     this.updateVersionNo();
    //   }
    // });
    //this.trxBalanceAmount = 10000000;
    //this.ccyRate = 1;

    this.counterPartyTargetControls =
      'guarCpSysSeq, guarCpCode, guarCpName, cityName, cpBranchName';
    this.counterPartyTargetFields =
      'sysSeq, cbcode, cbname, cityName, branchName';
    this.lookupControlsMAp['ctrprtyLookup'] = [
      this.counterPartyTargetControls,
      this.counterPartyTargetFields
    ];
    // this.counterPartyTargetControls = 'guarCpSysSeq, guarCpCode, guarCpName, cpBranchName';
    // this.counterPartyTargetFields = 'sysSeq, cbcode, guarCpName, branchName';

    this.lookupComponents = [
      // Counter Party Lookup
      new ComponentItem('ctrprtyLookup', CounterpartyLookupComponent, {
        lookupUrl: '/counterparty',
        targetControls: this.counterPartyTargetControls,
        targetFields: this.counterPartyTargetFields
      }),
      new ComponentItem('viewMoreDetails', ViewMoreDetailComponent, {
        lookupUrl: '/viewmoredetails',
        targetControls: this.viewMoreDetailControls,
        targetFields: this.viewMoreDetailFields
      })
    ];
    // const { sysSeq } = this.store.getState().transguarantor.inputData;
    this.store.dispatch<any>(
      this.transGuarantorActions.setInputData('parentUrl', '/transaction/')
    );

    // //commentRemoved(sysSeq, '------------');
    //this.gActionDS = this.getSelectActions(undefined);

    // this.getDetail();

    //this.viewMoreDataMapTogDetailDS1();
    //this.forViewMoreChange();
  }

  // forViewMoreChange = () => {
  //   this.viewMoreInputChange$.subscribe(data => {
  //     if (data.isViewMoreChange === true) this.isFalse = false;

  //     if (data.isViewMoreChange === false && !this.isFalse) {
  //       this.isFalse = true;
  //       this.setCpViewMoreData();
  //       ////commentRemoved
  //     }
  //   });
  // };

  /**
   * A Call to get isSilentGuaranteeExpDate field from the product Details
   */

  getProductDetails() {
    this.isGuarExpiryDate = this.store.getState().common.inputData.isGuarExpiryDate;
  }

  /**A function that is executed when user cancel record from detail component .
   * its return first sysSeq of current grid.
   *
   */

  getFirstSysSeq = (): number => {
    const gridData = this.store.getState().transguarantor.csGridData.content; // this.getClientStorage(this.datasource);

    if (gridData.length > 0) {
      return gridData[0].sysSeq;
    } else {
      return 0;
    }
  };

  /**This method get detail when click on any record in the list
   *the check where the data is belong any specific group or not
   * @param {e} Information about the event that caused the function's execution.
   */
  getDetail = () => {
    //const { sysSeq } = this.store.getState().transguarantor.inputData;
    // //commentRemoved(sysSeq, 'check');
    // //commentRemoved(this.gDetailDS1, 'Detail');
    // //commentRemoved(this.store.getState().transguarantor.inputData.sysSeq, 'Value');
    // //commentRemoved(
    //   this.store.getState().transguarantor.inputData.sysSeq,
    //   'test ---->>> sysSeq'
    // );
    if (this.store.getState().transguarantor.inputData.sysSeq !== 0) {
      // //commentRemoved(this.constructor, 'HERE...');
      this.store.dispatch<any>(
        this.transGuarantorActions.getDetail(this.constructor, this.parentUrl)
      );
    }
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  };

  /**This action is enable after performing  Modify / verified action.
   * this function provide  to Update the record
   */

  /**This action is enable after performing Create New / Modify action.
   * this function provide  to Delete the record
   */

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
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  }

  corrLocalize = key => {
    // //commentRemoved(key);
    // //commentRemoved(formatMessage(key, ''));

    return formatMessage(key, '');
  };

  resetValues() {
    this.currencyDirectiveFunctions.resetTheValues(
      this.guarantorValues,
      this.gDetailForm1
    );
  }

  /**A onSubmit function that is executed After form submit event is occured.
   * check if the data is valid and perfomes desired event
   * @param {e}
   */

  // onSubmit(e) {
  //   // this.store.dispatch(
  //   //   this.transGuarantorActions.setInputData(
  //   //     'SubmitSuccess',
  //   //     this.updateVersionNo
  //   //   )
  //   // );

  //   let directiveValues = [
  //     'guarAmount',
  //     'guarAmountCv',
  //     'effGuarAmount',
  //     'effGuarAmountCv'
  //   ];
  //   directiveValues.forEach(element => {
  //     this.currencyDirectiveFunctions.savePreviousValues(
  //       element,
  //       this.guarantorValues,
  //       this.gDetailForm1
  //     );
  //   });

  //   // //commentRemoved(e, 'submit--->');
  //   // //commentRemoved(this.store.getState().transaction.inputData.TransactionData);
  //   let amount = Number.parseFloat(
  //     this.currencyDirectiveFunctions.convertToSimpleValue(
  //       this.gDetailForm1.controls['effGuarAmountCv'].value
  //     )
  //   );
  //   //Subract entered amount + totalAmount from trxAmount

  //   let subractedAmount = this.trxBalanceAmount - this.totalAmount;

  //   if (e !== undefined && e === 'save') {
  //     // ////commentRemoved
  //     this.submitted = true;

  //     if (this.gDetailForm1.invalid) {
  //       this.resetValues();
  //       return;
  //     }
  //     this.store.dispatch<any>(this.commonActions.setLoadVisible(true));

  //     if (this.sameCpCheck() || this.expDateCheck()) {
  //       this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  //       return;
  //     }

  //     this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
  //     if (amount === 0) {
  //       this.resetValues();
  //       alert('The Amount entered must be greater than 0');
  //       this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  //       return;
  //     }
  //     this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
  //     if (
  //       this.currencyDirectiveFunctions.convertToSimpleValue(
  //         this.gDetailForm1.controls['guarAmount'].value
  //       ) > this.trxBalanceAmount
  //     ) {
  //       this.resetValues();
  //       alert('Amount Cannot Be Greater than Transaction Amount');

  //       this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  //       return;
  //     }
  //     this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
  //     if (this.trxBalanceAmount < amount + this.totalAmount) {
  //       this.resetValues();
  //       alert(
  //         'The Amount entered is not valid , you can try amount upto ' +
  //           subractedAmount
  //       );
  //       this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  //       return;
  //     }

  //     this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
  //     this.gDetailDS1 = this.gDetailForm1.value;

  //     this.setTogDetailDS1();
  //     this.save();
  //     this.resetValues();
  //     // this.updateVersionNo();
  //     this.submitted = false;
  //     return;
  //   }

  //   // //commentRemoved(this.gActionSelected);
  //   switch (this.gActionSelected) {
  //     case this.corrLocalize(TaskConstant.SAVE):
  //       // ////commentRemoved
  //       this.submitted = true;
  //       if (this.gDetailForm1.invalid) {
  //         this.resetValues();
  //         return;
  //       }
  //       this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
  //       if (this.sameCpCheck() || this.expDateCheck()) {
  //         this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  //         return;
  //       }
  //       this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
  //       if (amount === 0) {
  //         this.resetValues();
  //         alert('The Amount entered must be greater than 0');
  //         this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  //         return;
  //       }
  //       this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
  //       if (
  //         this.currencyDirectiveFunctions.convertToSimpleValue(
  //           this.gDetailForm1.controls['guarAmount'].value
  //         ) > this.trxBalanceAmount
  //       ) {
  //         this.resetValues();
  //         alert('Amount Cannot Be Greater than Transaction Amount');

  //         this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  //         return;
  //       }
  //       this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
  //       if (this.trxBalanceAmount < amount + this.totalAmount) {
  //         this.resetValues();
  //         alert(
  //           'The Amount entered is not valid , you can try amount upto ' +
  //             subractedAmount
  //         );
  //         this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  //         return;
  //       }
  //       this.store.dispatch<any>(this.commonActions.setLoadVisible(true));

  //       this.gDetailDS1 = this.gDetailForm1.value;
  //       this.setTogDetailDS1();

  //       this.save();
  //       this.resetValues();
  //       // this.updateVersionNo();
  //       this.submitted = false;
  //       break;

  //     case this.corrLocalize(TaskConstant.UPDATE):
  //       // ////commentRemoved
  //       // ////commentRemoved
  //       this.submitted = true;
  //       if (this.gDetailForm1.invalid) {
  //         return;
  //       }
  //       this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
  //       if (this.sameCpCheck() || this.expDateCheck()) {
  //         this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  //         return;
  //       }
  //       this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
  //       subractedAmount += this.gDetailDS1.effGuarAmount;
  //       if (amount === 0) {
  //         this.resetValues();
  //         alert('The Amount entered must be greater than 0');
  //         this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  //         return;
  //       }
  //       this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
  //       if (
  //         this.currencyDirectiveFunctions.convertToSimpleValue(
  //           this.gDetailForm1.controls['guarAmount'].value
  //         ) > this.trxBalanceAmount
  //       ) {
  //         this.resetValues();
  //         alert('Amount Cannot Be Greater than Transaction Amount');
  //         this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  //         return;
  //       }
  //       this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
  //       if (
  //         this.trxBalanceAmount <
  //         amount + this.totalAmount - this.gDetailDS1.effGuarAmount
  //       ) {
  //         this.resetValues();
  //         alert(
  //           'The Amount entered is not valid , you can try amount upto ' +
  //             subractedAmount
  //         );
  //         this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  //         return;
  //       }
  //       this.store.dispatch<any>(this.commonActions.setLoadVisible(true));

  //       this.gDetailDS1 = this.gDetailForm1.value;
  //       this.setTogDetailDS1();
  //       this.update();
  //       this.resetValues();
  //       //this.updateVersionNo();
  //       this.submitted = false;
  //       break;
  //     case this.corrLocalize(TaskConstant.DELETE):
  //       this.delete();
  //       this.resetValues();
  //       // this.updateVersionNo();
  //       break;

  //     default:
  //       this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  //       this.goSelectedAction();
  //       break;
  //   }
  // }

  /**
   * This method according to the status of the record
   * disables the entire form OR enables the entire form.
   */
  enableOrDisableFormBasedOnStatus = () => {
    let currentStatus = this.transactionStatus;

    if (currentStatus < 30) {
      this.hideOrShowLookupButton = true;
      setTimeout(() => this.gDetailForm1.enable());
    }

    if (currentStatus >= 30) {
      this.hideOrShowLookupButton = false;
      setTimeout(() => this.gDetailForm1.disable());
    }
  };

  /**
   * This method is used to get the additional data for cpViewMore popup
   * using counterparty and branch
   * and uses @method setTogDetailDS1 to map the data to object
   */

  setCpViewMoreData = () => {
    // debugger
    let guarCpSysSeq, branchSysSeq;

    guarCpSysSeq = this.gDetailDS1.guarCpSysSeq;
    branchSysSeq = this.branchSysSeq;
    // //commentRemoved(guarCpSysSeq, branchSysSeq, 'here');
    // if (guarCpSysSeq === '' || guarCpSysSeq === 0) {
    //   alert('set guarCpSysSeq');
    //   return;
    // }
    // if (branchSysSeq === '' || branchSysSeq === 0) {
    //   alert('set branchSysSeq');
    //   return;
    // }

    // this.dataService
    //   .getCpViewMoreDetail('/transaction/cpviewmore', guarCpSysSeq, branchSysSeq)
    //   .subscribe(data => {
    //     ////commentRemoved1', data.corrdata);
    //     this.cpViewMoreData = data.corrdata;
    //     this.setTogDetailDS1();
    //     this.store.dispatch<any>(
    //       this.commonActions.setInputData('viewMoreData', data.corrdata)
    //     );
    //   });
    this.store.dispatch<any>(
      this.transactionAction.setCpAndBranchId(branchSysSeq, guarCpSysSeq)
    );
    this.store.dispatch<any>(
      this.transactionAction.setCpViewMoreData(
        '/transaction/cpviewmore',
        branchSysSeq,
        guarCpSysSeq
      )
    );
    this.cpViewMoreData$.subscribe(data => {
      if (data != undefined || data != null) {
        this.cpViewMoreData = data.corrdata;
        this.setTogDetailDS1();
      }
    });
  };

  /**
   * just a pointer to the @method setCpViewMoreData
   */

  viewMoreDataMapTogDetailDS1() {
    this.setCpViewMoreData();
  }

  /**
   * this method is used to map data from @member cpViewMoreData
   * to @member gDetailDS1
   */

  setTogDetailDS1 = () => {
    // ////commentRemoved1', typeof this.cpViewMoreData);
    for (const key in this.cpViewMoreData) {
      if (this.cpViewMoreData.hasOwnProperty(key)) {
        const element = this.cpViewMoreData[key];

        if (element != null) {
          //commentRemoved(this.gDetailDS1[key], '--key--', key);
          this.gDetailDS1[key] = element;
          // //commentRemoved(
          //   this.gDetailDS1[key],
          //   key,
          //   element,
          //   'setTogDetailDS1-----'
          // );
        } else {
          if (this.gDetailDS1[key]) this.gDetailDS1[key] = null;
          ////commentRemoved
        }
      }
    }
    //this.gDetailDS1.trxSysSeq = this.store.getState().transguarantor.inputData.TransactionData.sysSeq;
    // //commentRemoved(this.gDetailDS1, this.cpViewMoreData, 'compare');
    this.gDetailDS1.guarCpCode = this.gDetailForm1.controls['guarCpCode'].value;
    this.gDetailDS1.guarCpName = this.gDetailForm1.controls['guarCpName'].value;
    this.gDetailDS1.guarCpSysSeq = this.gDetailForm1.controls[
      'guarCpSysSeq'
    ].value;
    this.initializeDataSet();
  };

  /**
   * A lifecycle hook that is called after Angular has fully initialized a component's view.
   * Define an ngAfterViewInit() method to handle any additional initialization tasks.
   */

  // ngAfterViewInit() {
  //   if (this.gDetailDS1.guarCpCode === '') {
  //     document.getElementById('viewMoreText').setAttribute('disabled', 'true');
  //   }
  //   document.getElementById('txtguarAmount').setAttribute('readonly', 'true');
  // }

  /** this function fiter action based on user privelege and current record status.
   *
   * @param status current record status like Entered, Modify, Verified etc.
   */

  // getSelectActions(status) {
  //   ////commentRemoved(this.gDetailForm1.controls['sysSeq'].value,"SYSSEQ--->Here");
  //   if (this.gDetailForm1)
  //     if (!this.gDetailForm1) {
  //       ////commentRemoved(
  //       //   'ChildSelectActions',
  //       //   this.gDetailForm1.controls['trxGuarSysSeq'].value
  //       // );
  //       return [
  //         { prvValue: -9999, action: this.corrLocalize(TaskConstant.BACK) },
  //         { prvValue: -1, action: this.corrLocalize(TaskConstant.SAVE) },
  //         { prvValue: 10, action: this.corrLocalize(TaskConstant.CLEAR) }
  //       ];
  //     } else if (this.gDetailForm1.controls['trxGuarSysSeq'].value === '') {
  //       // //commentRemoved(
  //       //   'ChildSelectActions',
  //       //   this.gDetailForm1.controls['trxGuarSysSeq'].value,
  //       //   '2'
  //       // );
  //       return [
  //         { prvValue: -9999, action: this.corrLocalize(TaskConstant.BACK) },
  //         { prvValue: -1, action: this.corrLocalize(TaskConstant.SAVE) },
  //         { prvValue: 10, action: this.corrLocalize(TaskConstant.CLEAR) }
  //       ];
  //     } else {
  //       //commentRemoved(
  //         'ChildSelectActions',
  //         this.gDetailForm1.controls['trxGuarSysSeq'].value,
  //         '3'
  //       );
  //       return [
  //         { prvValue: -9999, action: this.corrLocalize(TaskConstant.BACK) },
  //         { prvValue: 20, action: this.corrLocalize(TaskConstant.UPDATE) },
  //         { prvValue: 40, action: this.corrLocalize(TaskConstant.DELETE) }
  //       ];
  //     }
  // }

  /** The ngOnDestroy function is one of an Angular component's life-cycle methods.
   *A lifecycle hook that is called when a directive, pipe, or service is destroyed.
   *Use for any custom cleanup that needs to occur when the instance is destroyed.
   *This method destroy DetailDataSet and lookuphost, and unsubcribe the NewRecord,
   * DetailDataSet,AutoLookupDataSet and LookupResultSet of detail-component
   */

  ngOnDestroy() {
    // ////commentRemoved
    if (this.sysParamsSubscriber) this.sysParamsSubscriber.unsubscribe();
    // this.csDetailDataSubscriber.unsubscribe();
    // this.viewMoreInputChangeSubscriber.unsubscribe();
    if (this.submitStatusSubscriber) this.submitStatusSubscriber.unsubscribe();
    this.store.dispatch(
      this.transGuarantorActions.setInputData('parentUrl', '')
    );
    // super.ngOnDestroy();
  }

  /**
   * In initializeDataSet() method user can create detail form using FormBuilder and construct a new FormGroup
   * instance. gDetailForm1 is a gernalized dataForm of RiskFeeType object detail component. The FormBuilder provides
   * syntactic sugar that shortens creating instances of a FormControl, FormGroup, or FormArray. It reduces the
   * amount of boilerplate needed to build complex forms
   */

  initializeDataSet = () => {
    // if (this.gDetailDS1.guarCpCode) {
    //   this.hideShow = true;
    // } else {
    //   this.hideShow = false;
    // }
    // this.gDetailDS1.branchSysSeq = this.store.getState().transaction.inputData.TransactionData.branchSysSeq;

    this.gDetailForm1 = this.formBuilder.group({
      /* General accordion fields start here */
      // System Ref. No.
      prntTransactionSysSeq: [
        this.gDetailDS1.prntTransactionSysSeq || this.trxSysSeq
      ],
      trxGuarSysSeq: [this.gDetailDS1.trxGuarSysSeq || ''],
      guarCpCode: [this.gDetailDS1.guarCpCode || ''],
      guarCpName: [this.gDetailDS1.guarCpName || ''],
      guarCpSysSeq: [this.gDetailDS1.guarCpSysSeq || ''],
      branchSysSeq: [this.gDetailDS1.branchSysSeq || this.branchSysSeq],
      guarInformation: [this.gDetailDS1.guarInformation || ''],
      guarPcnt: [this.gDetailDS1.guarPcnt || ''],
      guarAmount: [this.gDetailDS1.guarAmount || '0'],
      guarExpDate: [
        (this.gDetailDS1.guarExpDate = this.datePipe.transform(
          this.gDetailDS1.guarExpDate,
          'yyyy-MM-dd'
        ))
      ],
      guarAmountCv: [this.gDetailDS1.guarAmountCv || ''],
      effGuarAmount: [this.gDetailDS1.effGuarAmount || ''],
      effGuarAmountCv: [this.gDetailDS1.effGuarAmountCv || ''],
      ccySysSeq: [this.ccySysSeq || ''],
      isPercect: [this.isPercect || ''],
      isAmount: [this.isAmount || ''],
      ccyRate: [this.gDetailDS1.ccyRate || this.ccyRate],
      ccyName: [this.gDetailDS1.ccyName || this.ccyName],

      //from view more

      custSysSeq: [this.gDetailDS1.custSysSeq || ''], // 92

      pcpSysSeq: [this.gDetailDS1.pcpSysSeq || ''], // 93

      dcrSysSeq: [this.gDetailDS1.dcrSysSeq || ''], // 94

      icrSysSeq: [this.gDetailDS1.icrSysSeq || ''], // 95

      icr2SysSeq: [this.gDetailDS1.icr2SysSeq || ''], // 96

      cpCbtierSysSeq: [this.gDetailDS1.cpCbtierSysSeq || ''], // 97

      custCbtierSysSeq: [this.gDetailDS1.custCbtierSysSeq || ''], // 98

      dcrCbtierSysSeq: [this.gDetailDS1.dcrCbtierSysSeq || ''], // 99

      icrCbtierSysSeq: [this.gDetailDS1.icrCbtierSysSeq || ''], // 100

      icr2CbtierSysSeq: [this.gDetailDS1.icr2CbtierSysSeq || ''], // 101

      pcpCbtierSysSeq: [this.gDetailDS1.pcpCbtierSysSeq || ''], // 102

      cpCustGrpSysSeq: [this.gDetailDS1.cpCustGrpSysSeq || ''], // 103

      custCustGrpSysSeq: [this.gDetailDS1.custCustGrpSysSeq || ''], // 104

      dcrCustGrpSysSeq: [this.gDetailDS1.dcrCustGrpSysSeq || ''], // 105

      icrCustGrpSysSeq: [this.gDetailDS1.icrCustGrpSysSeq || ''], // 106

      icr2CustGrpSysSeq: [this.gDetailDS1.icr2CustGrpSysSeq || ''], // 107

      pcpCustGrpSysSeq: [this.gDetailDS1.pcpCustGrpSysSeq || ''], // 108

      cpIsLclRisk: [this.gDetailDS1.cpIsLclRisk || 0], // 85

      custIsLclRisk: [this.gDetailDS1.custIsLclRisk || 0], // 86

      dcrIsLclRisk: [this.gDetailDS1.dcrIsLclRisk || 0], // 87

      icrIsLclRisk: [this.gDetailDS1.icrIsLclRisk || 0], // 88

      icr2IsLclRisk: [this.gDetailDS1.icr2IsLclRisk || 0], // 89

      pcpIsLclRisk: [this.gDetailDS1.pcpIsLclRisk || 0] // 90
    });

    //this.gActionDS = this.getSelectActions(undefined);
    this.enableOrDisableFormBasedOnStatus();
  };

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
          // //commentRemoved(data.data, 'AMOUNT');
          this.totalAmount = data.data;
          this.store.dispatch<any>(
            this.transGuarantorActions.setInputData(
              'CollateralGurantourAmountSum',
              data.data
            )
          );
        });
  }

  /**
   * Setting the value to property of lookupArgs.
   * Note we are sending the respective Name to detail component @method ShowLookup .
   * @param {id} contains the lookup name
   */

  ShowLookupCounterParty = (Id: string) => {
    /** setting the value to property of lookupArgs */
    ////commentRemoved(this.gDetailForm1.controls['guarCpName'].value)
    this.store.getState().transguarantor.csLookupObject.lookupArgs = {
      searchedText: this.gDetailForm1.controls['guarCpName'].value
    };

    /** calling the lookup with the given lookupArgs */
    // this.ShowLookup(
    //   Id,
    //   this.store.getState().transguarantor.csLookupObject.lookupArgs
    // );
  };
  showViewMoreLookup() {
    if (this.gDetailForm1.controls['guarCpCode'].value === '') {
      this.store.dispatch<any>(
        this.transGuarantorActions.setInputData('cpviewSyseq', '')
      );
    }
    this.store.dispatch(this.transactionAction.setInputData('dealType', 'T'));
    this.ShowLookup('viewMoreDetails');
  }

  /**
   * Method used to request CpViewMore Details
   */

  getCpDetail = () => {
    // ////commentRemoved
    if (
      this.gDetailForm1.controls['guarCpCode'].value !== '' ||
      undefined ||
      null
    )
      document.getElementById('viewMoreText').removeAttribute('disabled');
    else
      document.getElementById('viewMoreText').setAttribute('disabled', 'true');

    // //commentRemoved(
    //   'InGetCPDetail',
    //   this.gDetailForm1.controls['guarCpCode'].value,
    //   this.store.getState().transaction.inputData.TransactionData.guarCpCode
    // );
    //TODO : test
    if (
      this.gDetailForm1.controls['guarCpCode'].value ===
      this.store.getState().transaction.inputData.TransactionData.guarCpCode
    ) {
      this.isSameCp = true;

      return;
    } else {
      this.isSameCp = false;
      this.store.dispatch(this.transactionAction.setInputData('dealType', 'T'));
      this.store.dispatch<any>(
        this.transactionAction.setCpAndBranchId(
          this.gDetailForm1.controls['branchSysSeq'].value,
          this.gDetailForm1.controls['guarCpSysSeq'].value
        )
      );
    }
  };

  /**
   * Method used to toggle between amount and percantage input controls
   * this method executes when the select box for percentage is selected
   */

  chkBox1() {
    // ////commentRemoved
    document.getElementById('txtguarAmount').setAttribute('readonly', 'true');
    //document.getElementById('txtguarPcnt').removeAttribute('readonly');
    ////commentRemoved(document.getElementById('chkBox1')['value']);
    this.isPercect = true;
    this.isAmount = false;
    this.gDetailForm1.patchValue({
      isAmount: 'false'
    });
    document.getElementById('txtguarPcnt').removeAttribute('readonly');
    // //commentRemoved(this.gDetailForm1.controls['isAmount'].value);
  }

  /**
   * A method to check expiry date validation i.e.
   * must be greater than Transaction's @member stDate and
   * must be less than Transaction's @member matDate
   */

  expDateCheck() {
    let data = this.store.getState().transaction.inputData.TransactionData;
    let date = this.gDetailForm1.controls['guarExpDate'].value;
    ////commentRemoved
    if (this.isGuarExpiryDate === 0 && date == '') return false;
    // //commentRemoved(data, date);
    if (data) {
      if (data.stDate > date || date > data.matDate) {
        alert(
          'expiry date cant be less than starting date of Transaction or greater than expiry date of Transaction'
        );
        return true;
      }
    }
    return false;
  }

  /**
   * Checks if the Transactions Counter Party and Guarantors counter party is same or not.
   */

  sameCpCheck() {
    if (this.isSameCp) alert('counter party cannot be same as transaction');
    return this.isSameCp;
  }

  /**
   * Method used to toggle between amount and percantage input controls
   * this method executes when the select box for Amount is selected
   */

  chkBox2() {
    document.getElementById('txtguarPcnt').setAttribute('readonly', 'true');
    //document.getElementById('txtguarPcnt').removeAttribute('readonly');
    ////commentRemoved(document.getElementById('chkBox1')['value']);
    //this.gDetailForm1.controls['isAmount'].setValue(true);
    this.isPercect = false;
    this.isAmount = true;
    this.gDetailForm1.patchValue({
      isPercect: 'false'
    });

    document.getElementById('txtguarAmount').removeAttribute('readonly');
  }

  /**
   * this method is used to limit the percenatge control to maximum 100
   */

  limit = () => {
    let v = this.gDetailForm1.controls['guarPcnt'].value;
    // //commentRemoved(v);

    if (v > 100) {
      this.gDetailForm1.controls['guarPcnt'].setValue(100);
    }
  };

  /**
   * This method is used to calclate counterValues for amounts and
   * respective percantages or vice versa
   */

  counterValueCalc = () => {
    // //commentRemoved(this.trxBalanceAmount, 'TrxAmount');
    if (this.trxBalanceAmount === undefined)
      this.trxBalanceAmount = this.store.getState().transaction.inputData.TransactionData.amount;
    // //commentRemoved(this.gDetailForm1);

    if (
      this.currencyDirectiveFunctions.convertToSimpleValue(
        this.gDetailForm1.controls['guarAmount'].value
      ) > this.trxBalanceAmount
    ) {
      alert('Amount Cannot Be Greater than Transaction Amount');
      return;
    }
    if (
      this.ccyRate === null ||
      this.ccyRate === undefined ||
      this.ccyRate === 0
    ) {
      const ccySysSeq = this.gDetailForm1.controls['ccySysSeq'].value;
      this.dataService.getDetail('/currency', ccySysSeq).subscribe(data => {
        this.ccyRate = data.ccyRate;
        this.ccyName = data.ccyName;
      });

      if (this.isPercect) {
        this.gDetailForm1.controls['guarAmount'].setValue(
          (this.trxBalanceAmount / 100) *
            this.gDetailForm1.controls['guarPcnt'].value
        );
      } else {
        this.gDetailForm1.controls['guarPcnt'].setValue(
          (this.currencyDirectiveFunctions.convertToSimpleValue(
            this.gDetailForm1.controls['guarAmount'].value
          ) *
            100) /
            this.trxBalanceAmount
        );
      }

      this.gDetailForm1.controls['guarAmountCv'].setValue(
        this.currencyDirectiveFunctions.convertToSimpleValue(
          this.gDetailForm1.controls['guarAmount'].value
        ) / this.ccyRate
      );

      this.gDetailForm1.controls['effGuarAmount'].setValue(
        this.currencyDirectiveFunctions.convertToSimpleValue(
          this.gDetailForm1.controls['guarAmount'].value
        )
      );

      this.gDetailForm1.controls['effGuarAmountCv'].setValue(
        this.gDetailForm1.controls['guarAmountCv'].value
      );
    } else {
      if (!this.isPercect) {
        this.gDetailForm1.controls['guarAmount' + 'Cv'].setValue(
          this.currencyDirectiveFunctions.convertToSimpleValue(
            this.gDetailForm1.controls['guarAmount'].value
          ) / this.ccyRate
        );

        this.gDetailForm1.controls['guarPcnt'].setValue(
          (this.currencyDirectiveFunctions.convertToSimpleValue(
            this.gDetailForm1.controls['guarAmount'].value
          ) *
            100) /
            this.trxBalanceAmount
        );
      } else {
        this.gDetailForm1.controls['guarAmount'].setValue(
          (this.trxBalanceAmount / 100) *
            this.gDetailForm1.controls['guarPcnt'].value
        );

        this.gDetailForm1.controls['guarAmount' + 'Cv'].setValue(
          this.currencyDirectiveFunctions.convertToSimpleValue(
            this.gDetailForm1.controls['guarAmount'].value
          ) / this.ccyRate
        );
      }

      this.gDetailForm1.controls['effGuarAmount'].setValue(
        this.currencyDirectiveFunctions.convertToSimpleValue(
          this.gDetailForm1.controls['guarAmount'].value
        )
      );

      this.gDetailForm1.controls['effGuarAmountCv'].setValue(
        this.gDetailForm1.controls['guarAmountCv'].value
      );
    }
  };
}
