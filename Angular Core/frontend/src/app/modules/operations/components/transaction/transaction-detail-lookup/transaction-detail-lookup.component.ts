import {
  Component,
  OnInit,
  ViewChild,
  ComponentFactoryResolver,
  OnDestroy,
  AfterViewInit
} from '@angular/core';
import { LookupComponent } from 'app/modules/common/components/CoreScripts/lookup.component';
import { Transaction } from '../transaction';
import { DxDataGridComponent } from 'devextreme-angular';
import { NgRedux, select } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { TransactionActions } from 'app/appstore/transaction/transaction.actions';
import { DataService } from 'app/appstore/data.service';
import { Validators, FormBuilder, FormGroup } from '@angular/forms';
import { DatePipe } from '@angular/common';
import { ViewMoreDetail } from '../../common/view-more-detail/view-more-detail';
import { TransCollateralActions } from 'app/appstore/transaction/transCollateral/transCollateral.actions';
import { TransGuarantorActions } from 'app/appstore/transaction/transGuarantor/transGuarantor.actions';
import { DialogService } from 'app/modules/common/services/dialog.service';
import { DealCommonComponent } from '../../common/deal-common.component';
import { CurrencyDirectiveFunctions } from 'app/modules/common/directives/currency-directive-functions';
import { TaskConstant } from 'app/modules/common/enums-constants/task-const.const';
import { ComponentItem } from 'app/modules/common/components/Host/component-host-item';
import { ProductLookupComponent } from 'app/modules/setup/components/product/product-lookup/product-lookup.component';
import { ViewMoreDetailComponent } from '../../common/view-more-detail/view-more-detail.component';
import { formatMessage } from 'devextreme/localization';
import { OperationCommonEnums } from 'app/modules/common/enums-constants/operation-common.enums';
import { ViewMoreBeneficiaryComponent } from '../../common/view-more-beneficiary/view-more-beneficiary.component';
import { ViewMoreApplicantComponent } from '../../common/view-more-applicant/view-more-applicant.component';
import { InsertCommentPopupComponent } from '../../common/comment/insert-comment-popup/insert-comment-popup.component';
import { CbLimitparentComponent } from 'app/modules/common/components/CoreScripts/cb-limitparent.component';
import { ViewCommentComponent } from '../../common/comment/view-comment/view-comment.component';
import { SubtabActions } from 'app/appstore/subtab/subtab.actions';
import { CustomDateFormatService } from 'app/modules/common/directives/custom-date-format.service';
import { CoreComponent } from 'app/modules/common/components/CoreScripts/core.component';

@Component({
  selector: 'corr-transaction-detail-lookup',
  templateUrl: './transaction-detail-lookup.component.test.html',
  styleUrls: ['./transaction-detail-lookup.component.scss']
})
export class TransactionDetailLookupComponent implements OnInit, AfterViewInit {
  @select(['common', 'parentLookupGridData']) parentLookupGridData$;
  selectindex = '0';
  isGuaranter: boolean = false;
  isCollateral = false;
  isAmendment = false;
  transLookupHeight;
  transLookupWidth;
  transTitle: string;
  gridDataSource = [];
  parentLookupGridDataSubscriber: any;
  showGrid = false;
  showDetail = true;
  isMaturity = false;
  isDetail = true;
  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    public subTab: SubtabActions,
    componentFactoryResolver: ComponentFactoryResolver,
    public customDateFormatService: CustomDateFormatService,
    public coreComponent: CoreComponent
  ) {
    this.isAmendment = this.store.getState().common.inputData.isAmendment;
    // debugger;
    this.transTitle = 'Transaction';
    if (this.isAmendment) {
      this.transTitle = this.transTitle + ' Amendment';
    }
    this.parentLookupGridDataSubscriber = this.parentLookupGridData$.subscribe(
      data => {
        if (data.length > 0) {
          this.gridDataSource = data;
          this.showGrid = true;
        }

        if (this.store.getState().common.inputData.hideDetail) {
          this.showDetail = false;
          this.showGrid = true;
        }
      }
    );
  }
  ngAfterViewInit(): void {
    // this.selectindex='0'
    // debugger
  }
  ngOnInit() {
    this.setInputData('TranslookupOpen', false);
    this.setInputData('TranslookupCollateralHide', false);
    this.setInputData('TranslookupGuaranterHide', false);
    this.transLookupHeight = window.innerHeight;
    this.transLookupWidth = window.innerWidth;
  }
  titleClick = e => {
    debugger;
    ////commentRemoved
    if (e.itemIndex == 1) {
      this.isCollateral = true;
    } else if (e.itemIndex == 2) {
      this.isGuaranter = true;
    } else if (e.itemIndex == 3) {
      // debugger;
      this.isMaturity = true;
      let dataoriginal = this.store.getState().common.csDetailData;
      const data = dataoriginal[dataoriginal.length - 1];
      this.store.dispatch<any>(
        this.commonActions.setInputData('actionUrl', '/maturityschedule')
      );
      this.store.dispatch<any>(
        this.commonActions.setInputData(
          'sysSeq',
          this.store.getState().common.inputData.newWindowSysSeq
        )
      );
      this.store.dispatch<any>(
        this.commonActions.setInputData('dealAmounts', [
          data.balAmount,
          data.balAmountCv
        ])
      );
      this.store.dispatch<any>(this.subTab.getList());
      this.isDetail = false;
    } else if (e.itemIndex == 0) {
      this.isMaturity = false;
      this.isCollateral = false;
      this.isGuaranter = false;

      this.isDetail = true;
    }
    //commentRemoved(this.isGuaranter);
  };

  loadDetail(e) {
    console.log(e);
    if (e.rowType === 'data' && e.columnIndex === 0) {
      //debugger;
      let sysSeq = e.data.sysSeq;
      if (e.data.parentSysSeq) {
        sysSeq = e.data.parentSysSeq;
        this.store.dispatch(
          this.commonActions.setInputData(
            'newWindowActionUrl',
            '/transactionamendment'
          )
        );
      } else {
        this.store.dispatch(
          this.commonActions.setInputData('newWindowActionUrl', '/transaction')
        );
      }
      console.log(sysSeq, 'SYSSEQ');
      let prevSysSeq = this.store.getState().common.inputData.newWindowSysSeq;
      console.log(prevSysSeq, 'PREV-SYSSEQ');
      if (sysSeq == prevSysSeq) return;
      this.store.dispatch<any>(
        this.commonActions.setInputData('newWindowSysSeq', sysSeq)
      );
      this.store.dispatch<any>(this.commonActions.setLoadVisibleTemp(true));
      this.store.dispatch<any>(this.commonActions.removeLastloadedDetailfun());
      this.store.dispatch<any>(this.commonActions.getDetail());
    }
  }

  contructAction = action => {
    return (...args) => {
      this.store.dispatch(action.apply(null, args));
    };
  };
  setInputData: (key, value) => void = this.contructAction(
    this.commonActions.setInputData
  );
  corrLocalize = key => {
    // //commentRemoved(key);
    // //commentRemoved(formatMessage(key, ''));

    return formatMessage(key, '');
  };

  hidePopup = e => {
    this.store.dispatch<any>(
      this.commonActions.setInputData('newWindowGuaranterUrl', '')
    );
    this.store.dispatch<any>(
      this.commonActions.setInputData('newWindowSysSeq', '')
    );
    this.store.dispatch<any>(
      this.commonActions.setInputData('newWindowActionUrl', '')
    );

    this.store.dispatch<any>(
      this.commonActions.setInputData('trxDetailLookupSysSeq', '')
    );

    // debugger
    // this.store.dispatch<any>(
    //   this.commonActions.operationLookupCloseaction(true)
    // );
    // debugger
    //   this.store.dispatch<any>(this.commonActions.getDetail(this.constructor));
  };

  // tabClick(e) {
  //   console.log(e);
  //   if (e.itemIndex == 3) {
  //     this.isMaturity = true;
  //     let dataoriginal = this.store.getState().common.csDetailData;
  //     const data = dataoriginal[dataoriginal.length - 1];
  //     this.store.dispatch<any>(
  //       this.commonActions.setInputData('actionUrl', '/maturityschedule')
  //     );
  //     this.store.dispatch<any>(
  //       this.commonActions.setInputData(
  //         'sysSeq',
  //         this.store.getState().common.inputData.newWindowSysSeq
  //       )
  //     );
  //     this.store.dispatch<any>(
  //       this.commonActions.setInputData('dealAmounts', [
  //         data.balAmount,
  //         data.balAmountCv
  //       ])
  //     );
  //     this.store.dispatch<any>(this.subTab.getList());
  //     this.isDetail = false;
  //   } else if (e.itemIndex == 0) {
  //     this.isMaturity = false;
  //     this.isDetail = true;
  //   }
  // }
  // accordionLevelDecrement() {
  //   // [
  //   this.store.dispatch(this.commonActions.decrementLevel());

  //   let previousAccordionSelectedIndex = this.store.getState().common.inputData
  //     .accordionSelectedIndexStack;
  //   if (previousAccordionSelectedIndex) {
  //     let getSelectedIndex = previousAccordionSelectedIndex.pop();

  //     this.store.dispatch(
  //       this.commonActions.setInputData(
  //         'accordionSelectedIndexStack',
  //         previousAccordionSelectedIndex
  //       )
  //     );
  //     this.store.dispatch(
  //       this.commonActions.setInputData('lastSelectedIndex', getSelectedIndex)
  //     );
  //   }
  //   // ]
  // }
  decreamentAccordionLevel() {
    this.coreComponent.closePopupDecreamentAccordionLevel();
  }
  afterhidePopup(e) {
    // this.accordionLevelDecrement();

    if (this.showDetail)
      this.store.dispatch<any>(this.commonActions.removeLastloadedDetailfun());
    if (this.parentLookupGridDataSubscriber) {
      this.parentLookupGridDataSubscriber.unsubscribe();
      this.store.dispatch<any>(this.commonActions.loadedParentLookupGrid([]));
    }
    this.store.dispatch(
      this.commonActions.setInputData('hideDetail', undefined)
    );
    // this.store.dispatch<any>(
    //   this.commonActions.setInputData('actionUrl', '/transaction')
    // );
    if (this.store.getState().common.inputData.prevSysSeq) {
      this.store.dispatch<any>(
        this.commonActions.setInputData(
          'sysSeq',
          this.store.getState().common.inputData.prevSysSeq
        )
      );
    }
    this.store.dispatch<any>(
      this.commonActions.setInputData('dealAmounts', undefined)
    );
  }
}
//   extends CbLimitparentComponent<Transaction>
//   implements OnInit, OnDestroy {
//   @ViewChild(DxDataGridComponent) dataGrid: DxDataGridComponent;

