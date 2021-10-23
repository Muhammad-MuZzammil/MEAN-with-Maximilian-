import {
  Component,
  OnInit,
  ComponentFactoryResolver,
  ViewChild
} from '@angular/core';

import { NgRedux, select } from '@angular-redux/store';

import { Router, ActivatedRoute } from '@angular/router';
import { FormBuilder, Validators } from '@angular/forms';
import { DatePipe, DecimalPipe } from '@angular/common';

import { DetailComponent } from 'app/modules/common/components/CoreScripts/detail.component';
import { CommonActions } from 'app/appstore/common/common.actions';
import { DialogService } from 'app/modules/common/services/dialog.service';
import { ComponentItem } from 'app/modules/common/components/Host/component-host-item';
import { ProductTypeLookupComponent } from 'app/modules/setup/components/product-type/product-type-lookup/product-type-lookup.component';
import { DynamicLookupComponent } from 'app/modules/common/components/Lookups/dynamic-lookup.component';
import { CounterpartyLookupComponent } from 'app/modules/setup/components/counterparty/counterparty-lookup/counterparty-lookup.component';
import { CurrencyLookupComponent } from 'app/modules/setup/components/currency/currency-lookup/currency-lookup.component';
import { LegalentityLookupComponent } from 'app/modules/setup/components/legalentity/legalentity-lookup/legalentity-lookup.component';
import { TaskConstant } from 'app/modules/common/enums-constants/task-const.const';
import { CuLookupComponent } from 'app/modules/setup/components/cu/cu-lookup/cu-lookup.component';
import { SubtabActions } from 'app/appstore/subtab/subtab.actions';
import { CurrencyDirectiveFunctions } from 'app/modules/common/directives/currency-directive-functions';

import { Cblimit } from '../cblimit';
import { CblimitDetailAllocationsetupComponent } from '../cblimit-detail-allocationsetup/cblimit-detail-allocationsetup.component';
import { LimitCommonEnums } from '../../common/common-limit.enums';
import { DxDataGridComponent } from 'devextreme-angular';
import { AccordianItemComponent } from 'app/modules/common/components/accordian-item/accordian-item.component';

/**
 * CustomerBankLimit detail component
 */
