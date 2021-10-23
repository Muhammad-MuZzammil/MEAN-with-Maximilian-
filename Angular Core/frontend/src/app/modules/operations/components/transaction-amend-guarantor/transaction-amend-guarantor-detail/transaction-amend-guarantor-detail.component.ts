import {
  Component,
  OnInit,
  ComponentFactoryResolver,
  AfterViewInit,
  ViewChildren,
  QueryList
} from '@angular/core';
import { DetailComponent } from 'app/modules/common/components/CoreScripts/detail.component';
import { NgRedux, select } from '@angular-redux/store';
import { Router, ActivatedRoute } from '@angular/router';
import { CommonActions } from 'app/appstore/common/common.actions';
import { FormBuilder, Validators } from '@angular/forms';
import { TaskConstant } from 'app/modules/common/enums-constants/task-const.const';
import { DataService } from 'app/appstore/data.service';
import { ComponentItem } from 'app/modules/common/components/Host/component-host-item';
import { CounterpartyLookupComponent } from 'app/modules/setup/components/counterparty/counterparty-lookup/counterparty-lookup.component';
import { ViewMoreDetailComponent } from '../../common/view-more-detail/view-more-detail.component';
import { DatePipe } from '@angular/common';
import { ViewMoreDetail } from '../../common/view-more-detail/view-more-detail';
import { TransactionActions } from 'app/appstore/transaction/transaction.actions';
import { TransGuarantorActions } from 'app/appstore/transaction/transGuarantor/transGuarantor.actions';
import { CurrencyDirectiveFunctions } from '../../../../common/directives/currency-directive-functions';
import notify from 'devextreme/ui/notify';
import { AccordianItemComponent } from '../../../../common/components/accordian-item/accordian-item.component';
import { TransactionAmendGuarantor } from '../transaction-amend-guarantor';
@Component({
  selector: 'corr-transaction-amend-guarantor-detail',
  templateUrl: './transaction-amend-gurantor-detail.component.html',
  providers: [DatePipe]
})
export class TransactionAmendmentGuarantorDetailComponent
  extends DetailComponent<TransactionAmendGuarantor>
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
  @select(['common', 'csDetailData']) csDetailData$;
  @select(['common', 'inputData']) viewMoreInputChange$;
  @select(['transguarantor', 'submitStatus']) submitStatus$;
  @select(['transaction', 'CpViewMoreData']) cpViewMoreData$;
  @select(['transguarantor', 'csGuaranterDetailData']) guaranterDetailData$;
  @select(['userData', 'userDetailData']) userData$;
  @select(['transguarantor', 'inputData', 'amendmentGuarExists'])
  amendmentGuarExists$;
  sysParamsSubscriber: any;
  submitStatusSubscriber: any;
  private counterPartyTargetControls: any;
  private counterPartyTargetFields: any;
  private viewMoreDetailControls: any;
  private viewMoreDetailFields: any;
  private hideOrShowLookupButton: boolean;
  cpViewMoreData: ViewMoreDetail;
  private list = [];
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
  leSysSeq: number;
  gActionList: any;
  isDealLock = false;
  localizedZero: any;
  amendmentMode: any;
  hasGuar: boolean = false;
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

    this.gDetailDS = {};
    this.clear();
    let transData = this.store.getState().transaction.inputData.TransactionData;
    if (transData && transData.isLockByOtherUser === 1) {
      this.isDealLock = true;
      this.gActionList = [
        { prvValue: -9999, action: this.corrLocalize(TaskConstant.BACK) }
      ];
    }

    this.amendmentGuarExists$.subscribe(data => {
      this.hasGuar = data;
    });

    this.localizedZero = this.currencyDirectiveFunctions.localizeAmount(0, 2);

    this.obsDetailDS = this.guaranterDetailData$.subscribe(data => {
      console.log(data, 'DATA-0');
      if (data.trxAmdGuarSysSeq) {
        console.log(data, 'DATA');
        this.gDetailDS = data;
        this.store.dispatch<any>(
          this.commonActions.setInputData('versionNo', data.versionNo)
        );

        this.gActionSelected = TaskConstant.EMPTY;
        this.gActionDS = this.getSelectActions(data.status);
        this.sortAction(this.gActionDS);
        // ////commentRemoved>' + data.status);

        this.gDetailDS.branchSysSeq = this.store.getState().transaction.inputData.TransactionData.branchSysSeq;

        this.initializeDataSet();
      }
    });

    this.parentUrl = '/transactionamendment/';
  }

  /**The ngOnInit function is one of an Angular component's life-cycle methods.
   * Life cycle methods (or hooks) in Angular components allow you to run a piece of code at
   * different stages of the life of a component.
   * The ngOnInit method is called shortly after the component is created.
   * This method cantains some specific code of RiskFeeType-detail-component like initialize default variables,
   * lookup components, initialize reactive form dataset or fill detail etc.
   */

  ngOnInit() {
    // this.trxBalanceAmount = this.gDetailDS.amount;
    //   this.ccyRate = this.gDetailDS.ccyRate;
    //   this.ccyName = this.gDetailDS.ccyName;
    //   this.ccySysSeq = this.gDetailDS.ccySysSeq;
    //   this.branchSysSeq = this.gDetailDS.branchSysSeq;
    //   this.trxSysSeq = this.gDetailDS.sysSeq;

    if (
      this.store.getState().common.inputData.TranslookupGuaranterHide !=
        undefined &&
      !this.store.getState().common.inputData.TranslookupGuaranterHide
    ) {
      this.hidePrivlgesList = this.store.getState().common.inputData.TranslookupGuaranterHide;
      this.setInputData('TranslookupGuaranterHide', true);
    }
    this.csDetailData$.subscribe(data => {
      this.getCollateralAndGuarantorAmount();
    });
    this.getProductDetails();
    ////commentRemoved
    this.sysParamsSubscriber = this.sysParams$.subscribe(data => {
      this.sysBaseCurrency = data.sbcCode;
      this.sysParamsRate = data.ccyRate;
    });
    this.userData$.subscribe(data => {
      this.leSysSeq = data.leSysSeq;
    });
    this.submitStatusSubscriber = this.submitStatus$.subscribe(data => {
      // ////commentRemoved
      if (data.includes('successGuar')) {
        this.store.dispatch(this.transGuarantorActions.setSubmitStatus(''));
        this.updateVersionNo();
      }
    });
    //this.trxBalanceAmount = 10000000;
    //this.ccyRate = 1;

    this.counterPartyTargetControls =
      'guarCpSysSeq,  guarCpName,guarCpCode, cityName, cpBranchName';
    this.counterPartyTargetFields = 'sysSeq,cbname,cbcode,cityName, branchName';
    this.lookupControlsMAp['ctrprtyLookup'] = [
      this.counterPartyTargetControls,
      this.counterPartyTargetFields
    ];
    // this.counterPartyTargetControls = 'guarCpSysSeq, guarCpCode, guarCpName, cpBranchName';
    // this.counterPartyTargetFields = 'sysSeq, cbcode, guarCpName, branchName';

    this.lookupComponents = [
      // Counter Party Lookup
      new ComponentItem('ctrprtyLookup', CounterpartyLookupComponent, {
        additionalUrl: '/lookupForDist',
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
    const { sysSeq } = this.store.getState().transguarantor.inputData;
    this.store.dispatch<any>(
      this.transGuarantorActions.setInputData(
        'parentUrl',
        '/transactionamendment/'
      )
    );

    // //commentRemoved(sysSeq, '------------');
    //this.gActionDS = this.getSelectActions(undefined);

    if (
      this.trxBalanceAmount == undefined ||
      this.trxBalanceAmount == null ||
      this.trxBalanceAmount == 0
    ) {
      let data = this.store.getState().transaction.inputData.TransactionData;

      // //commentRemoved(
      //   this.gDetailDS,
      //   this.store.getState().transaction.inputData.TransactionData,
      //   '--test--'
      // );

      this.trxBalanceAmount = this.currencyDirectiveFunctions.convertToSimpleValue(
        data.balAmountCv
      );
      this.ccyRate = data.ccyRate;
      this.ccyName = data.ccyName;
      this.ccySysSeq = data.ccySysSeq;
      this.trxSysSeq = data.sysSeq;
      this.productSysSeq = data.prodSysSeq;
      this.transactionStatus = data.status;
    }
    this.gDetailDS = new Object() as TransactionAmendGuarantor;
    this.getDetail();
    this.initializeDataSet();
    //this.viewMoreDataMapToGDetailDS();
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

  showAutolookupCp = (lookupId: string, e) => {
    if (e.value.length == 1) {
      ////commentRemoved
    }
    this.store.getState().common.csAutoLookupParams.lookupArgs = {
      lookupArgs: {
        legalEntitySysSeq: this.leSysSeq,
        is_Insurer: 0,
        is_Gntr: 1,
        is_Participation: 0,
        searchedText: this.gDetailForm.controls['guarCpCode'].value
      },
      lookupUrl: lookupId
    };
    this.getlookupData(
      this.store.getState().common.csAutoLookupParams.lookupArgs,
      e,
      '/lookupForDist'
    );
  };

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
    const { sysSeq } = this.store.getState().transguarantor.inputData;
    let newWindowSysSeq = this.store.getState().common.inputData
      .newWindowSysSeq;
    // //commentRemoved(sysSeq, 'check');
    // //commentRemoved(this.gDetailDS, 'Detail');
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
    } else if (newWindowSysSeq !== undefined) {
      this.store.dispatch<any>(
        this.transGuarantorActions.getDetail(this.constructor, this.parentUrl)
      );
    } else {
      this.create();
    }
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  };

  /**This action is enable after performing Create New / Modify action.
   * this function provide to Save the record
   *
   */

  save = () => {
    // save() {
    //   ;
    this.store.dispatch<any>(
      this.transGuarantorActions.addRecord(this.gDetailDS, this.constructor)
    );
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  };

  /**This action is enable after performing  Modify / verified action.
   * this function provide  to Update the record
   */

  update = () => {
    // ////commentRemoved
    this.store.dispatch<any>(
      this.transGuarantorActions.updateRecord(this.gDetailDS, this.constructor)
    );
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
    // notify('Updated successfully', 'success', 3000);
  };

  /**This action is enable after performing Create New / Modify action.
   * this function provide  to Delete the record
   */

  delete = () => {
    //////commentRemoved

    // this.store.dispatch<any>(this.commonActions.deleteRecord());

    return Promise.all([
      this.store.dispatch<any>(this.transGuarantorActions.deleteRecord())
    ]).then(() => {
      if (!this.store.getState().transguarantor.isActionError) {
        //   setTimeout(() => {
        // this.gIsNew = true;
        // this.hidePrivlgesList = false;
        // this.gIsNew = false;
        this.gDetailDS = new Object() as TransactionAmendGuarantor;
        this.initializeDataSet();
        // }, 100);
      }
    });
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));

    // notify('Deleted successfully', 'success', 3000);
  };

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

  resetValues() {
    this.currencyDirectiveFunctions.resetTheValues(
      this.guarantorValues,
      this.gDetailForm
    );
  }

  /**A onSubmit function that is executed After form submit event is occured.
   * check if the data is valid and perfomes desired event
   * @param {e}
   */

  onSubmit(e) {
    // this.store.dispatch(
    //   this.transGuarantorActions.setInputData(
    //     'SubmitSuccess',
    //     this.updateVersionNo
    //   )
    // );

    let directiveValues = [
      'guarAmount',
      'guarAmountCv',
      'effGuarAmount',
      'effGuarAmountCv',
      'prevEffGuarAmt',
      'prevEffGuarAmtCv',
      'amendmentModeAmount',
      'amendmentModeAmountCv'
    ];
    directiveValues.forEach(element => {
      this.currencyDirectiveFunctions.savePreviousValues(
        element,
        this.guarantorValues,
        this.gDetailForm
      );
    });

    // //commentRemoved(e, 'submit--->');
    // //commentRemoved(this.store.getState().transaction.inputData.TransactionData);
    let amount = Number.parseFloat(
      this.currencyDirectiveFunctions.convertToSimpleValue(
        this.gDetailForm.controls['effGuarAmountCv'].value
      )
    );
    //Subract entered amount + totalAmount from trxAmount

    let subractedAmount = this.trxBalanceAmount - this.totalAmount;

    if (e !== undefined && e === 'save') {
      // ////commentRemoved
      this.submitted = true;

      if (this.gDetailForm.invalid) {
        this.resetValues();
        return;
      }
      this.store.dispatch<any>(this.commonActions.setLoadVisible(true));

      if (this.sameCpCheck() || this.expDateCheck()) {
        this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        return;
      }

      this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
      if (amount === 0) {
        this.resetValues();
        notify('The Amount entered must be greater than 0');
        this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        return;
      }
      this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
      if (
        this.currencyDirectiveFunctions.convertToSimpleValue(
          this.gDetailForm.controls['guarAmount'].value
        ) > this.trxBalanceAmount
      ) {
        this.resetValues();
        notify('Amount Cannot Be Greater than Transaction Amount');
        this.clearAmountValue();
        this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        return;
      }
      this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
      if (this.trxBalanceAmount < amount + this.totalAmount) {
        this.resetValues();
        notify(
          'The Amount entered is not valid , you can try amount upto ' +
            subractedAmount
        );
        this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        return;
      }

      this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
      this.gDetailDS = this.gDetailForm.value;

      this.setToGDetailDS();
      this.save();
      this.resetValues();
      // this.updateVersionNo();
      this.submitted = false;
      return;
    }

    // //commentRemoved(this.gActionSelected);
    switch (this.gActionSelected) {
      case this.corrLocalize(TaskConstant.SAVE):
        // ////commentRemoved
        this.submitted = true;
        if (this.gDetailForm.invalid) {
          this.resetValues();
          return;
        }
        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        if (this.sameCpCheck() || this.expDateCheck()) {
          this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
          this.resetValues();
          return;
        }
        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        if (amount === 0) {
          this.resetValues();
          notify('The Amount entered must be greater than 0');
          this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
          return;
        }
        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        if (
          this.currencyDirectiveFunctions.convertToSimpleValue(
            this.gDetailForm.controls['guarAmount'].value
          ) > this.trxBalanceAmount
        ) {
          this.resetValues();
          notify('Amount Cannot Be Greater than Transaction Amount');
          this.clearAmountValue();
          this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
          return;
        }
        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        if (this.trxBalanceAmount < amount + this.totalAmount) {
          this.resetValues();
          notify(
            'The Amount entered is not valid , you can try amount upto ' +
              subractedAmount
          );
          this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
          return;
        }
        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));

        this.gDetailDS = this.gDetailForm.value;
        this.setToGDetailDS();

        this.save();
        this.resetValues();
        // this.updateVersionNo();
        this.submitted = false;
        break;

      case this.corrLocalize(TaskConstant.UPDATE):
        // ////commentRemoved
        // ////commentRemoved
        this.submitted = true;
        if (this.gDetailForm.invalid) {
          return;
        }
        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        if (this.sameCpCheck() || this.expDateCheck()) {
          this.resetValues();
          this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
          return;
        }
        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        subractedAmount += this.gDetailDS.effGuarAmount;
        if (amount === 0) {
          this.resetValues();
          notify('The Amount entered must be greater than 0');
          this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
          return;
        }
        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        if (
          this.currencyDirectiveFunctions.convertToSimpleValue(
            this.gDetailForm.controls['guarAmount'].value
          ) > this.trxBalanceAmount
        ) {
          this.resetValues();
          notify('Amount Cannot Be Greater than Transaction Amount');
          this.clearAmountValue();
          this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
          return;
        }
        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        if (
          this.trxBalanceAmount <
          amount + this.totalAmount - this.gDetailDS.effGuarAmount
        ) {
          this.resetValues();
          notify(
            'The Amount entered is not valid , you can try amount upto ' +
              subractedAmount
          );
          this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
          return;
        }
        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));

        this.gDetailDS = this.gDetailForm.value;
        this.setToGDetailDS();
        this.update();
        this.resetValues();
        //this.updateVersionNo();
        this.submitted = false;
        break;
      case this.corrLocalize(TaskConstant.DELETE):
        this.delete();
        this.resetValues();
        // this.updateVersionNo();
        break;

      default:
        this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        this.goSelectedAction();
        break;
    }
  }

  clearAmountValue() {
    this.gDetailForm.controls['guarAmount'].setValue(0);
    this.counterValueCalcStart();
  }

  /**
   * This method according to the status of the record
   * disables the entire form OR enables the entire form.
   */
  enableOrDisableFormBasedOnStatus = () => {
    let currentStatus = this.transactionStatus;

    if (currentStatus < 30 || [410, 400].includes(currentStatus)) {
      this.hideOrShowLookupButton = true;
      setTimeout(() => this.gDetailForm.enable());
    } else if (currentStatus >= 30) {
      this.hideOrShowLookupButton = false;
      setTimeout(() => this.gDetailForm.disable());
      this.gActionDS = [
        { prvValue: -9999, action: this.corrLocalize(TaskConstant.BACK) }
      ];
    }
  };

  /**
   * This method is used to get the additional data for cpViewMore popup
   * using counterparty and branch
   * and uses @method setToGDetailDS to map the data to object
   */

  setCpViewMoreData = () => {
    console.log('SET CP VIEW MORE DATA');
    let guarCpSysSeq, branchSysSeq;
    guarCpSysSeq = this.gDetailForm.controls['guarCpSysSeq'].value;
    branchSysSeq = this.store.getState().transaction.inputData.TransactionData
      .branchSysSeq;

    // //commentRemoved(guarCpSysSeq, branchSysSeq, 'here');
    // if (guarCpSysSeq === '' || guarCpSysSeq === 0) {
    //   notify('set guarCpSysSeq');
    //   return;
    // }
    // if (branchSysSeq === '' || branchSysSeq === 0) {
    //   notify('set branchSysSeq');
    //   return;
    // }

    // this.dataService
    //   .getCpViewMoreDetail('/transaction/cpviewmore', guarCpSysSeq, branchSysSeq)
    //   .subscribe(data => {
    //     ////commentRemoved1', data.corrdata);
    //     this.cpViewMoreData = data.corrdata;
    //     this.setToGDetailDS();
    //     this.store.dispatch<any>(
    //       this.commonActions.setInputData('viewMoreData', data.corrdata)
    //     );
    //   });

    console.log(guarCpSysSeq, branchSysSeq, 'VALUES');
    if (guarCpSysSeq) {
    } else {
      return;
    }

    if (branchSysSeq) {
    } else {
      return;
    }
    console.log(guarCpSysSeq, branchSysSeq, 'VALUES HAIN');

    this.store.dispatch<any>(
      this.transactionAction.setCpAndBranchId(branchSysSeq, guarCpSysSeq)
    );
    this.store.dispatch<any>(
      this.transactionAction.setCpViewMoreData(
        '/transactionamendment/cpviewmore',
        branchSysSeq,
        guarCpSysSeq
      )
    );
    this.cpViewMoreData$.subscribe(data => {
      console.log(data, 'VALUES');

      this.cpViewMoreData = data.corrdata;
      if (data.corrdata && this.gDetailDS.guarCpName) this.hideShow = true;
      else this.hideShow = false;
      // console.log("DATA SET HOGYA");
      // console.log(this.cpViewMoreData);
      //this.setToGDetailDS();
    });
  };

  /**
   * just a pointer to the @method setCpViewMoreData
   */

  viewMoreDataMapToGDetailDS() {
    if (this.gDetailDS.guarCpName) {
    } else {
      this.hideShow = false;
    }

    this.setCpViewMoreData();
  }

  /**
   * this method is used to map data from @member cpViewMoreData
   * to @member gDetailDS
   */

  setToGDetailDS = () => {
    // ////commentRemoved
    console.log('INSIDE SET TO GDETAILDS', this.cpViewMoreData);
    for (const key in this.cpViewMoreData) {
      if (
        this.cpViewMoreData.hasOwnProperty(key) &&
        this.gDetailDS.hasOwnProperty(key)
      ) {
        const element = this.cpViewMoreData[key];
        console.log('KEY', key, 'VALUE', element);
        if (element != null) {
          //commentRemoved(this.gDetailDS[key], '--key--', key);
          this.gDetailDS[key] = element;
          //commentRemoved(this.gDetailDS[key], key, element, 'setToGdetailDS-----');
        } else {
          if (this.gDetailDS[key]) this.gDetailDS[key] = null;
          ////commentRemoved
        }
      }
    }
    //this.gDetailDS.trxSysSeq = this.store.getState().transguarantor.inputData.TransactionData.sysSeq;
    // //commentRemoved(this.gDetailDS, this.cpViewMoreData, 'compare');
    this.gDetailDS.guarCpCode = this.gDetailForm.controls['guarCpCode'].value;
    this.gDetailDS.guarCpName = this.gDetailForm.controls['guarCpName'].value;
    this.gDetailDS.guarCpSysSeq = this.gDetailForm.controls[
      'guarCpSysSeq'
    ].value;
    this.initializeDataSet();
  };

  /**
   * A lifecycle hook that is called after Angular has fully initialized a component's view.
   * Define an ngAfterViewInit() method to handle any additional initialization tasks.
   */

  ngAfterViewInit() {
    // debugger
    if (this.gDetailDS.guarCpCode === '') {
      document.getElementById('viewMoreText').setAttribute('disabled', 'true');
    }
    document.getElementById('txtguarAmount').setAttribute('readonly', 'true');
  }

  /** this function fiter action based on user privelege and current record status.
   *
   * @param status current record status like Entered, Modify, Verified etc.
   */

  getSelectActions(status) {
    ////commentRemoved(this.gDetailForm.controls['sysSeq'].value,"SYSSEQ--->Here");
    if (this.gDetailForm)
      if (!this.gDetailForm) {
        ////commentRemoved(
        //   'ChildSelectActions',
        //   this.gDetailForm.controls['trxGuarSysSeq'].value
        // );
        return [
          { prvValue: -9999, action: this.corrLocalize(TaskConstant.BACK) },
          { prvValue: -1, action: this.corrLocalize(TaskConstant.SAVE) },
          { prvValue: 10, action: this.corrLocalize(TaskConstant.CLEAR) }
        ];
      } else if (this.gDetailForm.controls['trxAmdGuarSysSeq'].value === '') {
        // //commentRemoved(
        //   'ChildSelectActions',
        //   this.gDetailForm.controls['trxGuarSysSeq'].value,
        //   '2'
        // );
        return [
          { prvValue: -9999, action: this.corrLocalize(TaskConstant.BACK) },
          { prvValue: -1, action: this.corrLocalize(TaskConstant.SAVE) },
          { prvValue: 10, action: this.corrLocalize(TaskConstant.CLEAR) }
        ];
      } else {
        // //commentRemoved(
        //   'ChildSelectActions',
        //   this.gDetailForm.controls['trxGuarSysSeq'].value,
        //   '3'
        // );
        return [
          { prvValue: -9999, action: this.corrLocalize(TaskConstant.BACK) },
          { prvValue: 20, action: this.corrLocalize(TaskConstant.UPDATE) },
          { prvValue: 40, action: this.corrLocalize(TaskConstant.DELETE) }
        ];
      }
  }

  /** The ngOnDestroy function is one of an Angular component's life-cycle methods.
   *A lifecycle hook that is called when a directive, pipe, or service is destroyed.
   *Use for any custom cleanup that needs to occur when the instance is destroyed.
   *This method destroy DetailDataSet and lookuphost, and unsubcribe the NewRecord,
   * DetailDataSet,AutoLookupDataSet and LookupResultSet of detail-component
   */

  ngOnDestroy() {
    this.setInputData('distLookupPrams', '');
    // ////commentRemoved
    if (this.sysParamsSubscriber) this.sysParamsSubscriber.unsubscribe();
    // this.csDetailDataSubscriber.unsubscribe();
    // this.viewMoreInputChangeSubscriber.unsubscribe();
    if (this.submitStatusSubscriber) this.submitStatusSubscriber.unsubscribe();
    this.store.dispatch(
      this.transGuarantorActions.setInputData('parentUrl', '')
    );
    this.isDealLock = false;
    super.ngOnDestroy();
  }

  /**
   * In initializeDataSet() method user can create detail form using FormBuilder and construct a new FormGroup
   * instance. gDetailForm is a gernalized dataForm of RiskFeeType object detail component. The FormBuilder provides
   * syntactic sugar that shortens creating instances of a FormControl, FormGroup, or FormArray. It reduces the
   * amount of boilerplate needed to build complex forms
   */

  initializeDataSet = () => {
    if (this.gDetailDS.guarCpCode) {
      this.hideShow = true;
    } else {
      this.hideShow = false;
    }

    this.gDetailDS.branchSysSeq = this.store.getState().transaction.inputData.TransactionData.branchSysSeq;

    this.gDetailForm = this.formBuilder.group({
      /* General accordion fields start here */
      // System Ref. No.
      prntTransactionAmdSysSeq: [
        this.gDetailDS.prntTransactionAmdSysSeq || this.trxSysSeq
      ],
      trxAmdGuarSysSeq: [this.gDetailDS.trxAmdGuarSysSeq || ''],
      amendmentMode: [this.gDetailDS.amendmentMode || 1],
      amendmentModeAmount: [
        this.gDetailDS.amendmentModeAmount || this.localizedZero
      ],
      amendmentModeAmountCv: [
        this.gDetailDS.amendmentModeAmountCv || this.localizedZero
      ],

      guarCpCode: [this.gDetailDS.guarCpCode || '', Validators.required],
      guarCpName: [this.gDetailDS.guarCpName || ''],
      guarCpSysSeq: [this.gDetailDS.guarCpSysSeq || ''],
      branchSysSeq: [this.gDetailDS.branchSysSeq || this.branchSysSeq],
      guarInformation: [this.gDetailDS.guarInformation || ''],
      guarPcnt: [this.gDetailDS.guarPcnt || '', Validators.required],
      guarAmount: [
        this.gDetailDS.guarAmount || this.localizedZero,
        Validators.required
      ],
      guarExpDate: [
        (this.gDetailDS.guarExpDate = this.datePipe.transform(
          this.gDetailDS.guarExpDate,
          'yyyy-MM-dd'
        )) || '',
        this.isGuarExpiryDate ? Validators.required : {}
      ],
      guarAmountCv: [this.gDetailDS.guarAmountCv || this.localizedZero],
      guarPaidAmount: [
        this.currencyDirectiveFunctions.localizeAmount(
          this.gDetailDS.guarPaidAmount,
          2
        ) || this.localizedZero
      ],
      guarPaidAmountCv: [
        this.currencyDirectiveFunctions.localizeAmount(
          this.gDetailDS.guarPaidAmountCv,
          2
        ) || this.localizedZero
      ],
      effGuarAmount: [this.gDetailDS.effGuarAmount || this.localizedZero],
      effGuarAmountCv: [this.gDetailDS.effGuarAmountCv || this.localizedZero],
      prevEffGuarAmt: [this.gDetailDS.prevEffGuarAmt || this.localizedZero],
      prevEffGuarAmtCv: [this.gDetailDS.prevEffGuarAmtCv || this.localizedZero],
      ccySysSeq: [this.ccySysSeq || ''],
      isPercect: [this.isPercect || ''],
      isAmount: [this.isAmount || ''],
      ccyRate: [this.gDetailDS.ccyRate || this.ccyRate],
      ccyName: [this.gDetailDS.ccyName || this.ccyName],

      //from view more

      custSysSeq: [this.gDetailDS.custSysSeq || ''], // 92

      pcpSysSeq: [this.gDetailDS.pcpSysSeq || ''], // 93

      dcrSysSeq: [this.gDetailDS.dcrSysSeq || ''], // 94

      icrSysSeq: [this.gDetailDS.icrSysSeq || ''], // 95

      icr2SysSeq: [this.gDetailDS.icr2SysSeq || ''], // 96

      cpCbtierSysSeq: [this.gDetailDS.cpCbtierSysSeq || ''], // 97

      custCbtierSysSeq: [this.gDetailDS.custCbtierSysSeq || ''], // 98

      dcrCbtierSysSeq: [this.gDetailDS.dcrCbtierSysSeq || ''], // 99

      icrCbtierSysSeq: [this.gDetailDS.icrCbtierSysSeq || ''], // 100

      icr2CbtierSysSeq: [this.gDetailDS.icr2CbtierSysSeq || ''], // 101

      pcpCbtierSysSeq: [this.gDetailDS.pcpCbtierSysSeq || ''], // 102

      cpCustGrpSysSeq: [this.gDetailDS.cpCustGrpSysSeq || ''], // 103

      custCustGrpSysSeq: [this.gDetailDS.custCustGrpSysSeq || ''], // 104

      dcrCustGrpSysSeq: [this.gDetailDS.dcrCustGrpSysSeq || ''], // 105

      icrCustGrpSysSeq: [this.gDetailDS.icrCustGrpSysSeq || ''], // 106

      icr2CustGrpSysSeq: [this.gDetailDS.icr2CustGrpSysSeq || ''], // 107

      pcpCustGrpSysSeq: [this.gDetailDS.pcpCustGrpSysSeq || ''], // 108

      cpIsLclRisk: [this.gDetailDS.cpIsLclRisk || 0], // 85

      custIsLclRisk: [this.gDetailDS.custIsLclRisk || 0], // 86

      dcrIsLclRisk: [this.gDetailDS.dcrIsLclRisk || 0], // 87

      icrIsLclRisk: [this.gDetailDS.icrIsLclRisk || 0], // 88

      icr2IsLclRisk: [this.gDetailDS.icr2IsLclRisk || 0], // 89

      pcpIsLclRisk: [this.gDetailDS.pcpIsLclRisk || 0] // 90
    });
    this.localizeConvertedValues();
    this.gActionDS = this.getSelectActions(undefined);
    this.amendmentMode = this.getAmendmentMode();
    this.sortAction(this.gActionDS);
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
    //this.setInputData('distLookupPrams', 'G');
    /** setting the value to property of lookupArgs */
    this.store.getState().common.csLookupObject.lookupArgs = {
      legalEntitySysSeq: this.leSysSeq,
      is_Insurer: 0,
      is_Gntr: 1,
      is_Participation: 0,
      searchedText: this.gDetailForm.controls['guarCpName'].value
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(Id, this.store.getState().common.csLookupObject.lookupArgs);
  };
  showViewMoreLookup() {
    if (this.gDetailForm.controls['guarCpCode'].value === '') {
      this.store.dispatch<any>(
        this.transGuarantorActions.setInputData('cpviewSyseq', '')
      );
    }
    this.store.dispatch<any>(
      this.transactionAction.setCpAndBranchId(
        this.gDetailForm.controls['branchSysSeq'].value,

        this.gDetailForm.controls['guarCpSysSeq'].value
      )
    );
    this.store.dispatch(this.transactionAction.setInputData('dealType', 'T'));
    this.ShowLookup('viewMoreDetails');
  }

  /**
   * Method used to request CpViewMore Details
   */

  getCpDetail = () => {
    // ////commentRemoved
    if (
      this.gDetailForm.controls['guarCpCode'].value !== '' ||
      undefined ||
      null
    )
      document.getElementById('viewMoreText').removeAttribute('disabled');
    else
      document.getElementById('viewMoreText').setAttribute('disabled', 'true');

    // //commentRemoved(
    //   'InGetCPDetail',
    //   this.gDetailForm.controls['guarCpCode'].value,
    //   this.store.getState().transaction.inputData.TransactionData.guarCpCode
    // );
    //TODO : test
    if (
      this.gDetailForm.controls['guarCpCode'].value ===
      this.store.getState().transaction.inputData.TransactionData.guarCpCode
    ) {
      this.isSameCp = true;

      return;
    } else {
      this.isSameCp = false;
      this.store.dispatch(this.transactionAction.setInputData('dealType', 'T'));
      this.store.dispatch<any>(
        this.transactionAction.setCpAndBranchId(
          this.gDetailForm.controls['branchSysSeq'].value,
          this.gDetailForm.controls['guarCpSysSeq'].value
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
    this.gDetailForm.patchValue({
      isAmount: 'false'
    });
    document.getElementById('txtguarPcnt').removeAttribute('readonly');
    // //commentRemoved(this.gDetailForm.controls['isAmount'].value);
  }

  /**
   * A method to check expiry date validation i.e.
   * must be greater than Transaction's @member stDate and
   * must be less than Transaction's @member matDate
   */

  expDateCheck() {
    let data = this.store.getState().transaction.inputData.TransactionData;
    let date = this.gDetailForm.controls['guarExpDate'].value;
    ////commentRemoved
    if (this.isGuarExpiryDate === 0 && date == '') return false;
    // //commentRemoved(data, date);
    if (data) {
      if (data.stDate > date || date > data.matDate) {
        notify(
          "Expiry date can't be less than starting date of Transaction Amendment or greater than Expiry date of Transaction Amendment"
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
    if (this.isSameCp) notify('counter party cannot be same as transaction');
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
    //this.gDetailForm.controls['isAmount'].setValue(true);
    this.isPercect = false;
    this.isAmount = true;
    this.gDetailForm.patchValue({
      isPercect: 'false'
    });

    document.getElementById('txtguarAmount').removeAttribute('readonly');
  }

  /**
   * this method is used to limit the percenatge control to maximum 100
   */

  limit = () => {
    let v = this.gDetailForm.controls['guarPcnt'].value;
    // //commentRemoved(v);

    if (v > 100) {
      this.gDetailForm.controls['guarPcnt'].setValue(100);
    }
  };

  localizeConvertedValues() {
    // guarAmount

    this.gDetailForm.controls['guarAmount'].setValue(
      this.currencyDirectiveFunctions.localizeAmount(
        this.gDetailForm.controls['guarAmount'].value,
        2
      )
    );
    this.gDetailForm.controls['guarAmountCv'].setValue(
      this.currencyDirectiveFunctions.localizeAmount(
        this.gDetailForm.controls['guarAmountCv'].value,
        2
      )
    );

    this.gDetailForm.controls['amendmentModeAmount'].setValue(
      this.currencyDirectiveFunctions.localizeAmount(
        this.gDetailForm.controls['amendmentModeAmount'].value,
        2
      )
    );
    this.gDetailForm.controls['amendmentModeAmountCv'].setValue(
      this.currencyDirectiveFunctions.localizeAmount(
        this.gDetailForm.controls['amendmentModeAmountCv'].value,
        2
      )
    );

    this.gDetailForm.controls['effGuarAmount'].setValue(
      this.currencyDirectiveFunctions.localizeAmount(
        this.gDetailForm.controls['guarAmount'].value,
        2
      )
    );
    this.gDetailForm.controls['effGuarAmountCv'].setValue(
      this.currencyDirectiveFunctions.localizeAmount(
        this.gDetailForm.controls['guarAmountCv'].value,
        2
      )
    );
    this.gDetailForm.controls['prevEffGuarAmt'].setValue(
      this.currencyDirectiveFunctions.localizeAmount(
        this.gDetailForm.controls['prevEffGuarAmt'].value,
        2
      )
    );
    this.gDetailForm.controls['prevEffGuarAmtCv'].setValue(
      this.currencyDirectiveFunctions.localizeAmount(
        this.gDetailForm.controls['prevEffGuarAmtCv'].value,
        2
      )
    );
  }

  counterValueCalcStart() {
    // console.log('TEST');
    this.list.push('hello');
    setTimeout(() => {
      this.list.pop();
      if (this.list.length == 0) {
        this.counterValueCalc();
        // console.log('TEST');
      }
    }, 1);
  }

  /**
   * This method is used to calclate counterValues for amounts and
   * respective percantages or vice versa
   */

  counterValueCalc = () => {
    // debugger;
    // //commentRemoved(this.trxBalanceAmount, 'TrxAmount');
    if (this.trxBalanceAmount === undefined)
      this.trxBalanceAmount = this.currencyDirectiveFunctions.convertToSimpleValue(
        this.store.getState().transaction.inputData.TransactionData.amount
      );
    // //commentRemoved(this.gDetailForm);

    let amntValue = Number.parseFloat(
      this.currencyDirectiveFunctions.convertToSimpleValue(
        this.gDetailForm.controls['guarAmount'].value
      )
    );

    this.trxBalanceAmount = Number.parseFloat(this.trxBalanceAmount);

    if (amntValue > this.trxBalanceAmount) {
      notify('Amount Cannot Be Greater than Transaction Amount');
      this.clearAmountValue();
      return;
    }
    if (
      this.ccyRate === null ||
      this.ccyRate === undefined ||
      this.ccyRate === 0
    ) {
      const ccySysSeq = this.gDetailForm.controls['ccySysSeq'].value;
      this.dataService.getDetail('/currency', ccySysSeq).subscribe(data => {
        this.ccyRate = data.ccyRate;
        this.ccyName = data.ccyName;
      });

      if (this.isPercect) {
        this.gDetailForm.controls['guarAmount'].setValue(
          (this.trxBalanceAmount / 100) *
            this.gDetailForm.controls['guarPcnt'].value
        );
      } else {
        this.gDetailForm.controls['guarPcnt'].setValue(
          (this.currencyDirectiveFunctions.convertToSimpleValue(
            this.gDetailForm.controls['guarAmount'].value
          ) *
            100) /
            this.trxBalanceAmount
        );
      }

      this.gDetailForm.controls['guarAmountCv'].setValue(
        this.currencyDirectiveFunctions.convertToSimpleValue(
          this.gDetailForm.controls['guarAmount'].value
        ) / this.ccyRate
      );

      this.gDetailForm.controls['effGuarAmount'].setValue(
        this.currencyDirectiveFunctions.convertToSimpleValue(
          this.gDetailForm.controls['guarAmount'].value
        )
      );

      this.gDetailForm.controls['effGuarAmountCv'].setValue(
        this.gDetailForm.controls['guarAmountCv'].value
      );
    } else {
      if (!this.isPercect) {
        this.gDetailForm.controls['guarAmount' + 'Cv'].setValue(
          this.currencyDirectiveFunctions.convertToSimpleValue(
            this.gDetailForm.controls['guarAmount'].value
          ) / this.ccyRate
        );

        this.gDetailForm.controls['guarPcnt'].setValue(
          (this.currencyDirectiveFunctions.convertToSimpleValue(
            this.gDetailForm.controls['guarAmount'].value
          ) *
            100) /
            this.trxBalanceAmount
        );
      } else {
        this.gDetailForm.controls['guarAmount'].setValue(
          (this.trxBalanceAmount / 100) *
            this.gDetailForm.controls['guarPcnt'].value
        );

        this.gDetailForm.controls['guarAmount' + 'Cv'].setValue(
          this.currencyDirectiveFunctions.convertToSimpleValue(
            this.gDetailForm.controls['guarAmount'].value
          ) / this.ccyRate
        );
      }

      this.gDetailForm.controls['effGuarAmount'].setValue(
        this.currencyDirectiveFunctions.convertToSimpleValue(
          this.gDetailForm.controls['guarAmount'].value
        )
      );

      this.gDetailForm.controls['effGuarAmountCv'].setValue(
        this.currencyDirectiveFunctions.convertToSimpleValue(
          this.gDetailForm.controls['guarAmountCv'].value
        )
      );
    }

    this.calculateAmenModeAmountAndType();

    this.localizeConvertedValues();
  };

  calculateAmenModeAmountAndType() {
    let guarModel = this.store.getState().transguarantor.csGuaranterDetailData;
    //getFields
    let guarAmount = this.getFloatValue('guarAmount');
    let guarPcnt = this.gDetailForm.controls['guarPcnt'].value;
    //---------------------

    if (guarModel.guarAmount) {
      let acctualGuarAmount = guarModel.guarAmount;
      let newAmount = 0;
      if (acctualGuarAmount <= guarAmount) {
        newAmount = guarAmount - acctualGuarAmount;
        if (guarAmount > this.trxBalanceAmount) {
          return;
        }

        this.gDetailForm.controls['amendmentModeAmount'].setValue(newAmount);
        this.gDetailForm.controls['amendmentModeAmountCv'].setValue(
          this.getCounterValue(newAmount)
        );

        this.gDetailForm.controls['amendmentMode'].setValue(1);
      } else {
        newAmount = acctualGuarAmount - guarAmount;

        this.gDetailForm.controls['amendmentModeAmount'].setValue(newAmount);
        this.gDetailForm.controls['amendmentModeAmountCv'].setValue(
          this.getCounterValue(newAmount)
        );

        this.gDetailForm.controls['amendmentMode'].setValue(0);
      }
      console.log(acctualGuarAmount, 'GUAR');
    } else {
      if (this.gDetailDS.sysSeq) {
      }
    }

    this.localizeConvertedValues();
  }

  onGuarAmendmentAmountChange(controlName?) {
    let guarModelAmount = this.store.getState().transguarantor
      .csGuaranterDetailData.guarAmount;
    if (controlName == 'amendmentMode') {
      controlName = 'amendmentModeAmount';
    }

    if (controlName == 'amendmentModeAmount') {
      let increaseOrDecrease =
        this.gDetailForm.controls['amendmentMode'].value == 0 ? -1 : 1;
      let guarAmount = 0;
      let amendmentModeAmount = 0;
      this.gDetailForm.controls['guarAmount'].setValue(
        (guarAmount =
          Number.parseFloat(
            this.currencyDirectiveFunctions.convertToSimpleValue(
              guarModelAmount
            )
          ) +
          (amendmentModeAmount =
            this.getFloatValue('amendmentModeAmount') * increaseOrDecrease))
      );
      this.gDetailForm.controls['guarAmountCv'].setValue(
        this.getCounterValue(guarAmount)
      );
      this.gDetailForm.controls['amendmentModeAmountCv'].setValue(
        this.getCounterValue(amendmentModeAmount)
      );
    }

    let per =
      (this.currencyDirectiveFunctions.convertToSimpleValue(
        this.gDetailForm.controls['guarAmount'].value
      ) *
        100) /
      this.trxBalanceAmount;
    if (per <= 100) {
      this.gDetailForm.controls['guarPcnt'].setValue(
        this.currencyDirectiveFunctions.localizeAmount(
          (this.currencyDirectiveFunctions.convertToSimpleValue(
            this.gDetailForm.controls['guarAmount'].value
          ) *
            100) /
            this.trxBalanceAmount,
          8
        )
      );
      if (controlName == 'amendmentModeAmount') {
        this.localizeConvertedValues();
        return;
      }
      this.calculateAmenModeAmountAndType();
    }
  }

  getFloatValue(controlName) {
    return Number.parseFloat(
      this.currencyDirectiveFunctions.convertToSimpleValue(
        this.gDetailForm.controls[controlName].value
      )
    );
  }

  getCounterValue(value) {
    return this.currencyDirectiveFunctions.localizeAmount(
      value * this.ccyRate,
      2
    );
  }

  getAmendmentMode = () => {
    return [
      { id: 0, val: 'Decrease By' },
      { id: 1, val: 'Increase By' }
    ];
  };
}
