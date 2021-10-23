import {
  Component,
  OnInit,
  OnDestroy,
  ViewChild,
  ComponentFactoryResolver,
  AfterViewInit,
  ViewChildren,
  QueryList
} from '@angular/core';

import { NgRedux, select } from '@angular-redux/store';

import { Router, ActivatedRoute } from '@angular/router';
import { FormBuilder, FormControl, Validators } from '@angular/forms';
import { DatePipe, DecimalPipe } from '@angular/common';
import { forEach } from '@angular/router/src/utils/collection';

import { AppLinks } from 'app/modules/common/enums-constants/app-links.const';
import { DetailComponent } from 'app/modules/common/components/CoreScripts/detail.component';

import { DxDataGridComponent, DxAccordionComponent } from 'devextreme-angular';

import { CommonActions } from 'app/appstore/common/common.actions';
import { DialogService } from 'app/modules/common/services/dialog.service';
import { ComponentItem } from 'app/modules/common/components/Host/component-host-item';
import { SiteLookupComponent } from 'app/modules/security/components/site/site-lookup/site-lookup.component';
import { CounterpartyLookupComponent } from 'app/modules/setup/components/counterparty/counterparty-lookup/counterparty-lookup.component';
import { ProductLookupComponent } from 'app/modules/setup/components/product/product-lookup/product-lookup.component';
import { GoodsLookupComponent } from 'app/modules/setup/components/goods/goods-lookup/goods-lookup.component';
import { ApplicantLookupComponent } from 'app/modules/setup/components/applicant/applicant-lookup/applicant-lookup.component';
import { BeneficiaryLookupComponent } from 'app/modules/setup/components/beneficiary/beneficiary-lookup/beneficiary-lookup.component';
import { CurrencyLookupComponent } from 'app/modules/setup/components/currency/currency-lookup/currency-lookup.component';
import { ClientTypeLookupComponent } from 'app/modules/setup/components/client-type/client-type-lookup/client-type-lookup.component';
import { SectorLookupComponent } from 'app/modules/setup/components/sector/sector-lookup/sector-lookup.component';
import { IndustryLookupComponent } from 'app/modules/setup/components/industry/industry-lookup/industry-lookup.component';
import { CountryLookupComponent } from 'app/modules/setup/components/country/country-lookup/country-lookup.component';
import { DataService } from 'app/appstore/data.service';
import {
  TaskConstant,
  enmFolderCode
} from 'app/modules/common/enums-constants/task-const.const';
import { TransactionActions } from 'app/appstore/transaction/transaction.actions';
import { TransCollateralActions } from 'app/appstore/transaction/transCollateral/transCollateral.actions';
import { TransGuarantorActions } from 'app/appstore/transaction/transGuarantor/transGuarantor.actions';

import notify from 'devextreme/ui/notify';

import { Observable } from 'rxjs';

import {
  DealTypeEnums,
  OperationCommonEnums,
  OperationTypeSysSeqEnums
} from 'app/modules/common/enums-constants/operation-common.enums';

import { confirm, custom } from 'devextreme/ui/dialog';

import { MenuActions } from 'app/appstore/menu/menu.actions';

import { TableEnums } from 'app/modules/common/enums-constants/table-enum.enum';