//   /** DealExposureGrid Observable contains Deal Exposure Grid Data */
//   @select(['transaction', 'DealExposureGrid']) dealExposureGridData$: any;
//   @select(['transaction', 'transDetaillookupData']) trxLookupData$;
//   @select(['common', 'inputData']) viewMoreInputChange$;

//   /** This Observable contains System parameters data */
//   @select(['sysParams', 'sysParamsDetailData']) sysParams$;

//   @select(['common', 'csDetailData']) transactionDetailDS$;

//   /** This Observable contains User Custom Details data */
//   @select(['userData', 'userDetailData']) userData$;

//   @select(['transaction', 'CpViewMoreData']) cpViewMoreData$;

//   private showNA: string = 'N/A';
//   detailContainerDS: any;
//   /** this variable is used to hide or show the Deal Exposure Grid */
//   private hideExposureAccordionBasedOnStatus: boolean;
//   // Total Amount : Hadi Work
//   private Coll_Guar_Amount: Number;
//   private transValuesChangeFromDirective = {};
//   private detailSubscriber: any;
//   private exposureGridDirectiveValues: any;
//   /** Deal Exposure Grid Subscriber */
//   private dealExposureGridData: any;
//   hideTabPanel = false;

//   private hideOrShowViewMoreButtonForCounterParty: boolean;
//   private hideOrShowViewMoreButtonForApplicant: boolean;
//   private hideOrShowViewMoreButtonForBeneficiary: boolean;

//   /** Custom Error for Dates & tenor. */
//   private error: any = { isError: false, message: '' };
//   private errorForTenor: any = { isError: false, message: '' };
//   /** Custom Error for Dates & tenor. */
//   formatMessage = formatMessage;
//   isLoaded = false;
//   private cpViewMoreData: ViewMoreDetail; // view-more-detail.ts reference variable
//   private originalExposureDate = new Date(); // to show the system date
//   private isMandatoryDealTenorPeriod: any; // to check if tenor period must be > 0
//   gActionSelected: TaskConstant;
//   private isFalse: boolean = false;
//   private accordionSelectedItems = {};
//   selectedIndex = 0;
//   private accordionItems = [];
//   private lookupControlsMAp = {}; // related to auto lookup

//   private toggleClass: boolean;

//   /**
//    * @summary This variable is to check if any business validation is invalid or valid.
//    * if its invalid then CRUD operation won't be performed.
//    * if its valid then CRUD operation is performed.
//    */
//   private bussinessValidationSubmit: boolean;
//   private hideOrShowLookupButton: boolean;

//   /** Select Boxes */
//   private productCategoryType: any;
//   private incidentalDeal: any;
//   private openEndedTenor: any;
//   /** Select Boxes */

//   /**This is for Transaction detail lookup hide previlages list*/
//   public hidePrivilagesList = true;

//   /** This data belongs to system parameters */
//   private sysParamsSysSeq: any;
//   private sysParamsRate: any; // if no rate is available, get sysparams rate
//   private sysParamsCode: any; // this system based currency code is shown in countervalues

//   /** This data belongs to user */
//   private loggedInUserSite: any; // Logged in user siteSysSeq
//   private loggedInUserLe: any; // Logged in user Legal Entity SysSeq
//   private loggedInUserSiteName: any; // Logged in user siteName

//   /** Conditional Validations Variables */
//   private hideAsterick: boolean;
//   /** Conditional Validations Variables */

//   /** Lookup Target Controls & Fields */
//   private siteTargetControls: any;
//   private siteTargetFields: any;

//   private viewCommentControls: any;
//   private viewCommentFields: any;

//   private counterPartyTargetControls: any;
//   private counterPartyTargetFields: any;

//   private productTargetControls: any;
//   private productTargetFields: any;

//   private goodsTargetControls: any;
//   private goodsTargetFields: any;

//   private applicantTargetControls: any;
//   private applicantTargetFields: any;

//   private beneficiaryTargetControls: any;
//   private beneficiaryTargetFields: any;

//   private currencyTargetControls: any;
//   private currencyTargetFields: any;

//   private clientTypeTargetControls: any;

//   private viewMoreDetailControls: any;
//   private viewMoreDetailFields: any;

//   private beneViewMoreDetailControls: any;
//   private beneViewMoreDetailFields: any;

//   private applViewMoreDetailControls: any;
//   private applViewMoreDetailFields: any;

//   private insertCommentControls: any;
//   private insertCommentFields: any;

//   gActionDS: any;
//   /** Lookup Target Controls & Fields */

//   /**The constructor is feature of Typescript class, which is called when class is instantiated.
//   * Constructor is used to create new instance of a class. It can’t be used to decide
//   * when Angular has finished the initialization of component. In Angular, constructor can be
//   * used to initialize the fields and angular DI [Dependency Injection] looks for
//   * constructor parameters to find providers and resolve dependencies and passes them as
//   * constructor arguments.
//   *
//   * @param {store} Store store holds the whole state tree of your application.
//   * The only way to change the state inside it is to dispatch an action on it.
//   * It's what you'll inject into your Angular application as a service

//   * @param {commonActions} CommonActions are payloads of information that send data from your application to your store against any actions.
//   * They are the only source to cache data / fetch in store.

//   * @param {componentFactoryResolver} ComponentFactoryResolver simple registry that maps Components to generated
//   * ComponentFactory classes that can be used to create instances of components.

//   * @param {router} Router is an optional service that presents a particular component view
//   * for a given URL. It is not part of the Angular core. It is in its own library package,
//   * @angular/router

//   * @param {activatedRoute} ActivatedRoute carries the information about a route linked to a component
//   * loaded into the Angular app template.

//   * @param {DialogService} The DialogService is an Angular service that provides API calls
//   * which are used to create Dialog instances dynamically.
//   * This means that the service helps create Dialog instances from TypeScript based on user
//   * interactions and without the need to define the component in a template.
//   *
//   * @param {FormBuilder} Creates an AbstractControl from a user-specified configuration.
//   * The FormBuilder provides syntactic sugar that shortens creating instances of a FormControl, FormGroup, or FormArray.
//   * It reduces the amount of boilerplate needed to build complex forms.
//   */
//   gDetailForm1: FormGroup;
//   gDetailDS1: any;
//   lookupComponents: ComponentItem[];
//   constructor(
//     public store: NgRedux<any>,
//     public commonActions: CommonActions,
//     componentFactoryResolver: ComponentFactoryResolver,
//     public router: Router,
//     public route: ActivatedRoute,
//     public transactionAction: TransactionActions,
//     public transCollateralAction: TransCollateralActions,
//     public transGuarantorAction: TransGuarantorActions,
//     public dialogService: DialogService,
//     private formBuilder1: FormBuilder,
//     private datePipe: DatePipe,
//     public dataService: DataService,
//     public dealCommon: DealCommonComponent,
//     public currencyDirectiveFunctions: CurrencyDirectiveFunctions
//   ) {
//     super(
//       store,
//       commonActions,
//       componentFactoryResolver,
//       router,
//       route,
//       'Transaction'
//     );
//     // this.gObjName = 'Transaction';
//     this.setInputData('TranslookupOpen', false);
//     this.setInputData('TranslookupCollateralHide', false);
//     this.setInputData('TranslookupGuaranterHide', false);
//     // This work is done by Ammar
//     this.gDetailDS1 = {};

//     this.trxLookupData$.subscribe(trxData => {
//       if (trxData != '') {
//         this.gDetailDS1 = trxData;

//         this.store.dispatch(
//           this.transactionAction.setInputData(
//             'TransactionData',
//             this.gDetailDS1
//           )
//         );
//         ////commentRemoved1);

//         //this.transactionAction.setInputData('TransactionData', this.gDetailDS1)
//         // this.store.dispatch(
//         //   this.transCollateralAction.setInputData('sysSeq', trxSysSeq)
//         // );
//         // this.store.dispatch(
//         //   this.transCollateralAction.setInputData('actionUrl', '/collateral')
//         // );
//         //commentRemoved(
//           this.store.getState().transaction.inputData.TransactionData,
//           'DATA'
//         );

//         this.initializeDataSet();

//         this.getDealExposureGrid();
//         this.dealExposureGridData$.subscribe(data => {
//           this.dealExposureGridData = data;
//         });
//         this.isLoaded = true;
//       }
//     });
//     this.sysParams$.subscribe(
//       (data: { sbcCode: any; avgRate: any; sbc: any }) => {
//         this.sysParamsCode = data.sbcCode; // this is ccyCode
//         this.sysParamsRate = data.avgRate; // this is avgRate
//         this.sysParamsSysSeq = data.sbc; // this ccySysSeq
//       }
//     );
//   }
//   contructAction = action => {
//     return (...args) => {
//       this.store.dispatch(action.apply(null, args));
//     };
//   };
//   setInputData: (key, value) => void = this.contructAction(
//     this.commonActions.setInputData
//   );
//   corrLocalize = key => {
//     // //commentRemoved(key);
//     // //commentRemoved(formatMessage(key, ''));

