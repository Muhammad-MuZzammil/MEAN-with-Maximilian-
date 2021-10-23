import {
  Component,
  OnInit,
  ComponentFactoryResolver,
  AfterViewInit,
  AfterContentInit,
  ViewChild,
  AfterViewChecked,
  ViewChildren,
  QueryList
} from '@angular/core';
import { DetailComponent } from 'app/modules/common/components/CoreScripts/detail.component';
import { NgRedux, select } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { DialogService } from 'app/modules/common/services/dialog.service';
import { FormBuilder, Validators } from '@angular/forms';
import { DatePipe, DecimalPipe } from '@angular/common';
import { DataService } from 'app/appstore/data.service';
import { ComponentItem } from 'app/modules/common/components/Host/component-host-item';
import { SiteLookupComponent } from 'app/modules/security/components/site/site-lookup/site-lookup.component';
import { CounterpartyLookupComponent } from 'app/modules/setup/components/counterparty/counterparty-lookup/counterparty-lookup.component';
import { ProductLookupComponent } from 'app/modules/setup/components/product/product-lookup/product-lookup.component';
import { GoodsLookupComponent } from 'app/modules/setup/components/goods/goods-lookup/goods-lookup.component';
import { SectorLookupComponent } from 'app/modules/setup/components/sector/sector-lookup/sector-lookup.component';
import { ApplicantLookupComponent } from 'app/modules/setup/components/applicant/applicant-lookup/applicant-lookup.component';
import { BeneficiaryLookupComponent } from 'app/modules/setup/components/beneficiary/beneficiary-lookup/beneficiary-lookup.component';
import { ClientTypeLookupComponent } from 'app/modules/setup/components/client-type/client-type-lookup/client-type-lookup.component';
import { IndustryLookupComponent } from 'app/modules/setup/components/industry/industry-lookup/industry-lookup.component';
import { CountryLookupComponent } from 'app/modules/setup/components/country/country-lookup/country-lookup.component';
import { ViewMoreBeneficiaryComponent } from '../../common/view-more-beneficiary/view-more-beneficiary.component';
import { ViewMoreApplicantComponent } from '../../common/view-more-applicant/view-more-applicant.component';
import { CurrencyLookupComponent } from 'app/modules/setup/components/currency/currency-lookup/currency-lookup.component';
import { TransactionActions } from 'app/appstore/transaction/transaction.actions';
import { ViewMoreDetail } from '../../common/view-more-detail/view-more-detail';
import { ViewMoreDetailComponent } from '../../common/view-more-detail/view-more-detail.component';
import { TaskConstant } from 'app/modules/common/enums-constants/task-const.const';
import { DealCommonComponent } from '../../common/deal-common.component';
import {
  CurrencyDirectiveFunctions,
  localizeDetailData
} from '../../../../common/directives/currency-directive-functions';
import notify from 'devextreme/ui/notify';
import { InsertCommentComponent } from '../../common/comment/insert-comment/insert-comment.component';
import { ViewCommentComponent } from '../../common/comment/view-comment/view-comment.component';

import {
  DealTypeEnums,
  OperationCommonEnums,
  OperationTypeSysSeqEnums
} from 'app/modules/common/enums-constants/operation-common.enums';
import { DxAccordionComponent, DxDataGridComponent } from 'devextreme-angular';
import { LimitExcessViolationComponent } from '../../common/limit-excess-violation/limit-excess-violation.component';
import { DealDistributionRequestLookupComponent } from '../../common/deal-distribution-request/deal-distribution-request-lookup/deal-distribution-request-lookup.component';
import { ReboundRequestPopupComponent } from '../../common/comment/rebound-request-popup/rebound-request-popup.component';
import { confirm, custom } from 'devextreme/ui/dialog';
import { DealLookupGridComponent } from '../../common/deal-lookup-grid/deal-lookup-grid.component';
import { DealSummaryLookupComponent } from '../../common/deal-summary-lookup/deal-summary-lookup.component';
import { ExcessApprovalRequestComponent } from '../../common/excess-approval-request/excess-approval-request.component';
import { DeallockConstant } from '../../common/deal-lock.const';
import { DealLock } from '../../common/deallock';
import { DealTypeConstants } from '../../common/deal-type.const';
import { AutoApprovalAuditComponent } from '../../common/auto-approval-audit/auto-approval-audit.component';
import { ValidityOfApprovalComponent } from '../../common/validity-of-approval/validity-of-approval.component';