import { Transaction } from '../transaction';
import { DealCommonComponent } from '../../common/deal-common.component';
import { DeallockConstant } from '../../common/deal-lock.const';
import { DealTypeConstants } from '../../common/deal-type.const';
import { AutoApprovalAuditComponent } from '../../common/auto-approval-audit/auto-approval-audit.component';
import { DealDistBookedGridComponent } from '../../common/deal-dist-booked-grid/deal-dist-booked-grid.component';
import { DealLookupGridComponent } from '../../common/deal-lookup-grid/deal-lookup-grid.component';
import { DealSummaryLookupComponent } from '../../common/deal-summary-lookup/deal-summary-lookup.component';
import { ValidityApprovalDto } from '../../common/dto/validity-approval-dto';
import { ExcessApprovalRequestComponent } from '../../common/excess-approval-request/excess-approval-request.component';
import { LimitExcessViolationComponent } from '../../common/limit-excess-violation/limit-excess-violation.component';
import { ReservedLimitLookupComponent } from '../../common/reserved-limit-lookup/reserved-limit-lookup.component';
import { RestrictionLookupComponent } from '../../common/restriction-lookup/restriction-lookup.component';
import { ValidityOfApprovalComponent } from '../../common/validity-of-approval/validity-of-approval.component';
import { ValueDateLookupComponent } from '../../common/value-date-lookup/value-date-lookup.component';
import { ViewMoreApplicantComponent } from '../../common/view-more-applicant/view-more-applicant.component';
import { ViewMoreBeneficiaryComponent } from '../../common/view-more-beneficiary/view-more-beneficiary.component';
import { ViewMoreDetail } from '../../common/view-more-detail/view-more-detail';
import { ViewMoreDetailComponent } from '../../common/view-more-detail/view-more-detail.component';
import { InsertCommentPopupComponent } from '../../common/comment/insert-comment-popup/insert-comment-popup.component';
import { InsertCommentComponent } from '../../common/comment/insert-comment/insert-comment.component';
import { ReboundRequestPopupComponent } from '../../common/comment/rebound-request-popup/rebound-request-popup.component';
import { ViewCommentComponent } from '../../common/comment/view-comment/view-comment.component';
import { DealDistributionRequestLookupComponent } from '../../common/deal-distribution-request/deal-distribution-request-lookup/deal-distribution-request-lookup.component';
import {
  CurrencyDirectiveFunctions,
  localizeDetailData
} from '../../../../common/directives/currency-directive-functions';
import { ApprovedExceptionsComponent } from '../../common/approved-exceptions/approved-exceptions.component';
import { AccordianItemComponent } from '../../../../common/components/accordian-item/accordian-item.component';
import { ViewAppbeneCommentComponent } from '../../common/comment/view-appbene-comment/view-appbene-comment.component';
import { LacCheckComponent } from 'app/modules/limits/component/limitAvailabilityCheck/lac-check/lac-check.component';
import { TransactionDetailLookupComponent } from '../transaction-detail-lookup/transaction-detail-lookup.component';
import { DistributionDetailLookupComponent } from '../../distribution/distribution-detail/distribution-detail-lookup/distribution-detail-lookup.component';
import { HttpErrorResponse } from '@angular/common/http';
import { TransactionAmendmentDetailLookupComponent } from '../../transaction-amendment/transaction-amendment-detail-lookup/transaction-amendment-detail-lookup.component';
import { DealDetailCommon } from '../../common/deal-detail-common';
@Component({
  selector: 'corr-transaction-detail',
  templateUrl: './transaction-detail.component.html',
  styleUrls: [],
  providers: [DatePipe, DecimalPipe]
})
export class TransactionDetailComponent extends DealDetailCommon<Transaction>
  implements OnInit, OnDestroy, AfterViewInit {
  date = Date.now();

  @ViewChild(DxDataGridComponent) dataGrid: DxDataGridComponent;

  @ViewChild(DxAccordionComponent) dataAccordion: DxAccordionComponent;
  hideAccordianHtml = this.store.getState().common.inputData.hideAccordianHtml;
  /** Observables */
  @select(['common', 'limitExceptionWindow']) limitExceptionWindow$;

  @select(['common', 'isNewRecord']) isNewRecord$;

  @select(['sysParams', 'sysParamsDetailData']) sysParams$: any;

  @select(['transaction', 'DealExposureGrid']) dealExposureGridData$: any;

  @select(['common', 'inputData']) viewMoreInputChange$: any;

  @select(['common', 'errormsg']) $errorMsg: any;

  @select(['transaction', 'CpViewMoreData']) cpViewMoreData$: any;

  @select(['common', 'isShowLookupCond']) isShowLookupCond$: any;

  @select(['common', 'csLookupObject', 'lookupResultSet']) lookupResultSet$;

  @select(['common', 'operationlookupclosedaction']) operationlookupclosed$;

  @select(['transaction', 'approvalDetailData']) approvalDetail$: any;

  @select(['common', 'setReservedWindowData']) isReservedWindow$: any;

  @select(['transaction', 'dealScreenCountsData']) dealScreenCountsData$: any;
  detailLocalizeAmountMap = {};

  selectindex = '0'; //accordian variable
  isHidden = true; // accordian variable
  isExpand = false; // accordian variable
  isMultiple = false; // accordian variable
  isCollapsible = false; // accordian variable
  boolOffice = false; // accordian variable
  showAccordian = false; // accordian variable
  isShowAccordianItem: boolean = false; // accordian variable
  isShowAccordianItemOnApproved: boolean = false; // accordian variable
  transLookupActionList: any;
  private hideBidAmounts: any;
  private disableIsFunded: boolean;
  private bidData: any;
  private disableBidFields: any;
  private disableReboundWithReserveFields: any;
  private transccyName: any;
  private incidentalDealToggler: any;
  private hideOrShowApprovalDetails: any;
  private hideAstericksFromLcAndMatDate: any;
  private approvalSubscriber: any;
  private errorSubscriber: any;
  private exceptionWindow: boolean;
  private limitExceptionWindowSubscriber: any;
  private localizeDetailData: any;
  // Total Amount : Hadi Work
  private showNA: string = 'N/A';
  private Coll_Guar_Amount: Number;
  private transValuesChangeFromDirective = {};
  private detailSubscriber: any;
  private list = [];
  private exposureGridDirectiveValues: any;
  private isdlDistReq;
  /** Deal Exposure Grid Subscriber */
  private dealExposureGridData: any;
  private BidModel: any;
  private bidAmountCV = Number.MAX_SAFE_INTEGER;
  private bidTenorPeriod: any;
  private bidDocDays: any;
  private bidInProcess: any;
  private bidMatDate: any;
  private bidStDate: any;
  private bidContrRefNo: any;
  private cpViewMoreSubscriber: any;
  private BidTenorPeriodCheck: any;
  /** Custom Error for Dates & tenor. */
  private error: any = { isError: false, message: '' };
  private errorForTenor: any = { isError: false, message: '' };
  private errorForBidTenorCheck: any = { isError: false, message: '' };
  private errorForBidDocDays: any = { isError: false, message: '' };
  private errorForBidMatCheck: any = { isError: false, message: '' };
  private errorForBidStDateCheck: any = { isError: false, message: '' };
  private errorForCumulativeExposureException: any = {
    isError: false,
    message: ''
  };
  /** Custom Error for Dates & tenor. */
  private localizedZero: any;
  private isDetailLoaded = false;

  private approvalData;
  private detailScreenCountsDto;
  private cpViewMoreData: ViewMoreDetail; // view-more-detail.ts reference variable
  private originalExposureDate: Date = new Date(); // to show the system date
  private isMandatoryDealTenorPeriod: any; // to check if tenor period must be > 0
  private msgSubscriber;
  private isFalse: boolean = false;
  validityData: ValidityApprovalDto;
  private isIncdentalDealIndicatorChange: boolean = false;
  private accordionSelectedItems = {};
  public selectedIndex: number = 0;
  private accordionItems = [];
  private lookupControlsMAp = {}; // related to auto lookup
  private step = 0;
  isFeeAmntGrtrThnMaxTrxAmnt = false;
  /** this variable is used to toggle class of form-control & form-control-plaintext */
  private toggleClass: boolean;

  /** this variable is used to hide or show the Deal Exposure Grid */
  //  private // hideExposureAccordionBasedOnStatus: boolean = true;
  // hideExposureAccordionBasedOnStatus: boolean = true;

  /**
   * @summary This variable is to check if any business validation is invalid or valid.
   * if its invalid then CRUD operation won't be performed.
   * if its valid then CRUD operation is performed.
   */
  private bussinessValidationSubmit: boolean;
  /** this variable is used to hide or show the lookup button according to the status */
  private hideOrShowLookupButton: boolean;

  private hideOrShowViewMoreButtonForCounterParty: boolean;
  private hideOrShowViewMoreButtonForApplicant: boolean;
  private hideOrShowViewMoreButtonForBeneficiary: boolean;

  /** Select Boxes */
  private productCategoryType: any;
  private bidOrCredit: any;
  private incidentalDeal: any;
  private openEndedTenor: any;
  /** Select Boxes */

  /**This is for Transaction detail lookup hide previlages list*/
  public hidePrivilagesList: boolean = true;

  /** This data belongs to system parameters */
  private sysParamsSysSeq: any;
  private sysParamsRate: any; // if no rate is available, get sysparams rate
  private sysParamsCode: any; // this system based currency code is shown in countervalues
  private isShowApprovalValidityUponApprovalOnDeals: any;

  private oldGoodSysSeq: any; // use for check old Goods sysSeq for Comments window popup

  /** This data belongs to user */
  private loggedInUserSite: any; // Logged in user siteSysSeq
  private loggedInUserLe: any; // Logged in user Legal Entity SysSeq
  private loggedInUserSiteName: any; // Logged in user siteName
  private loggedInUserLeName: any; // Logged in user Legal Entity name
  private loggedInUserCuName: any; // Logged in user cuName

  /** Conditional Validations Variables */
  private hideAsterick: boolean;
  /** Conditional Validations Variables */

  /** Lookup Target Controls & Fields */
  private siteTargetControls: any;
  private siteTargetFields: any;

  private counterPartyTargetControls: any;
  private counterPartyTargetFields: any;

  private productTargetControls: any;
  private productTargetFields: any;

  private goodsTargetControls: any;
  private goodsTargetFields: any;

  private applicantTargetControls: any;
  private applicantTargetFields: any;

  private beneficiaryTargetControls: any;
  private beneficiaryTargetFields: any;

  private currencyTargetControls: any;
  private currencyTargetFields: any;

  private clientTypeTargetControls: any;
  private clientTypeTargetFields: any;

  private sectorTargetControls: any;
  private sectorTargetFields: any;

  private advBankTargetControls: any;
  private advBankTargetFields: any;

  private industryTargetControls: any;
  private industryTargetFields: any;

  private shipFromCtryTargetControls: any;
  private shipFromCtryTargetFields: any;

  private shipToCtryTargetControls: any;
  private shipToCtryTargetFields: any;

  private shipViaCtryTargetControls: any;
  private shipViaCtryTargetFields: any;

  private shipFinalDestinationCtryControls: any;
  private shipFinalDestinationCtryFields: any;

  private viewMoreDetailControls: any;
  private viewMoreDetailFields: any;

  private beneViewMoreDetailControls: any;
  private beneViewMoreDetailFields: any;

  private applViewMoreDetailControls: any;
  private applViewMoreDetailFields: any;

  private insertCommentControls: any;
  private insertCommentFields: any;

  private reboundCommentControls: any;
  private reboundCommentFields: any;

  private viewCommentControls: any;
  private viewCommentFields: any;

  private bookedDealLookupControls: any;
  private bookedDealLookupFields: any;

  private bidSummaryLookupControls: any;
  private bidSummaryLookupFields: any;

  private bookedDistributionsControls: any;
  private bookedDistributionsFields: any;

  private prevSysSeq: number; // for avoiding multiple subscribe issue on
  private currentUserSysSeq: any; // this is for locking mechanism

  private isDetailLock: boolean;
  private detailLockScreenMessage: string;
  private validityOfApprovalControls: any;
  private validityOfApprovalFields: any;
  private operationActionType: any;
  private dealScreenCountsSubscriber: any;

  private istrxActionListVisible: any = false;

  private openParentLookup: any = false;
  /** Lookup Target Controls & Fields */

  /**The constructor is feature of Typescript class, which is called when class is instantiated.
  * Constructor is used to create new instance of a class. It can’t be used to decide
  * when Angular has finished the initialization of component. In Angular, constructor can be
  * used to initialize the fields and angular DI [Dependency Injection] looks for
  * constructor parameters to find providers and resolve dependencies and passes them as
  * constructor arguments.
  *
  * @param {store} Store store holds the whole state tree of your application.
  * The only way to change the state inside it is to dispatch an action on it.
  * It's what you'll inject into your Angular application as a service

  * @param {commonActions} CommonActions are payloads of information that send data from your application to your store against any actions.
  * They are the only source to cache data / fetch in store.

  * @param {componentFactoryResolver} ComponentFactoryResolver simple registry that maps Components to generated
  * ComponentFactory classes that can be used to create instances of components.

  * @param {router} Router is an optional service that presents a particular component view
  * for a given URL. It is not part of the Angular core. It is in its own library package,
  * @angular/router

  * @param {activatedRoute} ActivatedRoute carries the information about a route linked to a component
  * loaded into the Angular app template.

  * @param {DialogService} The DialogService is an Angular service that provides API calls
  * which are used to create Dialog instances dynamically.
  * This means that the service helps create Dialog instances from TypeScript based on user
  * interactions and without the need to define the component in a template.
  *
  * @param {FormBuilder} Creates an AbstractControl from a user-specified configuration.
  * The FormBuilder provides syntactic sugar that shortens creating instances of a FormControl, FormGroup, or FormArray.
  * It reduces the amount of boilerplate needed to build complex forms.
  */
  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public route: ActivatedRoute,
    public transactionAction: TransactionActions,
    public transCollateralAction: TransCollateralActions,
    public transGuarantorAction: TransGuarantorActions,
    public dialogService: DialogService,
    private formBuilder: FormBuilder,
    private datePipe: DatePipe,
    public dataService: DataService,
    // public dealCommon: DealCommonComponent,
    public currencyDirectiveFunctions: CurrencyDirectiveFunctions,
    public menuActions: MenuActions,
    public decimalPipe: DecimalPipe
  ) {
    super(
      store,
      commonActions,
      componentFactoryResolver,
      router,
      route,
      transactionAction,
      dialogService,
      dataService,
      currencyDirectiveFunctions,
      menuActions
    );
    this.dealCommon = new DealCommonComponent();
    this.dealCommon.setCurrencyDirective(this.currencyDirectiveFunctions);
    this.localizeDetailData = localizeDetailData.bind(this);
    this.gObjName = 'Transaction';
    this.selectedIndex = 0;

    this.isDetailLock = false;

    this.moveToGridOnActionPrfrm();

    this.userData$.subscribe(user => {
      this.currentUserSysSeq = user.sysSeq;
    });

    //work for accordian
    this.isNewRecord$.subscribe(data => {
      if (data) {
        this.hideAccordians();
        // debugger;
        this.createBubbleBar();
      } else {
        this.showAccordians();
      }
    });

    // this.operationlookupclosed$.subscribe(data => {

    //   if (data === true ) {
    //     debugger
    //     this.store.dispatch<any>(this.commonActions.removeLastloadedDetail(data));
    //   }
    // });

    // this.obsDetailDS = this.transParentData$.subscribe(data => {
    //   if (data !== '') {
    //     this.gDetailDS = data;

    //     this.getApprovalDetails(this.gDetailDS.status); // in-case of distribution

    //     this.transccyName = this.gDetailDS.ccyName;

    //     this.store.dispatch<any>(
    //       this.commonActions.setInputData('versionNo', data.versionNo)
    //     );
    //     this.store.dispatch<any>(
    //       this.transactionAction.setInputData('FromDist', false)
    //     );
    //     this.store.dispatch<any>(
    //       this.transactionAction.setInputData('TransactionData', data)
    //     );
    //     if (this.store.getState().common.inputData.trxDetailLookupSysSeq) {
    //       this.transLookupActionList = [];
    //     } else {
    //       this.transLookupActionList = [
    //         {
    //           prvValue: 1780,
    //           action: this.corrLocalize(TaskConstant.INSERT_VIEW_COMMENTS)
    //         },
    //         {
    //           prvValue: 1510,
    //           action: this.corrLocalize(TaskConstant.VIEW_LIMIT_AVAILABILITY)
    //         }
    //       ];
    //     }
    //     this.gActionSelected = TaskConstant.EMPTY;

    //     debugger
    //     this.gActionDS = this.getSelectActions(data.secStatus);

    //     this.store.dispatch<any>(
    //       this.commonActions.setInputData('dealType', 'T')
    //     );

    //     // Transaction Exposure Grid
    //     if (
    //       this.store.getState().common.inputData.newWindowSysSeq != '' &&
    //       this.store.getState().common.inputData.newWindowSysSeq != undefined
    //     ) {
    //       // debugger;
    //       this.store.dispatch<any>(
    //         this.transactionAction.getDealExposureGrid(
    //           OperationCommonEnums.TRANSACTION,
    //           this.store.getState().common.inputData.newWindowSysSeq
    //         )
    //       );
    //     }
    //     this.getDetailScreenCounts(this.gDetailDS.sysSeq);
    //     this.initializeDataSet();
    //   }
    // });

    // This work is done by Ammar
    this.obsDetailDS = this.detailDS$.subscribe(dataoriginal => {
      const data = dataoriginal[dataoriginal.length - 1];
      if (data) {
        if (data && data.sysSeq && data.trxType) {
          this.gDetailDS = data;

          this.store.dispatch<any>(
            this.transactionAction.setInputData('FromDist', false)
          );
          this.store.dispatch<any>(
            this.transactionAction.setInputData('TransactionData', data)
          );

          if (data.sysSeq) {
            // debugger;
            //keep selectindex when get back to trans amend detail from lookup

            // this.selectindex = this.store.getState().common.inputData
            //   .lastSelectedIndex
            //   ? this.store.getState().common.inputData.lastSelectedIndex
            //   : '0';
            this.selectedIndex = 0;
            this.selectindex = '0';
            this.createBubbleBar();
            this.Down(0);
          } else {
            this.isDetailLoaded = false;
          }

          if (data.bidTrxSysSeq) {
            this.getBidDetail(data.bidTrxSysSeq);
          }
          this.getApprovalDetails(this.gDetailDS.status);
          debugger;
          this.partialMethod(
            this.gDetailDS.branchSysSeq,
            this.gDetailDS.cpSysSeq,
            this
          );

          this.oldGoodSysSeq = this.gDetailDS.gdsSysSeq;

          this.transccyName = this.gDetailDS.ccyName;

          this.store.dispatch<any>(
            this.commonActions.setInputData('versionNo', data.versionNo)
          );

          //Add Detail lock
          if (
            data.sysSeq != undefined &&
            this.gDetailDS.isLockByMe === 0 &&
            this.gDetailDS.isLockByOtherUser === 0 &&
            this.gDetailDS.isExplicitLock === 0
          ) {
            this.gDetailDS.isLockByMe = 1;
            this.addDealLockData(DeallockConstant.AUTO_LOCK); // 10 for autolock
          }

          if (this.store.getState().common.inputData.trxDetailLookupSysSeq) {
            this.transLookupActionList = [];
          } else {
            this.transLookupActionList = [
              {
                prvValue: 1780,
                action: this.corrLocalize(TaskConstant.INSERT_VIEW_COMMENTS)
              },
              {
                prvValue: 1510,
                action: this.corrLocalize(TaskConstant.VIEW_LIMIT_AVAILABILITY)
              }
            ];
          }
          debugger;
          this.gActionSelected = TaskConstant.EMPTY;
          this.gActionDS = this.getSelectActions(data.secStatus);
          this.explicitLock(data.secStatus);
          this.sortAction(this.gActionDS);
          this.store.dispatch<any>(
            this.commonActions.setInputData('dealType', 'T')
          );

          if (this.store.getState().common.isNewRecord === false) {
            if (this.store.getState().common.inputData.newWindowSysSeq) {
              this.store.dispatch<any>(
                this.transactionAction.getDealExposureGrid(
                  OperationCommonEnums.TRANSACTION,
                  this.store.getState().common.inputData.newWindowSysSeq
                )
              );
            } else {
              this.getDealExposureGrid();
            }
          }

          this.getDetailScreenCounts(this.gDetailDS.sysSeq);
          // Comment work for goods lookup in case of new transaction
          this.operationActionType = this.store.getState().common.operationActionType;

          let storeTrxType = this.store.getState().common.inputData.trxType;
          let isGoodsChange = this.store.getState().common.inputData
            .isGoodChange;
          if (
            storeTrxType === 'T' &&
            this.operationActionType === 'CreateNew' &&
            this.gDetailDS.sysSeq &&
            this.gDetailDS.gdsIsRequiredComments === 1 &&
            isGoodsChange
          ) {
            this.store.dispatch<any>(
              this.commonActions.setInputData('isGoodChange', false)
            );
            this.store.dispatch<any>(
              this.commonActions.setInputData(
                'insertCommentForObj',
                'insertCommentsForGoods'
              )
            );

            this.displayInsertViewCommentwindow();
            this.store.dispatch<any>(
              this.commonActions.setOperationActionType('AppBeneComments')
            );
          }

          if (data && data.trxType) {
            this.getCollateralAndGuarantorAmount();
            this.getProductTypeDetails(data);
            this.store.dispatch<any>(
              this.transactionAction.setInputData('TransactionData', data)
            );
            this.store.dispatch<any>(
              this.transactionAction.getDealDistReq(
                '/dldistrequest',
                data.sysSeq
              )
            );
          }
          // add this in pb
          if (
            storeTrxType === 'T' &&
            this.operationActionType === 'CreateNew' &&
            this.gDetailDS.sysSeq &&
            this.gDetailDS.gdsIsRequiredComments === 0 &&
            (this.gDetailDS.appComments || this.gDetailDS.beneComments)
          ) {
            console.log(this.gDetailDS, 'detail for comments');
            this.showAppBeneCommentWindow('App/BeneCommentWindow');
          }
        }
        //work for accordian
        this.hideApprovedAccordian();
      }
    });

    this.dealExposureGridData$.subscribe(data => {
      this.dealExposureGridData = data;
    });
    // This work is done by Ammar

    // this is for Distribtion by NK
    this.store.dispatch<any>(
      this.commonActions.setInputData('isDealDistribution', false)
    );

    this.isReservedWindow$.subscribe(data => {
      if (data) {
        if (data.data.appResrvDtos !== null) {
          this.ShowLookup('reservationLookup');
          this.store.dispatch<any>(
            this.commonActions.loadedReservedLimitList(data)
          );
        }
      }
    });

    this.limitExceptionWindow$.subscribe(data => {
      if (data) {
        if (data.data.limitCheckWindowDto !== null) {
          this.store.dispatch<any>(
            this.commonActions.setInputData('LimitExcessData', data)
          );
          this.store.dispatch<any>(
            this.commonActions.setInputData('IsLimitAcces', true)
          );
          this.ShowLookupLimitExcess('limitExcess');
        }
      }
    });
  }

  getSelectActions(status) {
    const newAction = super.getSelectActions(status);
    let fldrCode = this.store.getState().menu.currentfFldrCod;
    if (newAction.length > 2) {
      if (this.gDetailDS.isApprStp) {
        // this.store.getState().common.csDetailData.isApprStp
        if (this.gDetailDS.isApprStp === 1) {
          newAction.push({
            prvValue: -9997,
            action: this.corrLocalize('autoApprovalAudit')
          });
        }
      }

      newAction.push({
        prvValue: -8888,
        action: this.corrLocalize('print')
      });

      newAction.push({
        prvValue: -9799,
        action: this.corrLocalize('backtopreviousscreen')
      });

      let newActionlist = this.getActionListBasedOnFolderCode(
        newAction,
        fldrCode
      );

      // This is removing DlDistReq action if DistRequest Exists
      if (this.gDetailDS.dlDistReqCounts === 1) {
        newActionlist = newActionlist.filter(
          items => ![670, 610].includes(items.prvValue)
        );
      }
      //This is remove Force Unlock if Lock acquire by same user
      if (this.gDetailDS.isLockByMe === 1) {
        newActionlist = newActionlist.filter(items => items.prvValue != 1280);
      }
      if (this.gDetailDS.isExplicitLock === 1) {
        newActionlist = newActionlist.filter(items => items.prvValue != 10);
      }
      return newActionlist;
    }
  }

  /**
   * The ngOnDestroy function is one of an Angular component's life-cycle methods.
   * A lifecycle hook that is called when a directive, pipe, or service is destroyed.
   * Use for any custom cleanup that needs to occur when the instance is destroyed.
   * This method destroy DetailDataSet and lookuphost, and unsubcribe the NewRecord,
   * DetailDataSet,AutoLookupDataSet and LookupResultSet of detail-component
   */
  ngOnDestroy() {
    console.log('Detail onDestroy');

    this.store.dispatch<any>(
      this.commonActions.setInputData('IsLimitAcces', false)
    );

    if (this.detailSubscriber) {
      this.detailSubscriber.unsubscribe();
    }

    if (this.limitExceptionWindowSubscriber) {
      this.limitExceptionWindowSubscriber.unsubscribe();
    }
    if (this.msgSubscriber) {
      this.msgSubscriber.unsubscribe();
    }

    if (this.approvalSubscriber) {
      this.approvalSubscriber.unsubscribe();
    }

    if (this.errorSubscriber) {
      this.errorSubscriber.unsubscribe();
    }

    if (this.cpViewMoreSubscriber) {
      this.cpViewMoreSubscriber.unsubscribe();
    }

    if (this.obsDetailDS) {
      this.obsDetailDS.unsubscribe();
    }

    if (this.dealScreenCountsSubscriber) {
      this.dealScreenCountsSubscriber.unsubscribe();
    }
    if (this.detailSubscriber) {
      this.detailSubscriber.unsubscribe();
    }

    super.ngOnDestroy();
  }

  /**
   * The ngOnInit function is one of an Angular component's life-cycle methods.
   * Life cycle methods (or hooks) in Angular components allow you to run a piece of code at
   * different stages of the life of a component.
   * The ngOnInit method is called shortly after the component is created.
   * This method cantains some specific code of Transaction-detail-component like initialize default variables,
   * lookup components, initialize reactive form dataset or fill detail etc.
   */

  ngAfterViewInit(): void {
    // debugger;
    //work for accordian

    this.createBubbleBar();
  }
  ngOnInit() {
    // debugger;
    // this.selectindex = '0';

    // th\dex = 0;
    // this.dataGrid.instance.refresh();

    /** This array consist of Exposure Grid Amount Fields */
    this.exposureGridDirectiveValues = ['exposureAmount', 'exposureAmountCv'];
    this.localizedZero = this.currencyDirectiveFunctions.localizeAmount(0, 2);

    this.hideAstericksFromLcAndMatDate = false;
    this.hideAsterick = false;
    this.isdlDistReq = false;
    this.hideBidAmounts = false;
    this.hideOrShowViewMoreButtonForCounterParty = false;
    this.hideOrShowViewMoreButtonForApplicant = false;
    this.hideOrShowViewMoreButtonForBeneficiary = false;

    this.disableIsFunded = true;
    this.approvalData = new Object() as ApprovalDetailDto;
    this.validityData = new Object() as ValidityApprovalDto;
    this.detailScreenCountsDto = new Object() as DetailScreenCountsDto;

    /** hide privilage start */
    /** This checks if Detail transaction detail lookup is open than set hidePrivilagesList = false
     * otherwise it will true means show on detailn screen
     **/
    if (
      this.store.getState().common.inputData.TranslookupOpen != undefined &&
      !this.store.getState().common.inputData.TranslookupOpen
    ) {
      this.hidePrivilagesList = this.store.getState().common.inputData.TranslookupOpen;
      this.setInputData('TranslookupOpen', true);
    }
    /** hide privilage end */
    let val = window.location.pathname
      .split('/')
      .pop()
      .toString();
    if (val != 'transaction' && val != '0') {
      if (
        this.store.getState().common.inputData.CurrentRoute ===
        window.location.pathname
      ) {
        this.gDetailDS = {};
        this.initializeDataSet();
        this.store.dispatch<any>(
          this.commonActions.setInputData('CurrentRoute', '')
        );
        this.ngOnDestroy();
        return;
      }
      this.store.dispatch<any>(
        this.commonActions.setInputData(
          'CurrentRoute',
          window.location.pathname
        )
      );
    }

    this.isShowLookupCond$.subscribe(data => {
      if (data == false) {
        if (this.limitExceptionWindowSubscriber) {
          this.limitExceptionWindowSubscriber.unsubscribe();
        }
      }
    });
    this.store.dispatch<any>(this.transactionAction.switchTab(0));

    // this.detailSubscriber = this.transactionDetailDS$.subscribe(data => {
    //   if (data && data.trxType) {
    //     this.getCollateralAndGuarantorAmount();
    //     this.getProductTypeDetails(data);
    //     this.store.dispatch<any>(
    //       this.transactionAction.setInputData('TransactionData', data)
    //     );
    //     this.store.dispatch<any>(
    //       this.transactionAction.getDealDistReq('/dldistrequest', data.sysSeq)
    //     );
    //   }
    // });

    /** Subscribing to system parameters */
    this.sysParams$.subscribe(
      (data: {
        sbcCode: any;
        avgRate: any;
        sbc: any;
        isShowApprovalValidityUponApprovalOnDeals: any;
      }) => {
        this.sysParamsCode = data.sbcCode; // this is ccyName
        this.sysParamsRate = data.avgRate; // this is avgRate
        this.sysParamsSysSeq = data.sbc; // this ccySysSeq
        this.isShowApprovalValidityUponApprovalOnDeals =
          data.isShowApprovalValidityUponApprovalOnDeals;
      }
    );

    /** Subscribing to user data */
    this.userData$.subscribe(
      (userData: {
        siteSysSeq: any;
        leSysSeq: any;
        siteName: any;
        leName: any;
        cuName: any;
      }) => {
        //commentRemoved(userData, 'User dataaaa');
        this.loggedInUserSite = userData.siteSysSeq; // Logged in user siteSysSeq
        this.loggedInUserSiteName = userData.siteName; // Logged in user Legal Entity SysSeq
        this.loggedInUserLe = userData.leSysSeq; // Logged in user siteName
        this.loggedInUserCuName = userData.cuName; // Logged in user cuName
        this.loggedInUserLeName = userData.leName; // Logged in user Legal Entity name
      }
    );

    /** TargetControls are (Angular)'s and TargetFields are (Spring)'s */
    this.siteTargetControls = 'branchSysSeq, branchName, branchCode';
    this.siteTargetFields = 'sysSeq, siteName, siteCode';
    this.lookupControlsMAp['SiteLookup'] = [
      this.siteTargetControls,
      this.siteTargetFields
    ];

    this.counterPartyTargetControls =
      'cpSysSeq, cpName, cpCode,  cityName, isDistReq';
    this.counterPartyTargetFields =
      'sysSeq,  cbname, cbcode, cityName, isDistReq';
    this.lookupControlsMAp['ctrprtyLookup'] = [
      this.counterPartyTargetControls,
      this.counterPartyTargetFields
    ];

    this.productTargetControls =
      'prodSysSeq, prodName, prodCode, lgdSysSeq, lgdName, isFunded, incdntDlIndctr,prodIncdntDlIndctr';
    this.productTargetFields =
      'sysSeq, productName, productCode, lgdSysSeq, lgdName, productCategory, incidentalDealIndicator,incidentalDealIndicator';
    this.lookupControlsMAp['productLookup'] = [
      this.productTargetControls,
      this.productTargetFields
    ];

    this.goodsTargetControls =
      'gdsSysSeq, gdsName, gdsCode, gdsIsRequiredComments';
    this.goodsTargetFields = 'sysSeq, gdsName, gdsCode, gdsIsRequiredComments';
    this.lookupControlsMAp['goodsLookup'] = [
      this.goodsTargetControls,
      this.goodsTargetFields
    ];

    this.applicantTargetControls = 'applSysSeq, applName, applCode';
    this.applicantTargetFields = 'sysSeq, appName, appCode';
    this.lookupControlsMAp['applicantLookup'] = [
      this.applicantTargetControls,
      this.applicantTargetFields
    ];

    this.beneficiaryTargetControls =
      'beneSysSeq, beneName, beneCode, beneHoCtryName';
    this.beneficiaryTargetFields = 'sysSeq, beneName, beneCode, hoCtryName';
    this.lookupControlsMAp['beneficiaryLookup'] = [
      this.beneficiaryTargetControls,
      this.beneficiaryTargetFields
    ];

    this.currencyTargetControls = 'ccySysSeq, ccyName, ccyRate';
    this.currencyTargetFields = 'sysSeq, ccyCode, avgRate';
    this.lookupControlsMAp['ccyLookup'] = [
      this.currencyTargetControls,
      this.currencyTargetFields
    ];

    this.clientTypeTargetControls = 'cttypeSysSeq, ctTypeName, cttypeCode';
    this.clientTypeTargetFields = 'sysSeq, ctName, ctCode';
    this.lookupControlsMAp['clienttypeLookup'] = [
      this.clientTypeTargetControls,
      this.clientTypeTargetFields
    ];

    this.sectorTargetControls = 'sctrSysSeq, sctrName, sctrCode';
    this.sectorTargetFields = 'sysSeq, sectorName, sectorCode';
    this.lookupControlsMAp['sectorLookup'] = [
      this.sectorTargetControls,
      this.sectorTargetFields
    ];

    this.industryTargetControls = 'indSysSeq, indName, indCode';
    this.industryTargetFields = 'sysSeq, indName, indCode';
    this.lookupControlsMAp['industryLookup'] = [
      this.industryTargetControls,
      this.industryTargetFields
    ];

    this.advBankTargetControls = 'advCbSysSeq, advCbName, advCbCode';
    this.advBankTargetFields = 'sysSeq, cbname, cbcode';
    this.lookupControlsMAp['advBankLookup'] = [
      this.advBankTargetControls,
      this.advBankTargetFields
    ];

    this.shipFromCtryTargetControls =
      'shipFromCtrySysSeq, shipFromCtryName, shipFromCtryCode';
    this.shipFromCtryTargetFields = 'sysSeq, ctryName, ctryCode';
    this.lookupControlsMAp['shipFromCtryLookup'] = [
      this.shipFromCtryTargetControls,
      this.shipFromCtryTargetFields
    ];

    this.shipToCtryTargetControls =
      'shipToCtrySysSeq, shipToCtryName, shipToCtryCode';
    this.shipToCtryTargetFields = 'sysSeq, ctryName, ctryCode';
    this.lookupControlsMAp['shipToCtryLookup'] = [
      this.shipToCtryTargetControls,
      this.shipToCtryTargetFields
    ];

    this.shipViaCtryTargetControls =
      'shipViaCtrySysSeq, shipViaCtryName, shipViaCtryCode';
    this.shipViaCtryTargetFields = 'sysSeq, ctryName, ctryCode';
    this.lookupControlsMAp['shipViaCtryLookup'] = [
      this.shipViaCtryTargetControls,
      this.shipViaCtryTargetFields
    ];

    this.shipFinalDestinationCtryControls =
      'shipFinlDestCtrySysSeq, shipFinlDestCtryName, shipFinlDestCtryCode';
    this.shipFinalDestinationCtryFields = 'sysSeq, ctryName, ctryCode';
    this.lookupControlsMAp['shipFinalDestinationCtry'] = [
      this.shipFinalDestinationCtryControls,
      this.shipFinalDestinationCtryFields
    ];

    // Site Lookup
    this.lookupComponents = [
      new ComponentItem(
        'amendmentLookup',
        TransactionAmendmentDetailLookupComponent,
        {
          lookupUrl: '/transactionamendment',
          targetControls: '',
          targetFields: ''
        }
      ),
      new ComponentItem('SiteLookup', SiteLookupComponent, {
        lookupUrl: '/site',
        targetControls: this.siteTargetControls,
        targetFields: this.siteTargetFields
      }),
      new ComponentItem('parentLookup', TransactionDetailLookupComponent, {
        lookupUrl: '/transaction',
        targetControls: '',
        targetFields: ''
      }),
      new ComponentItem('distLookup', DistributionDetailLookupComponent, {
        lookupUrl: '',
        targetControls: '',
        targetFields: ''
      }),
      // Counter Party Lookup
      new ComponentItem('ctrprtyLookup', CounterpartyLookupComponent, {
        lookupUrl: '/counterparty',
        targetControls: this.counterPartyTargetControls,
        targetFields: this.counterPartyTargetFields,
        onValueChange: this.viewMoreDataMapToGDetailDS.bind(this),
        fromComponent: this,
        case: 'counterparty'
      }),

      // Product Lookup
      new ComponentItem('productLookup', ProductLookupComponent, {
        lookupUrl: '/product',
        targetControls: this.productTargetControls,
        targetFields: this.productTargetFields
      }),

      // Goods Lookup
      new ComponentItem('goodsLookup', GoodsLookupComponent, {
        lookupUrl: '/goods',
        targetControls: this.goodsTargetControls,
        targetFields: this.goodsTargetFields
      }),

      // Applicant Lookup
      new ComponentItem('applicantLookup', ApplicantLookupComponent, {
        lookupUrl: '/applicant',
        targetControls: this.applicantTargetControls,
        targetFields: this.applicantTargetFields
      }),

      // Beneficiary Lookup
      new ComponentItem('beneficiaryLookup', BeneficiaryLookupComponent, {
        lookupUrl: '/beneficiary',
        targetControls: this.beneficiaryTargetControls,
        targetFields: this.beneficiaryTargetFields
      }),

      // Currency Lookup
      new ComponentItem('ccyLookup', CurrencyLookupComponent, {
        lookupUrl: '/currency',
        targetControls: this.currencyTargetControls,
        targetFields: this.currencyTargetFields
      }),

      // Client Type Lookup
      new ComponentItem('clienttypeLookup', ClientTypeLookupComponent, {
        lookupUrl: '/clienttype',
        targetControls: this.clientTypeTargetControls,
        targetFields: this.clientTypeTargetFields
      }),

      // Sector Lookup
      new ComponentItem('sectorLookup', SectorLookupComponent, {
        lookupUrl: '/sector',
        targetControls: this.sectorTargetControls,
        targetFields: this.sectorTargetFields
      }),

      // Adivising Bank Lookup
      new ComponentItem('advBankLookup', CounterpartyLookupComponent, {
        lookupUrl: '/counterparty',
        targetControls: this.advBankTargetControls,
        targetFields: this.advBankTargetFields
      }),

      // Industry Lookup
      new ComponentItem('industryLookup', IndustryLookupComponent, {
        lookupUrl: '/industry',
        targetControls: this.industryTargetControls,
        targetFields: this.industryTargetFields
      }),

      // Shipment From Country lookup
      new ComponentItem('shipFromCtryLookup', CountryLookupComponent, {
        lookupUrl: '/country',
        targetControls: this.shipFromCtryTargetControls,
        targetFields: this.shipFromCtryTargetFields
      }),

      // Shipment To Country Lookup
      new ComponentItem('shipToCtryLookup', CountryLookupComponent, {
        lookupUrl: '/country',
        targetControls: this.shipToCtryTargetControls,
        targetFields: this.shipToCtryTargetFields
      }),

      // Shipment Via Country Lookup
      new ComponentItem('shipViaCtryLookup', CountryLookupComponent, {
        lookupUrl: '/country',
        targetControls: this.shipViaCtryTargetControls,
        targetFields: this.shipViaCtryTargetFields
      }),

      // Shipment Final Destination Ctry Name Lookup
      new ComponentItem('shipFinalDestinationCtry', CountryLookupComponent, {
        lookupUrl: '/country',
        targetControls: this.shipFinalDestinationCtryControls,
        targetFields: this.shipFinalDestinationCtryFields
      }),

      // View More Details Link -> Below Counter Party Code
      new ComponentItem('viewMoreDetails', ViewMoreDetailComponent, {
        lookupUrl: '/viewmoredetails',
        targetControls: this.viewMoreDetailControls,
        targetFields: this.viewMoreDetailFields
      }),

      // View More Details Link -> Below Beneficiary Party Code
      new ComponentItem(
        'beneficiaryViewMoreDetails',
        ViewMoreBeneficiaryComponent,
        {
          lookupUrl: '/beneficiaryViewMoreDetails',
          targetControls: this.beneViewMoreDetailControls,
          targetFields: this.beneViewMoreDetailFields
        }
      ),

      // View More Details Link -> Below Applicant Party Code
      new ComponentItem(
        'applicantViewMoreDetails',
        ViewMoreApplicantComponent,
        {
          lookupUrl: '/applicantViewMoreDetails',
          targetControls: this.applViewMoreDetailControls,
          targetFields: this.applViewMoreDetailFields
        }
      ),

      new ComponentItem('insertCommentWindow', InsertCommentPopupComponent, {
        commentUrl:
          '/comment/' + this.store.getState().common.inputData.sysSeq + '/grid',
        targetControls: this.insertCommentControls,
        targetFields: this.insertCommentFields
      }),

      // Rebound Request
      new ComponentItem('reboundCommentWindow', ReboundRequestPopupComponent, {
        commentUrl:
          '/comment/' + this.store.getState().common.inputData.sysSeq + '/grid',
        targetControls: this.reboundCommentControls,
        targetFields: this.reboundCommentFields
      }),

      // App/Bene Comment
      new ComponentItem('App/BeneCommentWindow', ViewAppbeneCommentComponent, {
        commentUrl:
          '/comment/' + this.store.getState().common.inputData.sysSeq + '/grid',
        targetControls: '',
        targetFields: ''
      }),

      new ComponentItem('viewCommentWindow', ViewCommentComponent, {
        commentUrl:
          '/comment/' + this.store.getState().common.inputData.sysSeq + '/grid',
        targetControls: this.viewCommentControls,
        targetFields: this.viewCommentFields
      }),

      new ComponentItem('lacLookup', LacCheckComponent, {
        lookupUrl: '',
        targetControls: '',
        targetFields: ''
      }),

      new ComponentItem('autoApprovalAudit', AutoApprovalAuditComponent, {
        lookupUrl: '',
        targetControls: '',
        targetFields: ''
      }),

      new ComponentItem(
        'requestExcessApprovalLookup',
        ExcessApprovalRequestComponent,
        {
          lookupUrl: '/excessapprovalrequest',
          targetControls: '',
          targetFields: ''
        }
      ),
      new ComponentItem('limitExcess', LimitExcessViolationComponent, {
        lookupUrl: '',
        targetControls: '',
        targetFields: ''
      }),
      new ComponentItem(
        'dealDistReqLookup',
        DealDistributionRequestLookupComponent,
        {
          lookupUrl: '',
          targetControls: '',
          targetFields: ''
        }
      ),
      new ComponentItem('bookedDealGridLookup', DealLookupGridComponent, {
        lookupUrl: '',
        targetControls: '',
        targetFields: ''
      }),
      new ComponentItem('bidSummaryLookup', DealSummaryLookupComponent, {
        lookupUrl: '',
        targetControls: '',
        targetFields: ''
      }),
      new ComponentItem('validityOfApproval', ValidityOfApprovalComponent, {
        lookupUrl: '',
        targetControls: '',
        targetFields: ''
      }),
      new ComponentItem('valueDate', ValueDateLookupComponent, {
        lookupUrl: '',
        targetControls: '',
        targetFields: ''
      }),
      new ComponentItem('bookedDistributions', DealDistBookedGridComponent, {
        lookupUrl: '/distribution',
        targetControls: '',
        targetFields: ''
      }),

      new ComponentItem('reservationLookup', ReservedLimitLookupComponent, {
        lookupUrl: '/counterparty',
        targetControls: '',
        targetFields: ''
      }),

      new ComponentItem('viewApprExcptns', ApprovedExceptionsComponent, {
        lookupUrl:
          '/limitcheck' +
          this.store.getState().common.inputData.actionUrl +
          '/' +
          this.store.getState().common.inputData.sysSeq +
          '/appviolations',
        targetControls: '',
        targetFields: ''
      })
    ];

    this.productCategoryType = this.getProductCategoryType();
    this.bidOrCredit = this.getBidOrCredit();
    this.incidentalDeal = this.getIncidentalDeal();
    this.openEndedTenor = this.getOpenEndedTenor();
    this.gDetailDS = new Object() as Transaction;
    // this. hideExposureAccordionBasedOnStatus = false;
    this.getDetail();
    this.initializeDataSet();
    this.transccyName = this.gDetailForm.controls['ccyName'].value;
    this.bussinessValidationSubmit = false;
    this.forViewMoreChange();
  }

  /**This method get detail when click on any record in the list
   *the check where the data is belong any specific group or not
   * @param {e} Information about the event that caused the function's execution.
   */
  getDetail = () => {
    this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
    let newWindowSysSeq = this.store.getState().common.inputData
      .newWindowSysSeq;

    const { sysSeq } = this.store.getState().common.inputData;

    if (this.store.getState().common.inputData.sysSeq !== 0) {
      this.store.dispatch<any>(this.commonActions.getDetail(this.constructor));
    } else if (newWindowSysSeq) {
      this.store.dispatch<any>(this.commonActions.getDetail(this.constructor));
    } else {
      this.localCreate();
    }
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  };

  localCreate = () => {
    this.isIncdentalDealIndicatorChange = false;
    this.create();
  };
  create = () => {
    this.store.dispatch<any>(this.commonActions.isNewRecord(true));
    // this.gIsNew = true;
    this.gDetailDS = new Object() as Transaction;
    this.gDetailDS.ccyName = this.sysParamsCode;
    this.initializeDataSet();
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
    this.store.dispatch<any>(this.transactionAction.loadDealExposureGrid(null));

    if (
      this.store.getState().common.inputData.tableId === TableEnums.DISTRIBUTION
    ) {
      this.Down(1);
    } else {
      this.Down(0); // fixation for bug no 870....Performing the New action for any record does not take display view to the Detail
    }
    // this.gDetailDS.rateUnit = 1;
  };

  getCollateralAndGuarantorAmount() {
    if (
      this.gDetailDS.sysSeq !== '' &&
      this.gDetailDS !== undefined &&
      this.gDetailDS.sysSeq !== undefined
    )
      this.dataService
        .getCollateralAndGuarantorAmount('/transaction', this.gDetailDS.sysSeq)
        .subscribe(data => {
          this.Coll_Guar_Amount = data.data;
          this.store.dispatch<any>(
            this.commonActions.setInputData(
              'CollateralGurantourAmountSum',
              data.data
            )
          );
        });
  }

  delete = () => {
    return Promise.all([
      this.store.dispatch<any>(this.commonActions.deleteRecord())
    ]).then(() => {
      if (!this.store.getState().common.isActionError) {
        setTimeout(() => {
          this.store.dispatch<any>(this.commonActions.isNewRecord(true));
          //this.showGrid();
          this.store.dispatch<any>(this.commonActions.isNewRecord(false));
        }, 100);
      }
      this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
    });
  };

  getExcessViolationWindow = () => {
    this.limitExceptionWindowSubscriber = this.limitExceptionWindow$.subscribe(
      data => {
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

  // confirmationPopup() {
  //   let result = confirm('Are you sure you want to perform this action?', '');
  //   result.then(dialogResult => {
  //     if (dialogResult) {
  //       this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
  //       this.gDetailDS = this.gDetailForm.value;

  //       this.reserveLimit();

  //       this.store.dispatch<any>(
  //         this.commonActions.setInputData('isMoveToGrid', true)
  //       );
  //       this.submitted = false;
  //     }
  //   });
  // }

  getBidDetail(sysSeq: number) {
    if (sysSeq) {
      this.dataService.getDetail('/transaction', sysSeq).subscribe(data => {
        this.BidModel = data.corrdata;
        this.setVldProps(data.corrdata);
      });
    }
  }

  // for bid validations on FE
  setVldProps(model) {
    this.bidAmountCV = model.balAmountCv;
    this.bidTenorPeriod = model.deffPyDays;
    this.bidDocDays = model.docDays;
    this.bidMatDate = this.datePipe.transform(model.matDate, 'yyyy-MM-dd');
    this.bidInProcess = model.bidInprocessAmountCv;

    this.bidStDate = this.datePipe.transform(model.stDate, 'yyyy-MM-dd');
    if (model.contrRefNo) {
      this.bidContrRefNo = model.contrRefNo;
    }
  }

  // unReserveLimitconfirmationPopup() {
  //   let result = confirm('Are you sure you want to perform this action?', '');
  //   result.then(dialogResult => {
  //     if (dialogResult) {
  //       this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
  //       this.gDetailDS = this.gDetailForm.value;
  //       this.unReserve();
  //       this.store.dispatch<any>(
  //         this.commonActions.setInputData('isMoveToGrid', true)
  //       );
  //       this.submitted = false;
  //     }
  //   });
  // }

  moveToTab(where, msCount?) {
    // debugger;
    if (msCount === 0 || msCount === null) {
      return;
    }
    let url = '';
    let index = 0;
    switch (where) {
      case 'G':
        url = 'guarantor';
        index = 2;
        break;
      case 'C':
        url = 'collateral';
        index = 1;
        break;
      case 'P':
        url = 'payment';
        index = 4;
        break;
    }
    this.store.dispatch<any>(this.transactionAction.switchTab(index));
    // this.router.navigate([url], {
    //   relativeTo: this.activatedRoute,
    //   skipLocationChange: false
    // });

    // this.router.navigate(['/corrrisk/operations/distribution', 0]);
    // this.router.navigate(
    //   [
    //     AppLinks.BASE_APP_URL +
    //       e.data.routerPath +
    //       e.data.actionUrl +
    //       '/' +
    //       e.data.sysSeq
    //   ],
    //   { skipLocationChange: false }
    // );
  }

  // unboundConfirmationPopup() {
  //   let result = confirm(
  //     'Limits were reserved / blocked for this deal,do you wish to unreserve / unblock the limits as well ?',
  //     ''
  //   );
  //   this.gDetailDS = this.gDetailForm.value;
  //   result.then(dialogResult => {
  //     if (dialogResult) {
  //     } else {
  //       this.gDetailDS.isResrvLmt = 0;
  //     }
  //     this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
  //     this.unbound();
  //     this.store.dispatch<any>(
  //       this.commonActions.setInputData('isMoveToGrid', true)
  //     );
  //     this.submitted = false;
  //   });
  // }

  /**
   * This will distribute pending deal request
   */
  distributeDeal = dealType => {
    debugger;
    this.store.dispatch<any>(
      this.commonActions.setInputData('DealData', this.gDetailForm.value)
    );

    this.store.dispatch<any>(this.transactionAction.isDealType(dealType));

    this.store.dispatch(
      this.commonActions.setInputData('isDealDistribution', true)
    );

    this.router.navigate(['/corrrisk/operations/distribution', 0]);
  };

  setBidValues = () => {
    if (!this.store.getState().common.isNewRecord) {
      return;
    }

    this.detailScreenCountsDto = new Object() as DetailScreenCountsDto;

    // let calculatedAmountForCredit =
    //   this.currencyDirectiveFunctions.convertToSimpleValue(
    //     this.gDetailForm.controls['balAmountCv'].value
    //   ) -
    //   this.currencyDirectiveFunctions.convertToSimpleValue(
    //     this.gDetailForm.controls['bidInProcessMatSchAmountCv'].value
    //   );

    // calculatedAmountForCredit = this.currencyDirectiveFunctions.localizeAmount(
    //   calculatedAmountForCredit,
    //   2
    // );

    this.bidAmountCV = this.gDetailForm.controls['balAmountCv'].value;
    this.bidTenorPeriod = this.gDetailForm.controls['deffPyDays'].value;
    this.bidDocDays = this.gDetailForm.controls['docDays'].value;
    this.bidMatDate = this.gDetailForm.controls['matDate'].value;
    this.bidStDate = this.gDetailForm.controls['stDate'].value;
    this.bidContrRefNo = this.gDetailForm.controls['contrRefNo'].value;
    this.bidInProcess = this.gDetailForm.controls['bidInprocessAmountCv'].value;

    this.gDetailForm.controls['bidTrxSysSeq'].setValue(this.gDetailDS.sysSeq);
    this.gDetailForm.controls['sysSeq'].setValue(null);
    this.gDetailForm.controls['secStatus'].setValue('');
    this.gDetailForm.controls['secStatusDescr'].setValue('');

    this.gDetailForm.controls['isBidDeal'].setValue(0);

    this.gDetailForm.controls['valueDate'].setValue(null);
    this.gDetailForm.controls['appValDate'].setValue(null);

    this.gDetailForm.controls['postedPaymentCount'].setValue(0);
    this.gDetailForm.controls['inProcessPaymentCount'].setValue(0);

    // payment fields
    this.gDetailDS.postedPaymentAmount = this.localizedZero;

    this.gDetailForm.controls['postedPaymentAmount'].setValue(
      this.localizedZero
    );

    this.gDetailDS.postedPaymentAmountCv = this.localizedZero;

    this.gDetailForm.controls['postedPaymentAmountCv'].setValue(
      this.localizedZero
    );

    this.gDetailDS.inProcessPaymentAmount = this.localizedZero;

    this.gDetailForm.controls['inProcessPaymentAmount'].setValue(
      this.localizedZero
    );

    this.gDetailDS.inProcessPaymentAmountCv = this.localizedZero;

    this.gDetailForm.controls['inProcessPaymentAmountCv'].setValue(
      this.localizedZero
    );
    // payment fields

    this.gDetailForm.controls['maxTrxAmount'].setValue(
      this.gDetailForm.controls['balAmountCv'].value
    );
    this.gDetailForm.controls['amount'].setValue(
      this.gDetailForm.controls['balAmountCv'].value
    );

    this.gDetailForm.controls['maxTrxAmountCv'].setValue(
      this.gDetailForm.controls['balAmountCv'].value
    );
    this.gDetailForm.controls['amountCv'].setValue(
      this.gDetailForm.controls['balAmountCv'].value
    );

    // Deal Dist Request section will hide
    this.isdlDistReq = false;
  };

  disableBidControls = () => {
    this.disableBidFields = true;
  };

  disableReboundWithReserveControls = () => {
    this.disableReboundWithReserveFields = true;
  };

  moveToGridOnActionPrfrm() {
    this.errorSubscriber = this.$errorMsg.subscribe(msg => {
      if (msg != null) {
        let isMoveToGrid = this.store.getState().common.inputData.isMoveToGrid;

        if (msg.includes('parentLookupGridLoaded') && this.openParentLookup) {
          this.openParentLookup = false;
          let sysSeq = msg.split(',')[1];

          this.store.dispatch<any>(
            this.commonActions.setInputData(
              'prevSysSeq',
              this.store.getState().common.inputData.sysSeq
            )
          );

          this.store.dispatch<any>(
            this.transactionAction.getTransDetailLookup('/transaction', sysSeq)
          );

          this.ShowLookup(
            'parentLookup',
            this.store.getState().common.csLookupObject.lookupArgs
          );

          this.store.dispatch<any>(this.commonActions.errormsg(''));

          return;
        } else if (
          msg.includes('amendmentLookupGridLoaded') &&
          this.openParentLookup
        ) {
          this.openParentLookup = false;
          let sysSeq = msg.split(',')[1];

          this.store.dispatch<any>(
            this.commonActions.setInputData(
              'prevSysSeq',
              this.store.getState().common.inputData.sysSeq
            )
          );

          this.store.dispatch<any>(
            this.transactionAction.getTransDetailLookup(
              '/transactionamendment',
              sysSeq
            )
          );

          this.ShowLookup(
            'amendmentLookup',
            this.store.getState().common.csLookupObject.lookupArgs
          );

          this.store.dispatch<any>(this.commonActions.errormsg(''));

          return;
        } else if (msg.includes('distLookupGridLoaded')) {
          let sysSeq = msg.split(',')[1];

          if (sysSeq) {
            this.store.dispatch<any>(
              this.commonActions.setInputData(
                'parentCcyCode',
                this.gDetailDS.ccyName
              )
            );
            this.store.dispatch<any>(this.transactionAction.isDealType(true));
            this.store.dispatch<any>(
              this.transactionAction.getDealInfo(
                OperationCommonEnums.TRANSACTION_DIST_URL,
                sysSeq
              )
            );
            this.store.dispatch<any>(
              this.transactionAction.getDistDetailGrid('/distribution', sysSeq)
            );
          }
          this.ShowLookup('distLookup');
          this.store.dispatch<any>(this.commonActions.errormsg(''));
          return;
        }

        if (
          msg.includes('Comment add') &&
          (this.gDetailDS.appComments || this.gDetailDS.beneComments)
        ) {
          this.showAppBeneCommentWindow('App/BeneCommentWindow');
        }

        if (msg.includes('successfully') && isMoveToGrid) {
          this.store.dispatch<any>(
            this.commonActions.setInputData('isMoveToGrid', false)
          );
          if (msg.toLowerCase().includes('first')) {
            return;
          }
          this.showGrid();
        }
          // // accordion create new case for hide accordions
        let isErrorInResponse = this.store.getState().common.inputData.isErrorInResponse;
        if(isErrorInResponse){
          this.store.dispatch<any>(this.commonActions.setInputData('isErrorInResponse',false))
          this.hideAccordians()
        }
        else{
          this.showAccordians()

        }
        this.route.paramMap.subscribe((params)=>{
          let id = +params.get('id')
          if(id === 0){
          this.hideAccordians()

          }

        })
      }
    });
  }

  setMap() {
    this.detailLocalizeAmountMap = {
      amount: 2,
      amountCv: 2,
      maxTrxAmount: 2,
      maxTrxAmountCv: 2,
      balAmount: 2,
      balAmountCv: 2,
      tolAmount: 2,
      tolAmountCv: 2,
      feeAmt: 2,
      feeAmtCntrval: 2,
      anulizeFeeBpa: 2,
      anulizeFee: 2,
      anulizeFeeCntrval: 2,
      totalGrosMrgn: 2,
      totalGrosMrgnCntrval: 2,
      totalNetMrgn: 2,
      totalNetMrgnCntrval: 2,
      bidDetchAmount: 2,
      bidDetchAmountCv: 2,
      bidInprocessAmount: 2,
      bidInprocessAmountCv: 2,
      postedPaymentAmount: 2,
      postedPaymentAmountCv: 2,
      inProcessPaymentAmount: 2,
      inProcessPaymentAmountCv: 2,
      guarantorAmountCv: 2,
      collateralAmountCv: 2
    };
  }

  //////////////////
  approveDeal(BidOrCredit) {
    if (BidOrCredit === 1) {
      this.store.dispatch(
        this.commonActions.setOperationActionType('BidApproved')
      );
      this.showValidityOfApprovalWindow('validityOfApproval');
    } else if (
      this.isShowApprovalValidityUponApprovalOnDeals === 1 &&
      BidOrCredit === 0
    ) {
      this.store.dispatch(
        this.commonActions.setOperationActionType('BidApproved')
      );
      this.showValidityOfApprovalWindow('validityOfApproval');
    } else {
      this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
      this.store.dispatch<any>(
        this.commonActions.setInputData('isBid', BidOrCredit)
      );
      this.gDetailDS = this.gDetailForm.value;
      this.approve();
    }
  }
  /////////////////////

  resetValues() {
    this.currencyDirectiveFunctions.resetTheValues(
      this.transValuesChangeFromDirective,
      this.gDetailForm
    );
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

  /**
   * onSubmit function that is executed After form submit event is occured.
   * check if the data is valid and perfomes desired event
   * @param {e}
   */

  onSubmit(e: string) {
    let values = [
      'amount',
      'amountCv',
      'maxTrxAmount',
      'maxTrxAmountCv',
      'balAmount',
      'balAmountCv',
      'tolAmount',
      'tolAmountCv',
      'feeAmt',
      'feeAmtCntrval',
      'anulizeFeeBpa',
      'anulizeFee',
      'anulizeFeeCntrval',
      'totalGrosMrgn',
      'totalGrosMrgnCntrval',
      'totalNetMrgn',
      'totalNetMrgnCntrval',
      'bidDetchAmount',
      'bidDetchAmountCv',
      'bidInprocessAmount',
      'bidInprocessAmountCv',
      'postedPaymentAmount',
      'postedPaymentAmountCv',
      'inProcessPaymentAmount',
      'inProcessPaymentAmountCv',
      'guarantorAmountCv',
      'collateralAmountCv'
    ];

    let notNull = ['deffPyDays', 'docDays', 'postvTlrnce', 'negtvTlrnce'];

    notNull.forEach(element => {
      if (this.gDetailForm.controls[element].value) {
      } else {
        this.gDetailForm.controls[element].setValue(0);
      }
    });

    values.forEach(element => {
      this.currencyDirectiveFunctions.savePreviousValues(
        element,
        this.transValuesChangeFromDirective,
        this.gDetailForm
      );
    });

    if (e !== undefined && e === 'save') {
      this.submitted = true;
      if (this.gDetailForm.invalid) {
        this.resetValues();
        return;
      }
      this.store.dispatch<any>(this.commonActions.setLoadVisible(true));

      if (
        this.isMandatoryDealTenorPeriod === 1 &&
        this.gDetailForm.controls['deffPyDays'].value <= 0
      ) {
        this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        return;
      }

      this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
      this.gDetailDS = this.gDetailForm.value;
      this.setToGDetailDS();

      if (this.bussinessValidationSubmit) {
        notify(this.corrLocalize('ValidationFailure'));
        this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        this.resetValues();
        return;
      }

      if (this.validateAmount_CumulativeExposureException()) {
        notify(this.corrLocalize('ErrorMessageForCumulativeExposureException'));
        this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        this.resetValues();
        return;
      }

      if (this.dealCommon.ErrorForAmountByBidAmount.isError) {
        notify(this.corrLocalize('ValidationFailure'));
        this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        this.resetValues();
        return;
      }

      this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
      this.gDetailDS.isRefrReq = this.gDetailDS.isRefrReq ? 1 : 0;
      this.gDetailDS.isReservationReq = this.gDetailDS.isReservationReq ? 1 : 0;
      this.gDetailDS.dayLightSaving = this.gDetailDS.dayLightSaving ? 1 : 0;

      this.gDetailDS.colReduceFromTransAmount = this.gDetailDS
        .colReduceFromTransAmount
        ? 1
        : 0;
      if (this.gDetailDS.gdsIsRequiredComments === 1) {
        this.store.dispatch<any>(
          this.commonActions.setInputData('isGoodChange', true)
        );
      }
      //work for accordian

      // this.showAccordians();

      this.save();
      this.resetValues();
      this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
      this.submitted = false;

      return;
    }
    if (e !== undefined && e === 'cancel') {
      this.cancel();
      return;
    }
    switch (this.gActionSelected) {
      case this.corrLocalize(TaskConstant.SAVE):
        this.submitted = true;
        if (this.gDetailForm.invalid) {
          this.resetValues();
          return;
        }
        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));

        if (
          this.isMandatoryDealTenorPeriod === 1 &&
          this.gDetailForm.controls['deffPyDays'].value <= 0
        ) {
          this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
          this.resetValues();
          return;
        }

        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        this.gDetailDS = this.gDetailForm.value;
        this.setToGDetailDS();

        if (this.bussinessValidationSubmit) {
          notify(this.corrLocalize('ValidationFailure'));
          this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
          this.resetValues();
          return;
        }

        if (this.validateAmount_CumulativeExposureException()) {
          notify(
            this.corrLocalize('ErrorMessageForCumulativeExposureException')
          );
          this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
          this.resetValues();
          return;
        }

        if (this.dealCommon.ErrorForAmountByBidAmount.isError) {
          notify(this.corrLocalize('ValidationFailure'));
          this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
          this.resetValues();
          return;
        }

        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        this.gDetailDS.isRefrReq = this.gDetailDS.isRefrReq ? 1 : 0;
        this.gDetailDS.isReservationReq = this.gDetailDS.isReservationReq
          ? 1
          : 0;
        this.gDetailDS.dayLightSaving = this.gDetailDS.dayLightSaving ? 1 : 0;

        this.gDetailDS.colReduceFromTransAmount = this.gDetailDS
          .colReduceFromTransAmount
          ? 1
          : 0;
        if (this.gDetailDS.gdsIsRequiredComments === 1) {
          this.store.dispatch<any>(
            this.commonActions.setInputData('isGoodChange', true)
          );
        }
        //work for accordian

        // this.showAccordians();

        this.save();
        this.resetValues();
        this.submitted = false;
        break;

      case this.corrLocalize(TaskConstant.UPDATE):
        this.submitted = true;
        if (this.gDetailForm.invalid) {
          this.resetValues();
          return;
        }

        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        if (
          this.isMandatoryDealTenorPeriod === 1 &&
          this.gDetailForm.controls['deffPyDays'].value <= 0
        ) {
          this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
          this.resetValues();
          return;
        }
        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));

        this.gDetailDS = this.gDetailForm.value;
        this.setToGDetailDS();
        this.gDetailDS.isRefrReq = this.gDetailDS.isRefrReq ? 1 : 0;
        this.gDetailDS.isReservationReq = this.gDetailDS.isReservationReq
          ? 1
          : 0;
        this.gDetailDS.dayLightSaving = this.gDetailDS.dayLightSaving ? 1 : 0;

        this.gDetailDS.colReduceFromTransAmount = this.gDetailDS
          .colReduceFromTransAmount
          ? 1
          : 0;

        if (this.bussinessValidationSubmit) {
          notify(this.corrLocalize('ValidationFailure'));
          this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
          this.resetValues();
          return;
        }

        if (this.validateAmount_CumulativeExposureException()) {
          notify(
            this.corrLocalize('ErrorMessageForCumulativeExposureException')
          );
          this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
          this.resetValues();
          return;
        }

        if (this.dealCommon.ErrorForAmountByBidAmount.isError) {
          notify(this.corrLocalize('ValidationFailure'));
          this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
          this.resetValues();
          return;
        }

        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        if (this.checkGuarantorAmountAndCollateralAmount()) {
          // if (this.gDetailDS.gdsIsRequiredComments == 1) {
          //   this.store.dispatch<any>(
          //     this.commonActions.setInputData('dataTrx', this.gDetailDS)
          //   );
          //   this.displayInsertViewCommentwindow();
          //   this.currencyDirectiveFunctions.resetTheValues(
          //     this.transValuesChangeFromDirective,
          //     this.gDetailForm
          //   );
          //   this.submitted = false;
          // }

          //else {
          if (
            this.oldGoodSysSeq !== this.gDetailDS.gdsSysSeq &&
            this.gDetailDS.gdsIsRequiredComments === 1
          ) {
            this.store.dispatch<any>(
              this.commonActions.setInputData('isGoodChange', true)
            );
          }

          this.update();
          this.resetValues();
          this.submitted = false;
          // }
        }
        break;
      case this.corrLocalize(TaskConstant.COMMENT):
        // this.store.dispatch(
        //   this.commonActions.setInputData('InsComtType', 'T')
        // );
        // this.insertCommentShowLookup('viewCommentWindow');
        this.dealComment();
        break;

      case this.corrLocalize(TaskConstant.REBOUND):
        // this.submitted = true;
        // if (this.gDetailForm.invalid) {
        //   this.resetValues();
        //   return;
        // }
        // this.store.dispatch(
        //   this.commonActions.setInputData('InsComtType', this.gDetailDS.trxType)
        // );
        // this.store.dispatch<any>(
        //   this.commonActions.setInputData('isMoveToGrid', true)
        // );
        // this.insertCommentShowLookup('reboundCommentWindow');

        // this.submitted = false;
        this.dealRebound();
        break;

      case this.corrLocalize(TaskConstant.DECLINE):
        // this.submitted = true;
        // if (this.gDetailForm.invalid) {
        //   this.resetValues();
        //   return;
        // }

        // this.store.dispatch(
        //   this.commonActions.setInputData('InsComtType', 'T')
        // );
        // this.viewCommentShowLookup('viewCommentWindow');
        // this.store.dispatch(
        //   this.commonActions.setOperationActionType('Decline')
        // );

        // this.submitted = false;
        this.dealDecline(this.gDetailDS.trxType);
        break;

      case this.corrLocalize(TaskConstant.RESUBMIT):
        // this.gDetailDS = this.gDetailForm.value;
        // console.log(this.gDetailDS, 'gDetail');

        // if (this.gDetailDS.appComments || this.gDetailDS.beneComments) {
        //   this.store.dispatch(
        //     this.commonActions.setOperationActionType('ReSubmit')
        //   );
        //   this.showAppBeneCommentWindow('App/BeneCommentWindow');
        //   this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        // } else {
        //   console.log('else case');
        //   this.resubmit();
        //   this.store.dispatch<any>(
        //     this.commonActions.setInputData('isMoveToGrid', true)
        //   );
        // }
        this.dealResubmit();
        break;
      case this.corrLocalize(TaskConstant.DELETE):
        this.store.dispatch<any>(
          this.commonActions.setInputData('isMoveToGrid', true)
        );
        this.goSelectedAction();
        break;
      case this.corrLocalize(TaskConstant.SUBMIT):
        // this.submitted = true;
        // if (this.gDetailForm.invalid) {
        //   this.resetValues();
        //   return;
        // }
        // this.gDetailDS = this.gDetailForm.value;
        // console.log(this.gDetailDS, 'gDetail');

        // if (this.gDetailDS.appComments || this.gDetailDS.beneComments) {
        //   this.store.dispatch(
        //     this.commonActions.setOperationActionType('Submit')
        //   );
        //   this.showAppBeneCommentWindow('App/BeneCommentWindow');
        //   this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        // } else {
        //   console.log('else case');
        //   this.submit();
        //   this.store.dispatch<any>(
        //     this.commonActions.setInputData('isMoveToGrid', true)
        //   );
        // }

        // this.store.dispatch<any>(
        //   this.commonActions.setInputData('isMoveToGrid', true)
        // );
        // this.submitted = false;
        this.dealSubmit();
        break;

      case this.corrLocalize(TaskConstant.PULLBACK):
        // this.submitted = true;
        // if (this.gDetailForm.invalid) {
        //   this.resetValues();
        //   return;
        // }

        // this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        // this.gDetailDS = this.gDetailForm.value;
        // this.pullBack();

        // this.store.dispatch<any>(
        //   this.commonActions.setInputData('isMoveToGrid', true)
        // );
        // this.submitted = false;
        this.dealPullBack();
        break;

      case this.corrLocalize(TaskConstant.MATURED):
        // this.submitted = true;
        // if (this.gDetailForm.invalid) {
        //   this.resetValues();
        //   return;
        // }

        // this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        // this.gDetailDS = this.gDetailForm.value;
        // this.matured();

        // this.store.dispatch<any>(
        //   this.commonActions.setInputData('isMoveToGrid', true)
        // );
        // this.submitted = false;
        this.dealMatured();
        break;

      case this.corrLocalize(TaskConstant.BOOK):
        // this.submitted = true;
        // if (this.gDetailForm.invalid) {
        //   this.resetValues();
        //   return;
        // }
        // // debugger
        // this.bidOrCredit = this.gDetailForm.controls['isBidDeal'].value;
        // if (this.bidOrCredit === 1) {
        //   this.book();
        // } else {
        //   this.showValueDateWindow('valueDate');
        // }
        // this.gDetailDS = this.gDetailForm.value;

        // this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        // this.gDetailDS = this.gDetailForm.value;

        // this.store.dispatch<any>(
        //   this.commonActions.setInputData('isMoveToGrid', true)
        // );
        // this.submitted = false;
        this.dealBook();
        break;

      case this.corrLocalize(TaskConstant.APPROVE):
        this.submitted = true;
        let bidOrCredit = this.gDetailForm.controls['isBidDeal'].value;

        if (this.gDetailForm.invalid) {
          this.resetValues();
          return;
        }
        /**
         * Discuss with Asad Ghouri 25/sep/2020
         */
        if (this.gDetailForm.controls['isDistReq'].value == 1) {
          this.ShowDialogBoxOnApproveDeal();
        } else {
          this.approveDeal(bidOrCredit);
          this.store.dispatch<any>(
            this.commonActions.setInputData('isMoveToGrid', true)
          );
        }
        this.submitted = false;
        break;

      case this.corrLocalize(TaskConstant.CANCELRECORD):
        // this.submitted = true;
        // if (this.gDetailForm.invalid) {
        //   this.resetValues();
        //   return;
        // }
        // this.store.dispatch(
        //   this.commonActions.setInputData('InsComtType', 'T')
        // );
        // this.viewCommentShowLookup('viewCommentWindow');
        // this.store.dispatch(
        //   this.commonActions.setOperationActionType('CancelRecord')
        // );

        // // this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        // // this.gDetailDS = this.gDetailForm.value;
        // // this.cancelRecord();
        // this.submitted = false;
        this.dealCancelRecord(DealTypeEnums.T);
        break;

      case this.corrLocalize(TaskConstant.RESERVELIMIT):
        // this.submitted = true;
        // if (this.gDetailForm.invalid) {
        //   this.resetValues();
        //   return;
        // }
        // this.confirmationPopup();
        this.dealReserveLimit();
        break;

      //Now this action based on rebound popup window

      // case this.corrLocalize(TaskConstant.REBOUNDRESERVELIMIT):
      //   this.submitted = true;
      //   if (this.gDetailForm.invalid) {
      //     return;
      //   }

      //   this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
      //   this.gDetailDS = this.gDetailForm.value;
      //   this.reboundReserveLimit();
      //   this.submitted = false;
      //   break;

      case this.corrLocalize(TaskConstant.UNBOUND):
        // this.submitted = true;
        // if (this.gDetailForm.invalid) {
        //   this.resetValues();
        //   return;
        // }

        // this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        // this.gDetailDS = this.gDetailForm.value;
        // console.log(this.gDetailDS, 'dataa');
        // if (this.gDetailDS.status === 850) {
        //   this.unboundConfirmationPopup();
        // } else {
        //   this.unbound();
        // }

        // this.store.dispatch<any>(
        //   this.commonActions.setInputData('isMoveToGrid', true)
        // );
        // this.submitted = false;
        this.dealUnbound();
        break;

      case this.corrLocalize(TaskConstant.ROLLBACK):
        this.submitted = true;
        if (this.gDetailForm.invalid) {
          this.resetValues();
          return;
        }

        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        this.gDetailDS = this.gDetailForm.value;

        if (this.gDetailDS.statusDescr === 'First Approve') {
          this.validityData.sysSeq = this.gDetailForm.controls['sysSeq'].value;

          this.validityData.appValDate = null;
          this.validityData.versionNo = this.gDetailForm.controls[
            'versionNo'
          ].value;
          this.validityData.statusDescr = 'Roll Back';

          this.store.dispatch<any>(
            this.commonActions.updateValidityDate(this.validityData, 'PB')
          );
        }
        this.rollBack();

        this.store.dispatch<any>(
          this.commonActions.setInputData('isMoveToGrid', true)
        );
        this.submitted = false;
        break;
      case this.corrLocalize(TaskConstant.UNRESERVE_LIMIT):
        // this.submitted = true;
        // if (this.gDetailForm.invalid) {
        //   this.resetValues();
        //   return;
        // }
        // this.unReserveLimitconfirmationPopup();
        // this.submitted = false;
        this.dealUnReserveLimit();
        break;
      case this.corrLocalize(TaskConstant.VIEW_LIMIT_AVAILABILITY):
        // if this function returns true then show lookup
        if (this.checkIncidentalDeal()) {
          this.viewLimitAvailabilityShowLookup('lacLookup');
        } else {
          let myDialog = custom({
            title: this.corrLocalize('Warning'),
            messageHtml: this.corrLocalize('LimitAvailabilityCannotBeViewed'),
            buttons: [
              {
                text: 'OK',
                onClick: e => {
                  return { buttonText: e.component.option('text') };
                }
              }
            ]
          });
          myDialog.show();
        }
        break;
      case this.corrLocalize(TaskConstant.EXCESS_APPROVAL_REQUEST):
        this.requestExcessApproval('requestExcessApprovalLookup');
        break;
      case this.corrLocalize(TaskConstant.SUBMIT_DIST):
        this.dealDistRequestLookup('dealDistReqLookup');
        break;
      case this.corrLocalize(TaskConstant.REJECT_DIST):
        this.submitted = true;
        this.rejectDlDistReq(OperationTypeSysSeqEnums.T);
        this.submitted = false;
        break;
      case this.corrLocalize(TaskConstant.RELEASE_DIST):
        this.submitted = true;
        this.releaseDlDistReq(OperationTypeSysSeqEnums.T);
        this.submitted = false;
        break;
      case this.corrLocalize(TaskConstant.PULLBACK_DIST):
        this.submitted = true;
        this.pullbackDlDistReq(OperationTypeSysSeqEnums.T);
        this.submitted = false;
        break;
      case this.corrLocalize(TaskConstant.DEAL_PERMITTED_ACTN):
        this.submitted = true;
        this.permitDeal();
        this.store.dispatch<any>(
          this.commonActions.setInputData('isMoveToGrid', true)
        );
        this.submitted = false;
        break;
      case this.corrLocalize(TaskConstant.DEAL_DECLINE_ACTN):
        this.submitted = true;
        this.store.dispatch(
          this.commonActions.setInputData('InsComtType', 'T')
        );
        this.viewCommentShowLookup('viewCommentWindow');
        this.store.dispatch(
          this.commonActions.setOperationActionType('Deal_Decline_Action')
        );
        this.store.dispatch<any>(
          this.commonActions.setInputData('isMoveToGrid', true)
        );
        this.submitted = false;
        break;
      case this.corrLocalize(TaskConstant.DISTRIBUTE):
        debugger;
        this.gDetailDS = this.gDetailForm.value;
        if (
          this.store.getState().menu.currentFldrKey ===
          'operationsPendingNotificationTransaction'
        ) {
          this.showBookedDealDistributions('bookedDistributions');
        } else {
          this.distributeDeal(this.gDetailDS.trxType);
        }
        break;

      case this.corrLocalize(TaskConstant.APPROVE_EXCESS):
        this.ApproveExcessApprovalRequest(OperationTypeSysSeqEnums.T);

        break;
      case this.corrLocalize(TaskConstant.DECLINE_EXCESS):
        this.DeclineExcessApprovalRequest(OperationTypeSysSeqEnums.T);

        break;

      case this.corrLocalize(TaskConstant.PULLBACK_EXCESS_APPROVAL_REQUEST):
        this.pullbackExcessApprovalRequest(OperationTypeSysSeqEnums.T);

        break;

      case this.corrLocalize(TaskConstant.VALIDITY_OF_APPROVAL):
        this.showValidityOfApprovalWindow('validityOfApproval');
        break;
      case this.corrLocalize(TaskConstant.MANUAL_LOCK_DEAL):
        this.addDealLockData(DeallockConstant.EXPLICIT_LOCK); // 30 for Explicit lock
        break;
      case this.corrLocalize(TaskConstant.UNLOCK_MANUAL_LOCK_DEAL):
        this.submitted = true;
        this.releaseManualLock();
        this.submitted = false;
        break;
      case this.corrLocalize(TaskConstant.FORCE_UNLOCK_MANUAL_LOCK_DEAL):
        this.submitted = true;
        this.releaseManualLock();
        this.submitted = false;
        break;
      case this.corrLocalize(TaskConstant.AUTO_APPROVAL_AUDIT):
        this.autoApprovalAuditShowLookup('autoApprovalAudit');
        break;
      case this.corrLocalize(TaskConstant.BACKTOPREVIOUSSCREEN):
        this.router.navigate([AppLinks.BASE_APP_URL + '/search/globalsearch'], {
          skipLocationChange: false
        });
        break;
      case this.corrLocalize(TaskConstant.INSERT_VIEW_COMMENTS):
        // this.store.dispatch(
        //   this.commonActions.setInputData('InsComtType', 'T')
        // );
        // this.viewCommentShowLookup('viewCommentWindow');
        this.displayInsertViewCommentwindow();
        break;

      case this.corrLocalize(TaskConstant.CREATENEW):
        //work for accordian
        this.selectindex = '0';
        this.hideAccordians();

        this.localCreate();

        //work for accordian
        this.accordiansCreateNew();
        // this.createBubbleBar();
        break;

      case this.corrLocalize(TaskConstant.VIEW_APPROVED_EXCEPTIONS):
        this.viewApprovedExceptions('viewApprExcptns');
        break;

      case this.corrLocalize(TaskConstant.PRINT):
        this.printReport();
        break;

      default:
        this.resetValues();
        this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        this.goSelectedAction();
        break;
    }
    this.resetValues();
  }

  displayInsertViewCommentwindow = () => {
    this.store.dispatch(this.commonActions.setInputData('InsComtType', 'T'));
    this.viewCommentShowLookup('viewCommentWindow');
  };

  showBookedDealDistributions = (id: any) => {
    this.store.dispatch(
      this.commonActions.setInputData('isDealDistribution', true)
    );
    this.store.dispatch<any>(
      this.commonActions.setInputData('DealData', this.gDetailForm.value)
    );
    this.store.dispatch<any>(this.transactionAction.isDealType(true));
    /** setting the value to property of lookupArgs */
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: '',
      dealSysSeq: this.gDetailDS.bidTrxSysSeq
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(id, this.store.getState().common.csLookupObject.lookupArgs);
    // this.ShowLookup(id);
  };

  checkIncidentalDeal = () => {
    let incidentalDealValue = this.gDetailForm.controls['incdntDlIndctr'].value;

    // 4 is None
    if (incidentalDealValue === 4) {
      return false;
    } else {
      return true;
    }
  };

  displayChangeIncidentalDealIndicator = () => {
    this.isIncdentalDealIndicatorChange =
      this.gDetailForm.controls['incdntDlIndctr'].value !==
      this.gDetailForm.controls['prodIncdntDlIndctr'].value;
  };

  /**
   * Get Exposure Grid Here
   */
  getDealExposureGrid = () => {
    //   debugger;
    this.store.dispatch<any>(
      this.transactionAction.getDealExposureGrid(
        OperationCommonEnums.TRANSACTION,
        null
      )
    );
  };

  getDetailScreenCounts = (sysSeq: number) => {
    if (sysSeq) {
      this.store.dispatch<any>(
        this.transactionAction.getDetailScreenCounts(
          OperationCommonEnums.TRANSACTION,
          sysSeq
        )
      );
    } else {
      return;
    }

    this.dealScreenCountsSubscriber = this.dealScreenCountsData$.subscribe(
      data => {
        this.detailScreenCountsDto = new Object() as DetailScreenCountsDto;

        if (data) {
          this.detailScreenCountsDto.distibutionCount = data.distibutionCount;
          this.detailScreenCountsDto.dealHistoryCount = data.dealHistoryCount;
          this.detailScreenCountsDto.amendmentCount = data.amendmentCount;
          this.detailScreenCountsDto.inProcessAmendmentCount =
            data.inProcessAmendmentCount;

          this.detailScreenCountsDto.bidInProcessMatSchAmountCv =
            data.bidInProcessMatSchAmountCv;

          this.detailScreenCountsDto.postedPaymentCount =
            data.postedPaymentCount;
          this.detailScreenCountsDto.postedPaymentAmount =
            data.postedPaymentAmount;
          this.detailScreenCountsDto.postedPaymentAmountCv =
            data.postedPaymentAmountCv;
          this.detailScreenCountsDto.inProcessPaymentCount =
            data.inProcessPaymentCount;
          this.detailScreenCountsDto.inProcessPaymentAmount =
            data.inProcessPaymentAmount;
          this.detailScreenCountsDto.inProcessPaymentAmountCv =
            data.inProcessPaymentAmountCv;
          this.detailScreenCountsDto.inProcessCreditDealAmount =
            data.inProcessCreditDealAmount;
          this.detailScreenCountsDto.inProcessCreditDealAmountCv =
            data.inProcessCreditDealAmountCv;
          this.detailScreenCountsDto.linkedCreditDealAmount =
            data.linkedCreditDealAmount;
          this.detailScreenCountsDto.linkedCreditDealAmountCv =
            data.linkedCreditDealAmountCv;
          this.detailScreenCountsDto.guarantorCount = data.guarantorCount;
          this.detailScreenCountsDto.guarantorAmountCv = data.guarantorAmountCv;
          this.detailScreenCountsDto.collateralCount = data.collateralCount;
          this.detailScreenCountsDto.collateralAmountCv =
            data.collateralAmountCv;
        }

        let convert = [
          'postedPaymentAmount',
          'inProcessPaymentAmount',
          'inProcessCreditDealAmount',
          'linkedCreditDealAmount',
          'linkedCreditDealAmount'
        ];

        convert.forEach(element => {
          this.detailScreenCountsDto[
            element
          ] = this.currencyDirectiveFunctions.localizeAmount(
            this.detailScreenCountsDto[element],
            2
          );
          this.detailScreenCountsDto[
            element + 'Cv'
          ] = this.currencyDirectiveFunctions.localizeAmount(
            this.detailScreenCountsDto[element + 'Cv'],
            2
          );
        });

        convert = ['bidInprocessAmount', 'bidDetchAmount'];

        convert.forEach(element => {
          this.gDetailDS[
            element
          ] = this.currencyDirectiveFunctions.localizeAmount(
            this.gDetailDS[element],
            2
          );
          this.gDetailDS[
            element + 'Cv'
          ] = this.currencyDirectiveFunctions.localizeAmount(
            this.gDetailDS[element + 'Cv'],
            2
          );
        });

        this.initializeDataSet();
      }
    );
  };

  /*
    first approved (640)
    approved (560)
    booked (590)
    mature & paid (610)
    first paid (not available)
    first cancel (870)
   */
  getApprovalDetails = dealStatus => {
    if (dealStatus) {
      const status = [640, 560, 590, 610, 870];
      if (status.includes(dealStatus)) {
        this.hideOrShowApprovalDetails = true;
        this.store.dispatch<any>(
          this.transactionAction.getApprovalDetails(
            '/translog/approvaldetails/' + DealTypeConstants.T,
            this.gDetailDS.sysSeq
          )
        );
      } else {
        this.approvalData = new Object() as ApprovalDetailDto;
        this.approvalData.firstApprDate = this.datePipe.transform(null);
        this.approvalData.firstApprUsername = 'N/A';
        this.approvalData.secndApprDate = this.datePipe.transform(null);
        this.approvalData.secndApprUsername = 'N/A';
        this.hideOrShowApprovalDetails = false;

        return;
      }
    }

    this.approvalSubscriber = this.approvalDetail$.subscribe(data => {
      if (data['dealSysSeq'] != null) {
        this.approvalData = new Object() as ApprovalDetailDto;
        this.approvalData = data;

        if (data.firstApprUserSysSeq === -1) {
          this.approvalData.firstApprDate = this.datePipe.transform(null);
          this.approvalData.firstApprUsername = 'N/A';
        } else {
          this.approvalData.firstApprDate = data.firstApprDate;
          this.approvalData.firstApprUsername = data.firstApprUsername;
        }

        if (data.secndApprUserSysSeq === -1) {
          this.approvalData.secndApprDate = this.datePipe.transform(null);
          this.approvalData.secndApprUsername = 'N/A';
        } else {
          this.approvalData.secndApprDate = data.secndApprDate;
          this.approvalData.secndApprUsername = data.secndApprUsername;
        }

        this.initializeDataSet();
      }
    });
  };

  getClass(value) {
    let color = 'ct-hotLink-ViewMoreDetail-plain';
    if (value > 0) {
      color = 'ct-hotLink-ViewMoreDetail';
    }
    return color;
  }

  // hideOrShowExposureAccordion = () => {
  //   const status = this.gDetailForm.controls['secStatus'].value;
  //   if (status !== '') {
  //     this.// hideExposureAccordionBasedOnStatus = true;
  //     if (this.dataAccordion && this.dataAccordion.instance) {
  //     } else {
  //       return;
  //     }

  //     if (this.store.getState().common.isNewRecord === true) {
  //       this.step = 0;
  //      debugger;
  //this.dataAccordion.instance.expandItem(5);
  //       setTimeout(() => {
  //         this.dataAccordion.instance.expandItem(0);
  //       }, 0);
  //     }
  //   } else if (
  //     this.store.getState().common.isNewRecord === true &&
  //     status === ''
  //   ) {
  //     this.step = 1;
  //     this.// hideExposureAccordionBasedOnStatus = false;
  //   }

  //   this.enableOrDisableFormBasedOnStatus();
  // };

  detailLocking() {
    if (
      this.gDetailDS.lockBySysSeq !== undefined &&
      this.gDetailDS.lockBySysSeq !== null
    ) {
      if (this.gDetailDS.isLockByOtherUser === 1) {
        this.isDetailLock = true;
        this.hideOrShowLookupButton = false;
        setTimeout(() => this.gDetailForm.disable());
        this.detailLockScreenMessage =
          this.corrLocalize('detailLockScreenMessageP1') +
          this.gDetailDS.name +
          ' - ' +
          this.gDetailDS.lockByUsername +
          ' ' +
          this.corrLocalize('detailLockScreenMessageP2') +
          this.datePipe.transform(
            this.gDetailDS.lockOn,
            'MM/dd/yyyy hh:mm:ss a'
          ) +
          this.corrLocalize('detailLockScreenMessageP3');
        const actionList = [];
        for (let k = 0; k < this.gActionDS.length; k++) {
          if (
            this.gActionDS[k].prvValue === -9999 ||
            this.gActionDS[k].prvValue === -9899 ||
            this.gActionDS[k].prvValue === 1510 ||
            this.gActionDS[k].prvValue === 1280
          ) {
            actionList.push(this.gActionDS[k]);
          }
        }
        this.gActionDS = actionList;
      } else {
        this.isDetailLock = false;
      }
    } else {
      this.isDetailLock = false;
    }
  }
  /**
   * This method according to the status of the record
   * disables the entire form OR enables the entire form.
   */
  enableOrDisableFormBasedOnStatus = () => {
    let currentStatus = this.gDetailForm.controls['secStatus'].value;
    const bidTrxSysSeq = this.gDetailForm.controls['bidTrxSysSeq'].value;

    this.detailLocking();

    if (this.gDetailForm.controls['dlDistReqCounts'].value === 1) {
      this.isdlDistReq = true;
    } else {
      this.isdlDistReq = false;
    }

    if (currentStatus === '') {
      this.hideOrShowLookupButton = true;
      return;
    }

    //In the case of Transaction Detail as lookup in Distribution
    if (this.store.getState().common.inputData.newWindowSysSeq) {
      this.hideOrShowLookupButton = false;
      setTimeout(() => this.gDetailForm.disable());
    }
    if (currentStatus < 30) {
      if (bidTrxSysSeq) {
        setTimeout(() => this.disableBidControls());
        this.isdlDistReq = false;
      } else if (this.gIsNew) {
        this.disableBidFields = false;
      }
    } else if (currentStatus === 410) {
      if (bidTrxSysSeq) {
        this.isdlDistReq = false;
        setTimeout(() => this.disableBidControls());
      } else {
        this.hideOrShowLookupButton = true;
        setTimeout(() => this.gDetailForm.enable());
      }
    } else if (currentStatus === 400) {
      // rebounded status
      if (bidTrxSysSeq) {
        this.isdlDistReq = false;
        setTimeout(() => this.disableBidControls());
      } else {
        this.hideOrShowLookupButton = true;
        setTimeout(() => this.gDetailForm.enable());
      }
    } else if (this.store.getState().common.inputData.newWindowSysSeq) {
    } else if (currentStatus === 590 && this.gIsNew) {
      this.isdlDistReq = false;
      this.setBidValues();
      setTimeout(() => this.disableBidControls());
    } else if (currentStatus === 850) {
      setTimeout(() => this.disableReboundWithReserveControls());
    } else if (currentStatus >= 30) {
      this.hideOrShowLookupButton = false;
      setTimeout(() => this.gDetailForm.disable());
    }
  };

  forViewMoreChange = () => {
    this.viewMoreInputChange$.subscribe(
      (data: { isViewMoreChange: boolean }) => {
        if (data.isViewMoreChange === true) this.isFalse = false;
        if (data.isViewMoreChange === false && !this.isFalse) {
          this.isFalse = true;
          this.setCpViewMoreData(this);
        }
      }
    );
  };

  /**
   * @summary In initializeDataSet() method user can create detail form using FormBuilder and construct a new FormGroup
   * instance. gDetailForm is a gernalized dataForm of Applicant object detail component. The FormBuilder provides
   * syntactic sugar that shortens creating instances of a FormControl, FormGroup, or FormArray. It reduces the
   * amount of boilerplate needed to build complex forms
   */
  initializeDataSet = () => {
    if (this.gDetailDS.sysSeq) {
      this.setMap();
      this.gDetailDS = this.localizeDetailData(
        this.gDetailDS,
        this.detailLocalizeAmountMap
      );
      this.detailScreenCountsDto = this.localizeDetailData(
        this.detailScreenCountsDto,
        this.detailLocalizeAmountMap
      );
    }

    this.gDetailForm = this.formBuilder.group({
      /* General accordion fields start here */
      // System Ref. No.
      sysSeq: [this.gDetailDS.sysSeq || ''], // 1

      // Status
      status: [this.gDetailDS.status || ''], // 2
      statusDescr: [this.gDetailDS.statusDescr || ''], // 3

      // Secondary Status
      secStatus: [this.gDetailDS.secStatus || ''], // 4
      secStatusDescr: [this.gDetailDS.secStatusDescr || ''], // 5

      // Contract Ref. No.
      contrRefNo: [this.gDetailDS.contrRefNo || '', Validators.required], // 6

      versionNo: [this.gDetailDS.versionNo || ''],

      // Reservation Required(checkbox)
      isReservationReq: [this.gDetailDS.isReservationReq || 0], // 7

      // TFS / LC Ref. No.
      tfsRefNo: [this.gDetailDS.tfsRefNo || ''], // 8
      /* General accordion fields end here */

      /* Basic info accordion fields start here */
      enteredBySysSeq: [
        this.gDetailDS.enteredBySysSeq || this.loggedInUserSite
      ],
      // Entered By Branch */
      enteredByCode: [this.loggedInUserSiteName], // 9

      // Other Ext. Ref. No.
      othRefNo: [this.gDetailDS.othRefNo || ''], // 10

      // Tenor Period
      deffPyDays: [this.gDetailDS.deffPyDays || 0], // 11

      // Documentation Days
      docDays: [this.gDetailDS.docDays || 0], // 12

      // Site Lookup
      branchSysSeq: [this.gDetailDS.branchSysSeq || ''], // 13
      branchCode: [this.gDetailDS.branchCode || null], // 14
      branchName: [this.gDetailDS.branchName || null, Validators.required], // 15

      // Counter Party Lookup
      cpSysSeq: [this.gDetailDS.cpSysSeq || ''], // 16
      cpCode: [this.gDetailDS.cpCode || null], // 17
      cpName: [this.gDetailDS.cpName || null, Validators.required], // 18
      cityName: [this.gDetailDS.cityName || ''],

      // Referer Required(checkbox)
      isRefrReq: [this.gDetailDS.isRefrReq || 0], // 19

      // Counter Party Branch Name
      cpBranchName: [this.gDetailDS.cpBranchName || ''], // 20

      // Product Lookup
      prodSysSeq: [this.gDetailDS.prodSysSeq || ''], // 21
      prodCode: [this.gDetailDS.prodCode || null], // 22
      prodName: [this.gDetailDS.prodName || null, Validators.required], // 23
      prodIncdntDlIndctr: [this.gDetailDS.prodIncdntDlIndctr || 1],

      // These fields are coming from product lookup
      lgdSysSeq: [this.gDetailDS.lgdSysSeq || ''], // LGD SysSeq, this is hidden, 24
      lgdName: [this.gDetailDS.lgdName || ''], // LGD Name, 25

      /** Select Boxes Start */
      // Product Category
      isFunded: [this.gDetailDS.isFunded || 2], // binded to this method: getProductCategoryType(), 26

      // Incidental Deal
      incdntDlIndctr: [this.gDetailDS.incdntDlIndctr || 1], // binded to this method: getIncidentalDeal(), 27

      // Open Ended Tenor
      isOpenEnd: [this.gDetailDS.isOpenEnd || 1], // binded to this method: getOpenEndedTenor(), 28
      /** Select Boxes End */

      // Goods Lookup
      gdsSysSeq: [this.gDetailDS.gdsSysSeq || ''], // 29
      gdsCode: [this.gDetailDS.gdsCode || null], // 30
      gdsName: [this.gDetailDS.gdsName || null], // 31
      gdsIsRequiredComments: [this.gDetailDS.gdsIsRequiredComments],

      // Applicant Lookup
      applSysSeq: [this.gDetailDS.applSysSeq || ''], // 32
      applCode: [this.gDetailDS.applCode || null], // 33
      applName: [this.gDetailDS.applName || null], // 34
      appComments: [this.gDetailDS.appComments || null],

      // Beneficiary Lookup
      beneSysSeq: [this.gDetailDS.beneSysSeq || ''], // 35
      beneCode: [this.gDetailDS.beneCode || null], // 36
      beneName: [this.gDetailDS.beneName || null, Validators.required], // 37
      beneHoCtryName: [this.gDetailDS.beneHoCtryName || null],
      beneComments: [this.gDetailDS.beneComments || null],

      // Original Exposure Date, System Date
      origStDate: [
        (this.gDetailDS.origStDate = this.datePipe.transform(
          this.gDetailDS.stDate,
          'yyyy-MM-dd'
        ))
      ],
      // origStDate: [
      //   (this.gDetailDS.origStDate = this.datePipe.transform(
      //     this.gDetailDS.stDate,
      //     'yyyy-MM-dd'
      //   ))
      // ], // 38

      // Exposure Date
      stDate: [
        (this.gDetailDS.stDate =
          this.datePipe.transform('', 'yyyy-MM-dd') ||
          this.datePipe.transform(this.gDetailDS.stDate, 'yyyy-MM-dd') ||
          this.datePipe.transform(
            this.originalExposureDate.getFullYear() +
              '-' +
              (this.originalExposureDate.getMonth() + 1) +
              '-' +
              this.originalExposureDate.getDate(),
            'yyyy-MM-dd'
          ))
      ], // 39

      // LC Expiry Date
      expDate: [
        (this.gDetailDS.expDate = this.datePipe.transform(
          this.gDetailDS.expDate,
          'yyyy-MM-dd'
        )),
        Validators.required
      ], // 40

      // Latest Shipment Date
      lastShipDate: [
        (this.gDetailDS.lastShipDate = this.datePipe.transform(
          this.gDetailDS.lastShipDate,
          'yyyy-MM-dd'
        ))
      ], // 41

      // Maturity Date
      matDate: [
        (this.gDetailDS.matDate = this.datePipe.transform(
          this.gDetailDS.matDate,
          'yyyy-MM-dd'
        )),
        Validators.required
      ], // 42
      /* Basic info accordion fields end here */

      /* Amounts & Exposure accordion fields start here */
      // Currency Lookup
      ccySysSeq: [this.gDetailDS.ccySysSeq || this.sysParamsSysSeq], // 43
      // ccyName, non-usable 44
      ccyName: [this.gDetailDS.ccyName || this.sysParamsCode || ''], // 45
      ccyRate: [this.gDetailDS.ccyRate || this.sysParamsRate || ''], // 46

      // Tolerance Percentage +
      postvTlrnce: [this.gDetailDS.postvTlrnce || 0], // 47
      // Tolerance Percentage -
      negtvTlrnce: [this.gDetailDS.negtvTlrnce || 0], // 48
      /* Amounts & Exposure accordion fields end here */

      /* Other Information accordion fields start here */
      // Client Type Lookup
      cttypeSysSeq: [this.gDetailDS.cttypeSysSeq || ''], // 49
      cttypeCode: [this.gDetailDS.cttypeCode || null], // 50
      ctTypeName: [this.gDetailDS.ctTypeName || null, Validators.required], // 51

      // Sector Lookup
      sctrSysSeq: [this.gDetailDS.sctrSysSeq || ''], // 52
      sctrCode: [this.gDetailDS.sctrCode || null], // 53
      sctrName: [this.gDetailDS.sctrName || null], // 54

      // Advising Bank Lookup or 2nd Counter Party Lookup
      advCbSysSeq: [this.gDetailDS.advCbSysSeq || ''], // 55
      advCbCode: [this.gDetailDS.advCbCode || null], // 56
      advCbName: [this.gDetailDS.advCbName || null], // 57

      // Industry Lookup
      indSysSeq: [this.gDetailDS.indSysSeq || ''], // 58
      indCode: [this.gDetailDS.indCode || null], // 59
      indName: [this.gDetailDS.indName || null], // 60

      // Shipment From Country Lookup
      shipFromCtrySysSeq: [this.gDetailDS.shipFromCtrySysSeq || ''], // 61
      shipFromCtryCode: [this.gDetailDS.shipFromCtryCode || null], // 62
      shipFromCtryName: [this.gDetailDS.shipFromCtryName || null], // 63

      // Shipment To Country Lookup
      shipToCtrySysSeq: [this.gDetailDS.shipToCtrySysSeq || ''], // 64
      shipToCtryCode: [this.gDetailDS.shipToCtryCode || null], // 65
      shipToCtryName: [this.gDetailDS.shipToCtryName || null], // 66

      // Shipment Via Country Lookup
      shipViaCtrySysSeq: [this.gDetailDS.shipViaCtrySysSeq || ''], // 67
      shipViaCtryCode: [this.gDetailDS.shipViaCtryCode || null], // 68
      shipViaCtryName: [this.gDetailDS.shipViaCtryName || null], // 69

      // Shipment Final Destination Country Lookup
      shipFinlDestCtrySysSeq: [this.gDetailDS.shipFinlDestCtrySysSeq || ''], // 70
      shipFinlDestCtryCode: [this.gDetailDS.shipFinlDestCtryCode || null], // 71
      shipFinlDestCtryName: [this.gDetailDS.shipFinlDestCtryName || null], // 72

      // Shipment Detail Comments
      shipComments: [
        this.gDetailDS.shipComments || '',
        Validators.maxLength(1000)
      ], // 73
      /* Other Information accordion fields end here */

      /* Amounts & their CounterValue fields */
      // Trans. CCY & Amount CounterValue
      amount: [this.gDetailDS.amount || '', Validators.required], // 74
      amountCv: [this.gDetailDS.amountCv || ''], // 75

      // Maximum Trans. Amount
      maxTrxAmount: [this.gDetailDS.maxTrxAmount || this.localizedZero], // 76
      maxTrxAmountCv: [this.gDetailDS.maxTrxAmountCv || this.localizedZero], // 77

      // Transaction Balance Amount
      balAmount: [this.gDetailDS.balAmount || this.localizedZero], // 78
      balAmountCv: [this.gDetailDS.balAmountCv || this.localizedZero], // 79
      /* Amounts & their CounterValue fields */

      /* Hidden Fields start here */
      // By Default these fields are false.
      isInterfaceDeal: [this.gDetailDS.isInterfaceDeal || 0], // 82

      isApprStp: [this.gDetailDS.isApprStp || 0], // 83

      isCntrGuarDeal: [this.gDetailDS.isCntrGuarDeal || 0], // 84

      cpIsLclRisk: [this.gDetailDS.cpIsLclRisk || 0], // 85

      custIsLclRisk: [this.gDetailDS.custIsLclRisk || 0], // 86

      dcrIsLclRisk: [this.gDetailDS.dcrIsLclRisk || 0], // 87

      icrIsLclRisk: [this.gDetailDS.icrIsLclRisk || 0], // 88

      icr2IsLclRisk: [this.gDetailDS.icr2IsLclRisk || 0], // 89

      pcpIsLclRisk: [this.gDetailDS.pcpIsLclRisk || 0], // 90
      // By Default these fields are false.

      cuSysSeq: [this.gDetailDS.cuSysSeq || ''], // 91

      custSysSeq: [this.gDetailDS.custSysSeq || ''], // 92

      pcpSysSeq: [this.gDetailDS.pcpSysSeq || ''], // 93

      dcrSysSeq: [this.gDetailDS.dcrSysSeq || ''], // 94
      dcrName: [this.gDetailDS.dcrName || ''],

      icrSysSeq: [this.gDetailDS.icrSysSeq || ''], // 95
      icrName: [this.gDetailDS.icrName || ''],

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

      trxType: [this.gDetailDS.trxType || 'T'], // 109

      /** Income Summary Accordion Fields Start */
      feeAmt: [this.gDetailDS.feeAmt || this.localizedZero],
      // cv
      feeAmtCntrval: [this.gDetailDS.feeAmtCntrval || this.localizedZero],
      anulizeFeeBpa: [this.gDetailDS.anulizeFeeBpa || this.localizedZero],
      anulizeFee: [this.gDetailDS.anulizeFee || this.localizedZero],
      // cv
      anulizeFeeCntrval: [
        this.gDetailDS.anulizeFeeCntrval || this.localizedZero
      ],
      totalGrosMrgn: [this.gDetailDS.totalGrosMrgn || this.localizedZero],
      // cv
      totalGrosMrgnCntrval: [
        this.gDetailDS.totalGrosMrgnCntrval || this.localizedZero
      ],
      totalNetMrgn: [this.gDetailDS.totalNetMrgn || this.localizedZero],
      // cv
      totalNetMrgnCntrval: [
        this.gDetailDS.totalNetMrgnCntrval || this.localizedZero
      ],
      /** Income Summary Accordion Fields End */

      // Legal Entity SysSeq
      leSysSeq: [this.gDetailDS.leSysSeq || this.loggedInUserLe || ''], // 110
      leName: [this.gDetailDS.leName || this.loggedInUserLeName || ''],

      cuCode: [this.gDetailDS.cuCode || ''],
      cuName: [this.gDetailDS.cuName || this.loggedInUserCuName || ''],

      // newly added fields
      tolAmount: [this.gDetailDS.tolAmount || this.localizedZero],
      tolAmountCv: [this.gDetailDS.tolAmountCv || this.localizedZero],

      cumCollateralAmt: [this.gDetailDS.cumCollateralAmt || this.localizedZero],
      cumCollateralAmtCv: [
        this.gDetailDS.cumCollateralAmtCv || this.localizedZero
      ],

      cumGuarantorAmt: [this.gDetailDS.cumGuarantorAmt || this.localizedZero],
      cumGuarantorAmtCv: [
        this.gDetailDS.cumGuarantorAmtCv || this.localizedZero
      ],

      lstActnStatus: [this.gDetailDS.lstActnStatus || ''],
      /* Hidden Fields end here */

      /** Bid FIELDS */
      bidTrxSysSeq: [this.gDetailDS.bidTrxSysSeq || ''],

      bidDetchAmount: [this.gDetailDS.bidDetchAmount || this.localizedZero],

      bidDetchAmountCv: [this.gDetailDS.bidDetchAmountCv || this.localizedZero],

      isBidDeal: [this.gDetailDS.isBidDeal || 0],

      isDetached: [this.gDetailDS.isDetached || 0],

      bidInprocessAmount: [
        this.gDetailDS.bidInprocessAmount || this.localizedZero
      ],

      bidInprocessAmountCv: [
        this.gDetailDS.bidInprocessAmountCv || this.localizedZero
      ],
      /** Bid FIELDS */

      /** Validity Of Approval Field */
      appValDate: [
        (this.gDetailDS.appValDate = this.datePipe.transform(
          this.gDetailDS.appValDate,
          'yyyy-MM-dd'
        ))
      ],

      dlDistReqCounts: [this.gDetailDS.dlDistReqCounts],

      valueDate: [
        (this.gDetailDS.valueDate = this.datePipe.transform(
          this.gDetailDS.valueDate,
          'yyyy-MM-dd'
        ))
      ],

      // Approval Details
      firstApprDate: this.datePipe.transform(
        this.approvalData.firstApprDate,
        'yyyy-MM-dd'
      ),

      firstApprTime: this.datePipe.transform(
        this.approvalData.firstApprDate,
        'hh:mm:ss'
      ),

      firstApprUsername: [this.approvalData.firstApprUsername],

      isDistReq: [this.gDetailDS.isDistReq],

      secndApprDate: this.datePipe.transform(
        this.approvalData.secndApprDate,
        'yyyy-MM-dd'
      ),

      secndApprTime: this.datePipe.transform(
        this.approvalData.secndApprDate,
        'hh:mm:ss'
      ),

      secndApprUsername: [this.approvalData.secndApprUsername],

      // Details Counts Fields
      distibutionCount: [this.detailScreenCountsDto.distibutionCount],

      amendmentCount: [this.detailScreenCountsDto.amendmentCount],

      inProcessAmendmentCount: [
        this.detailScreenCountsDto.inProcessAmendmentCount
      ],

      postedPaymentCount: [this.detailScreenCountsDto.postedPaymentCount],
      postedPaymentAmount: [
        this.detailScreenCountsDto.postedPaymentAmount || this.localizedZero
      ],
      postedPaymentAmountCv: [
        this.detailScreenCountsDto.postedPaymentAmountCv || this.localizedZero
      ],

      inProcessPaymentCount: [this.detailScreenCountsDto.inProcessPaymentCount],
      inProcessPaymentAmount: [
        this.detailScreenCountsDto.inProcessPaymentAmount || this.localizedZero
      ],
      inProcessPaymentAmountCv: [
        this.detailScreenCountsDto.inProcessPaymentAmountCv ||
          this.localizedZero
      ],

      inProcessCreditDealAmount: [
        this.detailScreenCountsDto.inProcessCreditDealAmount ||
          this.localizedZero
      ],
      inProcessCreditDealAmountCv: [
        this.detailScreenCountsDto.inProcessCreditDealAmountCv ||
          this.localizedZero
      ],

      linkedCreditDealAmount: [
        this.detailScreenCountsDto.linkedCreditDealAmount || this.localizedZero
      ],
      linkedCreditDealAmountCv: [
        this.detailScreenCountsDto.linkedCreditDealAmountCv ||
          this.localizedZero
      ],

      guarantorCount: [this.detailScreenCountsDto.guarantorCount],
      guarantorAmountCv: [
        this.detailScreenCountsDto.guarantorAmountCv || this.localizedZero
      ],

      collateralCount: [this.detailScreenCountsDto.collateralCount],
      collateralAmountCv: [
        this.detailScreenCountsDto.collateralAmountCv || this.localizedZero
      ],
      bidInProcessMatSchAmountCv: [
        this.detailScreenCountsDto.bidInProcessMatSchAmountCv ||
          this.localizedZero
      ],

      isResrvLmt: [this.gDetailDS.isResrvLmt || 0]
    });
    //     debugger;
    //     if(this.gDetailDS.isExplicitLock != undefined)
    // {
    //     if (
    //       this.gDetailDS.isExplicitLock != undefined &&
    //       this.gDetailDS.isExplicitLock === 1 &&
    //       this.gDetailDS.lockBySysSeq === this.currentUserSysSeq
    //     ) {
    //       let sec = this.store.getState().common.csDetailData.secStatus;

    //       this.gActionDS = this.getSelectActions(sec);

    //       let index = this.gActionDS.findIndex(x => x.prvValue === 660);
    //       this.gActionDS.splice(index, 1, {
    //         prvValue: 5030,
    //         action: this.corrLocalize(TaskConstant.UNLOCK_MANUAL_LOCK_DEAL)
    //       });
    //       this.gDetailForm.controls['secStatusDescr'].setValue('Locked');
    //     } else if (
    //       this.gDetailDS.isExplicitLock != undefined &&
    //       this.gDetailDS.isExplicitLock === 1
    //     ) {
    //       this.gActionDS = this.getSelectActions(140);
    //       this.gDetailForm.controls['secStatusDescr'].setValue('Locked');
    //     }
    //   }
    this.commonActions.setInputData('InsComtType', 'T');
    this.enableOrDisableFormBasedOnStatus();
    this.checkBidOrCredit();
  };
  /**
   * Author: Natesh Kumar
   * This will show message in the case of Counter Party
   * Risk Distribution is required
   */
  ShowDialogBoxOnApproveDeal() {
    let myDialog = custom({
      title: 'Warning',
      messageHtml:
        '<p>The counter party related to this deal requires risk distribution. Do you want to continue ?</p>',
      buttons: [
        {
          text: 'Yes',
          onClick: e => {
            // debugger;
            let BidOrCredit = this.gDetailForm.controls['isBidDeal'].value;
            this.approveDeal(BidOrCredit);
            this.store.dispatch<any>(
              this.commonActions.setInputData('isMoveToGrid', true)
            );
            myDialog.hide();
            return { buttonText: e.component.option('text') };
          }
        },
        {
          text: 'No',
          onClick: e => {
            return { buttonText: e.component.option('text') };
          }
        }
      ]
    });
    myDialog.show();
  }

  /**
   * @summary This method gets the Guarantor amount and Collateral amount and checks
   * them from transaction total amount.
   *
   * if they exceed transaction amount then form won't update.
   * else good to go!
   */
  checkGuarantorAmountAndCollateralAmount = (): boolean => {
    const amounts = this.store.getState().common.inputData
      .CollateralGurantourAmountSum;
    if (
      amounts >
      this.currencyDirectiveFunctions.convertToSimpleValue(
        this.gDetailForm.controls['balAmount'].value
      )
    ) {
      alert('Transaction Amount CANNOT be < Collateral & Guarantor Amount.');
      return false;
    }
    return true;
  };

  hideOrShowViewMoreButtonMethod = (formControlNameValue: string) => {
    if (formControlNameValue === 'cpName') {
      this.hideOrShowViewMoreButtonForCounterParty = true;
    }
    if (formControlNameValue === 'applName') {
      this.hideOrShowViewMoreButtonForApplicant = true;
    }
    if (formControlNameValue === 'beneName') {
      this.hideOrShowViewMoreButtonForBeneficiary = true;
    }

    if (this.gDetailDS.cpName == '') {
      this.gDetailDS.dcrName = '';
      this.gDetailDS.icrName = '';
    }
  };

  // Down(index?) {
  //   if (index !== undefined) {
  //     this.selectedIndex = index;
  //     return;
  //   }
  //   // if (this.selectedIndex == 4 && !this.// hideExposureAccordionBasedOnStatus) {
  //   //   this.selectedIndex += 1 + this.step;
  //   //   return;
  //   // }
  //   this.selectedIndex += 1;
  // }

  // Up(index?) {
  //   if (index) {
  //     this.selectedIndex = index;
  //     return;
  //   }
  //   if (this.selectedIndex == 6 && !this.// hideExposureAccordionBasedOnStatus) {
  //     this.selectedIndex -= 1 + this.step;
  //     return;
  //   }
  //   this.selectedIndex -= 1;
  // }

  /**
   * Checks for isMadtryDealTenorPeriod is 1 or 0
   * if 1 then tenor period is mandatory to be > 0
   * else its not mandatory to be > 0
   */
  getProductTypeDetails = data => {
    if (this.gDetailForm) {
    } else {
      return;
    }

    let prodSys = data.prodSysSeq;

    if (prodSys !== undefined && prodSys !== null && prodSys !== '') {
      this.dataService.getDetail('/product', prodSys).subscribe(productData => {
        this.store.dispatch(
          this.commonActions.setInputData(
            'isGuarExpiryDate',
            productData.corrdata.isSilentGuaranteeExpDate
          )
        );

        let productTypeSysSeq = productData.corrdata.productTypeSysSeq;

        if (
          (productTypeSysSeq === undefined &&
            productTypeSysSeq === 0 &&
            productTypeSysSeq) ||
          ''
        ) {
          return;
        } else {
          this.dataService
            .getDetail('/producttype', productTypeSysSeq)
            .subscribe(producttypeData => {
              this.isMandatoryDealTenorPeriod =
                producttypeData.corrdata.isMadtryDealTenorPeriod;
            });
          this.errorForTenor = {
            isError: true,
            message: this.corrLocalize('TenorPeriodMustBe>0')
          };
        }
      });
    }
  };

  getProductTypeDetailsForNew = () => {
    let prodSys = this.gDetailForm.controls['prodSysSeq'].value;

    if (prodSys !== undefined && prodSys !== null && prodSys !== '') {
      this.dataService.getDetail('/product', prodSys).subscribe(productData => {
        this.store.dispatch(
          this.commonActions.setInputData(
            'isGuarExpiryDate',
            productData.corrdata.isSilentGuaranteeExpDate
          )
        );
        let productTypeSysSeq = productData.corrdata.productTypeSysSeq;

        if (
          (productTypeSysSeq === undefined &&
            productTypeSysSeq === 0 &&
            productTypeSysSeq) ||
          ''
        ) {
          return;
        } else {
          this.dataService
            .getDetail('/producttype', productTypeSysSeq)
            .subscribe(producttypeData => {
              this.isMandatoryDealTenorPeriod =
                producttypeData.corrdata.isMadtryDealTenorPeriod;
            });
          this.errorForTenor = {
            isError: true,
            message: this.corrLocalize('TenorPeriodMustBe>0')
          };
        }
      });
    }
  };

  setCpViewMoreData = (component?, data?) => {
    let cpSysSeq, branchSysSeq;

    cpSysSeq = component.gDetailForm.controls['cpSysSeq'].value;

    if (data) {
      cpSysSeq = data;
    }

    branchSysSeq = component.gDetailForm.controls['branchSysSeq'].value;

    if (cpSysSeq) {
    } else {
      return;
    }

    if (branchSysSeq) {
    } else {
      return;
    }
    // debugger;
    this.partialMethod(branchSysSeq, cpSysSeq, component ? component : this);

    // this.store.dispatch<any>(
    //   this.transactionAction.setCpViewMoreData(
    //     OperationCommonEnums.CPVIEWMORE_URL,
    //     branchSysSeq,
    //     cpSysSeq
    //   )
    // );

    // component.cpViewMoreSubscriber = component.cpViewMoreData$.subscribe(
    //   data => {
    //     component.cpViewMoreData = data.corrdata;

    //     if (data.corrdata && component.gDetailDS) {
    //       component.gDetailDS['icrName'] = data.corrdata.icrName;
    //       component.gDetailForm.controls['icrName'].setValue(
    //         data.corrdata.icrName
    //       );
    //       component.gDetailDS['dcrName'] = data.corrdata.dcrName;
    //       component.gDetailForm.controls['dcrName'].setValue(
    //         data.corrdata.dcrName
    //       );
    //     } else {
    //       if (component.gDetailForm.controls) {
    //         component.gDetailForm.controls['icrName'].setValue('N/A');
    //         component.gDetailForm.controls['dcrName'].setValue('N/A');
    //       }
    //     }
    //   }
    // );
  };

  partialMethod(branchSysSeq, cpSysSeq, component) {
    // debugger;
    this.store.dispatch<any>(
      this.transactionAction.setCpViewMoreData(
        OperationCommonEnums.CPVIEWMORE_URL,
        branchSysSeq,
        cpSysSeq
      )
    );

    component.cpViewMoreSubscriber = component.cpViewMoreData$.subscribe(
      data => {
        component.cpViewMoreData = data.corrdata;

        if (data.corrdata && component.gDetailDS) {
          component.gDetailDS['icrName'] = data.corrdata.icrName;
          component.gDetailForm.controls['icrName'].setValue(
            data.corrdata.icrName
          );
          component.gDetailDS['dcrName'] = data.corrdata.dcrName;
          component.gDetailForm.controls['dcrName'].setValue(
            data.corrdata.dcrName
          );
        } else {
          if (component.gDetailForm && component.gDetailForm.controls) {
            component.gDetailForm.controls['icrName'].setValue('N/A');
            component.gDetailForm.controls['dcrName'].setValue('N/A');
          }
        }
      }
    );
  }

  setToGDetailDS = () => {
    for (const key in this.cpViewMoreData) {
      if (this.cpViewMoreData.hasOwnProperty(key)) {
        const element = this.cpViewMoreData[key];
        // if (element !== '' && element !== null && element !== 0) {
        this.gDetailDS[key] = element;
        // }
      }
    }

    if (this.cpViewMoreData && this.cpViewMoreData.dcrName) {
    } else {
      this.gDetailDS['icrName'] = 'N/A';
      this.gDetailDS['icrSysSeq'] = '';
      this.gDetailDS['dcrName'] = 'N/A';
      this.gDetailDS['dcrSysSeq'] = '';
    }
  };

  checkBidOrCredit = () => {
    let BidOrCredit = this.gDetailForm.controls['isBidDeal'].value;

    if (BidOrCredit === 0) {
      this.hideBidAmounts = false;
      // goods
      this.gDetailForm.get('gdsName').setValidators([Validators.required]);
      this.gDetailForm.get('gdsName').updateValueAndValidity();
      // sector
      this.gDetailForm.get('sctrName').setValidators([Validators.required]);
      this.gDetailForm.get('sctrName').updateValueAndValidity();
      // applicant
      this.gDetailForm.get('applName').setValidators([Validators.required]);
      this.gDetailForm.get('applName').updateValueAndValidity();
      // tfs/lc ref
      this.gDetailForm.get('tfsRefNo').setValidators([Validators.required]);
      this.gDetailForm.get('tfsRefNo').updateValueAndValidity();
    } else {
      // goods
      this.hideBidAmounts = true;
      this.gDetailForm.get('gdsName').clearValidators();
      this.gDetailForm.get('gdsName').updateValueAndValidity();
      // sector
      this.gDetailForm.get('sctrName').clearValidators();
      this.gDetailForm.get('sctrName').updateValueAndValidity();
      // applicant
      this.gDetailForm.get('applName').clearValidators();
      this.gDetailForm.get('applName').updateValueAndValidity();
      // tfs/lc ref
      this.gDetailForm.get('tfsRefNo').clearValidators();
      this.gDetailForm.get('tfsRefNo').updateValueAndValidity();
    }
  };

  getCpDetail = () => {
    this.store.dispatch(this.commonActions.setInputData('dealType', 'T'));

    this.store.dispatch<any>(
      this.transactionAction.setCpAndBranchId(
        this.gDetailForm.controls['branchSysSeq'].value,

        this.gDetailForm.controls['cpSysSeq'].value
      )
    );

    this.ShowLookup('viewMoreDetails');
  };

  /**
   * This method sets the sysSeq of beneficiary in InputData
   * Key is = beneficiarySysSeq
   * Value is = beneficiary sysSeq
   * For more info check -> view-more-beneficiary.component.ts
   */
  getBeneDetail = () => {
    this.store.dispatch<any>(
      this.commonActions.setInputData(
        'beneficiarySysSeq',
        this.gDetailDS.beneSysSeq
      )
    );
  };

  /**
   * This method sets the sysSeq of applicant in InputData
   * Key is = applicantSysSeq
   * Value is = applicant sysSeq
   * For more info check -> view-more-applicant.component.ts
   */
  getApplicantDetail = () => {
    this.store.dispatch<any>(
      this.commonActions.setInputData(
        'applicantSysSeq',
        this.gDetailDS.applSysSeq
      )
    );
  };

  showBookedDealLookup = id => {
    this.store.dispatch<any>(
      this.commonActions.setInputData('fromLinkTobidLookup', true)
    );

    this.ShowLookup(id);
  };

  showBidSummary = id => {
    if (this.gDetailForm.controls['bidTrxSysSeq'].value) {
      this.store.dispatch<any>(
        this.commonActions.setInputData(
          'bidTrxSysSeq',
          this.gDetailForm.controls['bidTrxSysSeq'].value
        )
      );
    }

    this.store.dispatch<any>(
      this.commonActions.setInputData('trxType', this.gDetailDS.trxType)
    );

    this.ShowLookup(id);
  };

  showValidityOfApprovalWindow = id => {
    this.ShowLookup(id);
  };

  // showValueDateWindow = id => {
  //   this.ShowLookup(id);
  // };
  showAppBeneCommentWindow = id => {
    this.ShowLookup(id);
  };

  viewMoreDataMapToGDetailDS(e?, component?, data?) {
    console.log('VALUE CHANGE', e, component, data);

    let option = this.store.getState().common.csLookupObject.case;

    switch (option) {
      // counterparty lookup case
      case 'counterparty':
        if (e === undefined || e.event === undefined) {
          this.setCpViewMoreData(component ? component : this, data);
          console.log('VALUE CHANGED - PROPER');
        }
        return;
      default:
        // This is a default case when called from Html or locally --
        if (e === undefined || e.event === undefined) {
          this.setCpViewMoreData(component ? component : this, data);
          console.log('VALUE CHANGED -- ON ITEM CLICK');
        }
        break;
    }
  }

  feeAmntCalculation = (controlName: any) => {
    this.isFeeAmntGrtrThnMaxTrxAmnt = this.dealCommon.feeAmntCalculation(
      controlName,
      this.gDetailForm
    );
  };

  // feeAmntCalculation = (controlName: any) => {
  //   this.isFeeAmntGrtrThnMaxTrxAmnt = false;

  //   if (this.gDetailForm.controls['ccyRate'].value === null || undefined || 0) {
  //     const ccySysSeq = this.gDetailForm.controls['ccySysSeq'].value;

  //     this.dataService.getDetail('/currency', ccySysSeq).subscribe(data => {
  //       this.gDetailForm.controls['ccyRate'].setValue(data.avgRate);
  //     });

  //     this.gDetailForm.controls[controlName + 'Cntrval'].setValue(
  //       this.currencyDirectiveFunctions.localizeAmount(
  //         this.currencyDirectiveFunctions.convertToSimpleValue(
  //           this.gDetailForm.controls[controlName].value
  //         ) /
  //           this.currencyDirectiveFunctions.convertToSimpleValue(
  //             this.gDetailForm.controls['ccyRate'].value
  //           ),
  //         2
  //       )
  //     );
  //   } else {
  //     this.gDetailForm.controls[controlName + 'Cntrval'].setValue(
  //       this.currencyDirectiveFunctions.localizeAmount(
  //         this.currencyDirectiveFunctions.convertToSimpleValue(
  //           this.gDetailForm.controls[controlName].value
  //         ) /
  //           this.currencyDirectiveFunctions.convertToSimpleValue(
  //             this.gDetailForm.controls['ccyRate'].value
  //           ),
  //         2
  //       )
  //     );
  //   }

  //   // We have fee Amount here.
  //   let feeAmount = parseFloat(
  //     this.currencyDirectiveFunctions.convertToSimpleValue(
  //       this.gDetailForm.controls['feeAmt'].value
  //     )
  //   );

  //   // Formula to calculate Anualized Fee Bppa.
  //   // Fee amount / Max. Trans Amount * 10,000
  //   // Amount from formula -> set this in Anualized Fee Bppa.
  //   let maxTransAmount = parseFloat(
  //     this.currencyDirectiveFunctions.convertToSimpleValue(
  //       this.gDetailForm.controls['maxTrxAmount'].value
  //     )
  //   );
  //   const multiplyingNumber: number = 10000;
  //   //debugger;
  //   const feeBppa = (feeAmount / maxTransAmount) * multiplyingNumber;
  //   if (feeAmount > maxTransAmount) {
  //     this.isFeeAmntGrtrThnMaxTrxAmnt = true;
  //   }
  //   // setting the value of feeBppa to the control 'anulizeFeeBpa'
  //   this.currencyDirectiveFunctions.convertToSimpleValue(
  //     this.gDetailForm.controls['anulizeFeeBpa'].setValue(
  //       this.currencyDirectiveFunctions.localizeAmount(feeBppa, 2)
  //     )
  //   );

  //   this.currencyDirectiveFunctions.convertToSimpleValue(
  //     this.gDetailForm.controls['anulizeFee'].setValue(
  //       this.currencyDirectiveFunctions.localizeAmount(feeAmount, 2)
  //     )
  //   );

  //   this.gDetailForm.controls['anulizeFeeCntrval'].setValue(
  //     this.currencyDirectiveFunctions.localizeAmount(
  //       this.currencyDirectiveFunctions.convertToSimpleValue(
  //         this.gDetailForm.controls['anulizeFee'].value
  //       ) /
  //         this.currencyDirectiveFunctions.convertToSimpleValue(
  //           this.gDetailForm.controls['ccyRate'].value
  //         ),
  //       2
  //     )
  //   );

  //   this.currencyDirectiveFunctions.convertToSimpleValue(
  //     this.gDetailForm.controls['totalGrosMrgn'].setValue(
  //       this.currencyDirectiveFunctions.localizeAmount(feeAmount, 2)
  //     )
  //   );

  //   let totalGrosMrgn = feeAmount;

  //   this.gDetailForm.controls['totalGrosMrgnCntrval'].setValue(
  //     this.currencyDirectiveFunctions.localizeAmount(
  //       this.currencyDirectiveFunctions.convertToSimpleValue(
  //         this.gDetailForm.controls['totalGrosMrgn'].value
  //       ) /
  //         this.currencyDirectiveFunctions.convertToSimpleValue(
  //           this.gDetailForm.controls['ccyRate'].value
  //         ),
  //       2
  //     )
  //   );

  //   // formula to calculate Net Total Margin Amount
  //   // Gross Total Margin Amount - Sum Of all Distribution Expense Fee Amount
  //   // Note: Distributions linked with the specific deal only
  //   let netTotalMarginAmnt = totalGrosMrgn - 0; // where 0 is here sum of all dist expense will come
  //   this.currencyDirectiveFunctions.convertToSimpleValue(
  //     this.gDetailForm.controls['totalNetMrgn'].setValue(
  //       this.currencyDirectiveFunctions.localizeAmount(netTotalMarginAmnt, 2)
  //     )
  //   );

  //   this.gDetailForm.controls['totalNetMrgnCntrval'].setValue(
  //     this.currencyDirectiveFunctions.localizeAmount(
  //       this.currencyDirectiveFunctions.convertToSimpleValue(
  //         this.gDetailForm.controls['totalNetMrgn'].value
  //       ) /
  //         this.currencyDirectiveFunctions.convertToSimpleValue(
  //           this.gDetailForm.controls['ccyRate'].value
  //         ),
  //       2
  //     )
  //   );
  // };

  test() {
    let amnt: number = parseFloat(
      this.currencyDirectiveFunctions.convertToSimpleValue(
        this.gDetailForm.controls['amount'].value
      )
    );

    const percentAmount = amnt / 100;
    let addAmnt =
      percentAmount * this.gDetailForm.controls['postvTlrnce'].value;
    amnt = amnt + addAmnt;
    let cv = amnt / this.gDetailForm.controls['ccyRate'].value;
    let addAmntCv = addAmnt / this.gDetailForm.controls['ccyRate'].value;

    let balAmount = this.gDetailForm.controls['balAmount'].value;
    let balAmountCv = this.gDetailForm.controls['balAmountCv'].value;

    if (Number.isNaN(balAmount)) balAmount = 0;

    if (Number.isNaN(balAmountCv)) balAmountCv = 0;

    if (Number.isNaN(amnt)) amnt = 0;

    if (Number.isNaN(addAmnt)) addAmnt = 0;

    if (Number.isNaN(cv)) cv = 0;

    if (Number.isNaN(addAmntCv)) addAmntCv = 0;

    setTimeout(() => {
      this.gDetailForm.controls['maxTrxAmount'].setValue(
        this.currencyDirectiveFunctions.localizeAmount(amnt, 2)
      );

      this.gDetailForm.controls['tolAmount'].setValue(
        this.currencyDirectiveFunctions.localizeAmount(addAmnt, 2)
      );

      if (this.isDetailLoaded) {
        this.gDetailForm.controls['balAmount'].setValue(
          this.currencyDirectiveFunctions.localizeAmount(balAmount, 2)
        );
      } else {
        this.gDetailForm.controls['balAmount'].setValue(
          this.currencyDirectiveFunctions.localizeAmount(
            this.gDetailForm.controls['maxTrxAmount'].value,
            2
          )
        );
      }

      this.gDetailForm.controls['maxTrxAmountCv'].setValue(
        this.currencyDirectiveFunctions.localizeAmount(cv, 2)
      );
      this.gDetailForm.controls['tolAmountCv'].setValue(
        this.currencyDirectiveFunctions.localizeAmount(addAmntCv, 2)
      );

      if (this.isDetailLoaded) {
        this.gDetailForm.controls['balAmountCv'].setValue(
          this.currencyDirectiveFunctions.localizeAmount(balAmountCv, 2)
        );
      } else {
        this.gDetailForm.controls['balAmountCv'].setValue(
          this.currencyDirectiveFunctions.localizeAmount(
            this.gDetailForm.controls['maxTrxAmountCv'].value,
            2
          )
        );
      }

      this.validateAmount_BidAmount();
    }, 0);
  }

  postvTlrnceChange(controlName: string) {
    console.log('TEST');
    this.list.push('hello');
    setTimeout(() => {
      this.list.pop();
      if (this.list.length == 0) {
        this.test();
        console.log('TEST');
      }
    }, 1);
  }

  counterValueCalc_CurrencyChange() {
    this.transccyName = this.gDetailForm.controls['ccyName'].value;

    let values = [
      'amount',
      'amountCv',
      'maxTrxAmount',
      'maxTrxAmountCv',
      'balAmount',
      'balAmountCv',
      'tolAmount',
      'tolAmountCv',
      'feeAmt',
      'feeAmtCntrval',
      'anulizeFeeBpa',
      'anulizeFee',
      'anulizeFeeCntrval',
      'totalGrosMrgn',
      'totalGrosMrgnCntrval',
      'totalNetMrgn',
      'totalNetMrgnCntrval',
      'bidDetchAmount',
      'bidDetchAmountCv',
      'bidInprocessAmount',
      'bidInprocessAmountCv',
      'postedPaymentAmount',
      'postedPaymentAmountCv',
      'inProcessPaymentAmount',
      'inProcessPaymentAmountCv'
    ];

    values.forEach(element => {
      if (element.toLowerCase().includes('cv')) {
        this.gDetailForm.controls[element].setValue(
          this.currencyDirectiveFunctions.localizeAmount(
            this.dealCommon.calculateCounterValues(
              this.currencyDirectiveFunctions.convertToSimpleValue(
                this.gDetailForm.controls[element.replace('Cv', '')].value
              ),
              this.currencyDirectiveFunctions.convertToSimpleValue(
                this.gDetailForm.controls['ccyRate'].value
              )
            ),
            2
          )
        );
      }
    });

    values.forEach(element => {
      if (element.toLowerCase().includes('cntrval')) {
        this.gDetailForm.controls[element].setValue(
          this.currencyDirectiveFunctions.localizeAmount(
            this.dealCommon.calculateCounterValues(
              this.currencyDirectiveFunctions.convertToSimpleValue(
                this.gDetailForm.controls[element.replace('Cntrval', '')].value
              ),
              this.currencyDirectiveFunctions.convertToSimpleValue(
                this.gDetailForm.controls['ccyRate'].value
              )
            ),
            2
          )
        );
      }
    });
  }

  counterValueCalc = (controlName: string, fromgDetailDs?) => {
    if (controlName.includes('Tlrnce')) {
      controlName = 'amount';
    }

    if (this.gDetailForm.controls['ccyRate'].value === null || undefined || 0) {
      const ccySysSeq = this.gDetailForm.controls['ccySysSeq'].value;

      this.dataService.getDetail('/currency', ccySysSeq).subscribe(data => {
        this.gDetailForm.controls['ccyRate'].setValue(data.avgRate);
      });

      this.gDetailForm.controls[controlName + 'Cv'].setValue(
        this.currencyDirectiveFunctions.convertToSimpleValue(
          this.gDetailForm.controls[controlName].value
        ) /
          this.currencyDirectiveFunctions.convertToSimpleValue(
            this.gDetailForm.controls['ccyRate'].value
          )
      );
    } else {
      this.gDetailForm.controls[controlName + 'Cv'].setValue(
        this.currencyDirectiveFunctions.convertToSimpleValue(
          this.gDetailForm.controls[controlName].value
        ) /
          this.currencyDirectiveFunctions.convertToSimpleValue(
            this.gDetailForm.controls['ccyRate'].value
          )
      );
    }

    this.gDetailForm.controls[controlName + 'Cv'].setValue(
      this.currencyDirectiveFunctions.localizeAmount(
        this.gDetailForm.controls[controlName + 'Cv'].value,
        2
      )
    );

    let amnt: number = parseFloat(
      this.currencyDirectiveFunctions.convertToSimpleValue(
        this.gDetailForm.controls[controlName].value
      )
    );
    const percentAmount = amnt / 100;

    amnt =
      amnt + percentAmount * this.gDetailForm.controls['postvTlrnce'].value;

    this.gDetailForm.controls['maxTrxAmount'].setValue(amnt ? amnt : 0); // To Avoid NaN

    if (fromgDetailDs) {
    } else {
      this.gDetailForm.controls['balAmount'].setValue(amnt ? amnt : 0);
    } // To Avoid NaN

    this.gDetailForm.controls['tolAmount'].setValue(
      this.currencyDirectiveFunctions.convertToSimpleValue(
        this.gDetailForm.controls['maxTrxAmount'].value
      ) -
        this.currencyDirectiveFunctions.convertToSimpleValue(
          this.gDetailForm.controls['amount'].value
        )
    );
    this.gDetailForm.controls['tolAmountCv'].setValue(
      this.currencyDirectiveFunctions.convertToSimpleValue(
        this.gDetailForm.controls['maxTrxAmount'].value
      ) -
        this.currencyDirectiveFunctions.convertToSimpleValue(
          this.gDetailForm.controls['amount'].value
        )
    );

    this.gDetailForm.controls['maxTrxAmountCv'].setValue(
      this.currencyDirectiveFunctions.convertToSimpleValue(
        this.gDetailForm.controls['maxTrxAmount'].value
      ) /
        this.currencyDirectiveFunctions.convertToSimpleValue(
          this.gDetailForm.controls['ccyRate'].value
        )
    );
    if (fromgDetailDs) {
    } else {
      this.gDetailForm.controls['balAmountCv'].setValue(
        this.currencyDirectiveFunctions.convertToSimpleValue(
          this.gDetailForm.controls['balAmount'].value
        ) /
          this.currencyDirectiveFunctions.convertToSimpleValue(
            this.gDetailForm.controls['ccyRate'].value
          )
      );
    }

    this.postvTlrnceChange('postvTlrnce');
    this.validateAmount_BidAmount();
  };

  /** This method if value is *2(Yes)* disables these
   * *LC Expiry,
   * Tenor Period,
   * Documentation Days,
   * Maturity Date* controls.
   * And if value is *1(No)*
   * enables them.
   **/
  disableOrEnableControlsAccToOpenEndedTenor = () => {
    const openEndedTenor: number = this.gDetailForm.controls['isOpenEnd'].value;
    if (openEndedTenor === 2) {
      this.hideAstericksFromLcAndMatDate = true;
      /** value of openEndedTenor 2 = Yes */
      if (document.getElementById('lastShipDate')) {
        document
          .getElementById('lastShipDate')
          .setAttribute('disabled', 'true');
        // this.gDetailForm.get('lastShipDate').setValue('');
        this.gDetailForm.get('lastShipDate').updateValueAndValidity();
      }
      if (document.getElementById('tenorPeriod')) {
        document.getElementById('tenorPeriod').setAttribute('disabled', 'true');
        // this.gDetailForm.get('deffPyDays').setValue(0);
        this.gDetailForm.get('deffPyDays').updateValueAndValidity();
      }
      if (document.getElementById('documentationDays')) {
        document
          .getElementById('documentationDays')
          .setAttribute('disabled', 'true');
        // this.gDetailForm.get('docDays').setValue(0);
        this.gDetailForm.get('docDays').updateValueAndValidity();
      }
      if (document.getElementById('matDate')) {
        document.getElementById('matDate').setAttribute('disabled', 'true');
        // this.gDetailForm.get('matDate').setValue('');
        this.gDetailForm.get('matDate').clearValidators();
        this.gDetailForm.get('matDate').updateValueAndValidity();
      }
    }
    if (openEndedTenor === 1) {
      this.hideAstericksFromLcAndMatDate = false;
      /** value of openEndedTenor 1 = No */
      if (document.getElementById('lastShipDate')) {
        document.getElementById('lastShipDate').removeAttribute('disabled');
        this.gDetailForm.get('lastShipDate').updateValueAndValidity();
      }
      if (document.getElementById('tenorPeriod')) {
        document.getElementById('tenorPeriod').removeAttribute('disabled');
        this.gDetailForm.get('deffPyDays').updateValueAndValidity();
      }
      if (document.getElementById('documentationDays')) {
        document
          .getElementById('documentationDays')
          .removeAttribute('disabled');
        this.gDetailForm.get('docDays').updateValueAndValidity();
      }
      if (document.getElementById('matDate')) {
        document.getElementById('matDate').removeAttribute('disabled');
        this.gDetailForm.get('matDate').setValidators([Validators.required]);
        this.gDetailForm.get('matDate').updateValueAndValidity();
      }
    }
  };

  /**
   * @summary This method displays the message if the validation fails.
   * @summary The Tenor Period of this deal is > the Tenor Period of its booked bid.
   */
  validateBidTenorPeriod = () => {
    let bidTenorPeriod = Number.parseInt(this.bidTenorPeriod);
    let creditTenorPeriod = Number.parseInt(
      this.gDetailForm.controls['deffPyDays'].value
    );

    if ((this.bussinessValidationSubmit = creditTenorPeriod > bidTenorPeriod)) {
      this.errorForBidTenorCheck = {
        isError: true,
        message: this.corrLocalize(
          'creditTenorPeriodCannotBeThanBidTenorPeriod'
        )
      };
    } else {
      this.errorForBidTenorCheck = {
        isError: false,
        message: ''
      };
    }
  };

  /**
   * @summary This method displays the message if the validation fails.
   * @summary The Tenor Period of this deal is > the Tenor Period of its booked bid.
   */
  validateBidDocDays = () => {
    let bidDocDays = Number.parseInt(this.bidDocDays);
    let creditDocDays = Number.parseInt(
      this.gDetailForm.controls['docDays'].value
    );

    if ((this.bussinessValidationSubmit = creditDocDays > bidDocDays)) {
      this.errorForBidDocDays = {
        isError: true,
        message: this.corrLocalize(
          'creditTenorPeriodCannotBeThanBidTenorPeriod'
        )
      };
    } else {
      this.errorForBidDocDays = {
        isError: false,
        message: ''
      };
    }
  };

  validateBidMatCredMat = () => {
    let matDate = this.bidMatDate; // bid mat date
    let credMatDate = this.gDetailForm.controls['matDate'].value; // credit mat date

    if (
      (this.bussinessValidationSubmit = this.dealCommon.checkDateLessThanCheck(
        credMatDate,
        matDate
      ))
    ) {
      this.errorForBidMatCheck = {
        isError: true,
        message: this.corrLocalize(
          'creditTenorPeriodCannotBeThanBidTenorPeriod'
        )
      };
    } else {
      this.errorForBidMatCheck = {
        isError: false,
        message: ''
      };
    }
  };

  validateBidStDateCredStDate = () => {
    let stDate = this.bidStDate; // bid exposure date
    let credStDate = this.gDetailForm.controls['stDate'].value; // cred exposure date

    if (
      (this.bussinessValidationSubmit = this.dealCommon.checkDateLessThanCheck(
        stDate,
        credStDate
      ))
    ) {
      this.errorForBidStDateCheck = {
        isError: true,
        message: this.corrLocalize(
          'creditDealExposureDateCannotBeLessThanBidDealExposureDate'
        )
      };
    } else {
      this.errorForBidStDateCheck = {
        isError: false,
        message: ''
      };
    }
  };

  /**
   * @param pStDate Date passed from the HTML form control.
   * @param pExpDate Date passed from the HTML form control.
   *
   * @summary This method displays the message if the validation fails.
   * @summary LC Expiry Date CANNOT be < the Exposure Date. Please update the LC Expiry Date value.
   */
  validateLcExpiryDate_ExposureDate = (pStDate, pExpDate) => {
    const firstDate = this.gDetailForm.controls[pStDate].value;
    const secondDate = this.gDetailForm.controls[pExpDate].value;

    if (
      (this.bussinessValidationSubmit = this.dealCommon.checkDateLessThanCheck(
        firstDate,
        secondDate
      ))
    ) {
      this.dealCommon.ErrorForLcExpiryCheckByExposure = {
        isError: true,
        message: this.corrLocalize(
          'lcExpiryDateCannotbeLesstheExposureDatePleaseUpdateTheLcExpiryDatevalue'
        )
      };
    } else {
      this.dealCommon.ErrorForLcExpiryCheckByExposure = {
        isError: false,
        message: ''
      };
    }
  };

  /**
   * @param pStDate Date passed from the HTML form control.
   * @param pLastShipDate Date passed from the HTML form control.
   *
   * @summary This method displays the message if the validation fails.
   * @summary Latest Shipment Date CANNOT be < the Original Exposure Date. Please update the Latest Shipment Date value.
   */
  validateLatestShipDate_ExposureDate = (pStDate, pLastShipDate) => {
    const firstDate = this.gDetailForm.controls[pStDate].value;
    const secondDate = this.gDetailForm.controls[pLastShipDate].value;

    if (secondDate === '') {
      return;
    }

    if (
      (this.bussinessValidationSubmit = this.dealCommon.checkDateLessThanCheck(
        firstDate,
        secondDate
      ))
    ) {
      this.dealCommon.ErrorForLatestShipmentCheckByExposure = {
        isError: true,
        message: this.corrLocalize(
          'latestShipmentDateCannotbeLesstheOriginalExposureDatePleaseUpdateTheLatestShipmentDatevalue'
        )
      };
    }
  };

  /**
   * @param pLastShipDate Date passed from the HTML form control.
   * @param pLcExpiryDate Date passed from the HTML form control.
   *
   * @summary This method displays the message if the validation fails.
   * @summary Latest Shipment Date CANNOT be > the LC Expiry Date. Please update the Latest Shipment Date value.
   */
  validateLatestShipDate_LcExpiry = (pLastShipDate, pLcExpiryDate) => {
    const firstDate = this.gDetailForm.controls[pLastShipDate].value;
    const secondDate = this.gDetailForm.controls[pLcExpiryDate].value;

    if (firstDate === '') {
      return;
    }

    if (
      (this.bussinessValidationSubmit = this.dealCommon.checkDateGreaterThanCheck(
        firstDate,
        secondDate
      ))
    ) {
      this.dealCommon.ErrorForLatestShipmentCheckByLcExpiry = {
        isError: true,
        message: this.corrLocalize(
          'latestShipmentDateCannotbeGreatertheLcExpiryDatePleaseUpdateTheLatestShipmentDatevalue'
        )
      };
    }
  };

  /**
   * @param pMatDate Date passed from the HTML form control.
   * @param pOrigExpDate Date passed from the HTML form control.
   *
   * @summary This method displays the message if the validation fails.
   * @summary Maturity Date CANNOT be <= Original Exposure Date.  Please update the Maturity Date value.
   */
  validateMaturityDate_OriginalExposureDate = (pMatDate, pOrigExpDate) => {
    const matDate = this.gDetailForm.controls[pMatDate].value;
    const origStDate = this.gDetailForm.controls[pOrigExpDate].value;

    if (
      (this.bussinessValidationSubmit = this.dealCommon.checkDateLessThanOrEqualCheck(
        matDate,
        origStDate
      ))
    ) {
      this.dealCommon.ErrorForMaturityDateCheckByExposure = {
        isError: true,
        message: this.corrLocalize(
          'maturityDateCannotBeLessOrEqualToOriginalExposureDate'
        )
      };
    }
  };

  /**
   * @param pMatDate Date passed from the HTML form control.
   *
   * @summary This method displays the message if the validation fails.
   * @summary Maturity Date CANNOT be < Current Business Date. Please update the Maturity Date value.
   */
  validateMaturityDate_CurrentBusinessDate = pMatDate => {
    let getDateFormat = new Date();
    let CurrentBusinessDate = new Date(
      this.datePipe.transform(
        getDateFormat.getFullYear() +
          '-' +
          (getDateFormat.getMonth() + 1) +
          '-' +
          getDateFormat.getDate(),
        'yyyy-MM-dd'
      )
    );

    const matDate = this.gDetailForm.controls[pMatDate].value;
    if (
      (this.bussinessValidationSubmit = this.dealCommon.checkDateLessThanBusinessDate(
        new Date(matDate),
        CurrentBusinessDate
      ))
    ) {
      this.dealCommon.ErrorForMaturityDateCheckByCurrentBusinessDate = {
        isError: true,
        message: this.corrLocalize(
          'maturityDateCannotbeLessCurrentBusinessDatePleaseUpdatetheMaturityDatevalue'
        )
      };
    } else {
      this.dealCommon.ErrorForMaturityDateCheckByCurrentBusinessDate = {
        isError: false,
        message: ''
      };
    }
  };

  /**
   * @param pMatDate Date passed from the HTML form control.
   * @param pLcExpiryDate Date passed from the HTML form control.
   *
   * @summary This method displays the message if the validation fails.
   * @summary Maturity Date CANNOT be < LC Expiry Date. Please update the Maturity Date value.
   */
  validateMaturityDate_LcExpiryDate = (pMatDate, pLcExpiryDate) => {
    const matDate = this.gDetailForm.controls[pMatDate].value;
    const lcExpiry = this.gDetailForm.controls[pLcExpiryDate].value;

    if (
      (this.bussinessValidationSubmit = this.dealCommon.checkDateLessThanCheck(
        lcExpiry,
        matDate
      ))
    ) {
      this.dealCommon.ErrorForMaturityDateCheckByLcExpiryDate = {
        isError: true,
        message: this.corrLocalize('maturityDateCannotBeLessThanLcExpiryDate')
      };
    }
  };

  validateAmount_BidAmount = () => {
    let amount = this.gDetailForm.controls['maxTrxAmount'].value;

    let bidAmount = this.bidAmountCV;

    amount = Number.parseFloat(
      this.currencyDirectiveFunctions.convertToSimpleValue(amount)
    );

    bidAmount = Number.parseFloat(
      this.currencyDirectiveFunctions.convertToSimpleValue(bidAmount)
    );

    if (
      (this.bussinessValidationSubmit = this.dealCommon.checkAmountIsGreaterThan(
        amount,
        bidAmount
      ))
    ) {
      this.dealCommon.ErrorForAmountByBidAmount = {
        isError: true,
        message: this.corrLocalize('CreditAmountCannotBeGreaterThanBidAmount')
      };
    } else {
      this.dealCommon.ErrorForAmountByBidAmount = {
        isError: false,
        message: ''
      };
    }
  };

  validateAmount_CumulativeExposureException = () => {
    let detailScreenCountsDto = new Object() as DetailScreenCountsDto;

    this.dealScreenCountsSubscriber = this.dealScreenCountsData$.subscribe(
      data => {
        detailScreenCountsDto.inProcessPaymentAmountCv =
          data.inProcessPaymentAmountCv;
        detailScreenCountsDto.bidInProcessMatSchAmountCv =
          data.bidInProcessMatSchAmountCv;
      }
    );

    let creditAmount = Number.parseFloat(
      this.currencyDirectiveFunctions.convertToSimpleValue(
        this.gDetailForm.controls['maxTrxAmountCv'].value
      )
    );

    let bidInProcessAmount = Number.parseFloat(
      this.currencyDirectiveFunctions.convertToSimpleValue(this.bidInProcess)
    );

    let bidInProcessPaymentAmount = Number.parseFloat(
      this.currencyDirectiveFunctions.convertToSimpleValue(
        detailScreenCountsDto.inProcessPaymentAmountCv
      )
    );

    let bidInProcessMaturityScheduleAmountCv = Number.parseFloat(
      this.currencyDirectiveFunctions.convertToSimpleValue(
        detailScreenCountsDto.bidInProcessMatSchAmountCv
      )
    );

    let bidAmount = Number.parseFloat(
      this.currencyDirectiveFunctions.convertToSimpleValue(this.bidAmountCV)
    ); // bid amount

    let amountToCheck =
      creditAmount +
      bidInProcessAmount +
      bidInProcessPaymentAmount +
      bidInProcessMaturityScheduleAmountCv;

    Number.parseFloat(
      this.currencyDirectiveFunctions.convertToSimpleValue(amountToCheck)
    );

    if (amountToCheck >= 0) {
      if (amountToCheck > bidAmount) {
        return true;
      } else {
        return false;
      }
    }
  };

  maturityDateUpdateWithTenorAndDoc = (controlName: any) => {
    let matDate: Date = new Date(this.gDetailForm.controls['matDate'].value);
    let expDate: Date = new Date(this.gDetailForm.controls['expDate'].value);
    let val = this.gDetailForm.controls['matDate'].value;
    let val2 = this.gDetailForm.controls['expDate'].value;
    if (val === '' || val === null) {
      if (val2 === '' || val2 === null) {
        return;
      } else {
        matDate = expDate;
      }
    }

    if (val2 === null) {
      return;
    }

    let deffPyDays: number = this.gDetailForm.controls['deffPyDays'].value;
    let docDays: number = this.gDetailForm.controls['docDays'].value;
    let sum: number = deffPyDays + docDays;

    if (controlName.includes('docDays')) {
      let oldVal =
        matDate.valueOf() -
        expDate.valueOf() -
        deffPyDays * 24 * 60 * 60 * 1000;
      let oldValProper = oldVal / (24 * 60 * 60 * 1000);
      sum = docDays - oldValProper;
    } else {
      let oldVal =
        matDate.valueOf() - expDate.valueOf() - docDays * 24 * 60 * 60 * 1000;
      let oldValProper = oldVal / (24 * 60 * 60 * 1000);
      sum = deffPyDays - oldValProper;
    }
    matDate = new Date(matDate.valueOf() + sum * 24 * 60 * 60 * 1000);
    this.gDetailForm.controls['matDate'].setValue(
      this.datePipe.transform(matDate, 'yyyy-MM-dd')
    );
  };

  /** This method updates Maturity Date w.r.t Tenor Period */
  updateMaturityOrLcExpiry = (controlName: any) => {
    let deffPyDays: number = this.gDetailForm.controls['deffPyDays'].value;
    let docDays: number = this.gDetailForm.controls['docDays'].value;
    let sum: number = deffPyDays + docDays;
    let matDate: Date = new Date(this.gDetailForm.controls['matDate'].value);
    let expDate: Date = new Date(this.gDetailForm.controls['expDate'].value);

    if (this.gDetailForm.controls['expDate'].value === null) matDate = expDate;
    if (controlName.includes('Date')) {
      if (controlName.includes('mat')) {
        let d = new Date(matDate.valueOf() - sum * 24 * 60 * 60 * 1000);
        // This block of code updates the lcExpiry date too.
        // this.gDetailForm.controls['expDate'].setValue(
        //   this.datePipe.transform(d, 'yyyy-MM-dd')
        // );
        if (
          Math.abs(
            (matDate.valueOf() -
              expDate.valueOf() -
              docDays * 24 * 60 * 60 * 1000) /
              (24 * 60 * 60 * 1000)
          ) !==
          (matDate.valueOf() -
            expDate.valueOf() -
            docDays * 24 * 60 * 60 * 1000) /
            (24 * 60 * 60 * 1000)
        ) {
          this.gDetailForm.controls['deffPyDays'].setValue(0);
        } else {
          this.gDetailForm.controls['deffPyDays'].setValue(
            (matDate.valueOf() -
              expDate.valueOf() -
              docDays * 24 * 60 * 60 * 1000) /
              (24 * 60 * 60 * 1000)
          );
        }
      } else {
        let d = new Date(expDate.valueOf() + sum * 24 * 60 * 60 * 1000);
        this.gDetailForm.controls['matDate'].setValue(
          this.datePipe.transform(d, 'yyyy-MM-dd')
        );
      }
    } // else {
    //   if (controlName.includes('docDays')) {
    //     let oldVal =
    //       matDate.valueOf() -
    //       expDate.valueOf() -
    //       deffPyDays * 24 * 60 * 60 * 1000;
    //     let oldValProper = oldVal / (24 * 60 * 60 * 1000);
    //     sum = docDays - oldValProper;
    //   } else {
    //     let oldVal =
    //       matDate.valueOf() - expDate.valueOf() - docDays * 24 * 60 * 60 * 1000;
    //     let oldValProper = oldVal / (24 * 60 * 60 * 1000);
    //     sum = deffPyDays - oldValProper;
    //   }

    //   if (matDate.valueOf() - new Date().valueOf() <= -1573125792985) return;
    //   expDate = new Date(expDate.valueOf() + sum * 24 * 60 * 60 * 1000);

    //   // This block of code updates the lcExpiry date too.
    //   // this.gDetailForm.controls['expDate'].setValue(
    //   //   this.datePipe.transform(expDate, 'yyyy-MM-dd')
    //   // );

    //   expDate = new Date(this.gDetailForm.controls['expDate'].value);

    //   let d = new Date(
    //     expDate.valueOf() + (docDays + deffPyDays) * 24 * 60 * 60 * 1000
    //   );

    //   this.gDetailForm.controls['matDate'].setValue(
    //     this.datePipe.transform(d, 'yyyy-MM-dd')
    //   );
    // }

    // this.comparisonOfDates();
  };

  /** This method updates *Original Exposure Date* with respect to *Exposure Date */
  updateOriginalExposureDate = () => {
    // Storing the value in stDate of newly selected date
    const stDate = this.gDetailForm.controls['stDate'].value; // Exposure Date
    // Setting the value of control name = origStDate with newly selected date
    this.gDetailForm.controls['origStDate'].setValue(stDate);
  };

  /** This method removes asterick from below fields
     > TFS / LC Ref. No.,
     > Product Category,
     > Incidental Deal,
     > LGD,
     > Goods / Commodity Code,
     > Sector / Desk Code,
     > Applicant Code,
     > Maturity Date
   */
  makeMandatoryOrNonMandatory = (event: any) => {
    if (event.value === 0) {
      this.hideAsterick = false;
    } else {
      this.hideAsterick = true;
    }
  };

  // Check Boxes functions start here
  setReservationRequired = (e: any): void => {
    this.gDetailDS.isReservationReq = e.value ? 1 : 0;
  };

  setRefererRequired = (e: any): void => {
    this.gDetailDS.isRefrReq = e.value ? 1 : 0;
  };
  // ^ Check Boxes functions end here

  // Select Boxes functions start here
  getProductCategoryType = (): any => {
    return [
      { id: 1, val: 'Funded' },
      { id: 2, val: 'Unfunded' }
    ];
  };

  getBidOrCredit = () => {
    return [
      { id: 0, val: 'Credit' },
      { id: 1, val: 'Bid' }
    ];
  };

  getIncidentalDeal = (): any => {
    return [
      { id: 1, val: 'Comprehensive' },
      { id: 2, val: 'Country / Cross Border' },
      { id: 3, val: 'Customer / Commercial' },
      { id: 4, val: 'None' }
    ];
  };

  getOpenEndedTenor = (): any => {
    return [
      { id: 1, val: 'No' },
      { id: 2, val: 'Yes' }
    ];
  };
  // ^ Select Box functions end here

  onToolbarPreparing(e) {
    e.toolbarOptions.items.unshift({
      location: 'after',
      widget: 'dxButton',
      options: {
        icon: 'refresh',
        hint: this.corrLocalize('refresh'),
        onClick: this.refreshDataGrid.bind(this)
      }
    });
  }

  refreshDataGrid() {
    this.dataGrid.instance.refresh();
  }

  dealDistRequestLookup = (Id: string) => {
    this.store.dispatch(this.commonActions.setInputData('dealType', 'T'));

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(Id, this.store.getState().common.csLookupObject.lookupArgs);
  };
  // Lookup functions start here
  /**
   * Setting the value to property of lookupArgs.
   * Note we are sending the code from Site detail component.
   * @param {id} contains the lookup name
   * In other methods we are sending the name only.
   */
  autoApprovalAuditShowLookup = (Id: string) => {
    this.store.dispatch<any>(
      this.commonActions.setLookupParamData(
        'autoApprovalAuditLookupUrl',
        '/autoapprovalrule/autoapprovalaudit/1'
      )
    );
    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(Id, this.store.getState().common.csLookupObject.lookupArgs);
  };

  viewLimitAvailabilityShowLookup = (Id: string) => {
    this.store.dispatch<any>(
      this.commonActions.setLookupParamData(
        'lacLookupUrl',
        '/transaction/' + this.store.getState().common.inputData.sysSeq
      )
    );
    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(Id, this.store.getState().common.csLookupObject.lookupArgs);
  };

  ShowLookupLimitExcess = (Id: string) => {
    this.store.dispatch<any>(
      this.commonActions.setLookupParamData(
        'violationLookupUrl',
        '/transaction/' + this.store.getState().common.inputData.sysSeq
      )
    );
    this.store.dispatch<any>(this.commonActions.showLookupCond());
    this.ShowLookup(Id, this.store.getState().common.csLookupObject.lookupArgs);
  };

  // requestExcessApproval = (lookupId: string) => {
  //   this.store.getState().common.csLookupObject.lookupArgs = {
  //     searchedText: ''
  //   };

  //   /** calling the lookup with the given lookupArgs */
  //   this.ShowLookup(
  //     lookupId,
  //     this.store.getState().common.csLookupObject.lookupArgs
  //   );
  // };

  ShowLookupSite = (Id: string) => {
    this.store.dispatch<any>(
      this.commonActions.setInputData('isViewMoreChange', true)
    );

    /** setting the value to property of lookupArgs */
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.gDetailForm.controls['branchName'].value
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(Id, this.store.getState().common.csLookupObject.lookupArgs);
  };

  /**
   * Setting the value to property of lookupArgs.
   * Note we are sending the code from Counter Party detail component.
   * @param {id} contains the lookup name
   * In other methods we are sending the name only.
   */
  ShowLookupCounterParty = (Id: string) => {
    /** setting the value to property of lookupArgs */
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.gDetailForm.controls['cpName'].value
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(Id, this.store.getState().common.csLookupObject.lookupArgs);
  };

  /**
   * Setting the value to property of lookupArgs.
   * Note we are sending the code from Product detail component.
   * @param {id} contains the lookup name
   * In other methods we are sending the name only.
   */
  ShowLookupProduct = (Id: string) => {
    /** setting the value to property of lookupArgs */
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.gDetailForm.controls['prodName'].value
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(Id, this.store.getState().common.csLookupObject.lookupArgs);
  };

  /**
   * Setting the value to property of lookupArgs.
   * Note we are sending the code from Goods detail component.
   * @param {id} contains the lookup name
   * In other methods we are sending the name only.
   */
  ShowLookupGoods = (Id: string) => {
    /** setting the value to property of lookupArgs */
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.gDetailForm.controls['gdsName'].value
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(Id, this.store.getState().common.csLookupObject.lookupArgs);
  };

  /**
   * Setting the value to property of lookupArgs.
   * Note we are sending the code from Applicant detail component.
   * @param {id} contains the lookup name
   * In other methods we are sending the name only.
   */
  ShowLookupApplicant = (Id: string) => {
    /** setting the value to property of lookupArgs */
    console.log(this.gDetailDS.branchSysSeq, 'siteSysSeq');
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.gDetailForm.controls['applName'].value,
      siteSysSeq: this.gDetailDS.branchSysSeq
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(Id, this.store.getState().common.csLookupObject.lookupArgs);
  };

  /**
   * Setting the value to property of lookupArgs.
   * Note we are sending the code from Beneficiary detail component.
   * @param {id} contains the lookup name
   * In other methods we are sending the name only.
   */
  ShowLookupBeneficiary = (Id: string) => {
    /** setting the value to property of lookupArgs */
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.gDetailForm.controls['beneName'].value,
      siteSysSeq: this.loggedInUserSite
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(Id, this.store.getState().common.csLookupObject.lookupArgs);
  };

  /**
   * Setting the value to property of lookupArgs.
   * Note we are sending the code from Currency detail component.
   * @param {id} contains the lookup name
   * In other methods we are sending the name only.
   */
  ShowLookupCurrency = (Id: string) => {
    /** setting the value to property of lookupArgs */
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.gDetailForm.controls['ccyName'].value
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(Id, this.store.getState().common.csLookupObject.lookupArgs);

    return this.lookupResultSet$.subscribe(data => {
      if (data != undefined) {
        if (data !== 'lookupResultSet') {
          this.transccyName = data.ccyName;
        }
      }
    });
  };

  /**
   * Setting the value to property of lookupArgs.
   * Note we are sending the code from Client Type detail component.
   * @param {id} contains the lookup name
   * In other methods we are sending the name only.
   */
  ShowLookupClientType = (Id: string) => {
    /** setting the value to property of lookupArgs */
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.gDetailForm.controls['ctTypeName'].value
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(Id, this.store.getState().common.csLookupObject.lookupArgs);
  };

  /**
   * Setting the value to property of lookupArgs.
   * Note we are sending the code from Sector detail component.
   * @param {id} contains the lookup name
   * In other methods we are sending the name only.
   */
  ShowLookupSector = (Id: string) => {
    /** setting the value to property of lookupArgs */
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.gDetailForm.controls['sctrName'].value
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(Id, this.store.getState().common.csLookupObject.lookupArgs);
  };

  /**
   * Setting the value to property of lookupArgs.
   * Note we are sending the code from Counter Party detail component.
   * @param {id} contains the lookup name
   * In other methods we are sending the name only.
   */
  ShowLookupAdvBankCode = (Id: string) => {
    /** setting the value to property of lookupArgs */
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.gDetailForm.controls['advCbName'].value
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(Id, this.store.getState().common.csLookupObject.lookupArgs);
  };

  /**
   * Setting the value to property of lookupArgs.
   * Note we are sending the code from Industry detail component.
   * @param {id} contains the lookup name
   * In other methods we are sending the name only.
   */
  ShowLookupIndustry = (Id: string) => {
    /** setting the value to property of lookupArgs */
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.gDetailForm.controls['indName'].value
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(Id, this.store.getState().common.csLookupObject.lookupArgs);
  };

  /**
   * Setting the value to property of lookupArgs.
   * Note we are sending the code from Country detail component.
   * @param {id} contains the lookup name
   * In other methods we are sending the name only.
   */
  ShowLookupShipFromCountry = (Id: string) => {
    /** setting the value to property of lookupArgs */
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.gDetailForm.controls['shipFromCtryName'].value
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(Id, this.store.getState().common.csLookupObject.lookupArgs);
  };

  /**
   * Setting the value to property of lookupArgs.
   * Note we are sending the code from Country detail component.
   * @param {id} contains the lookup name
   * In other methods we are sending the name only.
   */
  ShowLookupShipToCountry = (Id: string) => {
    /** setting the value to property of lookupArgs */
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.gDetailForm.controls['shipToCtryName'].value
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(Id, this.store.getState().common.csLookupObject.lookupArgs);
  };

  /**
   * Setting the value to property of lookupArgs.
   * Note we are sending the code from Country detail component.
   * @param {id} contains the lookup name
   * In other methods we are sending the name only.
   */
  ShowLookupShipViaCountry = (Id: string) => {
    /** setting the value to property of lookupArgs */
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.gDetailForm.controls['shipViaCtryName'].value
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(Id, this.store.getState().common.csLookupObject.lookupArgs);
  };

  /**
   * Setting the value to property of lookupArgs.
   * Note we are sending the code from Country detail component.
   * @param {id} contains the lookup name
   * In other methods we are sending the name only.
   */
  ShowLookupShipFinalDestinationCtry = (Id: string) => {
    /** setting the value to property of lookupArgs */
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.gDetailForm.controls['shipFinlDestCtryName'].value
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(Id, this.store.getState().common.csLookupObject.lookupArgs);
  };

  viewCommentShowLookup = (Id: string) => {
    this.store.getState().common.csLookupObject.lookupArgs = {
      commentsType: 'P'
    };
    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(Id, this.store.getState().common.csLookupObject.lookupArgs);
  };

  insertCommentShowLookup = (Id: string) => {
    this.store.getState().common.csLookupObject.lookupArgs = {
      commentsType: 'P'
    };
    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(Id, this.store.getState().common.csLookupObject.lookupArgs);
  };
  //  ^ Lookup functions end here

  cancel = () => {
    this.store.dispatch<any>(this.commonActions.setIsNewFromMenu(false));
    this.submitted = false;
    this.store.dispatch<any>(this.commonActions.errormsg(null));

    if (this.gIsNew) {
      this.store.dispatch<any>(this.commonActions.isNewRecord(false));
      this.showGrid();

      this.store.dispatch<any>(
        this.menuActions.setCurrentFldrKey('operationsEnteredTransaction')
      );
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

  reservedLimit() {
    this.ShowLookup('reservationLookup');
  }

  showLinkedDeals(from, isreturn?) {
    this.showLookupIncreamentAccordionLevel();
    if (isreturn) {
      return;
    }
    let isDetached = -1;
    let url = '/transaction/parentlookupgrid';
    if (from === 'Linked') {
      isDetached = 1;
    } else if (from === 'InProcess') {
      isDetached = 0;
    } else return;

    this.openParentLookup = true;
    this.store.dispatch<any>(this.commonActions.setLoadVisibleTemp(true));
    this.store.dispatch<any>(
      this.commonActions.getParentLookupGrid(
        this.gDetailDS.sysSeq,
        url,
        isDetached,
        this.gDetailDS.trxType
      )
    );
    // this.ShowLookup('pbLookup');
  }

  showDistributions() {
    this.showLookupIncreamentAccordionLevel();
    this.store.dispatch<any>(this.commonActions.setLoadVisibleTemp(true));
    this.store.dispatch<any>(
      this.commonActions.getDistributionsWithDeal(
        this.gDetailDS.sysSeq,
        this.gDetailDS.trxType
      )
    );
  }

  focusFunction() {
    this.gDetailForm.controls['amount'].setValue(
      this.currencyDirectiveFunctions.convertToSimpleValue(
        this.gDetailForm.controls['amount'].value
      )
    );
  }

  viewApprovedExceptions = (lookupId: string) => {
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: ''
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(
      lookupId,
      this.store.getState().common.csLookupObject.lookupArgs
    );
  };
  //work for accordian
  // hideAccordians() {
  //   this.store.dispatch<any>(
  //     this.commonActions.setInputData('hideAccordianHtml', true)
  //   );
  //   if (this.dataGrid && this.dataGrid.instance) {
  //     this.dataGrid.instance.refresh();
  //   }
  //   this.// hideExposureAccordionBasedOnStatus = true;
  //   this.isHidden = false;
  //   this.isExpand = true;
  // }
  // showAccordians() {
  //   this.store.dispatch<any>(
  //     this.commonActions.setInputData('hideAccordianHtml', false)
  //   );
  //   if (this.dataGrid && this.dataGrid.instance) {
  //     this.dataGrid.instance.refresh();
  //   }
  //   this.// hideExposureAccordionBasedOnStatus = false;
  //   this.isHidden = true;
  //   this.isExpand = false;
  //   this.selectindex = '0';
  // }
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

  showDealAmendments(isreturn?) {
    this.showLookupIncreamentAccordionLevel();
    console.log(isreturn, 'ISRETURN');
    if (isreturn) {
      return;
    }
    // this.store.dispatch<any>(
    //   this.commonActions.setInputData('fromDistribution', true)
    // );
    this.openParentLookup = true;
    this.store.dispatch<any>(this.commonActions.setLoadVisibleTemp(true));
    this.store.dispatch(
      this.commonActions.setInputData('gActionDsTA', [
        {
          prvValue: 1510,
          action: this.corrLocalize(TaskConstant.VIEW_LIMIT_AVAILABILITY)
        }
      ])
    );
    this.store.dispatch<any>(
      this.commonActions.getAmendmentLookupGrid(
        this.gDetailDS.sysSeq,
        '/transactionamendment/transactions',
        'TA'
      )
    );
  }

  printReport() {
    let name;
    let siteCode;
    let leName;
    let userName;
    let userSysSeq;
    this.userData$.subscribe(userdata => {
      userName = userdata.username;
      name = userdata.name;
      siteCode = userdata.siteCode;
      leName = userdata.leName;
      userSysSeq = userdata.sysSeq;
    });

    return this.dataService
      .downloadFileOnePage(
        this.store.getState().common.inputData.actionUrl + '/onepagereport',
        this.store.getState().common.inputData.sysSeq,
        {
          currentUserName: userName,
          currentName: name,
          currentSiteId: siteCode,
          currentLeName: leName,
          currentUserSysSeq: userSysSeq
        }
      )
      .subscribe(
        (data: any) => {
          if (data) {
            notify('Downloaded', 'success', 3000);

            let blob: any = new Blob([data.blob()], {
              type: 'text/json; charset=utf-8'
            });
            window.location.href = data.url;
          }
        },
        (err: HttpErrorResponse) => {
          if (err.error instanceof Error) {
          } else {
            if (err.status === 401) {
              this.store.dispatch<any>(this.commonActions.unauthorizedAccess());
            }
            this.store.dispatch<any>(
              this.commonActions.errormsg(
                err.error.apierror !== undefined
                  ? err.error.apierror.message
                  : err.error.message
              )
            );

            notify(
              err.error.apierror !== undefined
                ? err.error.apierror.message
                : err.error.message
            );
          }
        }
      );
  }
  //work for accordian
  hideApprovedAccordian() {
    // debugger;
    // console.log(this.gDetailForm.controls['status'].value, 'status');
    console.log(this.gDetailDS.status, 'status');

    let statusArr = [840, 610, 590, 560, 640];
    // status: [this.gDetailDS.status
    if (
      // statusArr.includes(this.gDetailForm.controls['status'].value) ||
      statusArr.includes(this.gDetailDS.status)
    ) {
      this.isShowAccordianItemOnApproved = true;
    } else {
      this.isShowAccordianItemOnApproved = false;
    }
  }

  onRowPrepared(e, des) {
    // debugger;
    if (des == 'exposureGrid') {
      if (e.rowType === 'group' && e.groupIndex === 0) {
        e.rowElement.style.display = 'none';
      } else if (e.rowType === 'group' && e.groupIndex === 2) {
        e.rowElement.style.display = 'none';
      }
    }
  }
  explicitLock(sec) {
    if (this.gDetailDS.isExplicitLock != undefined) {
      if (
        this.gDetailDS.isExplicitLock != undefined &&
        this.gDetailDS.isExplicitLock === 1 &&
        this.gDetailDS.lockBySysSeq === this.currentUserSysSeq
      ) {
        let index = this.gActionDS.findIndex(x => x.prvValue === 660);
        debugger;
        this.gActionDS.splice(index, 1, {
          prvValue: 5030,
          action: this.corrLocalize(TaskConstant.UNLOCK_MANUAL_LOCK_DEAL)
        });
        debugger;
        this.gDetailForm.controls['secStatusDescr'].setValue('Locked');
      } else if (
        this.gDetailDS.isExplicitLock != undefined &&
        this.gDetailDS.isExplicitLock === 1
      ) {
        this.gActionDS = this.getSelectActions(140);
        this.gDetailForm.controls['secStatusDescr'].setValue('Locked');
      }
    }
  }
}