//     return formatMessage(key, '');
//   };
//   /**
//    * The ngOnDestroy function is one of an Angular component's life-cycle methods.
//    * A lifecycle hook that is called when a directive, pipe, or service is destroyed.
//    * Use for any custom cleanup that needs to occur when the instance is destroyed.
//    * This method destroy DetailDataSet and lookuphost, and unsubcribe the NewRecord,
//    * DetailDataSet,AutoLookupDataSet and LookupResultSet of detail-component
//    */
//   ngOnDestroy() {
//     if (this.detailSubscriber) this.detailSubscriber.unsubscribe();
//     // super.ngOnDestroy();
//   }

//   /**
//    * The ngOnInit function is one of an Angular component's life-cycle methods.
//    * Life cycle methods (or hooks) in Angular components allow you to run a piece of code at
//    * different stages of the life of a component.
//    * The ngOnInit method is called shortly after the component is created.
//    * This method cantains some specific code of Transaction-detail-component like initialize default variables,
//    * lookup components, initialize reactive form dataset or fill detail etc.
//    */
//   ngOnInit() {
//     // super.ngOnInit();

//     /** This array consist of Exposure Grid Amount Fields */
//     this.exposureGridDirectiveValues = ['exposureAmount', 'exposureAmountCv'];

//     this.gActionDS = this.getSelectActions();
//     this.lookupComponents = [
//       new ComponentItem('viewLimitAvailability', ProductLookupComponent, {
//         lookupUrl: '/viewLimitAvailability',
//         targetControls: this.productTargetControls,
//         targetFields: this.productTargetFields
//       }),
//       new ComponentItem('viewMoreDetails', ViewMoreDetailComponent, {
//         lookupUrl: '/viewmoredetails',
//         targetControls: this.viewMoreDetailControls,
//         targetFields: this.viewMoreDetailFields
//       }),

//       // View More Details Link -> Below Beneficiary Party Code
//       new ComponentItem(
//         'beneficiaryViewMoreDetails',
//         ViewMoreBeneficiaryComponent,
//         {
//           lookupUrl: '/beneficiaryViewMoreDetails',
//           targetControls: this.beneViewMoreDetailControls,
//           targetFields: this.beneViewMoreDetailFields
//         }
//       ),

//       // View More Details Link -> Below Applicant Party Code
//       new ComponentItem(
//         'applicantViewMoreDetails',
//         ViewMoreApplicantComponent,
//         {
//           lookupUrl: '/applicantViewMoreDetails',
//           targetControls: this.applViewMoreDetailControls,
//           targetFields: this.applViewMoreDetailFields
//         }
//       ),

//       new ComponentItem('insertCommentWindow', InsertCommentPopupComponent, {
//         commentUrl: '/comment/' + this.gDetailDS1.sysSeq + '/grid',
//         targetControls: this.insertCommentControls,
//         targetFields: this.insertCommentFields
//       }),
//       new ComponentItem('viewCommentWindow', ViewCommentComponent, {
//         commentUrl:
//           '/comment/' + this.store.getState().common.inputData.sysSeq + '/grid',
//         targetControls: this.viewCommentControls,
//         targetFields: this.viewCommentFields
//       })
//     ];

//     this.detailContainerDS = [
//       {
//         id: 'divDetail',
//         label: '1. ' + this.corrLocalize('tabDetail')
//         //actionUrl: this.store.getState().menu.currentUrl
//       },
//       {
//         id: 'divDetail',
//         label: '2. ' + this.corrLocalize('tabCollateral')
//         // actionUrl: '/collateral'
//       },
//       {
//         id: 'divDetail',
//         label: '3. ' + this.corrLocalize('tabSilentGuarantee'),
//         actionUrl: '/guarantor'
//       }
//     ];
//     /** hide privilage start */
//     /** This checks if Detail transaction detail lookup is open than
//      * set hidePrivilagesList=false otherwise it will true means show on detailn screen */
//     if (
//       this.store.getState().common.inputData.TranslookupOpen != undefined &&
//       !this.store.getState().common.inputData.TranslookupOpen
//     ) {
//       this.hidePrivilagesList = this.store.getState().common.inputData.TranslookupOpen;
//       this.setInputData('TranslookupOpen', true);
//     }
//     /** hide privilage end */

//     if (
//       this.store.getState().common.inputData.CurrentRoute ===
//       window.location.pathname
//     ) {
//       this.gDetailDS1 = {};
//       this.initializeDataSet();
//       this.store.dispatch<any>(
//         this.commonActions.setInputData('CurrentRoute', '')
//       );
//       this.ngOnDestroy();
//       return;
//     }
//     this.store.dispatch<any>(
//       this.commonActions.setInputData('CurrentRoute', window.location.pathname)
//     );

//     this.detailSubscriber = this.transactionDetailDS$.subscribe(data => {
//       if (data.trxType) {
//         this.getCollateralAndGuarantorAmount();
//         this.getProductTypeDetails(data);
//         // this.store.dispatch<any>(
//         //   this.transactionAction.setInputData('TransactionData', data)

//         // );
//       }
//     });

//     /** Subscribing to system parameters */

//     /** Subscribing to user data */
//     this.userData$.subscribe(
//       (userData: { siteSysSeq: any; leSysSeq: any; siteName: any }) => {
//         this.loggedInUserSite = userData.siteSysSeq; // Logged in user siteSysSeq
//         this.loggedInUserSiteName = userData.siteName; // Logged in user Legal Entity SysSeq
//         this.loggedInUserLe = userData.leSysSeq; // Logged in user siteName
//       }
//     );

//     this.productCategoryType = this.getProductCategoryType();
//     this.incidentalDeal = this.getIncidentalDeal();
//     this.openEndedTenor = this.getOpenEndedTenor();
//     //  this.getDetail();

//     // const trxSysSeq = this.store.getState().common.inputData.prntTrxSysSeq;

//     // this.dataService.getDetail('/transaction', trxSysSeq).subscribe(trxData => {
//     //   if (trxData != undefined || trxData != null) {
//     //     this.gDetailDS1 = trxData.corrdata;
//     //     this.store.dispatch(
//     //       this.transactionAction.setInputData(
//     //         'TransactionData',
//     //         this.gDetailDS1
//     //       )
//     //     );
//     //     //this.transactionAction.setInputData('TransactionData', this.gDetailDS1)
//     //     // this.store.dispatch(
//     //     //   this.transCollateralAction.setInputData('sysSeq', trxSysSeq)
//     //     // );
//     //     // this.store.dispatch(
//     //     //   this.transCollateralAction.setInputData('actionUrl', '/collateral')
//     //     // );
//     //     //commentRemoved(
//     //       this.store.getState().transaction.inputData.TransactionData,
//     //       'DATA'
//     //     );
//     //     ////commentRemoved1);

//     //     this.initializeDataSet();
//     //     this.getDealExposureGrid();
//     //     this.isLoaded = true;
//     //   }
//     // });

//     this.bussinessValidationSubmit = false;
//     this.forViewMoreChange();
//   }

//   getCollateralAndGuarantorAmount() {
//     if (
//       this.gDetailDS1.sysSeq !== '' &&
//       this.gDetailDS1 !== undefined &&
//       this.gDetailDS1.sysSeq !== undefined
//     )
//       this.dataService
//         .getCollateralAndGuarantorAmount('/transaction', this.gDetailDS1.sysSeq)
//         .subscribe(data => {
//           this.Coll_Guar_Amount = data.data;
//           this.store.dispatch<any>(
//             this.commonActions.setInputData(
//               'CollateralGurantourAmountSum',
//               data.data
//             )
//           );
//         });
//   }
//   getSelectActions() {
//     // let stsFlag = false;
//     // ////commentRemoved
//     const actionList = [
//       // { prvValue : 0, action: '' },
//       { prvValue: -9997, action: 'Comment' },
//       { prvValue: -9996, action: 'View Limit Availability' }
//     ];
//     return actionList;
//   }
//   getStatus = () => {
//     let currentStatus = this.gDetailForm1.controls['status'].value;

//     if (40 > 30) {
//       // 10
//       this.toggleClass = true; // on true, form-control-plaintext class applies, also the control becomes readonly
//       this.hideOrShowLookupButton = false;
//     } else {
//       this.toggleClass = false; // on false, form-control class applies
//       this.hideOrShowLookupButton = true;
//     }
//   };

//   forViewMoreChange = () => {
//     this.viewMoreInputChange$.subscribe(
//       (data: { isViewMoreChange: boolean }) => {
//         if (data.isViewMoreChange === true) this.isFalse = false;
//         if (data.isViewMoreChange === false && !this.isFalse) {
//           this.isFalse = true;
//           this.setCpViewMoreData();
//         }
//       }
//     );
//   };

//   /**
//    * Get Exposure Grid Here
//    */
//   getDealExposureGrid = () => {
//     this.store.dispatch<any>(
//       this.transactionAction.getDealExposureGrid(
//         OperationCommonEnums.TRANSACTION,
//         this.gDetailDS1.sysSeq
//       )
//     );
//   };

//   /**
//    * @summary In initializeDataSet() method user can create detail form using FormBuilder and construct a new FormGroup
//    * instance. gDetailForm1  is a gernalized dataForm of Applicant object detail component. The FormBuilder provides
//    * syntactic sugar that shortens creating instances of a FormControl, FormGroup, or FormArray. It reduces the
//    * amount of boilerplate needed to build complex forms
//    */
//   initializeDataSet = () => {
//     this.gDetailForm1 = this.formBuilder1.group({
//       /* General accordion fields start here */
//       // System Ref. No.
//       transSysSeq: [this.gDetailDS1.sysSeq || ''], // 1