import { MenuActions } from 'app/appstore/menu/menu.actions';
import { AppLinks } from 'app/modules/common/enums-constants/app-links.const';
import { ValueDateLookupComponent } from '../../common/value-date-lookup/value-date-lookup.component';
import { TableEnums } from 'app/modules/common/enums-constants/table-enum.enum';
import { DealDistBookedGridComponent } from '../../common/deal-dist-booked-grid/deal-dist-booked-grid.component';
import { ApprovedExceptionsComponent } from '../../common/approved-exceptions/approved-exceptions.component';
// import { ParticipationBoughtDetailLookupComponent } from '../participation-bought-detail-lookup/participation-bought-detail-lookup.component';
import { ActionEnums } from 'app/modules/common/enums-constants/detail-enums.enum';
import { LacCheckComponent } from 'app/modules/limits/component/limitAvailabilityCheck/lac-check/lac-check.component';
import { DistributionDetailLookupComponent } from '../../distribution/distribution-detail/distribution-detail-lookup/distribution-detail-lookup.component';
import { AccordianItemComponent } from 'app/modules/common/components/accordian-item/accordian-item.component';
import { ParticipationBoughtAmmendment } from '../participation-bought-ammendment';
import { ParticipationBoughtAmmendmentDetailLookupComponent } from '../participation-bought-ammendment-detail-lookup/participation-bought-ammendment-detail-lookup.component';
import { ParticipationBoughtAmmendmentLookupComponent } from '../participation-bought-ammendment-lookup/participation-bought-ammendment-lookup.component';
import { HttpErrorResponse } from '@angular/common/http';
import { ViewAppbeneCommentComponent } from '../../common/comment/view-appbene-comment/view-appbene-comment.component';
import { ParticipationBoughtAmendmentEffectLookupComponent } from '../participation-bought-amendment-effect-lookup/participation-bought-amendment-effect-lookup.component';
import { DealDetailCommon } from '../../common/deal-detail-common';
@Component({
  selector: 'corr-participation-bought-ammendment-detail',
  templateUrl: './participation-bought-ammendment-detail.component.html',
  styleUrls: ['./participation-bought-ammendment-detail.component.scss'],
  providers: [DatePipe, DecimalPipe]
})
export class ParticipationBoughtAmmendmentDetailComponent
  extends DealDetailCommon<ParticipationBoughtAmmendment>
  implements OnInit {
  @ViewChild(DxAccordionComponent) accordion: DxAccordionComponent;
  @ViewChild(DxDataGridComponent) dataGrid: DxDataGridComponent;

  @select(['common', 'limitExceptionWindow']) limitExceptionWindow$;

  /** This Observable contains User Custom Details data */
  @select(['userData', 'userDetailData']) userData$;

  /** This Observable contains System parameters data */
  @select(['sysParams', 'sysParamsDetailData']) sysParams$;

  /** DealExposureGrid Observable contains Deal Exposure Grid Data */
  @select(['transaction', 'DealExposureGrid']) dealExposureGridData$;

  @select(['common', 'errormsg']) $errorMsg;

  //@select(['common', 'csDetailData']) transactionDetailDS$;

  @select(['transaction', 'CpViewMoreData']) cpViewMoreData$;

  @select(['common', 'inputData']) viewMoreInputChange$;

  @select(['transaction', 'approvalDetailData']) approvalDetail$: any;

  @select(['transaction', 'dealScreenCountsData']) dealScreenCountsData$: any;

  @select(['common', 'operationActionType']) operationActionType$;

  @select(['common', 'operationlookupclosedaction']) operationlookupclosed$;

  //@select(['common', 'csDetailDataForParent']) pbParentData$: any;
  @ViewChildren(AccordianItemComponent) accordians: QueryList<
    AccordianItemComponent
  >; //accordian variable
  hasPb = false;
  leSysSeq: any; // for amendment enter new lookup
  dealType: string; // for amendment enter new lookup
  amendmentModeCheckBox = {};
  selectindex = '0'; //accordian variable
  isHidden = false; // accordian variable
  isExpand = true; // accordian variable
  isMultiple = false; // accordian variable
  isCollapsible = false; // accordian variable
  boolOffice = false; // accordian variable
  showAccordian = false; // accordian variable

  localizedZero: any;
  detailLocalizeAmountMap = {};
  sellerViewMoreData: any;
  private transValuesChangeFromDirective = {};
  bidOrCredit: any;
  hideBidAmounts: any;
  disableBidFields: any;
  private disableReboundWithReserveFields: any;
  hideAstericksFromLcAndMatDate: any;
  cpViewMoreSubscriber: any;
  private errorSubscriber: any;
  private limitExceptionWindowSubscriber: any;
  private cpViewMoreData: ViewMoreDetail; // view-more-detail.ts reference variable
  private partBoughtValuesChangeFromDirective = {};
  private list = [];
  private hideAsterick: boolean;
  private detailSubscriber: any;
  private exposureGridDirectiveValues: any;
  // Deal Exposure Grid Subscriber
  private dealExposureGridData: any;
  private bidContrRefNo: any;
  private hideExposureAccordionBasedOnStatus: boolean;

  private hideOrShowViewMoreButtonForCounterParty: boolean;
  private hideOrShowViewMoreButtonForApplicant: boolean;
  private hideOrShowViewMoreButtonForBeneficiary: boolean;
  private hideOrShowViewMoreButtonForSeller: boolean;

  private showNA: string = 'N/A';
  private isFalse: boolean = false;
  private isIncdentalDealIndicatorChange: boolean = false;
  private isPercect: boolean = true;
  private isAmount: boolean = false;
  private lookupControlsMAp = {}; // related to auto lookup
  public selectedIndex: number = 0;
  private msgSubscriber;
  private hideOrShowApprovalDetails: any;
  private approvalData;
  private approvalSubscriber: any;
  private detailScreenCountsDto;
  private BidModel: any;
  private bidTenorPeriod: any;
  private bidDocDays: any;
  private bidInProcess: any;
  private bidMatDate: any;
  private bidStDate: any;

  isShowAccordianItem: boolean = false;
  isShowAccordianItemOnApproved: boolean = false;
  //Seller Check
  private isSeller: boolean = false;
  bidAmountCV = Number.MAX_SAFE_INTEGER;
  bidMaxTrxAmount = Number.MAX_SAFE_INTEGER;
  bidAmountTol: any;
  //private sellerCounterPartyFields = []
  /**
   * @summary This variable is to check if any business validation is invalid or valid.
   * if its invalid then CRUD operation won't be performed.
   * if its valid then CRUD operation is performed.
   */
  private bussinessValidationSubmit: boolean;
  private hideOrShowLookupButton: boolean;
  private isMandatoryDealTenorPeriod: any; // to check if tenor period must be > 0

  /** This data belongs to user */
  private loggedInUserSite: any; // Logged in user siteSysSeq
  private loggedInUserLe: any; // Logged in user Legal Entity SysSeq
  private loggedInUserLeName: any; // Logged in user Legal Entity name
  private loggedInUserSiteName: any; // Logged in user siteName
  private loggedInUserSiteCode: any; // Logged in user siteCode
  private loggedInUserCuName: any; // Logged in user cuName

  /** This data belongs to system parameters */
  private sysParamsSysSeq: any;
  private sysParamsRate: any; // if no rate is available, get sysparams rate
  private sysParamsCode: any; // this system based currency code is shown in countervalues

  private oldGoodSysSeq: any;

  private originalExposureDate = new Date(); // to show the system date

  //show or hide dlDistAccordion
  private isdlDistReq;

  /** Select Boxes */
  private productCategoryType: any;
  private incidentalDeal: any;
  private openEndedTenor: any;
  /** Select Boxes */

  private errorForTenor: any = { isError: false, message: '' };
  private errorForBidTenorCheck: any = { isError: false, message: '' };
  private errorForBidDocDays: any = { isError: false, message: '' };
  private errorForBidMatCheck: any = { isError: false, message: '' };
  private errorForBidStDateCheck: any = { isError: false, message: '' };
  private errorForCumulativeExposureException: any = {
    isError: false,
    message: ''
  };

  /** Lookup Target Controls & Fields */
  private siteTargetControls: any;
  private siteTargetFields: any;

  private counterPartyTargetControls: any;
  private counterPartyTargetFields: any;

  private productTargetControls: any;
  private productTargetFields: any;

  private goodsTargetControls: any;
  private goodsTargetFields: any;

  private sectorTargetControls: any;
  private sectorTargetFields: any;

  private currencyTargetControls: any;
  private currencyTargetFields: any;

  private applicantTargetControls: any;
  private applicantTargetFields: any;

  private beneficiaryTargetControls: any;
  private beneficiaryTargetFields: any;

  private clientTypeTargetControls: any;
  private clientTypeTargetFields: any;

  private sellerTargetControls: any;
  private sellerTargetFields: any;

  private industryTargetControls: any;
  private industryTargetFields: any;

  private advBankTargetControls: any;
  private advBankTargetFields: any;

  private shipFromCtryTargetControls: any;
  private shipFromCtryTargetFields: any;

  private shipToCtryTargetControls: any;
  private shipToCtryTargetFields: any;

  private shipViaCtryTargetControls: any;
  private shipViaCtryTargetFields: any;

  private shipFinalDestinationCtryControls: any;
  private shipFinalDestinationCtryFields: any;

  private beneViewMoreDetailControls: any;
  private beneViewMoreDetailFields: any;

  private applViewMoreDetailControls: any;
  private applViewMoreDetailFields: any;

  private viewMoreDetailControls: any;
  private viewMoreDetailFields: any;

  private insertCommentControls: any;
  private insertCommentFields: any;

  private reboundCommentControls: any;
  private reboundCommentFields: any;

  private viewCommentControls: any;
  private viewCommentFields: any;

  private pbAmendmentEffectsControls: any;
  private pbAmendmentEffectsFields: any;

  currentUserSysSeq: any; // this is for locking mechanism
  isDetailLock: boolean;
  detailLockScreenMessage: string;
  operationActionType: any;
  dealScreenCountsSubscriber: any;
  isActionListVisible: any = true;
  pbLookupActionList: any;
  localizeDetailData: any;
  //dealCommon: DealCommonComponent;
  openParentLookup: any = false;

  pbOldAmnt: any = 0.0;
  pbOldAmntCv: any = 0.0;
  ccyCodeee: string = '';
  detailLoaded: boolean = false;
  originalPurchaseDate: any;
  /** Lookup Target Controls & Fields */

  /**@summary
  * The constructor is feature of Typescript class, which is called when class is instantiated.
  * Constructor is used to create new instance of a class. It can’t be used to decide
  * when Angular has finished the initialization of component. In Angular, constructor can be
  * used to initialize the fields and angular DI [Dependency Injection] looks for
  * constructor parameters to find providers and resolve dependencies and passes them as
  * constructor arguments.
  * @param {store} store store holds the whole state tree of your application.
  * The only way to change the state inside it is to dispatch an action on it.
  * It's what you'll inject into your Angular application as a service

  * @param {commonActions} commonActions are payloads of information that send data from your application to your store against any actions.
  * They are the only source to cache data / fetch in store.

  * @param {componentFactoryResolver} componentFactoryResolver simple registry that maps Components to generated
  * ComponentFactory classes that can be used to create instances of components.

  * @param {router} router is an optional service that presents a particular component view
  * for a given URL. It is not part of the Angular core. It is in its own library package,
  * @angular/router

  * @param {activatedRoute} activatedRoute carries the information about a route linked to a component
  * loaded into the Angular app template.

  * @param {DialogService} The DialogService is an Angular service that provides API calls
  * which are used to create Dialog instances dynamically.
  * This means that the service helps create Dialog instances from TypeScript based on user
  * interactions and without the need to define the component in a template.
  *
  * @param {FormBuilder} Creates an AbstractControl from a user-specified configuration.
  * The FormBuilder provides syntactic sugar that shortens creating instances of a FormControl, FormGroup, or FormArray.
  * It reduces the amount of boilerplate needed to build complex forms.
  *
  * @param {DataService} dataService this is an injectable service, which is used to perform basic and most used
  * functions like create, update, delete, menu fetching etc
  *
 * @param {store}
 * @param {commonActions}
 * @param {activatedRoute}
 * @param {router}
 * @param {route}
 * @param {dataService}
 */
  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public route: ActivatedRoute,
    public transactionAction: TransactionActions,
    public dialogService: DialogService,
    public formBuilder: FormBuilder,
    public datePipe: DatePipe,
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
    // this.operationlookupclosed$.subscribe(data => {
    //   if (data === true ) {
    //     debugger
    //     this.store.dispatch<any>(this.commonActions.removeLastloadedDetail(data));
    //   }
    // });

    this.isNewRecord$.subscribe(data => {
      if (data) {
        this.showApprovedAndBookedLookup('showApprovedAndBookedLookup');
        this.hideAccordians();
        this.createBubbleBar();
      } else {
        this.showAccordians();
      }
    });

    this.localizeDetailData = localizeDetailData.bind(this);
    this.gObjName = 'Participation Bought Ammendment';
    this.isDetailLock = false;
    let fldrCode = this.store.getState().menu.currentfFldrCod;
    // console.log(fldrCode, 'FOLDER CODE');
    if (this.store.getState().common.inputData.pbDetailLookupSysSeq) {
      this.isActionListVisible = false;
      this.pbLookupActionList = this.store.getState().common.inputData.gActionDsPb;
    } else {
      this.isActionListVisible = true;
    }
    this.moveToGridOnActionPrfrm();

    this.userData$.subscribe(user => {
      this.leSysSeq = user.leSysSeq;
      this.currentUserSysSeq = user.sysSeq;
    });
    this.localizedZero = this.currencyDirectiveFunctions.localizeAmount(0, 2);
    // this.operationActionType$.subscribe(data => {

    //   if (data === 'BidApproved') {
    //     if (this.gDetailDS.isBidDeal === 1 ) {
    //       debugger
    //       this.showValidityOfApprovalWindow('validityOfApproval');
    //     } else {
    //       this.store.dispatch<any>(
    //         this.commonActions.setInputData('isMoveToGrid', true)
    //       );
    //     }

    //     this.moveToGridOnActionPrfrm();
    //   }
    // });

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

    // This work is done by Ammar
    this.obsDetailDS = this.detailDS$.subscribe(dataoriginal => {
      // debugger

      this.hasPb = false;
      const data = dataoriginal[dataoriginal.length - 1];
      if (data) {
        // if (data.prntDlType !== undefined || data.trxType === 'T') {
        //   return;
        // }

        if (data && data.sysSeq) {
          // this.dealCommon = new DealCommonComponent();
          this.dealCommon.setCurrencyDirective(this.currencyDirectiveFunctions);
          this.detailLoaded = true;
          this.hasPb = true;
          this.gDetailDS = data;
          this.ccyCodeee = data.ccyName;
          this.pbOldAmnt = this.currencyDirectiveFunctions.localizeAmount(
            data.purchaseAmount,
            2
          );
          this.pbOldAmntCv = this.currencyDirectiveFunctions.localizeAmount(
            data.purchaseAmountCv,
            2
          );
          this.selectedIndex = 0;
          this.selectindex = '0';
          this.createBubbleBar();

          this.Down(0);
          // this if is for link to bid case

          if (
            this.gDetailDS.bidTrxSysSeq !== null ||
            this.gDetailDS.isBidDeal !== 1
          ) {
            this.getBidDetail(data.bidTrxSysSeq);
          }
          this.getApprovalDetails(this.gDetailDS.status);
          this.oldGoodSysSeq = this.gDetailDS.gdsSysSeq;

          this.store.dispatch<any>(
            this.commonActions.setInputData('versionNo', data.versionNo)
          );
          this.store.dispatch<any>(
            this.commonActions.setInputData('PbSysSeq', data.sysSeq)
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

          this.gActionSelected = TaskConstant.EMPTY;
          this.gActionDS = this.getSelectActions(data.secStatus);
          this.explicitLock(data.secStatus);
          this.sortAction(this.gActionDS);
          this.store.dispatch<any>(
            this.commonActions.setInputData('dealType', 'PBA')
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

          // let summarySysSeq = this.gDetailDS.bidTrxSysSeq;
          // if (this.store.getState().common.isNewRecord) {
          //   summarySysSeq = this.gDetailDS.sysSeq;
          // }

          this.getDetailScreenCounts(
            this.gDetailDS.sysSeq,
            this.gDetailDS.trxType
          );
        } else {
          this.pbOldAmnt = this.localizedZero;
          this.pbOldAmntCv = this.localizedZero;
        }

        // Comment work for goods lookup in case of new transaction
        this.operationActionType = this.store.getState().common.operationActionType;
        let storeTrxType = this.store.getState().common.inputData.trxType;

        let isGoodsChange = this.store.getState().common.inputData.isGoodChange;
        if (
          storeTrxType === 'PBA' &&
          this.operationActionType === 'CreateNew' &&
          this.gDetailDS.sysSeq &&
          this.gDetailDS.gdsIsRequiredComments === 1 &&
          isGoodsChange
        ) {
          this.store.dispatch<any>(
            this.commonActions.setInputData('isGoodChange', false)
          );
          this.displayInsertViewCommentwindow();
          this.store.dispatch<any>(
            this.commonActions.setOperationActionType('')
          );
        }
        // this is for Distribtion by NK
        this.store.dispatch<any>(
          this.commonActions.setInputData('isDealDistribution', false)
        );
        // if (this.operationActionType === 'BidApproved') {
        //   if (this.gDetailDS.isBidDeal === 1 ) {
        //     this.showValidityOfApprovalWindow('validityOfApproval');
        //   }
        // }

        if (data && data.trxType) {
          this.getProductTypeDetails(data);

          this.store.dispatch<any>(
            this.transactionAction.setInputData('FromDist', false)
          );
          this.store.dispatch<any>(
            this.transactionAction.setInputData('TransactionData', data)
          );
          this.store.dispatch<any>(
            this.transactionAction.getDealDistReq('/dldistrequest', data.sysSeq)
          );
        }
        this.hideApprovedAccordian();
      }
    });

    // this.obsDetailDS = this.pbParentData$.subscribe(data => {
    //   if (data !== null) {
    //     if (data.prntDlType !== undefined || data.trxType === 'T') {
    //       return;
    //     }

    //     if (data.sysSeq) {
    //       this.gDetailDS = data;
    //       this.selectedIndex = 0;
    //       this.Down(0);
    //       // this if is for link to bid case

    //       if (
    //         this.gDetailDS.bidTrxSysSeq !== null ||
    //         this.gDetailDS.isBidDeal !== 1
    //       ) {
    //         this.getBidDetail(data.bidTrxSysSeq);
    //       }
    //       this.getApprovalDetails(this.gDetailDS.status);
    //       this.oldGoodSysSeq = this.gDetailDS.gdsSysSeq;

    //       this.store.dispatch<any>(
    //         this.commonActions.setInputData('versionNo', data.versionNo)
    //       );
    //       this.store.dispatch<any>(
    //         this.commonActions.setInputData('PbSysSeq', data.sysSeq)
    //       );
    //       //Add Detail lock
    //       if (
    //         data.sysSeq != undefined &&
    //         this.gDetailDS.isLockByMe === 0 &&
    //         this.gDetailDS.isLockByOtherUser === 0 &&
    //         this.gDetailDS.isExplicitLock === 0
    //       ) {
    //         this.gDetailDS.isLockByMe = 1;
    //         this.addDealLockData(DeallockConstant.AUTO_LOCK); // 10 for autolock
    //       }

    //       this.gActionSelected = TaskConstant.EMPTY;
    //       this.gActionDS = this.getSelectActions(data.secStatus);
    //       this.store.dispatch<any>(
    //         this.commonActions.setInputData('dealType', 'PBA')
    //       );
    //       this.getDealExposureGrid();

    //       // let summarySysSeq = this.gDetailDS.bidTrxSysSeq;
    //       // if (this.store.getState().common.isNewRecord) {
    //       //   summarySysSeq = this.gDetailDS.sysSeq;
    //       // }

    //       this.getDetailScreenCounts(this.gDetailDS.sysSeq);
    //     }

    //     // Comment work for goods lookup in case of new transaction
    //     this.operationActionType = this.store.getState().common.operationActionType;

    //     // this is for Distribtion by NK
    //     this.store.dispatch<any>(
    //       this.commonActions.setInputData('isDealDistribution', false)
    //     );
    //     // if (this.operationActionType === 'BidApproved') {
    //     //   if (this.gDetailDS.isBidDeal === 1 ) {
    //     //     this.showValidityOfApprovalWindow('validityOfApproval');
    //     //   }
    //     // }
    //   }
    // });

    this.dealExposureGridData$.subscribe(data => {
      this.dealExposureGridData = data;
    });
    // This work is done by Ammar
  }

  getSelectActions(status) {
    // debugger;
    const newAction = super.getSelectActions(status);
    let fldrCode = this.store.getState().menu.currentfFldrCod;

    if (newAction.length > 2) {
      // newAction.push({
      //   prvValue: -9997,
      //   action: this.corrLocalize('autoApprovalAudit')
      // });

      if (this.gDetailDS.isApprStp) {
        if (this.gDetailDS.isApprStp === 1) {
          newAction.push({
            prvValue: -9997,
            action: this.corrLocalize('autoApprovalAudit')
          });
        }
      }

      // newAction.push({
      //   prvValue: 720,
      //   action: this.corrLocalize('viewApprovedExceptions')
      // });

      newAction.push({
        prvValue: -8888,
        action: this.corrLocalize('print')
      });

      newAction.push({
        prvValue: -4343,
        action: this.corrLocalize('viewAmndEffct')
      });

      newAction.push({
        prvValue: -9799,
        action: this.corrLocalize('backtopreviousscreen')
      });
      // newAction.push({ prvValue: -9997, action: 'Comment' });
      // newAction.push({
      //   prvValue: 1510,
      //   action: this.corrLocalize('viewLimitAvailability')
      // });
      // newAction.push({
      //   prvValue: -9998,
      //   action: this.corrLocalize('distribute')
      // });
      // newAction.push({
      //   prvValue: 1233,
      //   action: this.corrLocalize('Matured')
      // });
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

  getDetailScreenCounts = (sysSeq: number, trxType: any) => {
    if (sysSeq) {
      if (trxType == 'PB') {
        this.store.dispatch<any>(
          this.transactionAction.getDetailScreenCounts(
            OperationCommonEnums.PARTICIPATION,
            sysSeq
          )
        );
      } else if (trxType == 'PBA') {
        this.store.dispatch<any>(
          this.transactionAction.getDetailScreenCounts(
            OperationCommonEnums.PARTICIPATION_AMD,
            sysSeq
          )
        );
      }
    } else {
      return;
    }

    this.dealScreenCountsSubscriber = this.dealScreenCountsData$.subscribe(
      data => {
        this.detailScreenCountsDto = new Object() as DetailScreenCountsDto;

        if (data) {
          this.detailScreenCountsDto.distibutionCount = data.distibutionCount;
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

  /**
   * The ngOnDestroy function is one of an Angular component's life-cycle methods.
   * A lifecycle hook that is called when a directive, pipe, or service is destroyed.
   * Use for any custom cleanup that needs to occur when the instance is destroyed.
   * This method destroy DetailDataSet and lookuphost, and unsubcribe the NewRecord,
   * DetailDataSet,AutoLookupDataSet and LookupResultSet of detail-component
   */
  ngOnDestroy() {
    this.store.dispatch<any>(
      this.commonActions.setInputData('IsLimitAcces', false)
    );
    if (this.detailSubscriber) {
      this.detailSubscriber.unsubscribe();
    }

    if (this.limitExceptionWindowSubscriber) {
      this.limitExceptionWindowSubscriber.unsubscribe();
    }

    if (this.cpViewMoreSubscriber) {
      this.cpViewMoreSubscriber.unsubscribe();
    }

    if (this.approvalSubscriber) {
      this.approvalSubscriber.unsubscribe();
    }

    if (this.dealScreenCountsSubscriber) {
      this.dealScreenCountsSubscriber.unsubscribe();
    }

    if (this.errorSubscriber) {
      this.errorSubscriber.unsubscribe();
    }

    super.ngOnDestroy();
  }

  /**
   * @summary The ngOnInit function is one of an Angular component's life-cycle methods.
   * Life cycle methods (or hooks) in Angular components allow you to run a piece of code at
   * different stages of the life of a component.
   * The ngOnInit method is called shortly after the component is created.
   * This method cantains some specific code of Participation-bought-detail-component like initialize default variables,
   * lookup components, initialize reactive form dataset or fill detail etc.
   */
  ngOnInit() {
    this.isdlDistReq = false;
    this.hideBidAmounts = false;
    this.hideAsterick = false;
    this.hideAstericksFromLcAndMatDate = false;

    this.approvalData = new Object() as ApprovalDetailDto;
    this.detailScreenCountsDto = new Object() as DetailScreenCountsDto;

    this.store.dispatch<any>(
      this.commonActions.setInputData('IsLimitAcces', false)
    );

    /** This array consist of Exposure Grid Amount Fields */
    this.exposureGridDirectiveValues = ['exposureAmount', 'exposureAmountCv'];
    this.cpViewMoreData$.subscribe(data => {
      console.log('DATA-> Cons', data);
      if (data) {
        if (this.isSeller) {
          ////commentRemoved
          this.sellerViewMoreData = data.corrdata;
        } else {
          ////commentRemoved
          this.cpViewMoreData = data.corrdata;
        }
        // if (!this.isSeller) {
        //   if (
        //     this.gDetailForm &&
        //     this.gDetailForm.controls['dcrName'] &&
        //     data.corrdata.dcrName
        //   )
        //     this.gDetailForm.controls['dcrName'].setValue(
        //       data.corrdata.dcrName
        //     );

        //   if (
        //     this.gDetailForm &&
        //     this.gDetailForm.controls['icrName'] &&
        //     data.corrdata.icrName
        //   )
        //     this.gDetailForm.controls['icrName'].setValue(
        //       data.corrdata.icrName
        //     );
        // }
      }
    });

    // this.limitExceptionWindowSubscriber = this.limitExceptionWindow$.subscribe(
    //   data => {
    //     if (data === null) {
    //       return;
    //     }
    //     if (data.msg === 'Approved successfully.') {
    //       return;
    //     } else if (data.data.limitCheckWindowDto !== null) {
    //       this.ShowLookupLimitExcess('limitExcess');
    //     }
    //   }
    // );

    /** Subscribing to user data */
    this.userData$.subscribe(
      (userData: {
        siteSysSeq: any;
        leSysSeq: any;
        siteName: any;
        siteCode: any;
        cuName: any;
        leName: any;
      }) => {
        this.loggedInUserSite = userData.siteSysSeq; // Logged in user siteSysSeq
        this.loggedInUserSiteName = userData.siteName; // Logged in user siteName
        this.loggedInUserSiteCode = userData.siteCode; // Logged in user siteCode
        this.loggedInUserLe = userData.leSysSeq; // Logged in user Legal Entity SysSeq
        this.loggedInUserCuName = userData.cuName; // Logged in user cuName
        this.loggedInUserLeName = userData.leName; // Logged in user Legal Entity name
      }
    );

    /** Subscribing to system parameters */
    this.sysParams$.subscribe(
      (data: { sbcCode: any; avgRate: any; sbc: any }) => {
        this.sysParamsCode = data.sbcCode; // this is ccyCode
        this.sysParamsRate = data.avgRate; // this is avgRate
        this.sysParamsSysSeq = data.sbc; // this ccySysSeq
      }
    );

    // this.detailSubscriber = this.transactionDetailDS$.subscribe(data => {
    //   if (data && data.trxType) {
    //     this.getProductTypeDetails(data);

    //     this.store.dispatch<any>(
    //       this.transactionAction.setInputData('FromDist', false)
    //     );
    //     this.store.dispatch<any>(
    //       this.transactionAction.setInputData('TransactionData', data)
    //     );
    //     this.store.dispatch<any>(
    //       this.transactionAction.getDealDistReq('/dldistrequest', data.sysSeq)
    //     );
    //   }
    // });

    this.cpViewMoreSubscriber = this.cpViewMoreData$.subscribe(data => {
      this.cpViewMoreData = data.corrdata;
      console.log(this.isSeller, data, 'DT->DATA');
      if (
        this.gDetailForm &&
        data.corrdata &&
        this.gDetailDS &&
        !this.isSeller
      ) {
        this.gDetailDS['icrName'] = data.corrdata.icrName;
        this.gDetailForm.controls['icrName'].setValue(data.corrdata.icrName);
        this.gDetailDS['dcrName'] = data.corrdata.dcrName;
        this.gDetailForm.controls['dcrName'].setValue(data.corrdata.dcrName);
      }
    });

    /** TargetControls are (Angular)'s and TargetFields are (Spring)'s */
    this.siteTargetControls = 'branchSysSeq, branchName, branchCode';
    this.siteTargetFields = 'sysSeq, siteName, siteCode';
    this.lookupControlsMAp['SiteLookup'] = [
      this.siteTargetControls,
      this.siteTargetFields
    ];

    this.counterPartyTargetControls = 'cpSysSeq, cpName, cpCode, cityName';
    this.counterPartyTargetFields = 'sysSeq, cbname, cbcode, cityName';
    this.lookupControlsMAp['ctrprtyLookup'] = [
      this.counterPartyTargetControls,
      this.counterPartyTargetFields
    ];

    this.productTargetControls =
      'prodSysSeq, prodName, prodCode, lgdSysSeq, lgdName, isFunded, incdntDlIndctr, prodIncdntDlIndctr';
    this.productTargetFields =
      'sysSeq, productName, productCode, lgdSysSeq, lgdName, productCategory, incidentalDealIndicator, incidentalDealIndicator';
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

    this.sectorTargetControls = 'sctrSysSeq, sctrName, sctrCode';
    this.sectorTargetFields = 'sysSeq, sectorName, sectorCode';
    this.lookupControlsMAp['sectorLookup'] = [
      this.sectorTargetControls,
      this.sectorTargetFields
    ];

    this.currencyTargetControls = 'ccySysSeq, ccyName, ccyRate';
    this.currencyTargetFields = 'sysSeq, ccyCode, avgRate';
    this.lookupControlsMAp['ccyLookup'] = [
      this.currencyTargetControls,
      this.currencyTargetFields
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

    this.clientTypeTargetControls = 'cttypeSysSeq, ctTypeName, cttypeCode';
    this.clientTypeTargetFields = 'sysSeq, ctName, ctCode';
    this.lookupControlsMAp['clienttypeLookup'] = [
      this.clientTypeTargetControls,
      this.clientTypeTargetFields
    ];

    this.sellerTargetControls =
      'sellerCpSysSeq, sellerCpName, sellerCpBranchName, sellerCtry';
    this.sellerTargetFields = 'sysSeq, cbname, branchName, ctryName';
    this.lookupControlsMAp['sellerLookup'] = [
      this.sellerTargetControls,
      this.sellerTargetFields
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
    /** TargetControls are (Angular)'s and TargetFields are (Spring)'s */

    // Site Lookup
    this.lookupComponents = [
      new ComponentItem('lacLookup', LacCheckComponent, {
        lookupUrl: '',
        targetControls: '',
        targetFields: ''
      }),
      new ComponentItem(
        'pbLookup',
        ParticipationBoughtAmmendmentDetailLookupComponent,
        {
          lookupUrl: '/partbought',
          targetControls: '',
          targetFields: ''
        }
      ),
      new ComponentItem('distLookup', DistributionDetailLookupComponent, {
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
      // App/Bene Comment
      new ComponentItem('App/BeneCommentWindow', ViewAppbeneCommentComponent, {
        commentUrl:
          '/comment/' + this.store.getState().common.inputData.sysSeq + '/grid',
        targetControls: '',
        targetFields: ''
      }),
      new ComponentItem('SiteLookup', SiteLookupComponent, {
        lookupUrl: '/site',
        targetControls: this.siteTargetControls,
        targetFields: this.siteTargetFields
      }),

      // Counter Party Lookup
      new ComponentItem('ctrprtyLookup', CounterpartyLookupComponent, {
        lookupUrl: '/counterparty',
        targetControls: this.counterPartyTargetControls,
        targetFields: this.counterPartyTargetFields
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

      // Sector Lookup
      new ComponentItem('sectorLookup', SectorLookupComponent, {
        lookupUrl: '/sector',
        targetControls: this.sectorTargetControls,
        targetFields: this.sectorTargetFields
      }),

      // Currency Lookup
      new ComponentItem('ccyLookup', CurrencyLookupComponent, {
        lookupUrl: '/currency',
        targetControls: this.currencyTargetControls,
        targetFields: this.currencyTargetFields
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

      // Client Type Lookup
      new ComponentItem('clienttypeLookup', ClientTypeLookupComponent, {
        lookupUrl: '/clienttype',
        targetControls: this.clientTypeTargetControls,
        targetFields: this.clientTypeTargetFields
      }),

      // Seller Lookup
      new ComponentItem('sellerLookup', CounterpartyLookupComponent, {
        lookupUrl: '/counterparty',
        targetControls: this.sellerTargetControls,
        targetFields: this.sellerTargetFields
      }),

      // Industry Lookup
      new ComponentItem('industryLookup', IndustryLookupComponent, {
        lookupUrl: '/industry',
        targetControls: this.industryTargetControls,
        targetFields: this.industryTargetFields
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

      // Adivising Bank Lookup
      new ComponentItem('advBankLookup', CounterpartyLookupComponent, {
        lookupUrl: '/counterparty',
        targetControls: this.advBankTargetControls,
        targetFields: this.advBankTargetFields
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

      // View More Details Link -> Below Counter Party Code
      new ComponentItem('viewMoreDetails', ViewMoreDetailComponent, {
        lookupUrl: '/viewmoredetails',
        targetControls: this.viewMoreDetailControls,
        targetFields: this.viewMoreDetailFields
      }),

      new ComponentItem('insertCommentWindow', InsertCommentComponent, {
        lookupUrl: '/comment',
        targetControls: this.insertCommentControls,
        targetFields: this.insertCommentFields
      }),

      new ComponentItem('viewCommentWindow', ViewCommentComponent, {
        commentUrl:
          '/comment/' + this.store.getState().common.inputData.sysSeq + '/grid',
        targetControls: this.viewCommentControls,
        targetFields: this.viewCommentFields
      }),

      // Rebound Request
      new ComponentItem('reboundCommentWindow', ReboundRequestPopupComponent, {
        commentUrl:
          '/comment/' + this.store.getState().common.inputData.sysSeq + '/grid',
        targetControls: this.reboundCommentControls,
        targetFields: this.reboundCommentFields
      }),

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
      new ComponentItem('valueDate', ValueDateLookupComponent, {
        lookupUrl: '',
        targetControls: '',
        targetFields: ''
      }),
      new ComponentItem('bidSummaryLookup', DealSummaryLookupComponent, {
        lookupUrl: '',
        targetControls: '',
        targetFields: ''
      }),
      new ComponentItem('autoApprovalAudit', AutoApprovalAuditComponent, {
        lookupUrl: '',
        targetControls: '',
        targetFields: ''
      }),
      new ComponentItem('validityOfApproval', ValidityOfApprovalComponent, {
        lookupUrl: '',
        targetControls: '',
        targetFields: ''
      }),
      new ComponentItem('bookedDistributions', DealDistBookedGridComponent, {
        lookupUrl: '/distribution',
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
      }),
      new ComponentItem(
        'showApprovedAndBookedLookup',
        ParticipationBoughtAmmendmentLookupComponent,
        {
          lookupUrl: '/partbought',
          additionalUrl: ActionEnums.LOOKUPVALIDATIONCHECKS
        }
      ),
      new ComponentItem(
        'pbAmendmentEffects',
        ParticipationBoughtAmendmentEffectLookupComponent,
        {
          lookupUrl: '',
          targetControls: this.pbAmendmentEffectsControls,
          targetFields: this.pbAmendmentEffectsFields
        }
      )
    ];

    this.productCategoryType = this.getProductCategoryType();
    this.incidentalDeal = this.getIncidentalDeal();
    this.openEndedTenor = this.getOpenEndedTenor();
    this.bidOrCredit = this.getBidOrCredit();
    this.amendmentModeCheckBox = this.getAmendmentMode();
    this.gDetailDS = new Object() as ParticipationBoughtAmmendment;
    this.getDetail();
    this.initializeDataSet();
    this.bussinessValidationSubmit = false;
    this.forViewMoreChange();
  }

  ngAfterViewInit(): void {
    // debugger;
    //work for accordian

    this.createBubbleBar();
  }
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
  setMap() {
    this.detailLocalizeAmountMap = {
      amount: 2,
      amountCv: 2,
      maxTrxAmount: 2,
      maxTrxAmountCv: 2,
      balAmount: 2,
      balAmountCv: 2,
      purchaseAmount: 2,
      purchaseAmountCv: 2,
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
      bidInprocessAmountCv: 2
    };
  }

  /**
   * @summary In initializeDataSet() method user can create detail form using FormBuilder and construct a new FormGroup
   * instance. gDetailForm is a gernalized dataForm of Applicant object detail component. The FormBuilder provides
   * syntactic sugar that shortens creating instances of a FormControl, FormGroup, or FormArray. It reduces the
   * amount of boilerplate needed to build complex forms
   */
  initializeDataSet = () => {
    if (this.gDetailDS.sysSeq) {
      this.gDetailDS.amendmentMode =
        this.gDetailDS.amendmentMode == undefined
          ? 1
          : this.gDetailDS.amendmentMode;
      this.setMap();
      this.gDetailDS = this.localizeDetailData(
        this.gDetailDS,
        this.detailLocalizeAmountMap
      );
      if (this.detailScreenCountsDto) {
        this.detailScreenCountsDto = this.localizeDetailData(
          this.detailScreenCountsDto,
          this.getDetailScreenCountMap()
        );
      }
    }

    this.gDetailForm = this.formBuilder.group({
      // System Ref. No.
      sysSeq: [this.gDetailDS.sysSeq || ''], // 1
      parentPbSysSeq: [this.gDetailDS.parentPbSysSeq || ''],

      amendmentMode: [this.gDetailDS.amendmentMode],
      amendmentModeAmount: [
        this.gDetailDS.amendmentModeAmount || this.localizedZero,
        Validators.required
      ],
      amendmentModeAmountCv: [
        this.gDetailDS.amendmentModeAmountCv || this.localizedZero
      ],
      // Status
      status: [this.gDetailDS.status || ''], // 2
      statusDescr: [this.gDetailDS.statusDescr || ''], // 3

      // Secondary Status
      secStatus: [this.gDetailDS.secStatus || ''], // 4
      secStatusDescr: [this.gDetailDS.secStatusDescr || ''], // 5

      // Contract Ref. No.
      contrRefNo: [this.gDetailDS.contrRefNo || '', Validators.required], // 6

      // version No.
      versionNo: [this.gDetailDS.versionNo || ''], // 7

      // Reservation Required(checkbox)
      isReservationReq: [this.gDetailDS.isReservationReq || 0], // 8

      // TFS / LC Ref. No.
      tfsRefNo: [this.gDetailDS.tfsRefNo || ''], // 8

      enteredBySysSeq: [
        this.gDetailDS.enteredBySysSeq || this.loggedInUserSite
      ], // 9
      // Entered By Branch */
      enteredByCode: [this.loggedInUserSiteName], // 10

      // Other Ext. Ref. No.
      othRefNo: [this.gDetailDS.othRefNo || ''], // 11

      // Tenor Period
      deffPyDays: [this.gDetailDS.deffPyDays || 0], // 12

      // Documentation Days
      docDays: [this.gDetailDS.docDays || 0], // 13

      // Site Lookup
      branchSysSeq: [
        this.gDetailDS.branchSysSeq
          ? this.gDetailDS.branchSysSeq
          : this.loggedInUserSite
      ], // 14
      branchCode: [this.gDetailDS.branchCode || this.loggedInUserSiteCode], // 15
      branchName: [
        this.gDetailDS.branchName
          ? this.gDetailDS.branchCode
          : this.loggedInUserSiteName,
        Validators.required
      ], // 16

      // Counter Party Lookup
      cpSysSeq: [this.gDetailDS.cpSysSeq || ''], // 16
      cpCode: [this.gDetailDS.cpCode || null], // 17
      cpName: [this.gDetailDS.cpName || null, Validators.required], // 18
      cityName: [this.gDetailDS.cityName || ''], // 19

      // Referer Required(checkbox)
      isRefrReq: [this.gDetailDS.isRefrReq || 0], // 20

      // Counter Party Branch Name
      cpBranchName: [this.gDetailDS.cpBranchName || ''], // 21

      // Product Lookup
      prodSysSeq: [this.gDetailDS.prodSysSeq || ''], // 22
      prodCode: [this.gDetailDS.prodCode || null], // 23
      prodName: [this.gDetailDS.prodName || null, Validators.required], // 24

      // These fields are coming from product lookup
      lgdSysSeq: [this.gDetailDS.lgdSysSeq || ''], // LGD SysSeq, this is hidden, 24
      lgdName: [this.gDetailDS.lgdName || ''], // LGD Name, 25

      /** Select Boxes Start */
      // Product Category
      isFunded: [this.gDetailDS.isFunded || 1], // binded to this method: getProductCategoryType(), 26

      // Incidental Deal
      incdntDlIndctr: [this.gDetailDS.incdntDlIndctr || 1], // binded to this method: getIncidentalDeal(), 27
      prodIncdntDlIndctr: [this.gDetailDS.prodIncdntDlIndctr || 1],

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
      beneHoCtryName: [this.gDetailDS.beneHoCtryName || ''],
      beneComments: [this.gDetailDS.beneComments || null],

      // Original Exposure Date, System Date
      origStDate: [
        (this.gDetailDS.origStDate = this.datePipe.transform(
          this.gDetailDS.origStDate,
          'yyyy-MM-dd'
        ))
      ], // 38

      // Exposure Date
      stDate: [
        (this.gDetailDS.stDate =
          this.datePipe.transform(this.gDetailDS.stDate, 'yyyy-MM-dd') ||
          this.datePipe.transform(
            this.originalExposureDate.getFullYear() +
              '-' +
              (this.originalExposureDate.getMonth() + 1) +
              '-' +
              this.originalExposureDate.getDate(),
            'yyyy-MM-dd'
          )),
        Validators.required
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

      // Currency Lookup
      ccySysSeq: [this.gDetailDS.ccySysSeq || this.sysParamsSysSeq], // 43
      ccyCode: [this.gDetailDS.ccyName || this.sysParamsCode || ''], // 44
      ccyRate: [this.gDetailDS.ccyRate || this.sysParamsRate || ''], // 45

      // Tolerance Percentage +
      postvTlrnce: [this.gDetailDS.postvTlrnce || 0], // 47
      // Tolerance Percentage -
      negtvTlrnce: [this.gDetailDS.negtvTlrnce || 0], // 48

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

      // Trans. CCY & Amount CounterValue
      amount: [this.gDetailDS.amount || '', Validators.required], // 74
      amountCv: [this.gDetailDS.amountCv || ''], // 75

      // Maximum Trans. Amount
      maxTrxAmount: [this.gDetailDS.maxTrxAmount || 0], // 76
      maxTrxAmountCv: [this.gDetailDS.maxTrxAmountCv || 0], // 77

      // Transaction Balance Amount
      balAmount: [this.gDetailDS.balAmount || 0], // 78
      balAmountCv: [this.gDetailDS.balAmountCv || 0], // 79

      isCreditDeal: [this.gDetailDS.isCreditDeal || 0], // 80

      isInterfaceDeal: [this.gDetailDS.isInterfaceDeal || 0], // 82

      isApprStp: [this.gDetailDS.isApprStp || 0], // 83

      isCntrGuarDeal: [this.gDetailDS.isCntrGuarDeal || 0], // 84

      cpIsLclRisk: [this.gDetailDS.cpIsLclRisk || 0], // 85

      custIsLclRisk: [this.gDetailDS.custIsLclRisk || 0], // 86

      dcrIsLclRisk: [this.gDetailDS.dcrIsLclRisk || 0], // 87

      icrIsLclRisk: [this.gDetailDS.icrIsLclRisk || 0], // 88

      icr2IsLclRisk: [this.gDetailDS.icr2IsLclRisk || 0], // 89

      pcpIsLclRisk: [this.gDetailDS.pcpIsLclRisk || 0], // 90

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

      trxType: ['PBA'], // 109, This is hardcoded for now, will be obsolete later on.

      leSysSeq: [this.gDetailDS.leSysSeq || this.loggedInUserLe || ''], // 110
      leName: [this.gDetailDS.leName || this.loggedInUserLeName || ''],

      cuCode: [this.gDetailDS.cuCode || ''],
      cuName: [this.gDetailDS.cuName || this.loggedInUserCuName || ''],

      isPercect: [this.isPercect || ''],
      isAmount: [this.isAmount || ''],

      tolAmount: [this.gDetailDS.tolAmount || 0],
      tolAmountCv: [this.gDetailDS.tolAmountCv || 0],
      /** FIELDS RELATED TO PARTICIPATION BOUGHT STARTS NOW */
      // Seller Ref. No.
      sellerRefNo: [this.gDetailDS.sellerRefNo || ''], // 111

      sellerCpSysSeq: [this.gDetailDS.sellerCpSysSeq || ''], // 112
      // Seller Details
      sellerCpCode: [this.gDetailDS.sellerCpCode || null], // 113
      sellerCpName: [this.gDetailDS.sellerCpName || null, Validators.required], // 114
      sellerCpBranchName: [this.gDetailDS.sellerCpBranchName || ''], // 115
      sellerCtry: [this.gDetailDS.sellerCtry || ''],

      // Original Purchase Date
      origPurchaseDate: [
        (this.gDetailDS.origPurchaseDate = this.datePipe.transform(
          this.gDetailDS.origPurchaseDate,
          'yyyy-MM-dd'
        ))
        // Validators.required
      ], // 116

      // Purchase Date
      purchaseDate: [
        (this.gDetailDS.purchaseDate =
          this.datePipe.transform(this.gDetailDS.purchaseDate, 'yyyy-MM-dd') ||
          this.datePipe.transform(
            this.originalExposureDate.getFullYear() +
              '-' +
              (this.originalExposureDate.getMonth() + 1) +
              '-' +
              this.originalExposureDate.getDate(),
            'yyyy-MM-dd'
          )),
        Validators.required
      ], // 117

      // Part Bought Maturity Date
      purchaseMatDate: [
        (this.gDetailDS.purchaseMatDate = this.datePipe.transform(
          this.gDetailDS.purchaseMatDate,
          'yyyy-MM-dd'
        )),
        Validators.required
      ], // 118

      // Open ended tenor (Participation Bought Period Accordion)
      purchaseIsOpenEnded: [this.gDetailDS.purchaseIsOpenEnded || 1], // 119
      purchasePcntBought: [this.gDetailDS.purchasePcntBought || 0], // 120
      purchaseAmount: [this.gDetailDS.purchaseAmount || 0], // 121
      purchaseAmountCv: [this.gDetailDS.purchaseAmountCv || 0], // 122
      /** FIELDS RELATED TO PARTICIPATION BOUGHT END NOW */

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

      isResrvLmt: [this.gDetailDS.isResrvLmt || 0],

      lstActnStatus: [this.gDetailDS.lstActnStatus],
      /** Income Summary Accordion Fields End */

      /** Bid FIELDS */
      bidTrxSysSeq: [this.gDetailDS.bidTrxSysSeq || ''],

      bidDetchAmount: [this.gDetailDS.bidDetchAmount || this.localizedZero],

      bidDetchAmountCv: [this.gDetailDS.bidDetchAmountCv || this.localizedZero],

      isBidDeal: [this.gDetailDS.isBidDeal || 0],

      isDetached: [this.gDetailDS.isDetached || 0], // 81

      bidInprocessAmount: [
        this.gDetailDS.bidInprocessAmount || this.localizedZero
      ],

      bidInprocessAmountCv: [
        this.gDetailDS.bidInprocessAmountCv || this.localizedZero
      ],
      /** Bid FIELDS */

      valueDate: [
        (this.gDetailDS.valueDate = this.datePipe.transform(
          this.gDetailDS.valueDate,
          'yyyy-MM-dd'
        ))
      ],

      /** Validity Of Approval Field */
      appValDate: [
        (this.gDetailDS.appValDate = this.datePipe.transform(
          this.gDetailDS.appValDate,
          'yyyy-MM-dd'
        ))
      ],

      dlDistReqCounts: [this.gDetailDS.dlDistReqCounts || 0],
      /** Validity Of Approval Field */
      firstApprDate: [
        this.datePipe.transform(this.approvalData.firstApprDate, 'yyyy-MM-dd')
      ],

      firstApprTime: this.datePipe.transform(
        this.approvalData.firstApprDate,
        'hh:mm:ss'
      ),

      firstApprUsername: [this.approvalData.firstApprUsername],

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
      guarantorAmountCv: [this.detailScreenCountsDto.guarantorAmountCv],

      collateralCount: [this.detailScreenCountsDto.collateralCount],
      collateralAmountCv: [this.detailScreenCountsDto.collateralAmountCv],

      bidInProcessMatSchAmountCv: [
        this.detailScreenCountsDto.bidInProcessMatSchAmountCv ||
          this.localizedZero
      ]
    });
    // if (
    //   this.gDetailDS.isExplicitLock != undefined &&
    //   this.gDetailDS.isExplicitLock === 1
    // ) {
    //   this.gActionDS = this.getSelectActions(140);
    //   this.gDetailForm.controls['secStatusDescr'].setValue('Locked');
    // }
    this.commonActions.setInputData('InsComtType', 'P');
    this.enableOrDisableFormBasedOnStatus();
    // this.hideOrShowExposureAccordion();
    this.checkBidOrCredit();
  };

  getClass(value) {
    let color = 'ct-hotLink-ViewMoreDetail-plain';
    if (value > 0) {
      color = 'ct-hotLink-ViewMoreDetail';
    }
    return color;
  }

  getBidDetail(sysSeq: number) {
    if (sysSeq) {
      this.dataService.getDetail('/partbought', sysSeq).subscribe(data => {
        this.BidModel = data.corrdata;
        this.setVldProps(data.corrdata);
      });
    }
  }

  // for bid validations on FE
  setVldProps(model) {
    this.bidAmountCV = model.balAmountCv;
    this.bidMaxTrxAmount = model.maxTrxAmountCv;
    this.bidAmountTol = model.maxTrxAmountCv;
    this.bidTenorPeriod = model.deffPyDays;
    this.bidDocDays = model.docDays;
    this.bidInProcess = model.bidInprocessAmountCv;
    this.bidMatDate = this.datePipe.transform(model.matDate, 'yyyy-MM-dd');

    this.bidStDate = this.datePipe.transform(model.stDate, 'yyyy-MM-dd');
    if (model.contrRefNo) {
      this.bidContrRefNo = model.contrRefNo;
    }
  }

  /**
   * Get Exposure Grid Here
   */
  getDealExposureGrid = () => {
    this.store.dispatch<any>(
      this.transactionAction.getDealExposureGrid(
        OperationCommonEnums.PARTICIPATION_AMD,
        null
      )
    );
  };

  // hideOrShowExposureAccordion = () => {
  //   const status = this.gDetailForm.controls['secStatus'].value;
  //   if (status !== '') {
  //     this.hideExposureAccordionBasedOnStatus = true;
  //   } else {
  //     this.hideExposureAccordionBasedOnStatus = false;
  //   }
  // };

  // Deal Locking mechanism
  //Add Deallock while acquire any type of lock
  addDealLockData(lockid: number) {
    //debugger
    let gDealLock = new Object() as DealLock;
    if (this.store.getState().common.inputData.sysSeq !== 0) {
      gDealLock.trxPbAmdSysSeq = this.gDetailDS.sysSeq;
      gDealLock.sysSeq = 0;
      gDealLock.lockId = lockid;
      gDealLock.dlTypeSysSeq = DealTypeConstants.PBA;
      this.userData$.subscribe(usrData => {
        gDealLock.lockBySysSeq = usrData.sysSeq;
      });
      gDealLock.expireOn = new Date();
      gDealLock.lockOn = new Date();
      this.store.dispatch<any>(this.commonActions.addDealLockRecord(gDealLock));
    }
  }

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
            message: 'Tenor Period must be > 0'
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
            message: 'Tenor Period must be > 0'
          };
        }
      });
    }
  };

  // TODO: Attach this method to feeAmt [form-control] when
  // fields are added to DB.
  feeAmntCalculation = (controlName: any) => {
    this.isFeeAmntGrtrThnMaxTrxAmnt = this.dealCommon.feeAmntCalculation(
      controlName,
      this.gDetailForm
    );
  };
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
  //   const feeBppa = (feeAmount / maxTransAmount) * multiplyingNumber;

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

  /**
   * This method according to the status of the record
   * disables the entire form OR enables the entire form.
   */
  enableOrDisableFormBasedOnStatus = () => {
    let currentStatus = this.gDetailForm.controls['secStatus'].value;
    const bidTrxSysSeq = this.gDetailForm.controls['bidTrxSysSeq'].value;

    this.detailLocking();

    if (this.gDetailDS.dlDistReqCounts === 1) {
      this.isdlDistReq = true;
    } else {
      this.isdlDistReq = false;
    }

    if (currentStatus < 30) {
      if (bidTrxSysSeq) {
        setTimeout(() => this.disableBidControls());
        this.isdlDistReq = false;
      } else {
        this.hideOrShowLookupButton = true;
        setTimeout(() => this.gDetailForm.enable());
      }
    } else if (currentStatus === 410) {
      if (bidTrxSysSeq) {
        setTimeout(() => this.disableBidControls());
        this.isdlDistReq = false;
      } else {
        this.hideOrShowLookupButton = true;
        setTimeout(() => this.gDetailForm.enable());
      }
    } else if (currentStatus === 400) {
      // rebounded status
      if (bidTrxSysSeq) {
        setTimeout(() => this.disableBidControls());
        this.isdlDistReq = false;
      } else {
        this.hideOrShowLookupButton = true;
        setTimeout(() => this.gDetailForm.enable());
      }
    } else if (currentStatus === 560 && this.gIsNew) {
      this.setBidValues();
      // this.partBoughtPercentLinkToBidCase();
      // setTimeout(() => this.disableBidControls());
    } else if (currentStatus === 590) {
      this.setBidValues();
      // setTimeout(() => this.disableReboundWithReserveControls());
    } else if (currentStatus >= 30) {
      this.hideOrShowLookupButton = false;
      setTimeout(() => this.gDetailForm.disable());
    }
  };

  setBidValues = () => {
    if (!this.store.getState().common.isNewRecord) {
      return;
    }
    // debugger;
    // let keys = [
    //   "inProcessAmendmentCount",
    //   "postedPaymentCount",
    //   "postedPaymentAmount",
    //   "postedPaymentAmountCv",
    //   "inProcessPaymentCount",
    //   "inProcessPaymentAmount",
    //   "inProcessPaymentAmountCv",
    //   "inProcessCreditDealAmount",
    //   "inProcessCreditDealAmountCv",
    //   "linkedCreditDealAmount",
    //   "linkedCreditDealAmountCv",
    //   "bidInProcessMatSchAmountCv"
    // ]
    // this.detailScreenCountsDto = new Object() as DetailScreenCountsDto;
    // keys.forEach(key => {
    //     if (Object.prototype.hasOwnProperty.call(this.gDetailDS, key)) {
    //       this.detailScreenCountsDto[key] = this.gDetailDS[key];
    //     }
    // });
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
    // this.bidMaxTrxAmount = this.gDetailForm.controls['amountCv'].value;
    // this.bidAmountTol = this.gDetailForm.controls['maxTrxAmountCv'].value; // this amount includes tolerance amount too.
    // this.bidTenorPeriod = this.gDetailForm.controls['deffPyDays'].value;
    // this.bidMatDate = this.gDetailForm.controls['matDate'].value;
    // this.bidStDate = this.gDetailForm.controls['stDate'].value;
    // this.bidContrRefNo = this.gDetailForm.controls['contrRefNo'].value;
    // this.bidDocDays = this.gDetailForm.controls['docDays'].value;
    this.bidInProcess = this.gDetailForm.controls['bidInprocessAmountCv'].value;

    // this.gDetailForm.controls['bidTrxSysSeq'].setValue(this.gDetailDS.sysSeq);
    this.gDetailForm.controls['parentPbSysSeq'].setValue(this.gDetailDS.sysSeq);
    this.gDetailForm.controls['sysSeq'].setValue(null);
    this.gDetailForm.controls['secStatus'].setValue('');
    this.gDetailForm.controls['secStatusDescr'].setValue('');
    // this.gDetailForm.controls['isBidDeal'].setValue(1);
    this.gDetailForm.controls['valueDate'].setValue(null);
    this.gDetailForm.controls['appValDate'].setValue(null);
    // Approver Fields
    this.gDetailForm.controls['firstApprUsername'].setValue(this.showNA);
    this.gDetailForm.controls['firstApprDate'].setValue(null);
    this.gDetailForm.controls['firstApprTime'].setValue(null);

    this.gDetailForm.controls['secndApprUsername'].setValue(this.showNA);
    this.gDetailForm.controls['secndApprDate'].setValue(null);
    this.gDetailForm.controls['secndApprTime'].setValue(null);

    //
    // this.gDetailForm.controls['purchaseDate'].setValue(
    //   this.gDetailForm.controls['stDate'].value
    // );
    this.gDetailForm.controls['stDate'].setValue(
      this.datePipe.transform(new Date(Date.now()), 'yyyy-MM-dd')
    );
    this.gDetailForm.controls['purchaseDate'].setValue(
      this.datePipe.transform(new Date(Date.now()), 'yyyy-MM-dd')
    );

    this.originalExposureDate = this.gDetailForm.controls['origStDate'].value;
    this.originalPurchaseDate = this.gDetailForm.controls[
      'origPurchaseDate'
    ].value;

    // this.gDetailForm.controls['postedPaymentCount'].setValue(0);
    // this.gDetailForm.controls['inProcessPaymentCount'].setValue(0);

    // // payment fields
    // this.gDetailDS.postedPaymentAmount = this.localizedZero;

    // this.gDetailForm.controls['postedPaymentAmount'].setValue(
    //   this.localizedZero
    // );

    // this.gDetailDS.postedPaymentAmountCv = this.localizedZero;

    // this.gDetailForm.controls['postedPaymentAmountCv'].setValue(
    //   this.localizedZero
    // );

    // this.gDetailDS.inProcessPaymentAmount = this.localizedZero;

    // this.gDetailForm.controls['inProcessPaymentAmount'].setValue(
    //   this.localizedZero
    // );

    // this.gDetailDS.inProcessPaymentAmountCv = this.localizedZero;

    // this.gDetailForm.controls['inProcessPaymentAmountCv'].setValue(
    //   this.localizedZero
    // );
    // // payment fields

    // this.gDetailForm.controls['maxTrxAmount'].setValue(
    //   // this.gDetailForm.controls['balAmountCv'].value
    //   this.bidAmountTol
    // );

    // this.gDetailForm.controls['maxTrxAmountCv'].setValue(
    //   // this.gDetailForm.controls['balAmountCv'].value
    //   this.bidAmountTol
    // );

    // this.gDetailForm.controls['amount'].setValue(
    //   // this.gDetailForm.controls['balAmountCv'].value
    //   this.bidMaxTrxAmount
    // );

    // this.gDetailForm.controls['amountCv'].setValue(
    //   // this.gDetailForm.controls['balAmountCv'].value
    //   this.bidMaxTrxAmount
    // );

    // this.gDetailForm.controls['balAmount'].setValue(this.bidAmountCV);

    // this.gDetailForm.controls['balAmountCv'].setValue(this.bidAmountCV);

    // this.gDetailForm.controls['purchaseAmount'].setValue(this.bidAmountCV);

    // this.gDetailForm.controls['purchaseAmountCv'].setValue(this.bidAmountCV);
  };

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
        // this.hideOrShowLookupButton = true;
        //setTimeout(() => this.gDetailForm.enable());
      }
    } else {
      this.isDetailLock = false;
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

  moveToGridOnActionPrfrm() {
    this.errorSubscriber = this.$errorMsg.subscribe(msg => {
      if (msg != null) {
        //
        let isMoveToGrid = this.store.getState().common.inputData.isMoveToGrid;
        if (msg.includes('parentLookupGridLoaded') && this.openParentLookup) {
          this.openParentLookup = false;
          this.store.dispatch<any>(
            this.commonActions.setInputData(
              'prevSysSeq',
              this.store.getState().common.inputData.sysSeq
            )
          );

          this.getDetail();

          this.ShowLookup('pbLookup');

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
            this.store.dispatch<any>(this.transactionAction.isDealType(false));
            this.store.dispatch<any>(
              this.transactionAction.getDealInfo(
                OperationCommonEnums.PARTICIPATION_DIST_URL,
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

        if (msg.includes('successfully') && isMoveToGrid) {
          this.store.dispatch<any>(this.commonActions.setLoadVisible(true));

          this.store.dispatch<any>(
            this.commonActions.setInputData('isMoveToGrid', false)
          );

          if (msg.toLowerCase().includes('first')) {
            return;
          }

          this.showGrid();
          this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        } else if (isMoveToGrid && msg.includes('exception')) {
          this.store.dispatch<any>(
            this.commonActions.setInputData('isMoveToGrid', false)
          );
          this.getExcessViolationWindow();
        }
           // // accordion create new case for hide accordions
           let isErrorInResponse = this.store.getState().common.inputData.isErrorInResponse;
           if(isErrorInResponse){
             this.store.dispatch<any>(this.commonActions.setInputData('isErrorInResponse',false))
             // this.isShowAccordianItem=true;
             this.hideAccordians()
           }
           else{
             // this.isShowAccordianItem=false;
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

  disableBidControls = () => {
    this.disableBidFields = true;
  };

  disableReboundWithReserveControls = () => {
    this.disableReboundWithReserveFields = true;
  };

  dealDistRequestLookup = (Id: string) => {
    this.store.dispatch(this.commonActions.setInputData('dealType', 'PBA'));

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(Id, this.store.getState().common.csLookupObject.lookupArgs);
  };
  /**
   * This will distribute pending deal request
   */
  distributeDeal = () => {
    this.store.dispatch<any>(
      this.commonActions.setInputData('DealData', this.gDetailForm.value)
    );

    this.store.dispatch<any>(this.transactionAction.isDealType(false));

    this.store.dispatch(
      this.commonActions.setInputData('isDealDistribution', true)
    );

    this.router.navigate(['/corrrisk/operations/distribution', 0]);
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
            '/translog/approvaldetails/' + DealTypeConstants.PB,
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

  resetValues() {
    this.currencyDirectiveFunctions.resetTheValues(
      this.transValuesChangeFromDirective,
      this.gDetailForm
    );
  }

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
      'amendmentModeAmount',
      'amendmentModeAmountCv',
      'purchaseAmount',
      'purchaseAmountCv',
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

    let notNull = [
      'deffPyDays',
      'docDays',
      'postvTlrnce',
      'negtvTlrnce',
      'purchasePcntBought'
    ];

    notNull.forEach(element => {
      if (this.gDetailForm.controls[element].value) {
      } else {
        this.gDetailForm.controls[element].setValue(0);
      }
    });

    values.forEach(element => {
      this.currencyDirectiveFunctions.savePreviousValues(
        element,
        this.partBoughtValuesChangeFromDirective,
        this.gDetailForm
      );
    });

    if (e !== undefined && e === 'save') {
      this.submitted = true;

      if (this.gDetailForm.invalid) {
        return;
      }

      if (
        this.isMandatoryDealTenorPeriod === 1 &&
        this.gDetailForm.controls['deffPyDays'].value <= 0
      ) {
        return;
      }

      this.gDetailDS = this.gDetailForm.value;
      this.setToGDetailDS();
      ////commentRemoved2);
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

      // if (this.dealCommon.ErrorForAmountByBidAmount.isError) {
      //   notify(this.corrLocalize('ValidationFailure'));
      //   this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
      //   this.resetValues();
      //   return;
      // }

      this.store.dispatch<any>(this.commonActions.setLoadVisible(true));

      this.gDetailDS.isRefrReq = this.gDetailDS.isRefrReq ? 1 : 0;
      this.gDetailDS.isReservationReq = this.gDetailDS.isReservationReq ? 1 : 0;
      this.gDetailDS.dayLightSaving = this.gDetailDS.dayLightSaving ? 1 : 0;

      this.gDetailDS.colReduceFromTransAmount = this.gDetailDS
        .colReduceFromTransAmount
        ? 1
        : 0;
      ////commentRemoved3);
      if (this.gDetailDS.gdsIsRequiredComments === 1) {
        this.store.dispatch<any>(
          this.commonActions.setInputData('isGoodChange', true)
        );
      }
      // this.showAccordians();
      this.save();
      this.currencyDirectiveFunctions.resetTheValues(
        this.partBoughtValuesChangeFromDirective,
        this.gDetailForm
      );
      this.submitted = false;
      return;
    }

    switch (this.gActionSelected) {
      case this.corrLocalize(TaskConstant.SAVE):
        this.submitted = true;

        if (this.gDetailForm.invalid) {
          return;
        }

        if (
          this.isMandatoryDealTenorPeriod === 1 &&
          this.gDetailForm.controls['deffPyDays'].value <= 0
        ) {
          return;
        }

        this.gDetailDS = this.gDetailForm.value;
        this.setToGDetailDS();

        if (this.bussinessValidationSubmit) {
          notify(this.corrLocalize('ValidationFailure'));
          this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
          this.resetValues();
          return;
        }
        if (this.gDetailDS.appComments || this.gDetailDS.beneComments) {
          console.log(this.gDetailDS.appComments, 'AppComment');
          console.log(this.gDetailDS.beneComments, 'BeneComment');
          this.showAppBeneCommentWindow('App/BeneCommentWindow');
          this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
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
        // this.showAccordians();

        this.save();
        this.currencyDirectiveFunctions.resetTheValues(
          this.partBoughtValuesChangeFromDirective,
          this.gDetailForm
        );
        this.submitted = false;
        break;

      case this.corrLocalize(TaskConstant.UPDATE):
        this.submitted = true;

        if (this.gDetailForm.invalid) {
          return;
        }
        this.gDetailDS = this.gDetailForm.value;
        console.log(this.gDetailDS, 'updateee');
        // debugger;
        if (this.gDetailDS.appComments || this.gDetailDS.beneComments) {
          console.log(this.gDetailDS.appComments, 'AppComment');
          console.log(this.gDetailDS.beneComments, 'BeneComment');
          this.showAppBeneCommentWindow('App/BeneCommentWindow');
          this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        }

        if (
          this.isMandatoryDealTenorPeriod === 1 &&
          this.gDetailForm.controls['deffPyDays'].value <= 0
        ) {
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

        // if (this.bussinessValidationSubmit) {
        //   notify(this.corrLocalize('ValidationFailure'));
        //   this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        //   this.resetValues();
        //   return;
        // }

        // if (this.validateAmount_CumulativeExposureException()) {
        //   notify(
        //     this.corrLocalize('ErrorMessageForCumulativeExposureException')
        //   );
        //   this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        //   this.resetValues();
        //   return;
        // }

        // if (this.dealCommon.ErrorForAmountByBidAmount.isError) {
        //   notify(this.corrLocalize('ValidationFailure'));
        //   this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        //   this.resetValues();
        //   return;
        // }

        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));

        if (
          this.oldGoodSysSeq !== this.gDetailDS.gdsSysSeq &&
          this.gDetailDS.gdsIsRequiredComments === 1
        ) {
          this.store.dispatch<any>(
            this.commonActions.setInputData('isGoodChange', true)
          );
        }
        // TODO: uncomment this when need to apply
        // if (this.validateAmounts()) {
        console.log('inside update');
        this.update();
        this.submitted = false;

        // if (this.gDetailDS.gdsIsRequiredComments == 1) {
        //   this.displayInsertViewCommentwindow();
        //   this.currencyDirectiveFunctions.resetTheValues(
        //     this.partBoughtValuesChangeFromDirective,
        //     this.gDetailForm
        //   );
        //   this.submitted = false;
        // }
        // }
        break;
      case this.corrLocalize(TaskConstant.COMMENT): //ISKO CORRLOCALIZE SY KRNA HAI .. TODO:
        // this.store.dispatch(
        //   this.commonActions.setInputData('InsComtType', this.gDetailDS.trxType)
        // );
        // this.viewCommentShowLookup('viewCommentWindow');
        this.dealComment();
        break;

      case this.corrLocalize(TaskConstant.SUBMIT_DIST):
        this.dealDistRequestLookup('dealDistReqLookup');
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
        // this.submitted = true;
        // if (this.gDetailForm.invalid) {
        //   return;
        // }
        // this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        // this.gDetailDS = this.gDetailForm.value;
        // this.decline();
        // this.store.dispatch<any>(
        //   this.commonActions.setInputData('isMoveToGrid', true)
        // );
        // this.submitted = false;
        this.dealDecline(this.gDetailDS.trxType);
        break;

      case this.corrLocalize(TaskConstant.REBOUND):
        // this.submitted = true;
        // if (this.gDetailForm.invalid) {
        //   return;
        // }
        // this.store.dispatch(
        //   this.commonActions.setInputData('InsComtType', this.gDetailDS.trxType)
        // );
        // this.viewCommentShowLookup('reboundCommentWindow');
        // this.store.dispatch<any>(
        //   this.commonActions.setInputData('isMoveToGrid', true)
        // );
        // this.submitted = false;
        this.dealRebound();
        break;

      case this.corrLocalize(TaskConstant.UNBOUND):
        // this.submitted = true;
        // if (this.gDetailForm.invalid) {
        //   return;
        // }

        // this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        // this.gDetailDS = this.gDetailForm.value;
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

      case this.corrLocalize(TaskConstant.RESUBMIT):
        // this.gDetailDS = this.gDetailForm.value;
        // if (this.gDetailDS.appComments || this.gDetailDS.beneComments) {
        //   this.store.dispatch(
        //     this.commonActions.setOperationActionType('ReSubmit')
        //   );
        //   this.showAppBeneCommentWindow('App/BeneCommentWindow');
        //   this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        // } else {
        //   this.resubmit();
        //   this.store.dispatch<any>(
        //     this.commonActions.setInputData('isMoveToGrid', true)
        //   );
        // }
        this.dealResubmit();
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
        // this.submitted = true;
        // if (this.gDetailForm.invalid) {
        //   //  this.expandAccordion();
        //   return;
        // }
        // this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        // this.gDetailDS = this.gDetailForm.value;
        // this.submit();
        // this.store.dispatch<any>(
        //   this.commonActions.setInputData('isMoveToGrid', true)
        // );
        // this.submitted = false;
        this.dealSubmit();
        break;

      case this.corrLocalize(TaskConstant.BOOK):
        // this.submitted = true;
        // if (this.gDetailForm.invalid) {
        //   //  this.expandAccordion();
        //   return;
        // }

        // this.bidOrCredit = this.gDetailForm.controls['isBidDeal'].value;
        // if (this.bidOrCredit === 1) {
        //   this.book();
        // } else {
        //   this.showValueDateWindow('valueDate');
        // }
        // // this.showValueDateWindow('valueDate');
        // this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        // this.gDetailDS = this.gDetailForm.value;
        // // this.book();
        // this.store.dispatch<any>(
        //   this.commonActions.setInputData('isMoveToGrid', true)
        // );
        // this.submitted = false;
        this.dealBook();
        break;

      case this.corrLocalize(TaskConstant.MATURED):
        // this.submitted = true;
        // if (this.gDetailForm.invalid) {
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

      case this.corrLocalize(TaskConstant.APPROVE):
        this.submitted = true;

        let BidOrCredit = this.gDetailForm.controls['isBidDeal'].value;
        if (this.gDetailForm.invalid) {
          //  this.expandAccordion();
          return;
        }

        this.gDetailDS = this.gDetailForm.value;
        //  this.approve();
        this.store.dispatch<any>(
          this.commonActions.setInputData('isMoveToGrid', true)
        );
        if (BidOrCredit === 1) {
          this.store.dispatch(
            this.commonActions.setOperationActionType('BidApproved')
          );
          this.showValidityOfApprovalWindow('validityOfApproval');
        } else {
          this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
          //  this.gDetailDS = this.gDetailForm.value;
          this.approve();
        }

        this.submitted = false;
        break;

      case this.corrLocalize(TaskConstant.PULLBACK):
        // this.submitted = true;
        // if (this.gDetailForm.invalid) {
        //   //  this.expandAccordion();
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

      case this.corrLocalize(TaskConstant.CANCELRECORD):
        // this.submitted = true;
        // if (this.gDetailForm.invalid) {
        //   //  this.expandAccordion();
        //   return;
        // }
        // this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        // this.gDetailDS = this.gDetailForm.value;
        // this.cancelRecord();
        // this.store.dispatch<any>(
        //   this.commonActions.setInputData('isMoveToGrid', true)
        // );
        // this.submitted = false;
        this.dealCancelRecord(DealTypeEnums.PBA);
        break;

      case this.corrLocalize(TaskConstant.RESERVELIMIT):
        // this.submitted = true;
        // if (this.gDetailForm.invalid) {
        //   return;
        // }
        // this.confirmationPopup();
        this.dealReserveLimit();
        break;

      case this.corrLocalize(TaskConstant.REBOUNDRESERVELIMIT):
        this.submitted = true;
        if (this.gDetailForm.invalid) {
          //  this.expandAccordion();
          return;
        }
        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        this.gDetailDS = this.gDetailForm.value;
        this.reboundReserveLimit();
        this.submitted = false;
        break;
      case this.corrLocalize(TaskConstant.ROLLBACK):
        this.submitted = true;
        if (this.gDetailForm.invalid) {
          //  this.expandAccordion();
          return;
        }
        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        this.gDetailDS = this.gDetailForm.value;
        this.rollBack();
        this.store.dispatch<any>(
          this.commonActions.setInputData('isMoveToGrid', true)
        );
        this.submitted = false;
        break;
      case this.corrLocalize(TaskConstant.UNRESERVE_LIMIT):
        // this.submitted = true;
        // if (this.gDetailForm.invalid) {
        //   //  this.expandAccordion();
        //   return;
        // }
        // this.unReserveLimitconfirmationPopup();
        // this.store.dispatch<any>(
        //   this.commonActions.setInputData('isMoveToGrid', true)
        // );
        // // this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        // // this.gDetailDS = this.gDetailForm.value;
        // // this.unReserve();
        // this.submitted = false;
        this.dealUnReserveLimit();
        break;

      case this.corrLocalize(TaskConstant.AUTO_APPROVAL_AUDIT): //ISKO CORRLOCALIZE SY KRNA HAI .. TODO:
        this.autoApprovalAuditShowLookup('autoApprovalAudit');
        break;
      case this.corrLocalize(TaskConstant.BACKTOPREVIOUSSCREEN):
        this.router.navigate([AppLinks.BASE_APP_URL + '/search/globalsearch'], {
          skipLocationChange: false
        });
        break;

      case this.corrLocalize(TaskConstant.PRINT):
        this.printReport();
        break;

      case this.corrLocalize(TaskConstant.APPROVE_EXCESS): //ISKO CORRLOCALIZE SY KRNA HAI .. TODO:
        this.ApproveExcessApprovalRequest(OperationTypeSysSeqEnums.PBA);

        break;
      case this.corrLocalize(TaskConstant.DECLINE_EXCESS): //ISKO CORRLOCALIZE SY KRNA HAI .. TODO:
        this.DeclineExcessApprovalRequest(OperationTypeSysSeqEnums.PBA);

        break;
      case this.corrLocalize(TaskConstant.PULLBACK_EXCESS_APPROVAL_REQUEST): //ISKO CORRLOCALIZE SY KRNA HAI .. TODO:
        this.pullbackExcessApprovalRequest(OperationTypeSysSeqEnums.PBA);

        break;

      case this.corrLocalize(TaskConstant.VALIDITY_OF_APPROVAL):
        this.showValidityOfApprovalWindow('validityOfApproval');
        break;
      case this.corrLocalize(TaskConstant.VIEW_LIMIT_AVAILABILITY): //ISKO CORRLOCALIZE SY KRNA HAI .. TODO:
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

      case this.corrLocalize(TaskConstant.EXCESS_APPROVAL_REQUEST): //ISKO CORRLOCALIZE SY KRNA HAI .. TODO:
        this.requestExcessApproval('requestExcessApprovalLookup');
        break;
      case TaskConstant.SUBMIT_DIST_REQUEST:
        this.dealDistRequestLookup('dealDistReqLookup');
        break;
      case TaskConstant.REJECT_DIST_REQUEST:
        this.submitted = true;
        ////commentRemoved>>>In Reject DlReq');
        this.rejectDlDistReq(OperationTypeSysSeqEnums.PBA);
        this.submitted = false;
        break;
      case TaskConstant.RELEASE_DIST_REQUEST:
        this.submitted = true;
        ////commentRemoved>>> In Release DlReq');
        this.releaseDlDistReq(OperationTypeSysSeqEnums.PBA);
        this.submitted = false;
        break;
      case TaskConstant.PULLBACK_DIST_REQUEST:
        this.submitted = true;
        ////commentRemoved>>> In pullback DlReq');
        this.pullbackDlDistReq(OperationTypeSysSeqEnums.PBA);
        this.submitted = false;
        break;
      case TaskConstant.DEAL_PERMITTED: //ISKO CORRLOCALIZE SY KRNA HAI .. TODO:
        this.submitted = true;
        ////commentRemoved>>> In Deal permitted');
        this.permitDeal();
        // this.msgSubscriber = this.$errorMsg.subscribe(msg => {
        //   if (msg != null) {
        //     if (msg.includes('successfully')) {
        //       this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        //       this.showGrid();
        //       this.store.dispatch<any>(
        //         this.commonActions.setLoadVisible(false)
        //       );
        //     }
        //   }
        // });
        this.store.dispatch<any>(
          this.commonActions.setInputData('isMoveToGrid', true)
        );
        this.submitted = false;
        break;
      case TaskConstant.DEAL_DECLINE:
        this.submitted = true;
        // this.declineDeal();
        this.store.dispatch(
          this.commonActions.setInputData('InsComtType', 'PBA')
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
        if (
          this.store.getState().menu.currentFldrKey ===
          'operationsPendingNotificationPartBought'
        ) {
          this.showBookedDealDistributions('bookedDistributions');
        } else {
          this.distributeDeal();
        }

        break;
      case this.corrLocalize(TaskConstant.MANUAL_LOCK_DEAL):
        this.addDealLockData(DeallockConstant.EXPLICIT_LOCK); // 30 for Explicit lock
        break;
      case this.corrLocalize(TaskConstant.UNLOCK_MANUAL_LOCK_DEAL):
        this.submitted = true;
        this.releaseManualLock();
        // this.store.dispatch<any>(
        //   this.commonActions.setInputData('isMoveToGrid', true)
        // );
        this.submitted = false;
        break;
      case this.corrLocalize(TaskConstant.FORCE_UNLOCK_MANUAL_LOCK_DEAL):
        this.submitted = true;
        this.releaseManualLock();
        // this.msgSubscriber = this.$errorMsg.subscribe(msg => {
        //   if (msg != null) {
        //     if (msg.includes('successfully')) {
        //       this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        //       this.showGrid();
        //       this.store.dispatch<any>(
        //         this.commonActions.setLoadVisible(false)
        //       );
        //     }
        //   }
        // });
        // this.store.dispatch<any>(
        //   this.commonActions.setInputData('isMoveToGrid', true)
        // );
        this.submitted = false;
        break;
      case this.corrLocalize(TaskConstant.INSERT_VIEW_COMMENTS): //ISKO CORRLOCALIZE SY KRNA HAI .. TODO:
        // this.store.dispatch(
        //   this.commonActions.setInputData('InsComtType', 'T')
        // );
        // this.viewCommentShowLookup('viewCommentWindow');
        this.displayInsertViewCommentwindow();
        break;

      case this.corrLocalize(TaskConstant.CREATENEW):
        this.selectindex = '0';
        this.hideAccordians();
        this.localCreate();
        this.accordiansCreateNew();
        break;

      case TaskConstant.VIEW_AMENTDMENT_EFFECTS:
        this.showPartBoughtAmendmentEffectsWindow('pbAmendmentEffects');
        break;

      case this.corrLocalize(TaskConstant.VIEW_APPROVED_EXCEPTIONS):
        this.viewApprovedExceptions('viewApprExcptns');
        break;

      default:
        this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        this.goSelectedAction();
        // this.$errorMsg.subscribe(msg => {
        //   if (msg != null) {
        //     if (msg.includes('successfully')) {
        //       this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        //       this.showGrid();
        //       this.store.dispatch<any>(
        //         this.commonActions.setLoadVisible(false)
        //       );
        //     }
        //   }
        // });
        break;
    }
  }

  displayInsertViewCommentwindow = () => {
    this.store.dispatch(this.commonActions.setInputData('InsComtType', 'PBA'));
    this.viewCommentShowLookup('viewCommentWindow');
  };

  showBookedDealDistributions = (id: any) => {
    this.store.dispatch(
      this.commonActions.setInputData('isDealDistribution', true)
    );
    this.store.dispatch<any>(
      this.commonActions.setInputData('DealData', this.gDetailForm.value)
    );
    this.store.dispatch<any>(this.transactionAction.isDealType(false));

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

  makeNoneRed = event => {
    ////commentRemoved
    if (event.value === 4) {
      event.element.style.backgroundColor = 'red';
    } else {
      event.element.style.backgroundColor = 'white';
    }
  };

  // getExcessViolationWindow = () => {
  //   this.limitExceptionWindowSubscriber = this.limitExceptionWindow$.subscribe(
  //     data => {
  //       if (data === null) {
  //         return;
  //       }
  //       if (data.msg === 'Approved successfully.') {
  //         return;
  //       } else if (data.data.limitCheckWindowDto !== null) {
  //         this.store.dispatch<any>(
  //           this.commonActions.setInputData('IsLimitAcces', true)
  //         );
  //         this.ShowLookupLimitExcess('limitExcess');
  //       }
  //     }
  //   );
  // };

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

  localCreate = () => {
    this.isIncdentalDealIndicatorChange = false;
    this.create();
  };
  create = () => {
    this.store.dispatch<any>(this.commonActions.isNewRecord(true));
    // this.gIsNew = true;
    this.gDetailDS = new Object() as ParticipationBoughtAmmendment;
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

  displayChangeIncidentalDealIndicator = () => {
    this.isIncdentalDealIndicatorChange =
      this.gDetailForm.controls['incdntDlIndctr'].value !==
      this.gDetailForm.controls['prodIncdntDlIndctr'].value;
  };

  delete = () => {
    ////commentRemoved

    this.store.dispatch<any>(
      this.commonActions.setInputData('isMoveToGrid', true)
    );

    return Promise.all([
      this.store.dispatch<any>(this.commonActions.deleteRecord())
    ]).then(() => {
      if (!this.store.getState().common.isActionError) {
        // setTimeout(() => {
        //   this.store.dispatch<any>(this.commonActions.isNewRecord(true));
        //   //this.showGrid();
        //   this.store.dispatch<any>(this.commonActions.isNewRecord(false));
        // }, 100);
      }
      this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
    });

    // notify('Deleted successfully', 'success', 3000);
  };

  hideOrShowViewMoreButtonMethod = (formControlNameValue: string) => {
    if (formControlNameValue === 'cpName') {
      this.hideOrShowViewMoreButtonForCounterParty = true;
    } else if (formControlNameValue === 'applName') {
      this.hideOrShowViewMoreButtonForApplicant = true;
    } else if (formControlNameValue === 'beneName') {
      this.hideOrShowViewMoreButtonForBeneficiary = true;
    } else if (formControlNameValue === 'sellerCpName') {
      this.hideOrShowViewMoreButtonForSeller = true;
    } else {
      this.hideOrShowViewMoreButtonForCounterParty = false;
      this.hideOrShowViewMoreButtonForApplicant = false;
      this.hideOrShowViewMoreButtonForBeneficiary = false;
      this.hideOrShowViewMoreButtonForSeller = false;
    }
  };

  /**
   * @summary Method to check *Participation Balance Amount* with *Transaction Maximum Amount*
   * if Participation Amount exceeds Transaction Amount, it won't let update the form
   * else good to go.
   */
  validateAmounts = (): boolean => {
    const maxTransAmount: number = this.currencyDirectiveFunctions.convertToSimpleValue(
      this.gDetailForm.controls['balAmount'].value
    );

    const partBoughtBalAmount: number = this.currencyDirectiveFunctions.convertToSimpleValue(
      this.gDetailForm.controls['purchaseAmount'].value
    );

    if (partBoughtBalAmount > maxTransAmount) {
      alert(
        'Participation Balance Amount Cannot Be > Than Maximum Transaction Amount'
      );
      return false;
    } else {
      return true;
    }
  };

  // DATES FUNCTIONS RELATED TO TRANSACTION START
  /**
   * @param pStDate Date passed from the HTML form control.
   * @param pExpDate Date passed from the HTML form control.
   *
   * @summary This method displays the message if the validation fails.
   */
  validateLcExpiryDate_ExposureDate = (pStDate, pExpDate) => {
    const firstDate = this.gDetailForm.controls[pStDate].value;
    const secondDate = this.gDetailForm.controls[pExpDate].value;
    // debugger;
    if (
      (this.bussinessValidationSubmit = this.dealCommon.checkDateLessThanCheck(
        firstDate,
        secondDate
      ))
    ) {
      // debugger;
      this.dealCommon.ErrorForLcExpiryCheckByExposure.isError = true;
      this.dealCommon.ErrorForLcExpiryCheckByExposure.message = this.corrLocalize(
        'lcExpiryDateCannotbeLesstheExposureDatePleaseUpdateTheLcExpiryDatevalue'
      );
    } else {
      this.dealCommon.ErrorForLcExpiryCheckByExposure.isError = false;
      this.dealCommon.ErrorForLcExpiryCheckByExposure.message = '';
    }
  };

  /**
   * @param pStDate Date passed from the HTML form control.
   * @param pLastShipDate Date passed from the HTML form control.
   *
   * @summary This method displays the message if the validation fails.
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
      this.dealCommon.ErrorForLatestShipmentCheckByExposure.isError = true;
      this.dealCommon.ErrorForLatestShipmentCheckByExposure.message = this.corrLocalize(
        'latestShipmentDateCannotbeLesstheOriginalExposureDatePleaseUpdateTheLatestShipmentDatevalue'
      );
    }
  };

  validateAmendExposureDate_ExposureDate = (stDate, origStDate) => {
    const firstDate = this.gDetailForm.controls[stDate].value;
    const secondDate = this.gDetailForm.controls[origStDate].value;

    if (
      (this.bussinessValidationSubmit = this.dealCommon.checkDateGreaterThanOrEqualCheck(
        stDate,
        origStDate
      ))
    ) {
      this.dealCommon.ErrorForAmendExposureDateCheckByExposureDate.isError = false;
      this.dealCommon.ErrorForAmendExposureDateCheckByExposureDate.message = '';
    } else {
      this.dealCommon.ErrorForAmendExposureDateCheckByExposureDate.isError = true;
      this.dealCommon.ErrorForAmendExposureDateCheckByExposureDate.message = ''; //Message needs to be changed
    }
  };

  /**
   * @param pLastShipDate Date passed from the HTML form control.
   * @param pLcExpiryDate Date passed from the HTML form control.
   *
   * @summary This method displays the message if the validation fails.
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
      this.dealCommon.ErrorForLatestShipmentCheckByLcExpiry.isError = true;
      this.dealCommon.ErrorForLatestShipmentCheckByLcExpiry.message = this.corrLocalize(
        'latestShipmentDateCannotbeGreatertheLcExpiryDatePleaseUpdateTheLatestShipmentDatevalue'
      );
    }
  };

  /**
   * @param pMatDate Date passed from the HTML form control.
   * @param pStDate Date passed from the HTML form control.
   *
   * @summary This method displays the message if the validation fails.
   */
  validateMaturityDate_AmendExposureDate = (pMatDate, pStDate) => {
    const firstDate = this.gDetailForm.controls[pMatDate].value;
    const secondDate = this.gDetailForm.controls[pStDate].value;

    if (
      (this.bussinessValidationSubmit = this.dealCommon.checkDateLessThanOrEqualCheck(
        firstDate,
        secondDate
      ))
    ) {
      this.dealCommon.ErrorForMaturityDateCheckByExposure.isError = true;
      this.dealCommon.ErrorForMaturityDateCheckByExposure.message = this.corrLocalize(
        'maturityDateCannotbeLessorEqualAmendExposureDatePleaseUpdateTheMaturityDatevalue'
      );
    }
  };

  validateMaturityDate_AmdPurchaseDate = (pMatDate, pAmdPurchaseDate) => {
    const firstDate = this.gDetailForm.controls[pMatDate].value;
    const secondDate = this.gDetailForm.controls[pAmdPurchaseDate].value;

    if (
      (this.bussinessValidationSubmit = this.dealCommon.checkDateLessThanOrEqualCheck(
        firstDate,
        secondDate
      ))
    ) {
      this.dealCommon.ErrorForMaturityDateCheckByAmdPurchaseDate.isError = true;
      this.dealCommon.ErrorForMaturityDateCheckByAmdPurchaseDate.message =
        'Maturity Date CANNOT be <= Amend. Purchase Date.  Please update the Maturity Date value.';
    } else {
      this.dealCommon.ErrorForMaturityDateCheckByAmdPurchaseDate.isError = false;
      this.dealCommon.ErrorForMaturityDateCheckByAmdPurchaseDate.message = '';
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

  /**
   * @param pMatDate Date passed from the HTML form control.
   *
   * @summary This method displays the message if the validation fails.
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
      this.dealCommon.ErrorForMaturityDateCheckByCurrentBusinessDate.isError = true;
      this.dealCommon.ErrorForMaturityDateCheckByCurrentBusinessDate.message = this.corrLocalize(
        'maturityDateCannotbeLessCurrentBusinessDatePleaseUpdatetheMaturityDatevalue'
      );
    }
  };

  /** This method updates *Original Exposure Date* with respect to *Exposure Date */
  updateOriginalExposureDate = () => {
    // Storing the value in stDate of newly selected date
    const stDate = this.gDetailForm.controls['stDate'].value; // Exposure Date
    // Setting the value of control name = origStDate with newly selected date
    this.gDetailForm.controls['origStDate'].setValue(stDate);
  };

  setPartBoughtMatDate = () => {
    let matDate: Date = new Date(this.gDetailForm.controls['matDate'].value);
    this.gDetailForm.controls['purchaseMatDate'].setValue(
      this.datePipe.transform(matDate, 'yyyy-MM-dd')
    );
  };
  // confirmationPopup() {
  //   let result = confirm('Are you sure you want to perform this action?', '');
  //   result.then(dialogResult => {
  //     if (dialogResult) {
  //       this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
  //       this.gDetailDS = this.gDetailForm.value;
  //       this.reserveLimit();
  //       // this.msgSubscriber = this.$errorMsg.subscribe(msg => {
  //       //   if (msg != null) {
  //       //     let trx = this.store.getState().common.csDetailData.trxType;
  //       //     ////commentRemoved
  //       //     if (msg.includes('successfully') && trx == 'T') {
  //       //       this.store.dispatch<any>(this.commonActions.errormsg('NULL'));
  //       //       this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
  //       //       this.showGrid();
  //       //       this.store.dispatch<any>(
  //       //         this.commonActions.setLoadVisible(false)
  //       //       );
  //       //     }
  //       //   }
  //       // });
  //       this.store.dispatch<any>(
  //         this.commonActions.setInputData('isMoveToGrid', true)
  //       );
  //       this.submitted = false;
  //     }
  //   });
  // }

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
    this.gDetailForm.controls['purchaseMatDate'].setValue(
      this.datePipe.transform(matDate, 'yyyy-MM-dd')
    );
  };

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
        this.gDetailForm.controls['purchaseMatDate'].setValue(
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
    //   expDate = new Date(this.gDetailForm.controls['expDate'].value);

    //   let d = new Date(
    //     expDate.valueOf() + (docDays + deffPyDays) * 24 * 60 * 60 * 1000
    //   );

    //   this.gDetailForm.controls['matDate'].setValue(
    //     this.datePipe.transform(d, 'yyyy-MM-dd')
    //   );
    // }
  };
  // DATES FUNCTIONS RELATED TO TRANSACTION END

  // DATES FUNCTIONS RELATED TO PART BOUGHT START
  // Participation Maturity Date check from Transaction Maturity Date
  validatePartMatDate_TransMatDate = (pPartMatDate, pTransMatDate) => {
    const firstDate = this.gDetailForm.controls[pPartMatDate].value;
    const secondDate = this.gDetailForm.controls[pTransMatDate].value;

    if (
      (this.bussinessValidationSubmit = this.dealCommon.checkDateGreaterThanCheck(
        firstDate,
        secondDate
      ))
    ) {
      this.dealCommon.ErrorForPartMatDateCheckByTransMatDate.isError = true;
      this.dealCommon.ErrorForPartMatDateCheckByTransMatDate.message = this.corrLocalize(
        'transactionMaturityDateShouldBeGreaterThanPurchaseMaturityDate'
      );
    }
  };

  /**
   * @param pPurchaseMatDate Date passed from the HTML form control.
   *
   * @summary This method displays the message if the validation fails.
   */
  validatePartMatDate_CurrentBusinessDate = pPurchaseMatDate => {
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

    const purchaseMatDate: Date = new Date(
      this.gDetailForm.controls[pPurchaseMatDate].value
    );

    if (
      (this.bussinessValidationSubmit = this.dealCommon.checkDateLessThanBusinessDate(
        new Date(purchaseMatDate),
        CurrentBusinessDate
      ))
    ) {
      this.dealCommon.ErrorForPartMatDateCheckByBusinessDate.isError = true;
      this.dealCommon.ErrorForPartMatDateCheckByBusinessDate.message = this.corrLocalize(
        'participationMaturityDateCannotbeLessCurrentBusinessDatePleaseUpdatetheParticipationMaturityDate'
      );
    }
  };

  /**
   * @param pPurchaseDate Date passed from the HTML form control.
   * @param pPurchaseMatDate Date passed from the HTML form control.
   *
   * @summary This method displays the message if the validation fails.
   */
  validatePurchaseDate_PartBoughtMatDate = (
    pPurchaseDate,
    pPurchaseMatDate
  ) => {
    const firstDate = this.gDetailForm.controls[pPurchaseDate].value;
    const secondDate = this.gDetailForm.controls[pPurchaseMatDate].value;

    if (
      (this.bussinessValidationSubmit = this.dealCommon.checkDateGreaterThanOrEqualCheck(
        firstDate,
        secondDate
      ))
    ) {
      this.dealCommon.ErrorForPartPurchaseDateCheckByPartMatDate.isError = true;
      this.dealCommon.ErrorForPartPurchaseDateCheckByPartMatDate.message = this.corrLocalize(
        'purchaseDateCannotBeGreaterEqualToParticipationMaturityDatePleaseUpdatethePurchaseDate'
      );
    }
  };

  validatePartMatDate_origPurchaseDate = (
    purchaseMatDate,
    origPurchaseDate
  ) => {
    const firstDate = this.gDetailForm.controls[purchaseMatDate].value;
    const secondDate = this.gDetailForm.controls[origPurchaseDate].value;

    if (
      (this.bussinessValidationSubmit = this.dealCommon.checkDateLessThanOrEqualCheck(
        firstDate,
        secondDate
      ))
    ) {
      this.dealCommon.ErrorForPartMatDateCheckByOrigPurchaseDate.isError = true;
      this.dealCommon.ErrorForPartMatDateCheckByOrigPurchaseDate.message =
        'Maturity Date CANNOT be <= Original Exposure Date. Please update the Maturity Date value.';
    }
  };

  /**
   * @param pPurchaseDate Date passed from the HTML form control.
   * @param pPurchaseOrigExpDate Date passed from the HTML form control.
   *
   * @summary This method displays the message if the validation fails.
   */
  validatePurchaseDate_PurchaseOrigExpDate = (pPurchaseDate, pTransStDate) => {
    const firstDate = this.gDetailForm.controls[pPurchaseDate].value;
    const secondDate = this.gDetailForm.controls[pTransStDate].value;
    //debugger;
    if (
      (this.bussinessValidationSubmit = this.dealCommon.checkDateLessThanCheck(
        secondDate,
        firstDate
      ))
    ) {
      this.dealCommon.ErrorForPartPuchaseDateCheckByOrigPurchaseDate.isError = true;
      this.dealCommon.ErrorForPartPuchaseDateCheckByOrigPurchaseDate.message =
        'Amend. Purchase Date CANNOT be < the Amend. Exposure Date.  Please update the Amend. Purchase Date value.';
    } else {
      this.dealCommon.ErrorForPartPuchaseDateCheckByOrigPurchaseDate.isError = false;
      this.dealCommon.ErrorForPartPuchaseDateCheckByOrigPurchaseDate.message =
        '';
    }
  };

  validateAmount_BidAmount = () => {
    let amount = this.gDetailForm.controls['purchaseAmount'].value;

    let bidAmount = this.bidAmountCV;

    amount = Number.parseInt(
      this.currencyDirectiveFunctions.convertToSimpleValue(amount)
    );

    bidAmount = Number.parseInt(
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
    return false;
    let detailScreenCountsDto = new Object() as DetailScreenCountsDto;

    let data = this.store.getState().transaction.dealScreenCountsData;
    detailScreenCountsDto.inProcessPaymentAmountCv = 0;
    detailScreenCountsDto.bidInProcessMatSchAmountCv = 0;
    if (data) {
      detailScreenCountsDto.inProcessPaymentAmountCv =
        data.inProcessPaymentAmountCv;
      detailScreenCountsDto.bidInProcessMatSchAmountCv =
        data.bidInProcessMatSchAmountCv;
    }

    let creditAmount = Number.parseFloat(
      this.currencyDirectiveFunctions.convertToSimpleValue(
        this.gDetailForm.controls['purchaseAmountCv'].value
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
    //debugger;
    if (amountToCheck >= 0) {
      if (amountToCheck > bidAmount) {
        return true;
      } else {
        return false;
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
    let matDate = this.bidMatDate;
    let credMatDate = this.gDetailForm.controls['matDate'].value;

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

    setTimeout(() => {
      this.gDetailForm.controls['maxTrxAmount'].setValue(
        this.currencyDirectiveFunctions.localizeAmount(amnt, 2)
      );

      this.gDetailForm.controls['tolAmount'].setValue(
        this.currencyDirectiveFunctions.localizeAmount(addAmnt, 2)
      );

      this.gDetailForm.controls['maxTrxAmountCv'].setValue(
        this.currencyDirectiveFunctions.localizeAmount(cv, 2)
      );
      this.gDetailForm.controls['tolAmountCv'].setValue(
        this.currencyDirectiveFunctions.localizeAmount(addAmntCv, 2)
      );

      // this.validateAmount_BidAmount();
    }, 0);
  }

  /** This method updates *Original Purchase Date* with respect to *Purchase Date */
  updateOriginalPurchaseDate = () => {
    // Storing the value in purchaseDate of newly selected date
    const partDate = this.gDetailForm.controls['purchaseDate'].value; // Purchase Date
    // Setting the value of control name = origPurchaseDate with newly selected date
    this.gDetailForm.controls['origPurchaseDate'].setValue(partDate);
  };
  // DATES FUNCTIONS RELATED TO PART BOUGHT END

  // ALL OTHER FUNCTIONS STARTS HERE

  Down(index?) {
    if (index !== undefined) {
      this.selectedIndex = index;
      return;
    }
    this.selectedIndex += 1;
  }

  Up(index?) {
    if (index) {
      this.selectedIndex = index;
      return;
    }
    this.selectedIndex -= 1;
  }

  /** @summary function to toggle checkbox according to their value. */
  chkBox1() {
    document.getElementById('txtguarAmount').setAttribute('readonly', 'true');
    this.isPercect = true;
    this.isAmount = false;
    this.gDetailForm.patchValue({
      isAmount: 'false'
    });
    document.getElementById('txtguarPcnt').removeAttribute('readonly');
  }

  /** @summary function to toggle checkbox according to their value. */
  chkBox2() {
    document.getElementById('txtguarPcnt').setAttribute('readonly', 'true');
    this.isPercect = false;
    this.isAmount = true;
    this.gDetailForm.patchValue({
      isPercect: 'false'
    });
    document.getElementById('txtguarAmount').removeAttribute('readonly');
  }

  /** This method resets the value of "Purchase Percent Bought" if it's exceeds the number 100 */
  limit = () => {
    let v = this.gDetailForm.controls['purchasePcntBought'].value;
    if (v > 100) {
      this.gDetailForm.controls['purchasePcntBought'].setValue(100);
    }
  };

  RoundOff(num, places) {
    let multiplier = Math.pow(10, places);
    return Math.round(num * multiplier) / multiplier;
  }

  partBoughtPercentLinkToBidCase() {
    this.gDetailForm.controls['purchasePcntBought'].setValue(
      this.RoundOff(
        (this.currencyDirectiveFunctions.convertToSimpleValue(
          this.gDetailForm.controls['purchaseAmount'].value
        ) *
          100) /
          this.currencyDirectiveFunctions.convertToSimpleValue(
            this.gDetailForm.controls['maxTrxAmount'].value
          ),
        10
      )
    );
  }

  checkPerGrtrThn100(purchaseAmount) {
    if (
      this.RoundOff(
        (purchaseAmount * 100) /
          this.currencyDirectiveFunctions.convertToSimpleValue(
            this.gDetailForm.controls['maxTrxAmount'].value
          ),
        10
      ) > 100
    ) {
      return true;
    }
    return false;
  }

  /** @summary Calculate the amount values if its percent or amount */
  partBoughtPurchaseAmount = (fromModeRelAmounts?) => {
    if (!this.isPercect || fromModeRelAmounts) {
      let tempAmnt = this.currencyDirectiveFunctions.convertToSimpleValue(
        this.gDetailForm.controls['purchaseAmount'].value
      );

      if (this.checkPerGrtrThn100(tempAmnt)) {
        console.log('1', this.gIsNew);
        if (this.gDetailForm.controls['amendmentModeAmount'].value == 0) {
          return;
        }
        notify('the value entered is not valid');
        this.gDetailForm.controls['amendmentModeAmount'].setValue(0);
        this.amdModAmntChange();
        return;
      }
      //debugger;
      this.gDetailForm.controls['purchasePcntBought'].setValue(
        this.RoundOff(
          (this.currencyDirectiveFunctions.convertToSimpleValue(
            this.gDetailForm.controls['purchaseAmount'].value
          ) *
            100) /
            this.currencyDirectiveFunctions.convertToSimpleValue(
              this.gDetailForm.controls['maxTrxAmount'].value
            ),
          10
        )
      );
    } else {
      this.gDetailForm.controls['purchaseAmount'].setValue(
        this.currencyDirectiveFunctions.localizeAmount(
          (this.currencyDirectiveFunctions.convertToSimpleValue(
            this.gDetailForm.controls['maxTrxAmount'].value
          ) /
            100) *
            this.gDetailForm.controls['purchasePcntBought'].value,
          2
        )
      );
    }

    if (fromModeRelAmounts) {
      this.gDetailForm.controls['purchaseAmount'].setValue(
        this.currencyDirectiveFunctions.localizeAmount(
          this.gDetailForm.controls['purchaseAmount'].value,
          2
        )
      );
    }

    this.gDetailForm.controls['purchaseAmountCv'].setValue(
      this.currencyDirectiveFunctions.localizeAmount(
        this.currencyDirectiveFunctions.convertToSimpleValue(
          this.gDetailForm.controls['purchaseAmount'].value
        ) /
          this.currencyDirectiveFunctions.convertToSimpleValue(
            this.gDetailForm.controls['ccyRate'].value
          ),
        2
      )
    );

    let msBlncAmnt =
      this.currencyDirectiveFunctions.convertToSimpleValue(
        this.gDetailForm.controls['purchaseAmount'].value
      ) -
      this.currencyDirectiveFunctions.convertToSimpleValue(
        this.gDetailForm.controls['postedPaymentAmount'].value
      ) -
      this.currencyDirectiveFunctions.convertToSimpleValue(
        this.gDetailForm.controls['bidDetchAmount'].value
      );

    this.gDetailForm.controls['balAmount'].setValue(
      this.currencyDirectiveFunctions.localizeAmount(
        this.currencyDirectiveFunctions.convertToSimpleValue(msBlncAmnt),
        2
      )
    );
    this.gDetailForm.controls['balAmountCv'].setValue(
      this.currencyDirectiveFunctions.localizeAmount(
        this.currencyDirectiveFunctions.convertToSimpleValue(
          this.dealCommon.calculateCounterValues(
            msBlncAmnt,
            this.gDetailForm.controls['ccyRate'].value
          )
        ),
        2
      )
    );

    this.calculateModAmount();
  };

  postvTlrnceChange(controlName: string) {
    this.list.push('hello');
    setTimeout(() => {
      this.list.pop();
      if (this.list.length == 0) {
        this.test();
      }
    }, 1);
  }

  counterValueCalc_CurrencyChange() {
    let values = [
      'amount',
      'amountCv',
      'maxTrxAmount',
      'maxTrxAmountCv',
      'balAmount',
      'balAmountCv',
      'purchaseAmount',
      'purchaseAmountCv',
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
        console.log(element, element.replace('Cv', ''), 'KEYCV,KEY');

        // this.currencyDirectiveFunctions.localizeAmount(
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
        // , 2)
      }
    });

    values.forEach(element => {
      if (element.toLowerCase().includes('cntrval')) {
        console.log(element, element.replace('Cntrval', ''), 'KEYCV,KEY2');

        // this.currencyDirectiveFunctions.localizeAmount(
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
        // , 2)
      }
    });
  }

  /** This method calculates counterValues for the amount fields */
  counterValueCalc = (controlName: string) => {
    if (controlName.includes('Tlrnce')) {
      controlName = 'amount';
    }

    if (this.gDetailForm.controls['ccyRate'].value === null || undefined || 0) {
      const ccySysSeq = this.gDetailForm.controls['ccySysSeq'].value;

      this.dataService.getDetail('/currency', ccySysSeq).subscribe(data => {
        this.gDetailForm.controls['ccyRate'].setValue(data.avgRate);
      });
    }
    let amntVal =
      this.currencyDirectiveFunctions.convertToSimpleValue(
        this.gDetailForm.controls[controlName].value
      ) /
      this.currencyDirectiveFunctions.convertToSimpleValue(
        this.gDetailForm.controls['ccyRate'].value
      );

    this.gDetailForm.controls[controlName + 'Cv'].setValue(
      this.currencyDirectiveFunctions.localizeAmount(amntVal, 2)
    );

    let amnt: number = parseFloat(
      this.currencyDirectiveFunctions.convertToSimpleValue(
        this.gDetailForm.controls[controlName].value
      )
    );
    const percentAmount = amnt / 100;

    // if (
    //   this.gDetailForm.controls['negtvTlrnce'].value === 0 ||
    //   this.gDetailForm.controls['negtvTlrnce'].value === null
    // ) {
    amnt =
      amnt + percentAmount * this.gDetailForm.controls['postvTlrnce'].value;
    // }

    amnt = this.currencyDirectiveFunctions.localizeAmount(amnt, 2);
    let zero = this.currencyDirectiveFunctions.localizeAmount(0, 2);

    this.gDetailForm.controls['maxTrxAmount'].setValue(amnt ? amnt : zero); // To Avoid NaN
    this.gDetailForm.controls['balAmount'].setValue(amnt ? amnt : zero); // To Avoid NaN

    this.gDetailForm.controls['tolAmount'].setValue(
      this.currencyDirectiveFunctions.localizeAmount(
        this.currencyDirectiveFunctions.convertToSimpleValue(
          this.gDetailForm.controls['maxTrxAmount'].value
        ) -
          this.currencyDirectiveFunctions.convertToSimpleValue(
            this.gDetailForm.controls['amount'].value
          ),
        2
      )
    );

    this.gDetailForm.controls['maxTrxAmountCv'].setValue(
      this.currencyDirectiveFunctions.localizeAmount(
        this.currencyDirectiveFunctions.convertToSimpleValue(
          this.gDetailForm.controls['maxTrxAmount'].value
        ) /
          this.currencyDirectiveFunctions.convertToSimpleValue(
            this.gDetailForm.controls['ccyRate'].value
          ),
        2
      )
    );
    this.gDetailForm.controls['tolAmountCv'].setValue(
      this.currencyDirectiveFunctions.localizeAmount(
        this.currencyDirectiveFunctions.convertToSimpleValue(
          this.gDetailForm.controls['maxTrxAmountCv'].value
        ) -
          this.currencyDirectiveFunctions.convertToSimpleValue(
            this.gDetailForm.controls['amountCv'].value
          ),
        2
      )
    );
    this.gDetailForm.controls['balAmountCv'].setValue(
      this.currencyDirectiveFunctions.localizeAmount(
        this.currencyDirectiveFunctions.convertToSimpleValue(
          this.gDetailForm.controls['balAmount'].value
        ) /
          this.currencyDirectiveFunctions.convertToSimpleValue(
            this.gDetailForm.controls['ccyRate'].value
          ),
        2
      )
    );
    this.partBoughtPurchaseAmount();
    // this.validateAmount_BidAmount();
  };

  /** (-) This is for Negative Tolerance Control
   * @param value
   * value is the value of positive tolerance control.
   */
  disableOrEnableNegativeToleranceControl = (value: number) => {
    const negativeToleranceObject = this.gDetailForm.get('negtvTlrnce');
    if (value > 0) {
      negativeToleranceObject.disable();
    } else {
      negativeToleranceObject.enable();
    }
  };

  /** (+) This is for Positive Tolerance Control
   * @param value
   * value is the value of negative tolerance control.
   */
  disableOrEnablePositiveToleranceControl = (value: number) => {
    const positiveToleranceObject = this.gDetailForm.get('postvTlrnce');
    if (value > 0) {
      positiveToleranceObject.disable();
    } else {
      positiveToleranceObject.enable();
    }
  };

  /**
   *  Why not use disable() on these controls?
   *  because disable() removes the controls from validations too.
   *  we do not want that, validations is applied on backend too for these controls.
   *
   * In case of PB and PBA, if transaction Open Ended = Yes, then Participation Open Ended field be enabled and changeable
   *
   * In case of PB and PBA, if transaction Open Ended = No, then Participation Open Ended field be disabled.
   */
  toggleTransactionControlsAccToOpenEndedTenor = () => {
    const openEndedTenor: number = this.gDetailForm.controls['isOpenEnd'].value;
    if (openEndedTenor === 2) {
      this.hideAstericksFromLcAndMatDate = true;
      /** value of openEndedTenor 2 = Yes */
      if (document.getElementById('lastShipDate')) {
        document
          .getElementById('lastShipDate')
          .setAttribute('disabled', 'true');
        // this.gDetailForm.get('lastShipDate').setValue('');
        this.gDetailForm.get('lastShipDate').clearValidators();
        this.gDetailForm.get('lastShipDate').updateValueAndValidity();
      }
      if (document.getElementById('tenorPeriod')) {
        document.getElementById('tenorPeriod').setAttribute('disabled', 'true');
        // this.gDetailForm.get('deffPyDays').setValue(0);
        this.gDetailForm.get('deffPyDays').clearValidators();
        this.gDetailForm.get('deffPyDays').updateValueAndValidity();
      }
      if (document.getElementById('documentationDays')) {
        document
          .getElementById('documentationDays')
          .setAttribute('disabled', 'true');
        // this.gDetailForm.get('docDays').setValue(0);
        this.gDetailForm.get('docDays').clearValidators();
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
        this.gDetailForm.get('deffPyDays').setValidators([Validators.required]);
        this.gDetailForm.get('deffPyDays').updateValueAndValidity();
      }
      if (document.getElementById('documentationDays')) {
        document
          .getElementById('documentationDays')
          .removeAttribute('disabled');
        this.gDetailForm.get('docDays').setValidators([Validators.required]);
        this.gDetailForm.get('docDays').updateValueAndValidity();
      }
      if (document.getElementById('matDate')) {
        document.getElementById('matDate').removeAttribute('disabled');
        this.gDetailForm.get('matDate').setValidators([Validators.required]);
        this.gDetailForm.get('matDate').updateValueAndValidity();
      }
    }
  };

  togglePartControlsAccToOpenEndedTenor = () => {
    const openEndedTenor: number = this.gDetailForm.controls['isOpenEnd'].value;

    if (openEndedTenor === 2) {
      this.gDetailForm.get('purchaseIsOpenEnded').enable();
    }
    if (openEndedTenor === 1) {
      // Note: disable() method also completely removes the control from validations
      this.gDetailForm.get('purchaseIsOpenEnded').disable();
    }
  };

  insertCommentShowLookup = (Id: string) => {
    this.store.getState().common.csLookupObject.lookupArgs = {
      commentsType: 'PBA'
    };
    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(Id, this.store.getState().common.csLookupObject.lookupArgs);
  };

  // CP VIEW MORE FUNCTIONS STARTS HERE
  forViewMoreChange = () => {
    this.viewMoreInputChange$.subscribe(
      (data: { isViewMoreChange: boolean }) => {
        if (data.isViewMoreChange === true) this.isFalse = false;

        if (data.isViewMoreChange === false && !this.isFalse) {
          this.isFalse = true;
          console.log('Y CHALA');
          this.setCpViewMoreData(false);
        }
      }
    );
  };

  getCpDetail = (yes?) => {
    this.isSeller = yes;

    this.store.dispatch(this.commonActions.setInputData('IsSeller', yes));

    this.store.dispatch(this.commonActions.setInputData('dealType', 'PBA'));

    this.store.dispatch<any>(
      this.transactionAction.setCpAndBranchId(
        yes
          ? this.gDetailForm.controls['enteredBySysSeq'].value
          : this.gDetailForm.controls['branchSysSeq'].value,
        yes
          ? this.gDetailForm.controls['sellerCpSysSeq'].value
          : this.gDetailForm.controls['cpSysSeq'].value
      )
    );

    this.ShowLookup('viewMoreDetails');
  };

  clearControlValues() {
    console.log('Y CHALA', this.gDetailForm.controls['cpSysSeq'].value);
    if (this.gDetailForm.controls['cpSysSeq'].value) {
    } else {
      this.gDetailDS['icrName'] = 'N/A';
      this.gDetailForm.controls['icrName'].setValue('N/A');
      this.gDetailDS['dcrName'] = 'N/A';
      this.gDetailForm.controls['dcrName'].setValue('N/A');
    }
  }

  /** @param yes
   * Defines that Seller *View More Details* is called
   * if yes is true then branchSysSeq will be get from *User Custom Details*
   * otherwise Seller *View More Details* is not called.
   */
  setCpViewMoreData = yes => {
    // debugger;
    this.isSeller = yes;

    let cpSysSeq, branchSysSeq;

    cpSysSeq = this.gDetailForm.controls['cpSysSeq'].value; // Counter Party Lookup

    branchSysSeq = this.gDetailForm.controls['branchSysSeq'].value; // Site Lookup

    if (yes) {
      branchSysSeq = this.gDetailForm.controls['enteredBySysSeq'].value; // Branch SysSeq From UserCustomDetails

      cpSysSeq = this.gDetailForm.controls['sellerCpSysSeq'].value; // Seller Lookup
    }

    if (cpSysSeq === '' || cpSysSeq === 0) {
      return;
    }

    if (branchSysSeq === '' || branchSysSeq === 0) {
      return;
    }

    this.store.dispatch<any>(
      this.transactionAction.setCpViewMoreData(
        '/partbought/cpviewmore',
        branchSysSeq,
        cpSysSeq,
        yes
      )
    );

    this.isSeller = yes;
  };

  setToGDetailDS = (yes?) => {
    if (yes) {
      this.cpViewMoreData = this.store.getState().common.inputData.SELLERDATA;
      this.isSeller = true;
    } else {
      this.cpViewMoreData = this.store.getState().common.inputData.CPDATA;
      this.isSeller = false;
    }

    let sellerProps = ['cpSysSeq', 'cpCode', 'cpName'];
    let ignore = [];

    if (this.isSeller) {
      ignore = ['icr', 'dcr'];
    }

    for (const key in this.cpViewMoreData) {
      if (this.cpViewMoreData.hasOwnProperty(key)) {
        const element = this.cpViewMoreData[key];
        if (element !== '' && element !== null && element !== 0) {
          if (key in this.gDetailDS && !ignore.includes(key.substr(0, 3))) {
            ////commentRemoved
            if (this.isSeller && sellerProps.includes(key) && yes) {
              if (key.includes('cp')) {
                let newkey = key.replace('cp', 'sellerCp');
                this.gDetailDS[newkey] = element;
              }
            } else if (!this.isSeller) {
              this.gDetailDS[key] = element;
              //commentRemoved(key, this.gDetailDS[key]);
              if (this.gDetailForm.controls[key])
                this.gDetailForm.controls[key].setValue(element);
              //commentRemoved(key, this.gDetailDS[key]);
            }
          }
        }
      }
    }

    this.cpViewMoreData = null;
    if (yes) {
    } else {
      this.setToGDetailDS(true);
    }
  };

  viewMoreDataMapToGDetailDS(yes) {
    this.setCpViewMoreData(yes);
  }
  // CP VIEW MORE FUNCTIONS END HERE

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

  // unboundConfirmationPopup() {
  //   let result = confirm(
  //     'Limits were reserved / blocked for this deal,do you wish to unreserve / unblock those limits as well ?',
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

  showBookedDealLookup = id => {
    this.ShowLookup(id);
  };
  // ALL OTHER FUNCTIONS ENDS HERE

  /** Fills the Select box of Product Category with 'Unfunded' & 'Funded'. */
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

  /** Fills the Select box of Incidental Deal with 'Comprehensive', 'Country/Cross Border', 'Customer/Commercial', 'None'. */
  getIncidentalDeal = (): any => {
    return [
      { id: 1, val: 'Comprehensive' },
      { id: 2, val: 'Country / Cross Border' },
      { id: 3, val: 'Customer / Commercial' },
      { id: 4, val: 'None' }
    ];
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

  setReservationRequired = (e: any): void => {
    this.gDetailDS.isReservationReq = e.value ? 1 : 0;
  };

  setRefererRequired = (e: any): void => {
    this.gDetailDS.isRefrReq = e.value ? 1 : 0;
  };

  /** Fills the Select box of Open Ended with 'No' & 'Yes'. */
  getOpenEndedTenor = (): any => {
    return [
      { id: 1, val: 'No' },
      { id: 2, val: 'Yes' }
    ];
  };
  // Select Boxes functions end here

  // Lookup functions start here
  /**
   * Setting the value to property of lookupArgs.
   * Note we are sending the code from Site detail component.
   * @param {id} contains the lookup name
   * In other methods we are sending the name only.
   */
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
   * Note we are sending the code from Currency detail component.
   * @param {id} contains the lookup name
   * In other methods we are sending the name only.
   */
  ShowLookupCurrency = (Id: string) => {
    /** setting the value to property of lookupArgs */
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.gDetailForm.controls['ccyCode'].value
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
   * Note we are sending the code from Applicant detail component.
   * @param {id} contains the lookup name
   * In other methods we are sending the name only.
   */
  ShowLookupApplicant = (Id: string) => {
    /** setting the value to property of lookupArgs */
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.gDetailForm.controls['applName'].value,
      siteSysSeq: this.loggedInUserSite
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

  showAppBeneCommentWindow = id => {
    this.ShowLookup(id);
  };

  showPartBoughtAmendmentEffectsWindow = id => {
    this.showLookupIncreamentAccordionLevel();

    this.ShowLookup(id);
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
   * Note we are sending the code from Counter Party detail component.
   * @param {id} contains the lookup name
   * In other methods we are sending the name only.
   */
  ShowLookupSeller = (Id: string) => {
    /** setting the value to property of lookupArgs */
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.gDetailForm.controls['sellerCpName'].value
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

  /**
   * This function is specifically for view Comment lookup,
   * lookupid get the unique id for lookup
   * @param {lookupId}
   * set the lookup argument add key and set value 'C' = child
   * send data of distribution
   */
  viewCommentShowLookup = (Id: string) => {
    this.store.dispatch<any>(
      this.commonActions.setInputData('InsComtType', 'PBA')
    );

    this.store.dispatch<any>(
      this.commonActions.setInputData('partBoughtData', this.gDetailForm.value)
    );

    this.store.getState().common.csLookupObject.lookupArgs = {
      commentsType: 'P'
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(Id, this.store.getState().common.csLookupObject.lookupArgs);
  };

  viewLimitAvailabilityShowLookup = (Id: string) => {
    this.store.dispatch<any>(
      this.commonActions.setLookupParamData(
        'lacLookupUrl',
        '/partbought/' + this.store.getState().common.inputData.sysSeq
      )
    );
    this.ShowLookup(Id, this.store.getState().common.csLookupObject.lookupArgs);
  };

  ShowLookupLimitExcess = (Id: string) => {
    // debugger;
    this.store.dispatch<any>(
      this.commonActions.setLookupParamData(
        'violationLookupUrl',
        '/partbought/' + this.store.getState().common.inputData.sysSeq
      )
    );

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

  showValidityOfApprovalWindow = id => {
    this.ShowLookup(id);
  };
  // showValueDateWindow = id => {
  //   this.ShowLookup(id);
  // };

  autoApprovalAuditShowLookup = (Id: string) => {
    this.store.dispatch<any>(
      this.commonActions.setLookupParamData(
        'autoApprovalAuditLookupUrl',
        '/autoapprovalrule/autoapprovalaudit/3'
      )
    );
    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(Id, this.store.getState().common.csLookupObject.lookupArgs);
  };

  cancel = () => {
    this.store.dispatch<any>(this.commonActions.setIsNewFromMenu(false));
    this.submitted = false;
    this.store.dispatch<any>(this.commonActions.errormsg(null));

    if (this.gIsNew) {
      this.store.dispatch<any>(this.commonActions.isNewRecord(false));
      this.showGrid();

      this.store.dispatch<any>(
        this.menuActions.setCurrentFldrKey(
          'operationsEnteredPartboughtAmmendment'
        )
      );
    }
    this.showAccordians();
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  };
  hideApprovedAccordian() {
    console.log(this.gDetailForm.controls['status'].value, 'status');
    console.log(this.gDetailDS.status, 'status');

    let statusArr = [840, 610, 590, 560, 640];
    // status: [this.gDetailDS.status
    if (
      statusArr.includes(this.gDetailForm.controls['status'].value) ||
      statusArr.includes(this.gDetailDS.status)
    ) {
      this.isShowAccordianItemOnApproved = true;
    } else {
      this.isShowAccordianItemOnApproved = false;
    }
  }

  showLinkedDeals(from, isReturn) {
    if (isReturn) {
      return;
    }
    let isDetached = -1;
    let url = '/partboughtammendment/parentlookupgrid';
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
        this.gDetailDS.trxType,
        this.gDetailDS.parentPbSysSeq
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

  amdModAmntChange() {
    // debugger;
    let oldAmt = Number.parseFloat(
      this.currencyDirectiveFunctions.convertToSimpleValue(this.pbOldAmnt)
    );
    let amnt = Number.parseFloat(
      this.currencyDirectiveFunctions.convertToSimpleValue(
        this.gDetailForm.controls['amendmentModeAmount'].value
      )
    );

    let amdMod = this.gDetailForm.controls['amendmentMode'].value;
    if (!this.gIsNew && this.detailLoaded) {
      if (amdMod == 1) oldAmt = oldAmt - amnt;
      else oldAmt = oldAmt + amnt;
    }

    console.log(oldAmt, amnt, amdMod, 'VALUES');
    let newAmnt = 0.0;
    if (amdMod == 1) {
      newAmnt = oldAmt + amnt;
    } else {
      newAmnt = oldAmt - amnt;
    }

    if (this.checkPerGrtrThn100(newAmnt)) {
      console.log('2', this.gIsNew);
      if (amnt == 0) {
        return;
      }
      notify(
        'The calculated percent value cannot be > 100. Please reduce the percent value.'
      );
      this.gDetailForm.controls['amendmentModeAmount'].setValue(0);
      this.amdModAmntChange();
      return;
    }

    this.gDetailForm.controls['purchaseAmount'].setValue(newAmnt);
    this.gDetailForm.controls['amendmentModeAmount'].setValue(
      this.currencyDirectiveFunctions.localizeAmount(
        this.gDetailForm.controls['amendmentModeAmount'].value,
        2
      )
    );
    this.partBoughtPurchaseAmount(true);
  }

  calculateModAmount() {
    let amnt = Number.parseFloat(
      this.currencyDirectiveFunctions.convertToSimpleValue(
        this.gDetailForm.controls['purchaseAmount'].value
      )
    );
    let newAmnt = 0;

    let oldAmt = Number.parseFloat(
      this.currencyDirectiveFunctions.convertToSimpleValue(this.pbOldAmnt)
    );
    // let amndMode = this.gDetailForm.controls['amendmentMode'].value;
    // newAmnt = oldAmt - amnt;
    if (amnt >= oldAmt) {
      newAmnt = amnt - oldAmt;
      this.gDetailForm.controls['amendmentMode'].setValue(1);
      // } else if (newAmnt < oldAmt){
      //   // newAmnt = oldAmt - amnt;
      //   this.gDetailForm.controls['amendmentMode'].setValue(0);
    } else {
      this.gDetailForm.controls['amendmentMode'].setValue(0);
    }
    if (!this.gIsNew && this.detailLoaded) {
      this.detailLoaded = false;
      newAmnt = this.gDetailDS.amendmentModeAmount;
    }

    let newAmntCv = this.dealCommon.calculateCounterValues(
      newAmnt,
      this.gDetailForm.controls['ccyRate'].value
    );

    newAmnt = this.currencyDirectiveFunctions.localizeAmount(newAmnt, 2);
    newAmntCv = this.currencyDirectiveFunctions.localizeAmount(newAmntCv, 2);
    this.gDetailForm.controls['amendmentModeAmount'].setValue(newAmnt);
    this.gDetailForm.controls['amendmentModeAmountCv'].setValue(newAmntCv);
  }

  showApprovedAndBookedLookup = id => {
    this.store.getState().common.csLookupObject.lookupArgs = {
      leSysSeq: this.leSysSeq,
      dealType: this.dealType = 'PBA'
    };

    this.ShowLookup(id, this.store.getState().common.csLookupObject.lookupArgs);
  };

  modChange() {}

  getAmendmentMode = () => {
    return [
      { id: 0, val: 'Decrease By' },
      { id: 1, val: 'Increase By' }
    ];
  };

  updatePurchaseDate() {
    this.gDetailForm.controls['purchaseDate'].setValue(
      this.datePipe.transform(
        this.gDetailForm.controls['stDate'].value,
        'yyyy-MM-dd'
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