@Component({
  selector: 'corr-cblimit-detail',
  templateUrl: './cblimit-detail.component.html',
  styleUrls: [],
  providers: [DatePipe, DecimalPipe]
})
export class CblimitDetailComponent extends DetailComponent<Cblimit>
  implements OnInit {
  isAutoAppAllowCheckbox: boolean;
  isRestrictCheckbox: boolean;
  cbLimitInfo: boolean;
  calcCurncy: string;
  calcCurncy1: string;
  slectLeError: boolean;
  cgTargetControls: any;
  // work for accordian
  selectindex = '0'; //accordian variable
  isShowAccordianItem: boolean = false;
  isHidden = true; // accordian variable
  isExpand = false; // accordian variable
  isMultiple = false; // accordian variable
  isCollapsible = false; // accordian variable
  boolOffice = false; // accordian variable
  showAccordian = false; // accordian variable
  // work for accordian
  @select(['common', 'isNewRecord']) isNewRecord$;
  @ViewChild(DxDataGridComponent) dataGrid: DxDataGridComponent;
  // work for accordian
  cgTargetFields: any;
  ctrprtyTargetFields: any;
  ctrprtyTargetControls: any;
  ccyTargetControls: any;
  ccyTargetFields: any;
  leTargetControls: any;
  leTargetFields: any;
  cuTargetControls: any;
  cuTargetFields: any;
  commitdccyTargetControls: any;
  commitdccyargetFields: any;
  directiveValues: any;
  lookupControlsMAp = {};
  cbLimitVlauesChange: any = {};
  isShowHideFields: boolean; // for hiding cbcode and Group

  @select(['userData', 'userDetailData']) userData$;
  @select(['sysParams', 'sysParamsDetailData']) sysParams$;

  textModeValue = 'ALPHA';
  allocationSetupLookup: any;

  // errorEx: any = { isError: false, errorMessage: '' };
  error: any = { isError: false, errorMessage: '' };

  allocationsetup: boolean;
  rdMinDate: any;

  /**
   * The constructor is feature of Typescript class, which is called when class is instantiated.
   *Constructor is used to create new instance of a class. It can’t be used to decide
   *when Angular has finished the initialization of component. In Angular, constructor can be
   *used to initialize the fields and angular DI [Dependency Injection] looks for
   *constructor parameters to find providers and resolve dependencies and passes them as
   *constructor arguments.
   * @param store store holds the whole state tree of your application.
   * The only way to change the state inside it is to dispatch an action on it.
   * It's what you'll inject into your Angular application as a service
   * @param commonActions  are payloads of information that send data from your application to your store against any actions.
   * They are the only source to cache data / fetch in store.
   * @param componentFactoryResolver simple registry that maps Components to generated
   * ComponentFactory classes that can be used to create instances of components.
   * @param router is an optional service that presents a particular component view
   * for a given URL. It is not part of the Angular core. It is in its own library package,
   * @angular/router
   * @param route carries the information about a route linked to a component
   * loaded into the Angular app template.
   * @param subtabActions are payloads of information that send data from your application to your store against any actions.
   * They are the only source to cache data / fetch in store.
   * @param dialogService
   * @param formBuilder  Form Builder is a tool for creating great looking web forms quickly.
   * @param datePipe Angular date pipe used to format dates in angular according to the given date formats,timezone and country locale information.
   * @param decimalPipe  Angular Decimal Pipe transforms a number into a string, formatted according to locale rules.
   */

  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public route: ActivatedRoute,
    public subtabActions: SubtabActions,
    public dialogService: DialogService,
    private formBuilder: FormBuilder,
    private datePipe: DatePipe,
    private decimalPipe: DecimalPipe,
    private currencyDirectiveFunctions: CurrencyDirectiveFunctions
  ) {
    super(store, commonActions, componentFactoryResolver, router, route);
    this.gObjName = 'cblimit';
    //this.joTumharaDilChahy = ''
    this.isShowHideFields = false;
    //work for accordian
    this.isNewRecord$.subscribe(data => {
      if (data) {
        this.hideAccordians();
        this.createBubbleBar();
      } else {
        this.showAccordians();
      }
    });
  }
  //work for accordian
  accordiansCreateNew() {
    setTimeout(() => {
      console.log(this.accordians, 'this.accordians');
      this.store.dispatch(
        this.commonActions.setInputData('accordianItemObj', this.accordians)
      );

      this.accordianCreateNew(
        new Object() as AccordianItemComponent,
        'createNew',
        '1'
      );
      // this.accordianClick(this.accordians.first,'createNew')
      // this.accordianCreateNew(new Object() as AccordianItemComponent,'resetAccordianCards',"1")
    }, 100);
  }
  //work for accordian
  ngAfterViewInit(): void {
    // debugger;
    //work for accordian

    this.createBubbleBar();
  }

  /**The ngOnInit function is one of an Angular component's life-cycle methods.
   * Life cycle methods (or hooks) in Angular components allow you to run a piece
   * of code at different stages of the life of a component.
   * The ngOnInit method is called shortly after the component is created.
   * Here it is used for :
   * declaring lookup components.
   * calling GetDetail method.
   * initializing Reactive Form DataSet.
   * subscribing systemParameters.
   */

  ngOnInit() {
    this.gDetailDS = new Object() as Cblimit;
    this.initializeDataSet();
    this.getDetail();

    this.directiveValues = ['committedLimitAmt', 'committedLimitAmtCV'];

    this.cgTargetControls = 'uCRReviewDate, noDyzToExtTenor';
    this.cgTargetFields = 'sysSeq, cpCode, cpName';
    this.lookupControlsMAp['allocationSetupLookup'] = [
      this.cgTargetControls,
      this.cgTargetFields
    ];
    this.ctrprtyTargetControls =
      'cbSysSeq,cbCode,cbName, parentCBName, limitMultiplier, cuSysSeq, cuName, ctrySysSeq';
    this.ctrprtyTargetFields =
      'sysSeq, cbcode, cbname, cbPrntName, isLmtMutlp, cuSysSeq, cuName, ctrySysSeq';
    this.lookupControlsMAp['ctrprtyLookup'] = [
      this.ctrprtyTargetControls,
      this.ctrprtyTargetFields
    ];

    this.ccyTargetControls = 'ccySysSeq, ccyCode, ccyRate';
    this.ccyTargetFields = 'sysSeq, ccyCode, avgRate';
    this.lookupControlsMAp['ccyLookup'] = [
      this.ccyTargetControls,
      this.ccyTargetFields
    ];

    this.leTargetControls = 'leSysSeq,leName';
    this.leTargetFields = 'sysSeq,leName';
    this.lookupControlsMAp['LELookup'] = [
      this.leTargetControls,
      this.leTargetFields
    ];

    this.cuTargetControls = 'cuSysSeq, cuName';
    this.cuTargetFields = 'sysSeq, cuName';
    this.lookupControlsMAp['cuLookup'] = [
      this.cuTargetControls,
      this.cuTargetFields
    ];

    this.commitdccyTargetControls =
      'committedLimitCcySysSeq, committedLimitCcyCode, committedLimitCcyRate';
    this.commitdccyargetFields = 'sysSeq, ccyCode, avgRate';
    this.lookupControlsMAp['commitdccyLookup'] = [
      this.commitdccyTargetControls,
      this.commitdccyargetFields
    ];

    this.slectLeError = false;
    this.cbLimitInfo = true;

    this.sysParams$.subscribe(data => {
      this.calcCurncy =
        this.currencyDirectiveFunctions.localizeAmount(data.avgRate, 2) +
        ' ' +
        data.sbcCode;
      this.calcCurncy1 = data.sbcCode;
    });

    this.allocationSetupLookup = false;
    this.rdMinDate = new Date();

    this.allocationsetup = false;

    this.lookupComponents = [
      new ComponentItem(
        'allocationSetupLookup',
        CblimitDetailAllocationsetupComponent,
        {
          lookupUrl: '/producttype',
          targetControls: this.cgTargetControls,
          targetFields: this.cgTargetFields
        }
      ),

      new ComponentItem('ctrprtyLookup', CounterpartyLookupComponent, {
        additionalUrl: '/lookupFromCbLimit',
        lookupUrl: '/counterparty',
        targetControls: this.ctrprtyTargetControls,
        targetFields: this.ctrprtyTargetFields
      }),

      new ComponentItem('ccyLookup', CurrencyLookupComponent, {
        lookupUrl: '/currency',
        targetControls: this.ccyTargetControls,
        targetFields: this.ccyTargetFields
      }),

      new ComponentItem('LELookup', LegalentityLookupComponent, {
        lookupUrl: '/legalentity',
        targetControls: this.leTargetControls,
        targetFields: this.leTargetFields
      }),

      new ComponentItem('cuLookup', CuLookupComponent, {
        lookupUrl: '/cu',
        targetControls: this.cuTargetControls,
        targetFields: this.cuTargetFields
      }),

      new ComponentItem('commitdccyLookup', CurrencyLookupComponent, {
        lookupUrl: '/currency',
        targetControls: this.commitdccyTargetControls,
        targetFields: this.commitdccyargetFields
      })
    ];
  }

  /**
   * This method is called from ngOnit.
   * In case of 'Getting Detail of a certain record': dispatch store action.
   * In case of 'Create New' : Run create()
   *
   */
  getDetail = () => {
    if (this.store.getState().common.inputData.sysSeq !== 0) {
      this.cbLimitInfo = true;
      this.allocationSetupLookup = false;
      this.store.dispatch<any>(this.commonActions.getDetail(this.constructor));
    } else {
      this.allocationSetupLookup = true;
      this.create();
    }
  };

  /**
   * this function is called from Store/Action file
   * setting value in a store's key.
   * @param val
   * @param dispatch
   * @param isUnlimited
   */
  // tslint:disable-next-line: member-ordering
  static sampleFn(val, dispatch, isUnlimited) {
    if (val === 1 || val === 0) {
      if (val === 1) {
        dispatch(isUnlimited(true));
      }

      if (val === 0) {
        dispatch(isUnlimited(false));
      }
    } else {
      dispatch(isUnlimited(false));
    }
  }

  cancel = () => {
    console.log('Cancel');

    this.store.dispatch<any>(this.commonActions.setIsNewFromMenu(false));
    this.submitted = false;
    this.store.dispatch<any>(this.commonActions.errormsg(null));

    if (this.gIsNew) {
      this.store.dispatch<any>(this.commonActions.isNewRecord(false));
      this.showGrid();
      // this.gIsNew = false;

      /// This code is comment ref. to this Bug #490 by NK
      /*const firstSysSeq = this.getFirstSysSeq();

      if (firstSysSeq === 0) {
        this.store.dispatch<any>(this.commonActions.isNewRecord(true));
        this.showGrid();
        this.store.dispatch<any>(this.commonActions.isNewRecord(false));
      } else {
        this.store.dispatch<any>(
          this.commonActions.setInputData('sysSeq', firstSysSeq)
        );
        this.getDetail();
      } */
    }
    //work for accordian
    this.showAccordians();
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  };
  //work for accordian
  hideAccordians() {
    if (this.dataGrid && this.dataGrid.instance) {
      this.dataGrid.instance.refresh();
    }
    // this.hideExposureAccordionBasedOnStatus = true;
    this.isShowAccordianItem = true;
  }
  //work for accordian
  showAccordians() {
    if (this.dataGrid && this.dataGrid.instance) {
      this.dataGrid.instance.refresh();
    }
    // this.hideExposureAccordionBasedOnStatus = false;
    this.isShowAccordianItem = false;

    this.selectindex = '0';
  }
  localcancel = () => {
    this.slectLeError = false;
    this.cancel();
  };

  /**
   * Overriding create() method for customizing the functionality of this method.
   * This function is setting default values in reactive form fields from UserData and SystemParameter store.
   *
   */

  create = () => {
    this.cbLimitInfo = false;
    this.store.dispatch<any>(this.commonActions.isNewRecord(true));
    // this.gIsNew = true;
    this.gDetailDS = new Object() as Cblimit;

    this.initializeDataSet();
    this.userData$.subscribe(data => {
      this.gDetailForm.controls['leSysSeq'].setValue(data.leSysSeq);
      this.gDetailForm.controls['leCode'].setValue(data.leCode);
      this.gDetailForm.controls['leName'].setValue(data.leName);
    });

    this.sysParams$.subscribe(data => {
      this.gDetailForm.controls['ccySysSeq'].setValue(data.sbc);
      this.gDetailForm.controls['ccyCode'].setValue(data.sbcCode);
      this.gDetailForm.controls['ccyRate'].setValue(
        this.currencyDirectiveFunctions.localizeAmount(data.avgRate, 2)
      );

      this.gDetailForm.controls['committedLimitCcySysSeq'].setValue(data.sbc);
      this.gDetailForm.controls['committedLimitCcyCode'].setValue(data.sbcCode);
      this.gDetailForm.controls['committedLimitCcyRate'].setValue(
        this.currencyDirectiveFunctions.localizeAmount(data.avgRate, 2)
      );
    });
    this.gDetailForm.controls['isAutoAppAllow'].setValue(false);
    this.gDetailForm.controls['isRestrict'].setValue(false);
    console.log('cre');
    this.isAutoAppAllowCheckbox = true;
    this.isRestrictCheckbox = false;
  };

  /**
   * Overriding the function for initializing dataset of CBLIMITDETAIL object.
   */
  initializeDataSet = () => {
    this.gDetailForm = this.formBuilder.group({
      sysSeq: [this.gDetailDS.sysSeq || 0],
      statusDescr: [this.gDetailDS.statusDescr || ''],
      status: [this.gDetailDS.status],
      cbSysSeq: [this.gDetailDS.cbSysSeq || ''],
      cbCode: [this.gDetailDS.cbCode || '', Validators.required],
      cbName: [
        this.gDetailDS.cbName || '',
        [Validators.required, Validators.maxLength(72)]
      ],
      parentCBName: [
        this.gDetailDS.parentCBName || '',
        Validators.maxLength(72)
      ],
      limitMultiplier: [this.gDetailDS.limitMultiplier || ''],
      expireOn: [
        (this.gDetailDS.expireOn = this.datePipe.transform(
          this.gDetailDS.expireOn,
          'yyyy-MM-dd'
        )) || ''
      ],
      reviewOn: [
        (this.gDetailDS.reviewOn = this.datePipe.transform(
          this.gDetailDS.reviewOn,
          'yyyy-MM-dd'
        )) || ''
      ],
      isUnlmtd: [this.gDetailDS.isUnlmtd || 0],
      isAutpLiqd: [this.gDetailDS.isAutpLiqd || 0],
      ccySysSeq: [this.gDetailDS.ccySysSeq || ''],

      sysSeqUV: [this.gDetailDS.sysSeqUV || ''],

      ccyCode: [this.gDetailDS.ccyCode, Validators.required],
      ccyRate: [
        this.currencyDirectiveFunctions.localizeAmount(
          this.gDetailDS.ccyRate,
          2
        ) || ''
      ],
      leSysSeq: [this.gDetailDS.leSysSeq || ''],
      leCode: [this.gDetailDS.leCode || ''],
      leName: [this.gDetailDS.leName || '', Validators.required],
      cuSysSeq: [this.gDetailDS.cuSysSeq || ''],
      cuName: [this.gDetailDS.cuName || '', Validators.required],
      isAutoAppAllow: [this.gDetailDS.isAutoAppAllow || ''],
      isRestrict: [this.gDetailDS.isRestrict || ''],
      lmtComments: [
        this.gDetailDS.lmtComments || '',
        Validators.maxLength(4000)
      ], // Validators.required],
      lmtGenRestrc: [
        this.gDetailDS.lmtGenRestrc || '',
        Validators.maxLength(4000)
      ],
      lmtStdRestrc: [
        this.gDetailDS.lmtStdRestrc || '',
        Validators.maxLength(4000)
      ],
      committedLimitCcySysSeq: [this.gDetailDS.committedLimitCcySysSeq || ''],
      committedLimitCcyCode: [this.gDetailDS.committedLimitCcyCode || ''],
      committedLimitCcyRate: [
        this.currencyDirectiveFunctions.localizeAmount(
          this.gDetailDS.committedLimitCcyRate,
          2
        ) || ''
      ],

      committedLimitAmt: [this.gDetailDS.committedLimitAmt || ''],
      committedLimitAmtCV: [this.gDetailDS.committedLimitAmtCV || ''],
      committedLimitComments: [
        this.gDetailDS.committedLimitComments || '',
        Validators.maxLength(4000)
      ],

      ctrySysSeq: [this.gDetailDS.ctrySysSeq || ''],

      calcCurncysysSeq: [this.gDetailDS.calcCurncysysSeq],
      calcCurncyCode: [this.gDetailDS.calcCurncyCode],
      calcCurncyRate: [this.gDetailDS.calcCurncyRate]
    });
    this.enableOrDisableFormBasedOnStatus();
    //  this.joTumharaDilChahy = this.currencyDirectiveFunctions.localizeAmount(this.gDetailDS.ccyRate, 2)
  };

  /**
   * This method according to the status of the record
   * disables the entire form OR enables the entire form.
   */
  enableOrDisableFormBasedOnStatus = () => {
    let currentStatus = this.gDetailDS.status;
    if (currentStatus >= 20) {
      this.isShowHideFields = true;
    } else {
      this.isShowHideFields = false;
    }
  };

  showLegalEntityAutolookup = (lookupId: string, e) => {
    if (this.gDetailDS.ctrySysSeq === '') {
      var ctryforLegalEntityLookup = undefined;
    } else {
      var ctryforLegalEntityLookup = this.gDetailDS.ctrySysSeq;
    }
    this.store.getState().common.csAutoLookupParams.lookupArgs = {
      lookupArgs: {
        ctrySysSeq: ctryforLegalEntityLookup
      },
      lookupUrl: lookupId
    };
    this.getlookupData(
      this.store.getState().common.csAutoLookupParams.lookupArgs,
      e
    );
  };

  showAutolookupCounterParty = (lookupId: string, e) => {
    this.slectLeError = false;
    if (this.gDetailForm.controls['leSysSeq'].value === '') {
      ////commentRemoved
      this.slectLeError = true;
      return;
    }

    this.store.getState().common.csAutoLookupParams.lookupArgs = {
      lookupArgs: {
        legalEntitySysSeq: this.gDetailForm.controls['leSysSeq'].value
      },
      lookupUrl: lookupId
    };

    this.getlookupData(
      this.store.getState().common.csAutoLookupParams.lookupArgs,
      e,
      '/lookupFromCbLimit'
    );
  };

  /**
   * calling currency lookup and setting selected (default) value for search box.
   */
  ShowLookupccy = (lookupId: string) => {
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.gDetailForm.controls['committedLimitCcyCode'].value
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(
      lookupId,
      this.store.getState().common.csLookupObject.lookupArgs
    );
  };

  ShowLookupCU = (lookupId: string) => {
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.gDetailForm.controls['cuName'].value
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(
      lookupId,
      this.store.getState().common.csLookupObject.lookupArgs
    );
  };

  /**
   * calling currency lookup and setting selected (default) value for search box.
   */
  ShowLookupccy1 = (lookupId: string) => {
    this.store.getState().common.csLookupObject.lookupArgs = {
      // searchedText: this.gDetailDS.ccyCode,
      searchedText: this.gDetailForm.controls['ccyCode'].value
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(
      lookupId,
      this.store.getState().common.csLookupObject.lookupArgs
    );
  };

  /**
   * for calling allocation setup component
   */
  ShowAllocationSetupLookup = () => {
    this.allocationsetup = true;
  };

  /**
   * calling LegalEntity lookup.
   *  setting >
   *   selected (default) value for lookup's search box .
   *   lookup arguments
   */
  ShowLookupLegalEntity = (lookupId: string) => {
    /** setting the value to property of lookupArgs */

    if (this.gDetailDS.ctrySysSeq === '') {
      var ctryforLegalEntityLookup = undefined;
    } else {
      var ctryforLegalEntityLookup = this.gDetailDS.ctrySysSeq;
    }

    this.store.getState().common.csLookupObject.lookupArgs = {
      // searchedText: this.gDetailDS.leName,
      searchedText: this.gDetailForm.controls['leName'].value,

      ctrySysSeq: ctryforLegalEntityLookup
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(
      lookupId,
      this.store.getState().common.csLookupObject.lookupArgs
    );
  };

  /**
   * calling CounterParty lookup on condition.
   *  setting >
   *   selected (default) value for lookup's search box .
   *   lookup arguments
   */
  ShowLookupCounterParty = (lookupId: string) => {
    this.slectLeError = false;
    if (this.gDetailForm.controls['leSysSeq'].value === '') {
      ////commentRemoved
      this.slectLeError = true;
      return;
    }
    /** setting the value to property of lookupArgs */
    this.store.getState().common.csLookupObject.lookupArgs = {
      legalEntitySysSeq: this.gDetailForm.controls['leSysSeq'].value,
      searchedText: this.gDetailForm.controls['cbCode'].value
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(
      lookupId,
      this.store.getState().common.csLookupObject.lookupArgs
    );
  };

  /**
   * Applying conditional validation on two date type fields.
   */
  compareTwoDates = () => {
    this.error = { isError: false, errorMessage: '' };
    if (
      new Date(this.gDetailForm.controls['expireOn'].value) <
        new Date(this.gDetailForm.controls['reviewOn'].value) &&
      new Date(this.gDetailForm.controls['expireOn'].value) != null &&
      new Date(this.gDetailForm.controls['reviewOn'].value) != null
    ) {
      this.error = {
        isError: true,
        errorMessage:
          'Review On Date should be less than or Equal to Expiry Date'
      };
    }
  };

  /**
   * Primay show lookup Method used by other show lookup methods.
   * Overriding for applying condition
   */
  loadTenorLookup = (lookupId: string) => {
    if (this.gDetailDS.isUnlmtd === 1) {
      return;
    }
    this.store.getState().common.csLookupObject.lookupArgs = {
      cblimitAllocSysSeq: ''
    };
    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(
      lookupId,
      this.store.getState().common.csLookupObject.lookupArgs
    );
  };

  // ShowLookup = (lookupId: string, lookupArgs: any = {}) => {
  //   if (this.gDetailDS.isUnlmtd === 1) {
  //     return;
  //   }
  //   this.lookupData = '';
  //   this.store.dispatch<any>(this.commonActions.showLookup());
  //   const lookupIndex = this.lookupComponents.findIndex(element => {
  //     return element.componentId === lookupId;
  //   });

  //   this.loadLookupComponent(lookupIndex, lookupArgs);
  // };

  /**
   * calculating Counter value by dividing Amount by its currency rate
   * and setting the resultant value in its form field.
   */
  counterValueCalc = () => {
    this.gDetailForm.controls['committedLimitAmtCV'].setValue(
      this.commonActions.convertToSimpleValue(
        this.gDetailForm.controls['committedLimitAmt'].value
      ) / this.gDetailForm.controls['committedLimitCcyRate'].value
    );
  };

  /**
   *overriding onsubmit method for applying customized conditional validations for this object.
   * @param e
   */

  InvalidControlsInForm() {
    const invalid = [];
    const erroMessages = [];
    const controls = this.gDetailForm.controls;

    for (const name in controls) {
      if (controls[name].invalid) {
        //erroMessages.push(controls[name].errors)
        invalid.push(name);
        //commentRemoved(document.getElementById('div' + name).outerHTML);
      }
    }
    ////commentRemoved(erroMessages.push(controls[name].errors))
    return invalid;
  }

  onSubmit(e) {
    let values = ['committedLimitAmt', 'committedLimitAmtCV'];
    values.forEach(element => {
      this.currencyDirectiveFunctions.savePreviousValues(
        element,
        this.cbLimitVlauesChange,
        this.gDetailForm
      );
    });

    if (e !== undefined && e === 'save') {
      this.submitted = true;
      if (this.gDetailForm.invalid) {
        this.resetValues();

        //  //commentRemoved("Invalid Controls in Form:",this.InvalidControlsInForm ())
        return;
      }

      this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
      if (
        new Date(this.gDetailForm.controls['expireOn'].value) <
          new Date(this.gDetailForm.controls['reviewOn'].value) &&
        new Date(this.gDetailForm.controls['expireOn'].value) != null &&
        new Date(this.gDetailForm.controls['reviewOn'].value) != null
      ) {
        this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        this.resetValues();

        return;
      }

      this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
      if (this.gDetailForm.controls['committedLimitCcySysSeq'].value === '') {
        this.gDetailForm.controls['committedLimitCcySysSeq'].setValue(
          this.gDetailForm.controls['ccySysSeq'].value
        );
      }

      if (
        this.gDetailForm.controls['committedLimitAmt'].value === '' &&
        this.gDetailForm.controls['committedLimitAmtCV'].value === ''
      ) {
        this.gDetailForm.controls['committedLimitAmt'].setValue(0);
        this.gDetailForm.controls['committedLimitAmtCV'].setValue(0);
      }

      this.gDetailDS = this.gDetailForm.value;

      this.gDetailDS.isUnlmtd = this.gDetailDS.isUnlmtd ? 1 : 0;
      this.gDetailDS.isAutpLiqd = this.gDetailDS.isAutpLiqd ? 1 : 0;
      this.gDetailDS.isAutoAppAllow = this.gDetailDS.isAutoAppAllow ? 1 : 0;
      this.gDetailDS.isRestrict = this.gDetailDS.isRestrict ? 1 : 0;

      //work for accordian
      this.showAccordians();
      this.save();

      this.cbLimitInfo = true;

      this.allocationSetupLookup = false;
      this.submitted = false;
      this.resetValues();
      return;
    }

    switch (this.gActionSelected) {
      case this.corrLocalize(TaskConstant.SAVE):
        this.submitted = true;

        if (this.gDetailForm.invalid) {
          this.resetValues();

          // //commentRemoved("Invalid Controls in Form:",this.InvalidControlsInForm ())
          return;
        }

        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        if (
          new Date(this.gDetailForm.controls['expireOn'].value) <
            new Date(this.gDetailForm.controls['reviewOn'].value) &&
          new Date(this.gDetailForm.controls['expireOn'].value) != null &&
          new Date(this.gDetailForm.controls['reviewOn'].value) != null
        ) {
          this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
          this.resetValues();
          return;
        }

        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        if (this.gDetailForm.controls['committedLimitCcySysSeq'].value === '') {
          this.gDetailForm.controls['committedLimitCcySysSeq'].setValue(
            this.gDetailForm.controls['ccySysSeq'].value
          );
        }

        if (
          this.gDetailForm.controls['committedLimitAmt'].value === '' &&
          this.gDetailForm.controls['committedLimitAmtCV'].value === ''
        ) {
          this.gDetailForm.controls['committedLimitAmt'].setValue(0);
          this.gDetailForm.controls['committedLimitAmtCV'].setValue(0);
        }

        this.gDetailDS = this.gDetailForm.value;

        this.gDetailDS.isUnlmtd = this.gDetailDS.isUnlmtd ? 1 : 0;
        this.gDetailDS.isAutpLiqd = this.gDetailDS.isAutpLiqd ? 1 : 0;
        this.gDetailDS.isAutoAppAllow = this.gDetailDS.isAutoAppAllow ? 1 : 0;
        this.gDetailDS.isRestrict = this.gDetailDS.isRestrict ? 1 : 0;

        //work for accordian
        this.showAccordians();
        this.save();
        this.cbLimitInfo = true;
        this.allocationSetupLookup = false;
        this.submitted = false;
        this.resetValues();
        break;

      case this.corrLocalize(TaskConstant.UPDATE):
        this.submitted = true;
        if (this.gDetailForm.invalid) {
          this.resetValues();

          return;
        }

        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        if (
          new Date(this.gDetailForm.controls['expireOn'].value) <
            new Date(this.gDetailForm.controls['reviewOn'].value) &&
          new Date(this.gDetailForm.controls['expireOn'].value) != null &&
          new Date(this.gDetailForm.controls['reviewOn'].value) != null
        ) {
          this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
          this.resetValues();

          return;
        }

        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        this.gDetailDS = this.gDetailForm.value;

        this.gDetailDS.isUnlmtd = this.gDetailDS.isUnlmtd ? 1 : 0;
        this.gDetailDS.isAutpLiqd = this.gDetailDS.isAutpLiqd ? 1 : 0;
        this.gDetailDS.isAutoAppAllow = this.gDetailDS.isAutoAppAllow ? 1 : 0;
        this.gDetailDS.isRestrict = this.gDetailDS.isRestrict ? 1 : 0;

        this.update();
        this.resetValues();
        this.submitted = false;
        break;
      case this.corrLocalize(TaskConstant.CREATENEW):
        this.selectindex = '0';
        this.hideAccordians();
        ////commentRemoved>> In create');
        this.create();
        this.accordiansCreateNew();
        this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        break;

      default:
        this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        this.resetValues();
        this.goSelectedAction();

        break;
    }
    // this.resetValues();
  }

  isAutoEvent() {
    console.log('isAutoEvent');
    if (this.gDetailForm.controls['isAutoAppAllow'].value === true) {
      this.gDetailForm.controls['isRestrict'].setValue(false);
    }
  }

  isResEvent() {
    console.log('isResEvent');
    if (this.gDetailForm.controls['isRestrict'].value === true) {
      this.gDetailForm.controls['isAutoAppAllow'].setValue(false);
    }
  }
  resetValues() {
    this.currencyDirectiveFunctions.resetTheValues(
      this.cbLimitVlauesChange,
      this.gDetailForm
    );
  }
}