//       // Status
//       status: [this.gDetailDS1.status || ''], // 2
//       statusDescr: [this.gDetailDS1.statusDescr || ''], // 3

//       // Secondary Status
//       secStatus: [this.gDetailDS1.secStatus || ''], // 4
//       secStatusDescr: [this.gDetailDS1.secStatusDescr || ''], // 5

//       // Contract Ref. No.
//       contrRefNo: [this.gDetailDS1.contrRefNo || '', Validators.required], // 6

//       versionNo: [this.gDetailDS1.versionNo || ''],

//       // Reservation Required(checkbox)
//       isReservationReq: [this.gDetailDS1.isReservationReq || 0], // 7

//       // TFS / LC Ref. No.
//       tfsRefNo: [this.gDetailDS1.tfsRefNo || '', Validators.required], // 8
//       /* General accordion fields end here */

//       /* Basic info accordion fields start here */
//       enteredBySysSeq: [
//         this.gDetailDS1.enteredBySysSeq || this.loggedInUserSite
//       ],
//       // Entered By Branch */
//       enteredByCode: [this.loggedInUserSiteName], // 9

//       // Other Ext. Ref. No.
//       othRefNo: [this.gDetailDS1.othRefNo || ''], // 10

//       // Tenor Period
//       deffPyDays: [this.gDetailDS1.deffPyDays || 0], // 11

//       // Documentation Days
//       docDays: [this.gDetailDS1.docDays || 0], // 12

//       // Site Lookup
//       branchSysSeq: [this.gDetailDS1.branchSysSeq || ''], // 13
//       branchCode: [this.gDetailDS1.branchCode || '', Validators.required], // 14
//       branchName: [this.gDetailDS1.branchName || ''], // 15

//       // Counter Party Lookup
//       cpSysSeq: [this.gDetailDS1.cpSysSeq || ''], // 16
//       cpCode: [this.gDetailDS1.cpCode || '', Validators.required], // 17
//       cpName: [this.gDetailDS1.cpName || ''], // 18
//       cityName: [this.gDetailDS1.cityName || ''],

//       // Referer Required(checkbox)
//       isRefrReq: [this.gDetailDS1.isRefrReq || 0], // 19

//       // Counter Party Branch Name
//       cpBranchName: [this.gDetailDS1.cpBranchName || ''], // 20

//       // Product Lookup
//       prodSysSeq: [this.gDetailDS1.prodSysSeq || ''], // 21
//       prodCode: [this.gDetailDS1.prodCode || '', Validators.required], // 22
//       prodName: [this.gDetailDS1.prodName || ''], // 23

//       // These fields are coming from product lookup
//       lgdSysSeq: [this.gDetailDS1.lgdSysSeq || ''], // LGD SysSeq, this is hidden, 24
//       lgdName: [this.gDetailDS1.lgdName || ''], // LGD Name, 25

//       /** Select Boxes Start */
//       // Product Category
//       isFunded: [this.gDetailDS1.isFunded || 1], // binded to this method: getProductCategoryType(), 26

//       // Incidental Deal
//       incdntDlIndctr: [this.gDetailDS1.incdntDlIndctr || 1], // binded to this method: getIncidentalDeal(), 27

//       // Open Ended Tenor
//       isOpenEnd: [this.gDetailDS1.isOpenEnd || 1], // binded to this method: getOpenEndedTenor(), 28
//       /** Select Boxes End */

//       // Goods Lookup
//       gdsSysSeq: [this.gDetailDS1.gdsSysSeq || ''], // 29
//       gdsCode: [this.gDetailDS1.gdsCode || '', Validators.required], // 30
//       gdsName: [this.gDetailDS1.gdsName || ''], // 31

//       // Applicant Lookup
//       applSysSeq: [this.gDetailDS1.applSysSeq || ''], // 32
//       applCode: [this.gDetailDS1.applCode || '', Validators.required], // 33
//       applName: [this.gDetailDS1.applName || ''], // 34

//       // Beneficiary Lookup
//       beneSysSeq: [this.gDetailDS1.beneSysSeq || ''], // 35
//       beneCode: [this.gDetailDS1.beneCode || '', Validators.required], // 36
//       beneName: [this.gDetailDS1.beneName || ''], // 37

//       // Original Exposure Date, System Date
//       origStDate: [
//         (this.gDetailDS1.origStDate = this.datePipe.transform(
//           this.gDetailDS1.stDate,
//           'yyyy-MM-dd'
//         ))
//       ], // 38

//       // Exposure Date
//       stDate: [
//         (this.gDetailDS1.stDate =
//           this.datePipe.transform(this.gDetailDS1.stDate, 'yyyy-MM-dd') ||
//           this.datePipe.transform(
//             this.originalExposureDate.getFullYear() +
//               '-' +
//               (this.originalExposureDate.getMonth() + 1) +
//               '-' +
//               this.originalExposureDate.getDate(),
//             'yyyy-MM-dd'
//           ))
//       ], // 39

//       // LC Expiry Date
//       expDate: [
//         (this.gDetailDS1.expDate = this.datePipe.transform(
//           this.gDetailDS1.expDate,
//           'yyyy-MM-dd'
//         )),
//         Validators.required
//       ], // 40

//       // Latest Shipment Date
//       lastShipDate: [
//         (this.gDetailDS1.lastShipDate = this.datePipe.transform(
//           this.gDetailDS1.lastShipDate,
//           'yyyy-MM-dd'
//         )),
//         Validators.required
//       ], // 41

//       // Maturity Date
//       matDate: [
//         (this.gDetailDS1.matDate = this.datePipe.transform(
//           this.gDetailDS1.matDate,
//           'yyyy-MM-dd'
//         )),
//         Validators.required
//       ], // 42
//       /* Basic info accordion fields end here */

//       /* Amounts & Exposure accordion fields start here */
//       // Currency Lookup
//       ccySysSeq: [this.gDetailDS1.ccySysSeq || this.sysParamsSysSeq], // 43
//       // ccyCode, non-usable 44
//       ccyCode: [this.gDetailDS1.ccyName || this.sysParamsCode || ''], // 45
//       ccyRate: [this.gDetailDS1.ccyRate || this.sysParamsRate || ''], // 46

//       // Tolerance Percentage +
//       postvTlrnce: [this.gDetailDS1.postvTlrnce || 0], // 47
//       // Tolerance Percentage -
//       negtvTlrnce: [this.gDetailDS1.negtvTlrnce || 0], // 48
//       /* Amounts & Exposure accordion fields end here */

//       /* Other Information accordion fields start here */
//       // Client Type Lookup
//       cttypeSysSeq: [this.gDetailDS1.cttypeSysSeq || ''], // 49
//       cttypeCode: [this.gDetailDS1.cttypeCode || '', Validators.required], // 50
//       ctTypeName: [this.gDetailDS1.ctTypeName || ''], // 51

//       // Sector Lookup
//       sctrSysSeq: [this.gDetailDS1.sctrSysSeq || ''], // 52
//       sctrCode: [this.gDetailDS1.sctrCode || '', Validators.required], // 53
//       sctrName: [this.gDetailDS1.sctrName || ''], // 54

//       // Advising Bank Lookup or 2nd Counter Party Lookup
//       advCbSysSeq: [this.gDetailDS1.advCbSysSeq || ''], // 55
//       advCbCode: [this.gDetailDS1.advCbCode || ''], // 56
//       advCbName: [this.gDetailDS1.advCbName || ''], // 57

//       // Industry Lookup
//       indSysSeq: [this.gDetailDS1.indSysSeq || ''], // 58
//       indCode: [this.gDetailDS1.indCode || ''], // 59
//       indName: [this.gDetailDS1.indName || ''], // 60

//       beneHoCtryName: [this.gDetailDS1.beneHoCtryName || null],

//       // Shipment From Country Lookup
//       shipFromCtrySysSeq: [this.gDetailDS1.shipFromCtrySysSeq || ''], // 61
//       shipFromCtryCode: [this.gDetailDS1.shipFromCtryCode || ''], // 62
//       shipFromCtryName: [this.gDetailDS1.shipFromCtryName || ''], // 63

//       // Shipment To Country Lookup
//       shipToCtrySysSeq: [this.gDetailDS1.shipToCtrySysSeq || ''], // 64
//       shipToCtryCode: [this.gDetailDS1.shipToCtryCode || ''], // 65
//       shipToCtryName: [this.gDetailDS1.shipToCtryName || ''], // 66

//       // Shipment Via Country Lookup
//       shipViaCtrySysSeq: [this.gDetailDS1.shipViaCtrySysSeq || ''], // 67
//       shipViaCtryCode: [this.gDetailDS1.shipViaCtryCode || ''], // 68
//       shipViaCtryName: [this.gDetailDS1.shipViaCtryName || ''], // 69

//       // Shipment Final Destination Country Lookup
//       shipFinlDestCtrySysSeq: [this.gDetailDS1.shipFinlDestCtrySysSeq || ''], // 70
//       shipFinlDestCtryCode: [this.gDetailDS1.shipFinlDestCtryCode || ''], // 71
//       shipFinlDestCtryName: [this.gDetailDS1.shipFinlDestCtryName || ''], // 72

//       // Shipment Detail Comments
//       shipComments: [
//         this.gDetailDS1.shipComments || '',
//         Validators.maxLength(1000)
//       ], // 73
//       /* Other Information accordion fields end here */

//       /* Amounts & their CounterValue fields */
//       // Trans. CCY & Amount CounterValue
//       amount: [this.gDetailDS1.amount || '', Validators.required], // 74
//       amountCv: [this.gDetailDS1.amountCv || ''], // 75

//       // Maximum Trans. Amount
//       maxTrxAmount: [this.gDetailDS1.maxTrxAmount || ''], // 76
//       maxTrxAmountCv: [this.gDetailDS1.maxTrxAmountCv || ''], // 77

//       // Transaction Balance Amount
//       balAmount: [this.gDetailDS1.balAmount || ''], // 78
//       balAmountCv: [this.gDetailDS1.balAmountCv || ''], // 79
//       /* Amounts & their CounterValue fields */

//       /* Hidden Fields start here */
//       // By Default these fields are false.
//       isCreditDeal: [this.gDetailDS1.isCreditDeal || 0], // 80

//       isDetached: [this.gDetailDS1.isDetached || 0], // 81

//       isInterfaceDeal: [this.gDetailDS1.isInterfaceDeal || 0], // 82

//       isApprStp: [this.gDetailDS1.isApprStp || 0], // 83

//       isCntrGuarDeal: [this.gDetailDS1.isCntrGuarDeal || 0], // 84

//       cpIsLclRisk: [this.gDetailDS1.cpIsLclRisk || 0], // 85

//       custIsLclRisk: [this.gDetailDS1.custIsLclRisk || 0], // 86

//       dcrIsLclRisk: [this.gDetailDS1.dcrIsLclRisk || 0], // 87

//       icrIsLclRisk: [this.gDetailDS1.icrIsLclRisk || 0], // 88

//       icr2IsLclRisk: [this.gDetailDS1.icr2IsLclRisk || 0], // 89

//       pcpIsLclRisk: [this.gDetailDS1.pcpIsLclRisk || 0], // 90
//       // By Default these fields are false.

//       cuSysSeq: [this.gDetailDS1.cuSysSeq || ''], // 91

//       custSysSeq: [this.gDetailDS1.custSysSeq || ''], // 92

//       pcpSysSeq: [this.gDetailDS1.pcpSysSeq || ''], // 93

//       dcrSysSeq: [this.gDetailDS1.dcrSysSeq || ''], // 94

//       icrSysSeq: [this.gDetailDS1.icrSysSeq || ''], // 95

//       icr2SysSeq: [this.gDetailDS1.icr2SysSeq || ''], // 96

//       cpCbtierSysSeq: [this.gDetailDS1.cpCbtierSysSeq || ''], // 97

//       custCbtierSysSeq: [this.gDetailDS1.custCbtierSysSeq || ''], // 98

//       dcrCbtierSysSeq: [this.gDetailDS1.dcrCbtierSysSeq || ''], // 99

//       icrCbtierSysSeq: [this.gDetailDS1.icrCbtierSysSeq || ''], // 100

//       icr2CbtierSysSeq: [this.gDetailDS1.icr2CbtierSysSeq || ''], // 101

//       pcpCbtierSysSeq: [this.gDetailDS1.pcpCbtierSysSeq || ''], // 102

//       cpCustGrpSysSeq: [this.gDetailDS1.cpCustGrpSysSeq || ''], // 103

//       custCustGrpSysSeq: [this.gDetailDS1.custCustGrpSysSeq || ''], // 104

//       dcrCustGrpSysSeq: [this.gDetailDS1.dcrCustGrpSysSeq || ''], // 105

//       icrCustGrpSysSeq: [this.gDetailDS1.icrCustGrpSysSeq || ''], // 106

//       icr2CustGrpSysSeq: [this.gDetailDS1.icr2CustGrpSysSeq || ''], // 107

//       pcpCustGrpSysSeq: [this.gDetailDS1.pcpCustGrpSysSeq || ''], // 108

//       trxType: [this.gDetailDS1.trxType || 'T'], // 109

//       // Legal Entity SysSeq
//       leSysSeq: [this.gDetailDS1.leSysSeq || this.loggedInUserLe || ''], // 110

//       // newly added fields
//       tolAmount: [this.gDetailDS1.tolAmount || ''],
//       tolAmountCv: [this.gDetailDS1.tolAmountCv || ''],

//       cumCollateralAmt: [this.gDetailDS1.cumCollateralAmt || ''],
//       cumCollateralAmtCV: [this.gDetailDS1.cumCollateralAmtCV || ''],

//       cumGuarantorAmt: [this.gDetailDS1.cumGuarantorAmt || ''],
//       cumGuarantorAmtCV: [this.gDetailDS1.cumGuarantorAmtCV || ''],
//       /** Income Summary Accordion Fields Start */
//       feeAmt: [this.gDetailDS1.feeAmt || ''],
//       // cv
//       feeAmtCntrval: [this.gDetailDS1.feeAmtCntrval || ''],
//       anulizeFeeBpa: [this.gDetailDS1.anulizeFeeBpa || ''],
//       anulizeFee: [this.gDetailDS1.anulizeFee || ''],
//       // cv
//       anulizeFeeCntrval: [this.gDetailDS1.anulizeFeeCntrval || ''],
//       totalGrosMrgn: [this.gDetailDS1.totalGrosMrgn || ''],
//       // cv
//       totalGrosMrgnCntrval: [this.gDetailDS1.totalGrosMrgnCntrval || ''],
//       totalNetMrgn: [this.gDetailDS1.totalNetMrgn || ''],
//       // cv
//       totalNetMrgnCntrval: [this.gDetailDS1.totalNetMrgnCntrval || '']
//       /** Income Summary Accordion Fields End */
//       /* Hidden Fields end here */
//     });

//     this.commonActions.setInputData('InsComtType', 'T');
//     this.getStatus();
//   };

//   /**
//    * @summary This method gets the Guarantor amount and Collateral amount and checks
//    * them from transaction total amount.
//    *
//    * if they exceed transaction amount then form won't update.
//    * else good to go!
//    */
//   checkGuarantorAmountAndCollateralAmount = (): boolean => {
//     const amounts = this.store.getState().common.inputData
//       .CollateralGurantourAmountSum;
//     if (
//       amounts >
//       this.currencyDirectiveFunctions.convertToSimpleValue(
//         this.gDetailForm1.controls['balAmount'].value
//       )
//     ) {
//       // We need to remove this alert() and show a proper error message?
//       alert('Transaction Amount CANNOT be < Collateral & Guarantor Amount.');
//       return false;
//     }
//     return true;
//   };

//   Down(index?) {
//     if (index !== undefined) {
//       this.selectedIndex = index;
//       return;
//     }
//     this.selectedIndex += 1;
//   }

//   Up(index?) {
//     if (index) {
//       this.selectedIndex = index;
//       return;
//     }
//     this.selectedIndex -= 1;
//   }

//   /**
//    * Checks for isMadtryDealTenorPeriod is 1 or 0
//    * if 1 then tenor period is mandatory to be > 0
//    * else its not mandatory to be > 0
//    */
//   getProductTypeDetails = data => {
//     if (this.gDetailForm1) {
//     } else {
//       return;
//     }
//     let prodSys = data.prodSysSeq;
//     if (prodSys !== undefined && prodSys !== null && prodSys !== '') {
//       this.dataService.getDetail('/product', prodSys).subscribe(productData => {
//         this.store.dispatch(
//           this.commonActions.setInputData(
//             'isGuarExpiryDate',
//             productData.corrdata.isSilentGuaranteeExpDate
//           )
//         );
//         let productTypeSysSeq = productData.corrdata.productTypeSysSeq;
//         if (
//           (productTypeSysSeq === undefined &&
//             productTypeSysSeq === 0 &&
//             productTypeSysSeq) ||
//           ''
//         ) {
//           return;
//         } else {
//           this.dataService
//             .getDetail('/producttype', productTypeSysSeq)
//             .subscribe(producttypeData => {
//               this.isMandatoryDealTenorPeriod =
//                 producttypeData.corrdata.isMadtryDealTenorPeriod;
//             });
//           this.errorForTenor = {
//             isError: true,
//             message: 'Tenor Period must be > 0'
//           };
//         }
//       });
//     }
//   };

//   setCpViewMoreData = () => {
//     let cpSysSeq, branchSysSeq;

//     cpSysSeq = this.gDetailForm1.controls['cpSysSeq'].value;
//     branchSysSeq = this.gDetailForm1.controls['branchSysSeq'].value;

//     if (cpSysSeq === '' || cpSysSeq === 0) {
//       return;
//     }
//     if (branchSysSeq === '' || branchSysSeq === 0) {
//       return;
//     }

//     this.store.dispatch<any>(
//       this.transactionAction.setCpViewMoreData(
//         '/transaction/cpviewmore',
//         branchSysSeq,
//         cpSysSeq
//       )
//     );
//     this.cpViewMoreData$.subscribe(data => {
//       this.cpViewMoreData = data.corrdata;
//       this.setTogDetailDS1();
//     });
//   };

//   setTogDetailDS1 = () => {
//     for (const key in this.cpViewMoreData) {
//       if (this.cpViewMoreData.hasOwnProperty(key)) {
//         const element = this.cpViewMoreData[key];
//         if (element !== '' && element !== null && element !== 0) {
//           this.gDetailDS1[key] = element;
//         }
//       }
//     }
//   };

//   getCpDetail = () => {
//     this.store.dispatch(this.commonActions.setInputData('dealType', 'T'));
//     this.store.dispatch<any>(
//       this.transactionAction.setCpAndBranchId(
//         this.gDetailForm1.controls['branchSysSeq'].value,
//         this.gDetailForm1.controls['cpSysSeq'].value
//       )
//     );
//   };

//   /**
//    * This method sets the sysSeq of beneficiary in InputData
//    * Key is = beneficiarySysSeq
//    * Value is = beneficiary sysSeq
//    * For more info check -> view-more-beneficiary.component.ts
//    */
//   getBeneDetail = () => {
//     ////commentRemoved>>In getbeneDetail');
//     this.store.dispatch<any>(
//       this.commonActions.setInputData(
//         'beneficiarySysSeq',
//         this.gDetailDS1.beneSysSeq
//       )
//     );
//   };

//   hideOrShowViewMoreButtonMethod = (formControlNameValue: string) => {
//     // ////commentRemoved
//     if (formControlNameValue === 'cpName') {
//       this.hideOrShowViewMoreButtonForCounterParty = true;
//     }
//     if (formControlNameValue === 'applName') {
//       this.hideOrShowViewMoreButtonForApplicant = true;
//     }
//     if (formControlNameValue === 'beneName') {
//       this.hideOrShowViewMoreButtonForBeneficiary = true;
//     }
//   };

//   /**
//    * This method sets the sysSeq of applicant in InputData
//    * Key is = applicantSysSeq
//    * Value is = applicant sysSeq
//    * For more info check -> view-more-applicant.component.ts
//    */
//   getApplicantDetail = () => {
//     this.store.dispatch<any>(
//       this.commonActions.setInputData(
//         'applicantSysSeq',
//         this.gDetailDS1.applSysSeq
//       )
//     );
//   };

//   viewMoreDataMapTogDetailDS1() {
//     this.setCpViewMoreData();
//   }

//   /**
//    * onSubmit function that is executed After form submit event is occured.
//    * check if the data is valid and perfomes desired event
//    * @param {e}
//    */
//   onSubmit() {
//     switch (this.gActionSelected) {
//       case TaskConstant.COMMENT: //ISKO CORRLOCALIZE SY KRNA HAI .. TODO:
//         this.store.dispatch(
//           this.commonActions.setInputData('InsComtType', 'T')
//         );
//         this.viewCommentShowLookup('viewCommentWindow');
//         break;

//       case TaskConstant.VIEW_LIMIT_AVAILABILITY: //ISKO CORRLOCALIZE SY KRNA HAI .. TODO:
//         this.viewLimitAvailabilityShowLookup('lacLookup');
//         break;
//       default:
//     }
//   }
//   counterValueCalc = (controlName: string) => {
//     if (controlName.includes('Tlrnce')) {
//       controlName = 'amount';
//     }

//     if (
//       this.gDetailForm1.controls['ccyRate'].value === null ||
//       undefined ||
//       0
//     ) {
//       const ccySysSeq = this.gDetailForm1.controls['ccySysSeq'].value;

//       this.dataService.getDetail('/currency', ccySysSeq).subscribe(data => {
//         this.gDetailForm1.controls['ccyRate'].setValue(data.avgRate);
//       });

//       this.gDetailForm1.controls[controlName + 'Cv'].setValue(
//         this.currencyDirectiveFunctions.convertToSimpleValue(
//           this.gDetailForm1.controls[controlName].value
//         ) /
//           this.currencyDirectiveFunctions.convertToSimpleValue(
//             this.gDetailForm1.controls['ccyRate'].value
//           )
//       );
//     } else {
//       this.gDetailForm1.controls[controlName + 'Cv'].setValue(
//         this.currencyDirectiveFunctions.convertToSimpleValue(
//           this.gDetailForm1.controls[controlName].value
//         ) /
//           this.currencyDirectiveFunctions.convertToSimpleValue(
//             this.gDetailForm1.controls['ccyRate'].value
//           )
//       );
//     }

//     let amnt: number = parseFloat(
//       this.currencyDirectiveFunctions.convertToSimpleValue(
//         this.gDetailForm1.controls[controlName].value
//       )
//     );
//     const percentAmount = amnt / 100;

//     if (
//       this.gDetailForm1.controls['negtvTlrnce'].value === 0 ||
//       this.gDetailForm1.controls['negtvTlrnce'].value === null
//     ) {
//       amnt =
//         amnt + percentAmount * this.gDetailForm1.controls['postvTlrnce'].value;
//     }

//     this.gDetailForm1.controls['maxTrxAmount'].setValue(amnt ? amnt : 0); // To Avoid NaN
//     this.gDetailForm1.controls['balAmount'].setValue(amnt ? amnt : 0); // To Avoid NaN

//     this.gDetailForm1.controls['tolAmount'].setValue(
//       this.currencyDirectiveFunctions.convertToSimpleValue(
//         this.gDetailForm1.controls['maxTrxAmount'].value
//       ) -
//         this.currencyDirectiveFunctions.convertToSimpleValue(
//           this.gDetailForm1.controls['amount'].value
//         )
//     );
//     this.gDetailForm1.controls['tolAmountCv'].setValue(
//       this.currencyDirectiveFunctions.convertToSimpleValue(
//         this.gDetailForm1.controls['maxTrxAmount'].value
//       ) -
//         this.currencyDirectiveFunctions.convertToSimpleValue(
//           this.gDetailForm1.controls['amount'].value
//         )
//     );

//     this.gDetailForm1.controls['maxTrxAmountCv'].setValue(
//       this.currencyDirectiveFunctions.convertToSimpleValue(
//         this.gDetailForm1.controls['maxTrxAmount'].value
//       ) /
//         this.currencyDirectiveFunctions.convertToSimpleValue(
//           this.gDetailForm1.controls['ccyRate'].value
//         )
//     );
//     this.gDetailForm1.controls['balAmountCv'].setValue(
//       this.currencyDirectiveFunctions.convertToSimpleValue(
//         this.gDetailForm1.controls['balAmount'].value
//       ) /
//         this.currencyDirectiveFunctions.convertToSimpleValue(
//           this.gDetailForm1.controls['ccyRate'].value
//         )
//     );
//   };

//   /** This method if value is *2(Yes)* disables these
//    * *LC Expiry,
//    * Tenor Period,
//    * Documentation Days,
//    * Maturity Date* controls.
//    * And if value is *1(No)*
//    * enables them.
//    **/
//   disableOrEnableControlsAccToOpenEndedTenor = () => {
//     const openEndedTenor: number = this.gDetailForm1.controls['isOpenEnd']
//       .value;
//     // 2 is Yes
//     if (openEndedTenor === 2) {
//       if (document.getElementById('lcExpiryDate'))
//         document
//           .getElementById('lcExpiryDate')
//           .setAttribute('disabled', 'true');
//       if (document.getElementById('tenorPeriod'))
//         document.getElementById('tenorPeriod').setAttribute('disabled', 'true');
//       if (document.getElementById('documentationDays'))
//         document
//           .getElementById('documentationDays')
//           .setAttribute('disabled', 'true');
//       if (document.getElementById('matDate'))
//         document.getElementById('matDate').setAttribute('disabled', 'true');
//     }
//     // 1 is No
//     if (openEndedTenor === 1) {
//       if (document.getElementById('lcExpiryDate'))
//         document.getElementById('lcExpiryDate').removeAttribute('disabled');
//       if (document.getElementById('tenorPeriod'))
//         document.getElementById('tenorPeriod').removeAttribute('disabled');
//       if (document.getElementById('documentationDays'))
//         document
//           .getElementById('documentationDays')
//           .removeAttribute('disabled');
//       if (document.getElementById('matDate'))
//         document.getElementById('matDate').removeAttribute('disabled');
//     }
//   };

//   /** This method checks *LC Expiry Date & Latest Shipment Date* and Matches with *Maturity Date* */
//   comparisonOfDates = () => {
//     const matDate = new Date(this.gDetailForm1.controls['matDate'].value);
//     const lcExpiryDate = new Date(this.gDetailForm1.controls['expDate'].value);
//     const latestShipmentDate = new Date(
//       this.gDetailForm1.controls['lastShipDate'].value
//     );

//     this.error = { isError: false, message: '' };

//     // Maturity Date should be Equal To (OR) Greater than LC Expiry & Latest Shipment Date
//     if (matDate >= lcExpiryDate && matDate >= latestShipmentDate) {
//       this.error = {
//         isError: false,
//         message: `Valid: Maturity Date is higher than LC Expiry & Latest Shipment Date`
//       };
//       return;
//     } else {
//       this.error = {
//         isError: true,
//         message: `Invalid: Maturity Date can't be less than LC Expiry & Latest Shipment Date. It CAN be Equal to both dates`
//       };
//       return;
//     }
//   };

//   /**
//    * @param pStDate Date passed from the HTML form control.
//    * @param pExpDate Date passed from the HTML form control.
//    *
//    * @summary This method displays the message if the validation fails.
//    * @summary LC Expiry Date CANNOT be < the Exposure Date. Please update the LC Expiry Date value.
//    */
//   validateLcExpiryDate_ExposureDate = (pStDate, pExpDate) => {
//     const firstDate = this.gDetailForm1.controls[pStDate].value;
//     const secondDate = this.gDetailForm1.controls[pExpDate].value;

//     if (
//       (this.bussinessValidationSubmit = this.dealCommon.checkDateLessThanCheck(
//         firstDate,
//         secondDate
//       ))
//     ) {
//       this.dealCommon.ErrorForLcExpiryCheckByExposure = {
//         isError: true,
//         message: this.corrLocalize(
//           'lcExpiryDateCannotbeLesstheExposureDatePleaseUpdateTheLcExpiryDatevalue'
//         )
//       };
//     }
//   };

//   /**
//    * @param pStDate Date passed from the HTML form control.
//    * @param pLastShipDate Date passed from the HTML form control.
//    *
//    * @summary This method displays the message if the validation fails.
//    * @summary Latest Shipment Date CANNOT be < the Original Exposure Date. Please update the Latest Shipment Date value.
//    */
//   validateLatestShipDate_ExposureDate = (pStDate, pLastShipDate) => {
//     const firstDate = this.gDetailForm1.controls[pStDate].value;
//     const secondDate = this.gDetailForm1.controls[pLastShipDate].value;

//     if (
//       (this.bussinessValidationSubmit = this.dealCommon.checkDateLessThanCheck(
//         firstDate,
//         secondDate
//       ))
//     ) {
//       this.dealCommon.ErrorForLatestShipmentCheckByExposure = {
//         isError: true,
//         message: this.corrLocalize(
//           'latestShipmentDateCannotbeLesstheOriginalExposureDatePleaseUpdateTheLatestShipmentDatevalue'
//         )
//       };
//     }
//   };

//   /**
//    * @param pLastShipDate Date passed from the HTML form control.
//    * @param pLcExpiryDate Date passed from the HTML form control.
//    *
//    * @summary This method displays the message if the validation fails.
//    * @summary Latest Shipment Date CANNOT be > the LC Expiry Date. Please update the Latest Shipment Date value.
//    */
//   validateLatestShipDate_LcExpiry = (pLastShipDate, pLcExpiryDate) => {
//     const firstDate = this.gDetailForm1.controls[pLastShipDate].value;
//     const secondDate = this.gDetailForm1.controls[pLcExpiryDate].value;

//     if (
//       (this.bussinessValidationSubmit = this.dealCommon.checkDateGreaterThanCheck(
//         firstDate,
//         secondDate
//       ))
//     ) {
//       this.dealCommon.ErrorForLatestShipmentCheckByLcExpiry = {
//         isError: true,
//         message: this.corrLocalize(
//           'latestShipmentDateCannotbeGreatertheLcExpiryDatePleaseUpdateTheLatestShipmentDatevalue'
//         )
//       };
//     }
//   };

//   /**
//    * @param pMatDate Date passed from the HTML form control.
//    *
//    * @summary This method displays the message if the validation fails.
//    * @summary Maturity Date CANNOT be < Current Business Date. Please update the Maturity Date value.
//    */
//   validateMaturityDate_CurrentBusinessDate = pMatDate => {
//     let getDateFormat = new Date();
//     let CurrentBusinessDate = new Date(
//       this.datePipe.transform(
//         getDateFormat.getFullYear() +
//           '-' +
//           (getDateFormat.getMonth() + 1) +
//           '-' +
//           getDateFormat.getDate(),
//         'yyyy-MM-dd'
//       )
//     );

//     const matDate = this.gDetailForm1.controls[pMatDate].value;
//     if (
//       (this.bussinessValidationSubmit = this.dealCommon.checkDateLessThanBusinessDate(
//         new Date(matDate),
//         CurrentBusinessDate
//       ))
//     ) {
//       this.dealCommon.ErrorForMaturityDateCheckByCurrentBusinessDate = {
//         isError: true,
//         message: this.corrLocalize(
//           'maturityDateCannotbeLessCurrentBusinessDatePleaseUpdatetheMaturityDatevalue'
//         )
//       };
//     }
//   };

//   /** This method updates Maturity Date w.r.t Tenor Period */
//   updateMaturityOrLcExpiry = (controlName: any) => {
//     let deffPyDays: number = this.gDetailForm1.controls['deffPyDays'].value;
//     let docDays: number = this.gDetailForm1.controls['docDays'].value;
//     let sum: number = deffPyDays + docDays;
//     let matDate: Date = new Date(this.gDetailForm1.controls['matDate'].value);
//     let expDate: Date = new Date(this.gDetailForm1.controls['expDate'].value);

//     if (this.gDetailForm1.controls['expDate'].value === null) return;

//     if (controlName.includes('Date')) {
//       if (controlName.includes('mat')) {
//         let d = new Date(matDate.valueOf() - sum * 24 * 60 * 60 * 1000);
//         // This block of code updates the lcExpiry date too.
//         // this.gDetailForm1 .controls['expDate'].setValue(
//         //   this.datePipe.transform(d, 'yyyy-MM-dd')
//         // );
//         this.gDetailForm1.controls['deffPyDays'].setValue(
//           (matDate.valueOf() -
//             expDate.valueOf() -
//             docDays * 24 * 60 * 60 * 1000) /
//             (24 * 60 * 60 * 1000)
//         );
//       } else {
//         // let d = new Date(expDate.valueOf() + sum * 24 * 60 * 60 * 1000);
//         // this.gDetailForm1 .controls['matDate'].setValue(
//         //   this.datePipe.transform(d, 'yyyy-MM-dd')
//         // );
//       }
//     } else {
//       if (controlName.includes('docDays')) {
//         let oldVal =
//           matDate.valueOf() -
//           expDate.valueOf() -
//           deffPyDays * 24 * 60 * 60 * 1000;
//         let oldValProper = oldVal / (24 * 60 * 60 * 1000);
//         sum = docDays - oldValProper;
//       } else {
//         let oldVal =
//           matDate.valueOf() - expDate.valueOf() - docDays * 24 * 60 * 60 * 1000;
//         let oldValProper = oldVal / (24 * 60 * 60 * 1000);
//         sum = deffPyDays - oldValProper;
//       }

//       if (matDate.valueOf() - new Date().valueOf() <= -1573125792985) return;
//       expDate = new Date(expDate.valueOf() + sum * 24 * 60 * 60 * 1000);

//       // This block of code updates the lcExpiry date too.
//       // this.gDetailForm1 .controls['expDate'].setValue(
//       //   this.datePipe.transform(expDate, 'yyyy-MM-dd')
//       // );

//       expDate = new Date(this.gDetailForm1.controls['expDate'].value);

//       let d = new Date(
//         expDate.valueOf() + (docDays + deffPyDays) * 24 * 60 * 60 * 1000
//       );

//       this.gDetailForm1.controls['matDate'].setValue(
//         this.datePipe.transform(d, 'yyyy-MM-dd')
//       );
//     }

//     this.comparisonOfDates();
//   };

//   /** This method updates *Original Exposure Date* with respect to *Exposure Date */
//   updateOriginalExposureDate = () => {
//     // Storing the value in stDate of newly selected date
//     const stDate = this.gDetailForm1.controls['stDate'].value; // Exposure Date
//     // Setting the value of control name = origStDate with newly selected date
//     this.gDetailForm1.controls['origStDate'].setValue(stDate);
//   };

//   /** This method removes asterick from below fields
//      > TFS / LC Ref. No.,
//      > Product Category,
//      > Incidental Deal,
//      > LGD,
//      > Goods / Commodity Code,
//      > Sector / Desk Code,
//      > Applicant Code,
//      > Maturity Date
//    */
//   makeMandatoryOrNonMandatory = (event: any) => {
//     if (event.value === true) {
//       this.hideAsterick = true;
//     } else {
//       this.hideAsterick = false;
//     }
//   };

//   // Check Boxes functions start here
//   setReservationRequired = (e: any): void => {
//     this.gDetailDS1.isReservationReq = e.value ? 1 : 0;
//   };

//   setRefererRequired = (e: any): void => {
//     this.gDetailDS1.isRefrReq = e.value ? 1 : 0;
//   };
//   // ^ Check Boxes functions end here

//   // Select Boxes functions start here
//   getProductCategoryType = (): any => {
//     return [{ id: 1, val: 'Unfunded' }, { id: 2, val: 'Funded' }];
//   };

//   getIncidentalDeal = (): any => {
//     return [
//       { id: 1, val: 'Comprehensive' },
//       { id: 2, val: 'Country / Cross Border' },
//       { id: 3, val: 'Customer / Commercial' },
//       { id: 4, val: 'None' }
//     ];
//   };

//   getOpenEndedTenor = (): any => {
//     return [{ id: 1, val: 'No' }, { id: 2, val: 'Yes' }];
//   };
//   // ^ Select Box functions end here

//   onToolbarPreparing(e) {
//     e.toolbarOptions.items.unshift(
//       {
//         location: 'after',
//         template: ' '
//       },
//       {
//         location: 'after',
//         widget: 'dxButton',
//         options: {
//           icon: 'refresh',
//           hint: this.corrLocalize('refresh'),
//           onClick: this.refreshDataGrid.bind(this)
//         }
//       }
//     );
//   }

//   refreshDataGrid() {
//     this.dataGrid.instance.refresh();
//   }

//   // Lookup functions start here
//   /**
//    * Setting the value to property of lookupArgs.
//    * Note we are sending the code from Site detail component.
//    * @param {id} contains the lookup name
//    * In other methods we are sending the name only.
//    */

//   viewLimitAvailabilityShowLookup = (Id: string) => {
//     /** setting the value to property of lookupArgs */
//     this.store.getState().common.csLookupObject.lookupArgs = {
//       //   searchedText: this.gDetailForm1 .controls['sctrName'].value
//       TransSysSeqForViewLimitAvailabilityLookup: this.gDetailForm1.controls[
//         'transSysSeq'
//       ].value
//     };

//     /** calling the lookup with the given lookupArgs */
//     //this.ShowLookup(Id, this.store.getState().common.csLookupObject.lookupArgs);
//   };

//   ShowLookupSite = (Id: string) => {
//     this.store.dispatch<any>(
//       this.commonActions.setInputData('isViewMoreChange', true)
//     );

//     /** setting the value to property of lookupArgs */
//     this.store.getState().common.csLookupObject.lookupArgs = {
//       searchedText: this.gDetailForm1.controls['branchName'].value
//     };

//     /** calling the lookup with the given lookupArgs */
//     //this.ShowLookup(Id, this.store.getState().common.csLookupObject.lookupArgs);
//   };

//   /**
//    * Setting the value to property of lookupArgs.
//    * Note we are sending the code from Counter Party detail component.
//    * @param {id} contains the lookup name
//    * In other methods we are sending the name only.
//    */
//   ShowLookupCounterParty = (Id: string) => {
//     /** setting the value to property of lookupArgs */
//     this.store.getState().common.csLookupObject.lookupArgs = {
//       searchedText: this.gDetailForm1.controls['cpCode'].value
//     };

//     /** calling the lookup with the given lookupArgs */
//     //this.ShowLookup(Id, this.store.getState().common.csLookupObject.lookupArgs);
//   };

//   /**
//    * Setting the value to property of lookupArgs.
//    * Note we are sending the code from Product detail component.
//    * @param {id} contains the lookup name
//    * In other methods we are sending the name only.
//    */
//   ShowLookupProduct = (Id: string) => {
//     /** setting the value to property of lookupArgs */
//     this.store.getState().common.csLookupObject.lookupArgs = {
//       searchedText: this.gDetailForm1.controls['prodName'].value
//     };

//     /** calling the lookup with the given lookupArgs */
//     //this.ShowLookup(Id, this.store.getState().common.csLookupObject.lookupArgs);
//   };

//   /** A function that is executed when a tab is clicked or tapped.
//    * @param {e} Information about the event that caused the function's execution.
//    */
//   selectTab = e => {
//     const url =
//       './corrrisk/operations/transaction/' +
//       this.gDetailDS1.sysSeq +
//       '/collateral';
//     this.router.navigate([url], { skipLocationChange: false });
//   };

//   /**
//    * Setting the value to property of lookupArgs.
//    * Note we are sending the code from Goods detail component.
//    * @param {id} contains the lookup name
//    * In other methods we are sending the name only.
//    */
//   ShowLookupGoods = (Id: string) => {
//     /** setting the value to property of lookupArgs */
//     this.store.getState().common.csLookupObject.lookupArgs = {
//       searchedText: this.gDetailForm1.controls['gdsName'].value
//     };

//     /** calling the lookup with the given lookupArgs */
//     //this.ShowLookup(Id, this.store.getState().common.csLookupObject.lookupArgs);
//   };

//   /**
//    * Setting the value to property of lookupArgs.
//    * Note we are sending the code from Applicant detail component.
//    * @param {id} contains the lookup name
//    * In other methods we are sending the name only.
//    */
//   ShowLookupApplicant = (Id: string) => {
//     /** setting the value to property of lookupArgs */
//     this.store.getState().common.csLookupObject.lookupArgs = {
//       searchedText: this.gDetailForm1.controls['applName'].value
//     };

//     /** calling the lookup with the given lookupArgs */
//     //this.ShowLookup(Id, this.store.getState().common.csLookupObject.lookupArgs);
//   };

//   /**
//    * Setting the value to property of lookupArgs.
//    * Note we are sending the code from Beneficiary detail component.
//    * @param {id} contains the lookup name
//    * In other methods we are sending the name only.
//    */
//   ShowLookupBeneficiary = (Id: string) => {
//     /** setting the value to property of lookupArgs */
//     this.store.getState().common.csLookupObject.lookupArgs = {
//       searchedText: this.gDetailForm1.controls['beneName'].value
//     };

//     /** calling the lookup with the given lookupArgs */
//     //this.ShowLookup(Id, this.store.getState().common.csLookupObject.lookupArgs);
//   };

//   /**
//    * Setting the value to property of lookupArgs.
//    * Note we are sending the code from Currency detail component.
//    * @param {id} contains the lookup name
//    * In other methods we are sending the name only.
//    */
//   ShowLookupCurrency = (Id: string) => {
//     /** setting the value to property of lookupArgs */
//     this.store.getState().common.csLookupObject.lookupArgs = {
//       searchedText: this.gDetailForm1.controls['ccyCode'].value
//     };

//     /** calling the lookup with the given lookupArgs */
//     //this.ShowLookup(Id, this.store.getState().common.csLookupObject.lookupArgs);
//   };

//   /**
//    * Setting the value to property of lookupArgs.
//    * Note we are sending the code from Client Type detail component.
//    * @param {id} contains the lookup name
//    * In other methods we are sending the name only.
//    */
//   ShowLookupClientType = (Id: string) => {
//     /** setting the value to property of lookupArgs */
//     this.store.getState().common.csLookupObject.lookupArgs = {
//       searchedText: this.gDetailForm1.controls['ctTypeName'].value
//     };

//     /** calling the lookup with the given lookupArgs */
//     //this.ShowLookup(Id, this.store.getState().common.csLookupObject.lookupArgs);
//   };

//   /**
//    * Setting the value to property of lookupArgs.
//    * Note we are sending the code from Sector detail component.
//    * @param {id} contains the lookup name
//    * In other methods we are sending the name only.
//    */
//   ShowLookupSector = (Id: string) => {
//     /** setting the value to property of lookupArgs */
//     this.store.getState().common.csLookupObject.lookupArgs = {
//       searchedText: this.gDetailForm1.controls['sctrName'].value
//     };

//     /** calling the lookup with the given lookupArgs */
//     //this.ShowLookup(Id, this.store.getState().common.csLookupObject.lookupArgs);
//   };

//   /**
//    * Setting the value to property of lookupArgs.
//    * Note we are sending the code from Counter Party detail component.
//    * @param {id} contains the lookup name
//    * In other methods we are sending the name only.
//    */
//   ShowLookupAdvBankCode = (Id: string) => {
//     /** setting the value to property of lookupArgs */
//     this.store.getState().common.csLookupObject.lookupArgs = {
//       searchedText: this.gDetailForm1.controls['advCbName'].value
//     };

//     /** calling the lookup with the given lookupArgs */
//     //this.ShowLookup(Id, this.store.getState().common.csLookupObject.lookupArgs);
//   };

//   /**
//    * Setting the value to property of lookupArgs.
//    * Note we are sending the code from Industry detail component.
//    * @param {id} contains the lookup name
//    * In other methods we are sending the name only.
//    */
//   ShowLookupIndustry = (Id: string) => {
//     /** setting the value to property of lookupArgs */
//     this.store.getState().common.csLookupObject.lookupArgs = {
//       searchedText: this.gDetailForm1.controls['indName'].value
//     };

//     /** calling the lookup with the given lookupArgs */
//     //this.ShowLookup(Id, this.store.getState().common.csLookupObject.lookupArgs);
//   };

//   /**
//    * Setting the value to property of lookupArgs.
//    * Note we are sending the code from Country detail component.
//    * @param {id} contains the lookup name
//    * In other methods we are sending the name only.
//    */
//   ShowLookupShipFromCountry = (Id: string) => {
//     /** setting the value to property of lookupArgs */
//     this.store.getState().common.csLookupObject.lookupArgs = {
//       searchedText: this.gDetailForm1.controls['shipFromCtryName'].value
//     };

//     /** calling the lookup with the given lookupArgs */
//     //this.ShowLookup(Id, this.store.getState().common.csLookupObject.lookupArgs);
//   };

//   /**
//    * Setting the value to property of lookupArgs.
//    * Note we are sending the code from Country detail component.
//    * @param {id} contains the lookup name
//    * In other methods we are sending the name only.
//    */
//   ShowLookupShipToCountry = (Id: string) => {
//     /** setting the value to property of lookupArgs */
//     this.store.getState().common.csLookupObject.lookupArgs = {
//       searchedText: this.gDetailForm1.controls['shipToCtryName'].value
//     };

//     /** calling the lookup with the given lookupArgs */
//     //this.ShowLookup(Id, this.store.getState().common.csLookupObject.lookupArgs);
//   };

//   /**
//    * Setting the value to property of lookupArgs.
//    * Note we are sending the code from Country detail component.
//    * @param {id} contains the lookup name
//    * In other methods we are sending the name only.
//    */
//   ShowLookupShipViaCountry = (Id: string) => {
//     /** setting the value to property of lookupArgs */
//     this.store.getState().common.csLookupObject.lookupArgs = {
//       searchedText: this.gDetailForm1.controls['shipViaCtryName'].value
//     };

//     /** calling the lookup with the given lookupArgs */
//     //this.ShowLookup(Id, this.store.getState().common.csLookupObject.lookupArgs);
//   };

//   /**
//    * Setting the value to property of lookupArgs.
//    * Note we are sending the code from Country detail component.
//    * @param {id} contains the lookup name
//    * In other methods we are sending the name only.
//    */
//   ShowLookupShipFinalDestinationCtry = (Id: string) => {
//     /** setting the value to property of lookupArgs */
//     this.store.getState().common.csLookupObject.lookupArgs = {
//       searchedText: this.gDetailForm1.controls['shipFinlDestCtryName'].value
//     };

//     /** calling the lookup with the given lookupArgs */
//     //this.ShowLookup(Id, this.store.getState().common.csLookupObject.lookupArgs);
//   };
//   Change(accoridion) {
//     this.reSetbubbleCircleClass();
//     if (this.selectedIndex >= 0)
//       document.getElementsByClassName('bb_circle add-pointer')[
//         this.selectedIndex
//       ].className = 'bb_circle add-pointer bb_selected';
//   }

//   reSetbubbleCircleClass() {
//     const bb_object = document.getElementsByClassName('bb_circle add-pointer');
//     for (let i = 0; i < bb_object.length; i++) {
//       bb_object[i].className = 'bb_circle add-pointer';
//     }
//   }

//   BubbleBarClick(pObj, openIndex) {
//     this.reSetbubbleCircleClass();
//     pObj.currentTarget.className = 'bb_circle add-pointer bb_selected';
//     this.Down(openIndex - 1);
//   }

//   beneShowLookup = (Id: string) => {
//     ////commentRemoved
//     /** calling the lookup with the given lookupArgs */
//     this.ShowLookup(Id, this.store.getState().common.csLookupObject.lookupArgs);
//   };

//   viewCommentShowLookup = (Id: string) => {
//     ////commentRemoved
//     this.store.getState().common.csLookupObject.lookupArgs = {
//       commentsType: 'P'
//     };
//     /** calling the lookup with the given lookupArgs */
//     this.ShowLookup(Id, this.store.getState().common.csLookupObject.lookupArgs);
//   };
//   //  ^ Lookup functions end here
// }
