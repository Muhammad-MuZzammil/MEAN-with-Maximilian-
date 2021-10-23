import {
  Component,
  OnInit,
  OnDestroy,
  ComponentFactoryResolver,
  ViewChild,
  ViewContainerRef,
  ComponentRef,
  ViewChildren,
  QueryList
} from '@angular/core';

import { NgRedux, select } from '@angular-redux/store';

import { Router, ActivatedRoute } from '@angular/router';
import { FormBuilder, Validators } from '@angular/forms';
import { THIS_EXPR } from '@angular/compiler/src/output/output_ast';
import { DatePipe, DecimalPipe } from '@angular/common';

import { DetailComponent } from 'app/modules/common/components/CoreScripts/detail.component';
import { CommonActions } from 'app/appstore/common/common.actions';
import { DialogService } from 'app/modules/common/services/dialog.service';
import { ComponentItem } from 'app/modules/common/components/Host/component-host-item';
import { DataService } from 'app/appstore/data.service';
import { TransactionActions } from 'app/appstore/transaction/transaction.actions';
import { CounterpartyLookupComponent } from 'app/modules/setup/components/counterparty/counterparty-lookup/counterparty-lookup.component';
import { TaskConstant } from 'app/modules/common/enums-constants/task-const.const';
import {
  CurrencyDirectiveFunctions,
  localizeDetailData
} from 'app/modules/common/directives/currency-directive-functions';

import { isError } from 'util';

import { DxDataGridComponent, DxAccordionComponent } from 'devextreme-angular';

import { FacilityAgreementLookupComponent } from 'app/modules/limits/component/agreementLimit/facility-agreement-lookup/facility-agreement-lookup.component';

import notify from 'devextreme/ui/notify';

import { TableEnums } from 'app/modules/common/enums-constants/table-enum.enum';
import { MenuActions } from 'app/appstore/menu/menu.actions';
import { AppLinks } from 'app/modules/common/enums-constants/app-links.const';

import { confirm, custom } from 'devextreme/ui/dialog';
import { DistributionAmendment } from '../distribution-amendment';

import { DealCommonComponent } from '../../common/deal-common.component';
import { DeallockConstant } from '../../common/deal-lock.const';
import { DealTypeConstants } from '../../common/deal-type.const';
import { DealLock } from '../../common/deallock';
import { LimitExcessViolationComponent } from '../../common/limit-excess-violation/limit-excess-violation.component';
import { ViewMoreDetail } from '../../common/view-more-detail/view-more-detail';
import { ViewMoreDetailComponent } from '../../common/view-more-detail/view-more-detail.component';
import { TransactionDetailLookupComponent } from '../../transaction/transaction-detail-lookup/transaction-detail-lookup.component';
import { TransactionDetailComponent } from '../../transaction/transaction-detail/transaction-detail.component';
import { TransactionLookupComponent } from '../../transaction/transaction-lookup/transaction-lookup.component';
import { InsertCommentComponent } from '../../common/comment/insert-comment/insert-comment.component';
import { ViewCommentComponent } from '../../common/comment/view-comment/view-comment.component';
import { OperationCommonEnums } from '../../../../common/enums-constants/operation-common.enums';
import { ReboundRequestPopupComponent } from '../../common/comment/rebound-request-popup/rebound-request-popup.component';
import { ApprovedExceptionsComponent } from '../../common/approved-exceptions/approved-exceptions.component';
import { ParticipationBoughtDetailLookupComponent } from '../../participation-bought/participation-bought-detail-lookup/participation-bought-detail-lookup.component';
import { LacCheckComponent } from 'app/modules/limits/component/limitAvailabilityCheck/lac-check/lac-check.component';
import { AccordianItemComponent } from 'app/modules/common/components/accordian-item/accordian-item.component';
import { DistributionLookupComponent } from '../../distribution/distribution-lookup/distribution-lookup.component';
import { TimeoutError } from 'rxjs';
import { DxiColComponent } from 'devextreme-angular/ui/nested/col-dxi';
import { ActionEnums } from 'app/modules/common/enums-constants/detail-enums.enum';
import { DistributionAmendmentEffectsLookupComponent } from '../distribution-amendment-effects-lookup/distribution-amendment-effects-lookup.component';
import { DealDetailCommon } from '../../common/deal-detail-common';
@Component({
  selector: 'corr-distribtion-amendment-detail',
  templateUrl: './distribtion-amendment-detail.component.html',
  styleUrls: ['./distribtion-amendment-detail.component.scss']
})
export class DistribtionAmendmentDetailComponent
  extends DealDetailCommon<DistributionAmendment>
  implements OnInit, OnDestroy {
  @select(['common', 'limitExceptionWindow']) limitExceptionWindow$;
  @select(['userData', 'userDetailData']) userData$;
  @select(['transaction', 'TransactionDealInfo']) dealInfo$;
  @select(['transaction', 'CpViewMoreData']) cpViewMoreData$;
  @select(['transaction', 'DistributionDetailGrid']) detailGrid$;
  @select(['transaction', 'isBacklookup']) isBacklookup$;
  @select(['common', 'isNewRecord']) isNewRecord$;
  @select(['sysParams', 'sysParamsDetailData']) sysParams$;
  @select(['common', 'csLookupObject', 'lookupResultSet']) lookupResultSet1$;
  @select(['transaction', 'isdealType']) isDealType$;
  @select(['transaction', 'isNewDistRecord']) isNewDistRecord$;
  //@select(['common', 'csDetailData']) detailDS$;
  @select(['common', 'csAutoLookupData']) autoLookupDS$;
  @select(['common', 'errormsg']) $errorMsg;
  @select(['common', 'clearHostReference']) clearHostReference$;
  @select(['transaction', 'distUWGridData']) distUWGridData$;
  /** DealExposureGrid Observable contains Deal Exposure Grid Data */
  @select(['transaction', 'DealExposureGrid']) dealExposureGridData$: any;
  @select(['transaction', 'DistExposureGrid']) distExposureGridData$: any;
  @select(['transaction', 'approvalDetailDataForDist']) approvalDetail$: any;
  @ViewChild(DxDataGridComponent) dataGrid: DxDataGridComponent;
  @select(['common', 'operationlookupclosedaction']) operationlookupclosed$;

  // @ViewChild('dxDataList') dataGrid: DxDataGridComponent;
  @ViewChild(DxAccordionComponent) dataAccordion: DxAccordionComponent;
  @ViewChild('dxUWDataList') dxUWDataList: DxDataGridComponent;
  @ViewChild('amount') dxAmount;
  @ViewChildren(AccordianItemComponent) accordians: QueryList<
    AccordianItemComponent
  >; //accordian variable
  selectindex = '1'; //accordian variable
  isHidden = true; // accordian variable
  isExpand = false; // accordian variable
  isMultiple = false; // accordian variable
  isCollapsible = false; // accordian variable
  boolOffice = false; // accordian variable
  showAccordian = false; // accordian variable
  private localizeDetailData: any;
  private originalExposureDate: Date = new Date(); // to show the system date
  detailLocalizeAmountMap = {};
  private limitExceptionWindowSubscriber: any;
  private msgSubscriber;
  obLookupResultSet: any;
  obDealType: any;
  obDealInfo: any;

  // dealCommon: any;

  parentDistExposureDate: any;
  parentDistMatDate: any;
  parentTransExposureDate: any;
  parentTransMatDate: any;
  parentTransBalAmount: any;
  private errorForBidStDateCheck: any = { isError: false, message: '' };
  private errorForBidMatCheck: any = { isError: false, message: '' };
  private errorForMatCheck: any = { isError: false, message: '' };
  private errorForLessThanMatCheck: any = { isError: false, message: '' };
  private errorForPrntTransMatDateCheck: any = { isError: false, message: '' };
  private errorForPrntTransStDateCheck: any = { isError: false, message: '' };

  private approvalData;
  fromPendingNotification = false;
  windowReference; //
  disableFieldsForBid: boolean;
  private dealExposureGridData: any;
  private distExposureGridData: any;
  id: number;
  DistTypeList: any;
  DistAsList: any;
  riskCoverList: any;
  amendModeList: any;
  name: string;
  list = [];
  private errorSubscriber: any;
  /** this variable is used to hide or show the Deal Exposure Grid */
  hideExposureAccordionBasedOnStatus: boolean = true;
  percentage: string;
  ccyAndAmount: string;
  effectiveAmount: string;
  feeAmount: string;
  skimBpps: string;
  dealSysSeq: number;
  skimAmount: string;
  annualizedFee: string;
  totallinkedAmountLbl: string;
  premiumAmount: string;
  totalInprocessAmount: string;
  multiple: boolean;
  TransTargetControls: any;
  ctrprtyTargetFields: any;
  TransTargetFields: any;
  DistTargetControls: any;
  DistTargetFields: any;
  dealBalanceAmount: number;
  dealTrxAmountCv: number;
  ctrprtyTargetControls: any;
  facilityAgreementTargetControls: any;
  facilityAgreementTargetFields: any;
  counterCcyCode: any;
  toogleCpViewmoreLabel: boolean;
  private viewMoreDetailControls: any;
  private viewMoreDetailFields: any;
  prntPurchaseDte: Date;
  prntOrigExposureDate: Date;
  prntMaturityDate: Date;
  distributionValues: any = {};
  DealType: boolean;
  isDealDist: any;
  j = -1;
  k: number;
  l: number;
  textModeValue = 'ALPHA';
  leSysSeq: number;
  dealType: any;
  isgridDisabled: boolean;
  gridListDS: any;
  oldGridUWListDS: any;
  gridUWListDS: any;
  gridUWListDSClone: any;
  lookupControlsMAp: any = {};
  insertCommentFields: any;
  insertCommentControls: any;
  viewCommentControls: any;
  viewCommentFields: any;
  transDetailControls: any;
  transDetailFields: any;
  distAmendmentEffectsControls: any;
  distAmendmentEffectsFields: any;
  directiveValues: any;
  accordionSelectedItems: any;
  bussinessValidationSubmit: boolean;
  private hideOrShowLookupButton: boolean;
  isRebndWithRsrveDisableRiskCover = false;
  isCreateRecord = true;
  isdlDistReq = false;
  isShowTransactionlookup: boolean;
  isShowDistributionlookup: boolean;
  isBackFromlookup: boolean;
  cpViewMoreDataSource: any;
  uwCurrentSysSeq: any;
  first: boolean = true;
  parentCPSysSeq: number;
  isContingent: boolean = false;
  isInsurer = false;
  isDistType = true;
  currentUserSysSeq: any; // this is for locking mechanism
  isDetailLock: boolean;
  detailLockScreenMessage: string; //lockbyotheruser message
  private step = 1;
  private exposureGridDirectiveValues: any;
  //fields to filter Cp lookup
  is_Insurer = 0;
  is_Gntr = 0;
  is_Participation = 0;

  isShowAccordianItem: boolean = false;
  isShowAccordianItemOnApproved: boolean = false;
  private reboundCommentControls: any;
  private reboundCommentFields: any;

  isUnderWriter = false; // Hide/Show underwriter accordion
  isBidDeal: boolean;
  hideOrShowApprovalDetails: boolean;
  approvalSubscriber: any;
  isDistTypeDisabled: boolean;
  private localizedZero: any;
  hideAndShowFields: boolean;
  isIncreased: boolean = true;

  dealList: any; // in the case of isbid=true
  bidContrRefNo: any;
  distPrntSysSeq: any;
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

* @param {componentFactoryResolver} componentFactoryResolver simple registry that maps Components to generated
* ComponentFactory classes that can be used to create instances of components.

* @param {router} router is an optional service that presents a particular component view
* for a given URL. It is not part of the Angular core. It is in its own library package,
* @angular/router

* @param {activatedRoute} activatedRoute carries the information about a route linked to a component
* loaded into the Angular app template.
Super
* @param {store}
* @param {commonActions}
* @param {activatedRoute}
* @param {transactionAction}
* @param {datePipe}
*/
  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public transactionActions: TransactionActions,
    public route: ActivatedRoute,
    private formBuilder: FormBuilder,
    public dialogService: DialogService,
    public transactionAction: TransactionActions,
    private datePipe: DatePipe,
    private decimalPipe: DecimalPipe,
    public dataService: DataService,
    //public dealCommon: DealCommonComponent,
    public currencyDirectiveFunctions: CurrencyDirectiveFunctions,
    private viewContainerRef: ViewContainerRef,
    public menuActions: MenuActions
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
    this.isNewRecord$.subscribe(data => {
      if (data) {
        this.hideAccordians();
        this.createBubbleBar();
      } else {
        this.showAccordians();
      }
    });
    this.store.dispatch<any>(
      this.transactionAction.setInputData('FromDistForAccordian', true)
    );
    // this.operationlookupclosed$.subscribe(data => {
    //   if (data === true ) {
    //     debugger
    //     this.store.dispatch<any>(this.commonActions.removeLastloadedDetail(data));
    //   }
    // });
    this.dealCommon = new DealCommonComponent();
    this.localizeDetailData = localizeDetailData.bind(this);
    this.gObjName = 'DISTRIBUTION Amendment';
    this.isDetailLock = false;
    this.hideAndShowFields = false;
    this.isDistTypeDisabled = true;
    this.userData$.subscribe(user => {
      this.currentUserSysSeq = user.sysSeq;
    });
    this.isBidDeal = false;
    this.store.dispatch<any>(
      this.commonActions.setInputData('newWindowGuaranterUrl', '')
    );
    // this.store.dispatch<any>(
    //   this.commonActions.setInputData('newWindowSysSeq', '')
    // );
    // this.store.dispatch<any>(
    //   this.commonActions.setInputData('newWindowActionUrl', '')
    // );

    this.obsDetailDS = this.detailDS$.subscribe(dataoriginal => {
      debugger;
      if (dataoriginal) {
        debugger;
        const data = dataoriginal[dataoriginal.length - 1];
        console.log('parent dist ', data);
        if (data && data.sysSeq) {
          if (
            data.trxType !== undefined &&
            (data.trxType === 'PB' ||
              data.trxType === 'T' ||
              data.trxType === 'TA' ||
              data.trxType === 'PBA')
          ) {
            return;
          }

          this.gDetailDS = data;

          this.selectedIndex = 1;
          this.selectindex = '1';
          this.createBubbleBar();
          this.Down(1);

          this.gDetailDS.trxDistSysSeq = data.sysSeq;

          this.dealCommon = new DealCommonComponent();
          this.dealCommon.setCurrencyDirective(this.currencyDirectiveFunctions);
          console.log('Deal Commeon ', this.dealCommon);
          console.log('parent dist ', data);
          this.parentDistExposureDate = data.stDate;
          this.parentDistMatDate = data.matDate;
          // this.store.dispatch<any>(
          //   this.transactionAction.setInputData('FromDist', true)
          // );
          this.store.dispatch<any>(
            this.transactionAction.setInputData('TransactionDataDist', data)
          );
          // this.store.dispatch<any>(this.transactionAction.getDealInfo(data.trxSysSeq?data.trxSysSeq:data.trxPBSysSeq,data.prntDlType))
          // debugger;
          console.log('data.trxSysSeq', data.trxSysSeq);
          debugger;
          this.store.dispatch<any>(
            this.transactionAction.getDealInfo(
              data.prntDlType.includes('T')
                ? '/transaction/distribution'
                : '/partbought/distribution',
              data.trxSysSeq ? data.trxSysSeq : data.trxPbSysSeq
            )
          );

          // this.getApprovalDetails(this.gDetailDS.status);
          if (data.isBidDeal && data.isBidDeal === 1) {
            this.isBidDeal = true;
          }

          // if (this.store.getState().common.inputData.isDealDistribution) {
          //   this.gDetailDS.reqstSysSeq = this.store.getState().common.inputData.dlDistReqstSysSeq;
          //   console.log(this.gDetailDS.reqstSysSeq,this.store.getState().common.inputData.isDealDistribution,"REQUEST");

          // }
          // else{
          //   this.store.dispatch<any>(
          //     this.commonActions.setInputData('dlDistReqstSysSeq','')
          //   );
          // }

          this.store.dispatch<any>(
            this.commonActions.setInputData('versionNo', data.versionNo)
          );
          this.store.dispatch<any>(
            this.commonActions.setInputData('DistSysSeq', data.sysSeq)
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
            this.commonActions.setInputData('dealType', 'D')
          );
          // In case of when distribute from pending Notif Queue Deal
          if (this.fromPendingNotification) {
            this.disableFields();
          }

          // fetch New UnderWriter in case of new Dist.Amend
          if (data.agrmtSysSeq && this.gIsNew) {
            const prntDealType =
              this.gDetailForm.controls['prntDlType'].value === 'T'
                ? DealTypeConstants.T
                : DealTypeConstants.PB;
            let uwParam = {
              stringData: {},
              intData: {
                dealTypeSysSeq:
                  data.prntDlType === 'T'
                    ? DealTypeConstants.T
                    : DealTypeConstants.PB
              },
              longData: {
                //agrSysSeq: this.gDetailForm.controls['agrmtSysSeq'].value,
                //brSysSeq: this.gDetailForm.controls['brSysSeq'].value,
                agrSysSeq: data.agrmtSysSeq,
                brSysSeq: data.brSysSeq,
                dealSysSeq:
                  data.prntDlType === 'T' ? data.trxSysSeq : data.trxPbSysSeq
              }
            };

            this.store.dispatch<any>(
              this.transactionAction.getDistUWGrid(
                '/uwprtcpnt/exuwgrid',
                uwParam
              )
            );
          }

          // this.gridUWListDS (new UWriter Fetch based on Agreement)
          // data.uwPrtcpnt (contains UWriter when fetching Distribution in case of new)
          this.oldGridUWListDS = data.uwPrtcpnt;
          this.gridUWListDS = data.uwPrtcpnt;
          this.gridUWListDSClone = data.uwPrtcpnt;

          if (data.uwPrtcpnt && data.uwPrtcpnt.length > 0) {
            this.uwCurrentSysSeq = data.uwPrtcpnt[0].uwCpSysSeq;
          }

          // Distribution Exposure Grid
          if (this.gDetailDS.sysSeq) {
            // console.log('distcall');
            if (this.gDetailDS.distType !== 4) {
              this.uwCurrentSysSeq = -1;
              this.step = 1;
            } else {
              this.step = 0;
              this.defaultRadioCheck(0);
            }
            debugger;
            this.store.dispatch<any>(
              this.transactionAction.getDistributionExposureGrid(
                OperationCommonEnums.DISTRIBUTION_AMD,
                data.sysSeq,
                this.uwCurrentSysSeq // selected UWriter cpSysSeq send in case of Contingent. other wise send -1 based on Asad's requirement
              )
            );
          }
          // console.log(this.gDetailDS.sysSeq, 'distsys');
          //commentRemoved(this.gDetailDS, 'gDetail');
          if (data && data.trxSysSeq != undefined) {
            this.store.dispatch<any>(
              this.transactionAction.getDistDetailGrid(
                OperationCommonEnums.DISTRIBUTION_AMD,
                data.trxSysSeq
              )
            );
            // this.dataGrid.instance.refresh();
          }
        }
        this.hideApprovedAccordian();
      }
    });

    this.dealExposureGridData$.subscribe(data => {
      if (data.length != undefined || data.length != 0)
        this.dealExposureGridData = data;
      console.log(this.dealExposureGridData, 'Deal Data');
    });

    this.distExposureGridData$.subscribe(data => {
      this.distExposureGridData = data;
    });
  }

  getSelectActions(status) {
    const newAction = super.getSelectActions(status);
    let fldrCode = this.store.getState().menu.currentfFldrCod;
    if (newAction.length > 2) {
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

      let newActionlist = this.getActionListBasedOnFolderCode(
        newAction,
        fldrCode
      );

      return newActionlist;
    }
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
  ngOnInit() {
    // this.dealCommon = new DealCommonComponent();
    this.localizedZero = this.currencyDirectiveFunctions.localizeAmount(0, 2);
    this.store.dispatch(
      this.commonActions.setInputData('UWsysseqForLAC', '/' + '-1')
    );

    /** This array consist of Exposure Grid Amount Fields */
    this.exposureGridDirectiveValues = ['exposureAmount', 'exposureAmountCv'];
    this.accordionSelectedItems = false;
    this.directiveValues = ['amount', 'amountCv', 'uwAmount', 'uwAmountCv'];
    this.k = 0;
    this.l = 0;
    this.toogleCpViewmoreLabel = false;
    this.isgridDisabled = false;

    this.DistTypeList = this.getDistTypeList();
    this.DistAsList = this.getDistAsList();
    this.riskCoverList = this.getRiskCoverList();
    this.amendModeList = this.getAmendModeList();
    // this.dealList = this.getDealList();
    this.selectedIndex = 1;
    this.sysParams$.subscribe(paramdata => {
      this.counterCcyCode = paramdata.sbcCode;
    });
    // Clear reference of Lookup Fix ref Bug #749
    this.clearHostReference$.subscribe(isRefClear => {
      if (isRefClear) {
        const viewContainerRef = this.lookupHost.viewContainerRef;
        viewContainerRef.clear();
      }
    });

    this.multiple = false;
    this.gDetailDS = new Object() as DistributionAmendment;
    this.approvalData = new Object() as ApprovalDetailDto;
    this.initializeDataSet();
    this.getDetail();
    // this.moveToGridOnActionPrfrm();
    // //commentRemoved(
    //   '>>>Transaction data:',
    //   this.store.getState().common.inputData.TransactionData
    // );

    // if (this.store.getState().common.inputData.isDealDistribution) {
    //   this.gDetailDS.reqstSysSeq = this.store.getState().common.inputData.dlDistReqstSysSeq;
    //   console.log(this.gDetailDS.reqstSysSeq,this.store.getState().common.inputData.isDealDistribution,"REQUEST");

    // }
    // else{
    //   this.store.dispatch<any>(
    //     this.commonActions.setInputData('dlDistReqstSysSeq','')
    //   );
    // }

    if (this.store.getState().common.inputData.isDealDistribution) {
      console.log('FOLDER KEY ', this.store.getState().menu.currentFldrKey);
      this.store.dispatch<any>(
        this.commonActions.setInputData('actionUrl', '/distribution')
      );
      this.store.dispatch(this.menuActions.setMenuUrl('/distribution'));
      this.store.dispatch(this.menuActions.setMenuModule('/operations'));

      this.store.dispatch<any>(
        this.menuActions.setCurrentFldrKey('operationsEnterNewDistribution')
      );
      this.store.dispatch<any>(
        this.commonActions.setInputData('sysSeq', this.gDetailDS.sysSeq)
      );
      let prntdealSysSeq = this.store.getState().common.inputData.DealData
        .sysSeq;
      let prntDealType = this.store.getState().common.inputData.DealData
        .trxType;
      let prevfolderCode = this.store.getState().menu.currentfFldrCod;

      // 200 for Pending Notification and 150 for pending distribution
      if (prevfolderCode === 200) {
        this.fromPendingNotification = true;

        this.store.dispatch<any>(
          this.commonActions.setInputData(
            'sysSeq',
            this.store.getState().common.inputData.distSysSeq
          )
        );
        this.getDetail();
        this.initializeDataSet();
      }
    } else {
      this.store.dispatch(
        this.commonActions.setInputData('isDealDistribution', false)
      );
      this.lookupResultSetData();
    }
    this.userData$.subscribe(data => {
      this.leSysSeq = data.leSysSeq;
      // console.log(data.leSysSeq,data,"LE SYSSEQ");
      this.gDetailForm.controls['leSysSeq'].setValue(data.leSysSeq);
    });
    /**By default distribution is insurance
     * in this case this set by default  */
    this.insuranceTextToggle();
    this.bussinessValidationSubmit = false;

    this.TransTargetControls = 'gernalSysSeq';
    this.TransTargetFields = 'sysSeq';

    this.DistTargetControls = 'gernalSysSeq,trxSysSeq';
    this.DistTargetFields = 'sysSeq,trxSysSeq';

    this.ctrprtyTargetControls = 'cpSysSeq,cpName';
    this.ctrprtyTargetFields = 'sysSeq,cbname';
    this.lookupControlsMAp['ctrprtyLookup'] = [
      this.ctrprtyTargetControls,
      this.ctrprtyTargetFields
    ];

    this.facilityAgreementTargetControls =
      'agrmtSysSeq,agreementCode,agreementName,distPcnt,bankSharePcnt,invstrShare';
    this.facilityAgreementTargetFields =
      'sysSeq,agreementCode,agreementName,invstrShare,bankSharePcnt,invstrShare';
    this.lookupControlsMAp['facilityAgreementLookup'] = [
      this.facilityAgreementTargetControls,
      this.facilityAgreementTargetFields
    ];

    this.viewMoreDetailControls = '';
    this.viewMoreDetailFields = '';

    this.lookupComponents = [
      new ComponentItem('TransactionLookup', TransactionLookupComponent, {
        lookupUrl: '/transaction',
        targetControls: this.TransTargetControls,
        targetFields: this.TransTargetFields
      }),
      new ComponentItem('DistributionLookup', DistributionLookupComponent, {
        lookupUrl: '/distribution',
        additionalUrl: ActionEnums.LOOKUPVALIDATIONCHECKS,
        targetControls: this.DistTargetControls,
        targetFields: this.DistTargetFields
      }),
      new ComponentItem('ctrprtyLookup', CounterpartyLookupComponent, {
        additionalUrl: '/lookupForDist',
        lookupUrl: '/counterparty',
        targetControls: this.ctrprtyTargetControls,
        targetFields: this.ctrprtyTargetFields
      }),
      new ComponentItem(
        'facilityAgreementLookup',
        FacilityAgreementLookupComponent,
        {
          lookupUrl: '/agreementlimit',
          targetControls: this.facilityAgreementTargetControls,
          targetFields: this.facilityAgreementTargetFields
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
      new ComponentItem('TransDetailLookup', TransactionDetailLookupComponent, {
        lookupUrl: '/transaction',
        targetControls: this.transDetailControls,
        targetFields: this.transDetailFields
      }),
      new ComponentItem('lacLookup', LacCheckComponent, {
        lookupUrl: '',
        targetControls: '',
        targetFields: ''
      }),

      new ComponentItem(
        'distAmendmentEffects',
        DistributionAmendmentEffectsLookupComponent,
        {
          lookupUrl: '',
          targetControls: this.distAmendmentEffectsControls,
          targetFields: this.distAmendmentEffectsFields
        }
      ),
      new ComponentItem('parentDetailLac', LacCheckComponent, {
        lookupUrl: '',
        targetControls: '',
        targetFields: ''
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
      new ComponentItem('pbLookup', ParticipationBoughtDetailLookupComponent, {
        lookupUrl: '/partbought',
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

    this.obDealInfo = this.dealInfo$.subscribe(dealData => {
      // ////commentRemoved
      if (dealData) {
        debugger;
        //   this.dealBalanceAmount = dealData.maxTrxAmount;
        this.gDetailForm.controls['ccySysSeq'].setValue(dealData.ccySysSeq);
        this.gDetailForm.controls['enteredBySysSeq'].setValue(
          dealData.siteSysSeq
        );

        console.log('transaction data ', dealData);

        this.parentTransExposureDate = dealData.stDate;
        this.parentTransMatDate = dealData.matDate;
        this.parentTransBalAmount = dealData.balAmountCv;

        // this.setInputData('prntTrxSysSeq', dealData.sysSeq);
        // this.store.dispatch(
        //   this.commonActions.setInputData('prntTrxSysSeq', dealData.sysSeq)
        // );

        if (dealData.trxType == 'TA') {
          this.gDetailForm.controls['trxAmdSysSeq'].setValue(dealData.sysSeq);
          this.store.dispatch(
            this.commonActions.setInputData('prntTrxSysSeq', dealData.sysSeq)
          ); //For amendment
        } else if (dealData.trxType == 'T') {
          this.store.dispatch(
            this.commonActions.setInputData('prntTrxSysSeq', dealData.sysSeq)
          );
        }

        // this.gDetailForm.controls['maxTrxAmount'].setValue(

        // );
        if (dealData.origStDate) {
          this.prntOrigExposureDate = dealData.origStDate;
        }
        if (dealData.purchaseDate) {
          this.prntPurchaseDte = dealData.purchaseDate;
        }
        if (dealData.isBidDeal == 1) {
          this.isBidDeal = true;
        } else {
          this.isBidDeal = false;
        }
        /**
         *   DealType == PB => this.dealTrxAmountCv = dealData.partBoughtamountCv
         *    ELSE this.dealTrxAmountCv = dealData.maxTrxAmountCv;
         */

        if (dealData.trxType === 'PB') {
          this.dealTrxAmountCv = this.currencyDirectiveFunctions.localizeAmount(
            dealData.partBoughtamountCv,
            2
          );
          this.dealBalanceAmount = this.currencyDirectiveFunctions.localizeAmount(
            dealData.partBoughtamount,
            2
          );
        } else {
          this.dealTrxAmountCv = this.currencyDirectiveFunctions.localizeAmount(
            dealData.maxTrxAmountCv,
            2
          );
          this.dealBalanceAmount = this.currencyDirectiveFunctions.localizeAmount(
            dealData.maxTrxAmount,
            2
          );
        }
        this.dealSysSeq = dealData.sysSeq;
      }
    });

    this.detailGrid$.subscribe(detailGrid => {
      this.gridListDS = detailGrid;
      //   ////commentRemoved
    });
    // replace Old UnderWriter(already exist with Distribution) with new Fetch from Agreement setup
    this.distUWGridData$.subscribe(
      (uwData => {
        if (uwData !== '' && uwData !== undefined) {
          for (let i = 0; i < uwData.corrdata.length; i++) {
            for (let j = 0; j < this.oldGridUWListDS.length; j++) {
              if (
                uwData.corrdata[i].uwCpSysSeq ===
                this.oldGridUWListDS[j].uwCpSysSeq
              ) {
                uwData.corrdata[i] = this.oldGridUWListDS[j];
              }
            }
          }

          this.gridUWListDS = uwData.corrdata;
          this.gridUWListDSClone = uwData.corrdata;

          if (uwData.corrdata && uwData.corrdata.length > 0) {
            this.uwCurrentSysSeq = uwData.corrdata[0].uwCpSysSeq;
          }
        }
      }).bind(this)
    );
    this.isCreateRecord = true;
    this.isShowDistributionlookup = true;
    this.isNewRecord$.subscribe(newRecord => {
      if (newRecord) {
        this.isDistTypeDisabled = false;
        this.disableFieldsForBid = true;
        this.hideOrShowLookupButton = true;
        if (!this.store.getState().common.inputData.isDealDistribution) {
          this.isShowDistributionlookup = true;
          this.ShowDistributionLookup('DistributionLookup');
        }
        this.gDetailForm.controls['isFunded'].setValue(0);
        this.isInsurer = true;
        this.isgridDisabled = true;
      }
    });
    this.isBacklookup$.subscribe(isback => {
      // //commentRemoved("In Subscribe:",isback)
      this.isBackFromlookup = isback;
      if (isback) {
        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        this.showGrid();
        this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        this.store.dispatch<any>(this.transactionAction.isBackLookup(false));
        this.store.dispatch<any>(this.commonActions.isNewRecord(false));
      }
    });

    this.dealCommon.ErrorForMaturityDateCheckByCurrentBusinessDate.isError = false;
    this.dealCommon.ErrorForMaturityDateCheckByCurrentBusinessDate.message = '';
  }
  /**
   * This function is to initialize gDetailForm with controls and their default values
   */
  initializeDataSet = () => {
    if (this.gDetailDS.sysSeq || this.disableFieldsForBid) {
      this.setMap();
      this.gDetailDS = this.localizeDetailData(
        this.gDetailDS,
        this.detailLocalizeAmountMap
      );
    }

    this.gDetailForm = this.formBuilder.group({
      sysSeq: [this.gDetailDS.sysSeq],
      trxSysSeq: [this.gDetailDS.trxSysSeq || ''],
      statusDescr: [this.gDetailDS.statusDescr || ''],
      cpName: [this.gDetailDS.cpName || ''],
      cbname: [this.gDetailDS.cbname || ''],
      coverType: [this.gDetailDS.coverType, Validators.required],
      distPcnt: [this.gDetailDS.distPcnt || '', Validators.required],
      origStDate: [
        (this.gDetailDS.origStDate = this.datePipe.transform(
          this.gDetailDS.origStDate,
          'yyyy-MM-dd'
        ))
      ],
      stDate: [
        (this.gDetailDS.stDate = this.datePipe.transform(
          this.gDetailDS.stDate,
          'yyyy-MM-dd'
        ))
      ],
      matDate: [
        (this.gDetailDS.matDate = this.datePipe.transform(
          this.gDetailDS.matDate,
          'yyyy-MM-dd'
        ))
      ],
      exMatDate: [
        (this.gDetailDS.exMatDate = this.datePipe.transform(
          this.gDetailDS.exMatDate,
          'yyyy-MM-dd'
        ))
      ],
      settleDate: [
        (this.gDetailDS.settleDate = this.datePipe.transform(
          this.gDetailDS.settleDate,
          'yyyy-MM-dd'
        ))
      ],
      valueDt: [
        (this.gDetailDS.valueDt = this.datePipe.transform(
          this.gDetailDS.valueDt,
          'yyyy-MM-dd'
        ))
      ],
      expSettleDate: [
        (this.gDetailDS.expSettleDate = this.datePipe.transform(
          this.gDetailDS.expSettleDate,
          'yyyy-MM-dd'
        ))
      ],
      settledOnDate: [
        (this.gDetailDS.settledOnDate = this.datePipe.transform(
          this.gDetailDS.settledOnDate,
          'yyyy-MM-dd'
        ))
      ],
      valOfAppDt: [
        (this.gDetailDS.valOfAppDt = this.datePipe.transform(
          this.gDetailDS.valOfAppDt,
          'yyyy-MM-dd'
        ))
      ],
      resrvLmtUpTo: [
        (this.gDetailDS.resrvLmtUpTo = this.datePipe.transform(
          this.gDetailDS.resrvLmtUpTo,
          'yyyy-MM-dd'
        ))
      ],
      distType: [this.gDetailDS.distType || 0, Validators.required],
      distRefNo: [this.gDetailDS.distRefNo || ''],
      distAmendRefNo: [
        this.gDetailDS.distAmendRefNo || this.gDetailDS.distRefNo || '',
        [Validators.required, Validators.maxLength(20)]
      ],
      isReserveReq: [this.gDetailDS.isReserveReq || 0],
      matGraceDays: [this.gDetailDS.matGraceDays || 0],
      isFunded: [this.gDetailDS.isFunded || 1],
      ccyCode: [this.gDetailDS.ccyCode || ''],
      ccyRate: [this.gDetailDS.ccyRate || ''],
      amount: [this.gDetailDS.amount || 0],
      amountCv: [this.gDetailDS.amountCv],
      balAmount: [this.gDetailDS.balAmount || this.localizedZero],
      balAmountCv: [this.gDetailDS.balAmountCv || this.localizedZero],
      prntDlType: [this.gDetailDS.prntDlType || 'T'],
      branchSysSeq: [this.gDetailDS.branchSysSeq || ''],
      dealCpSysSeq: [this.gDetailDS.dealCpSysSeq],
      cpCbtierSysSeq: [this.gDetailDS.cpCbtierSysSeq || ''],
      cpCustGrpSysSeq: [this.gDetailDS.cpCustGrpSysSeq || ''],
      cpIsLclRisk: [this.gDetailDS.cpIsLclRisk || 0],
      cuSysSeq: [this.gDetailDS.cuSysSeq],
      custCbtierSysSeq: [this.gDetailDS.custCbtierSysSeq],
      custCustGrpSysSeq: [this.gDetailDS.custCustGrpSysSeq],
      custIsLclRisk: [this.gDetailDS.custIsLclRisk || 0],
      custSysSeq: [this.gDetailDS.custSysSeq],
      dcrCbtierSysSeq: [this.gDetailDS.dcrCbtierSysSeq],
      dcrCustGrpSysSeq: [this.gDetailDS.dcrCustGrpSysSeq],
      dcrIsLclRisk: [this.gDetailDS.dcrIsLclRisk || 0],
      dcrSysSeq: [this.gDetailDS.dcrSysSeq],
      icr2CbtierSysSeq: [this.gDetailDS.icr2CbtierSysSeq],
      icr2CustGrpSysSeq: [this.gDetailDS.icr2CustGrpSysSeq],
      icr2SysSeq: [this.gDetailDS.icr2SysSeq],
      icrCbtierSysSeq: [this.gDetailDS.icrCbtierSysSeq],
      icrCustGrpSysSeq: [this.gDetailDS.icrCustGrpSysSeq],
      icrIsLclRisk: [this.gDetailDS.icrIsLclRisk || 0],
      icrSysSeq: [this.gDetailDS.icrSysSeq],
      leSysSeq: [this.gDetailDS.leSysSeq],
      pcpCbtierSysSeq: [this.gDetailDS.pcpCbtierSysSeq],
      pcpSysSeq: [this.gDetailDS.pcpSysSeq],
      enteredBySysSeq: [this.gDetailDS.enteredBySysSeq], //siteSysSeq
      ccySysSeq: [this.gDetailDS.ccySysSeq],
      cpSysSeq: [this.gDetailDS.cpSysSeq],
      isInterfaceDeal: [this.gDetailDS.isInterfaceDeal],
      bidDetchAmountCv: [this.gDetailDS.bidDetchAmountCv],
      bidDetchAmount: [this.gDetailDS.bidDetchAmount],
      bidTrxDistSysSeq: [this.gDetailDS.bidTrxDistSysSeq],
      isDetached: [this.gDetailDS.isDetached || 0],
      isBidDeal: [this.gDetailDS.isBidDeal || 0],
      trxAmdSysSeq: [this.gDetailDS.trxAmdSysSeq],
      brSysSeq: [this.gDetailDS.brSysSeq],
      cpBranchName: [this.gDetailDS.cpBranchName],
      regnSysSeq: [this.gDetailDS.regnSysSeq],
      isCntrGuarDeal: [this.gDetailDS.isCntrGuarDeal || 0],
      extTnrDays: [this.gDetailDS.extTnrDays || 0],
      // agrmtSysSeq: [this.gDetailDS.agrmtSysSeq],
      facltySysSeq: [this.gDetailDS.facltySysSeq],
      // uwSysSeq: [this.gDetailDS.uwSysSeq],
      isSettle: [this.gDetailDS.isSettle || 0],
      tnrDays: [this.gDetailDS.tnrDays],
      reqstSysSeq: [this.gDetailDS.reqstSysSeq],
      isEffctAppl: [this.gDetailDS.isEffctAppl || 0],
      prevBalAmount: [this.gDetailDS.prevBalAmount || this.localizedZero],
      prevBalAmountCv: [this.gDetailDS.prevBalAmountCv || this.localizedZero],
      isResrvLmt: [this.gDetailDS.isResrvLmt || 0],
      comments: [this.gDetailDS.comments || ''],
      pcpIsLclRisk: [this.gDetailDS.pcpIsLclRisk],
      icr2IsLclRisk: [this.gDetailDS.icr2IsLclRisk || 0],
      pcpCustGrpSysSeq: [this.gDetailDS.pcpCustGrpSysSeq],
      secStatusDescr: [this.gDetailDS.secStatusDescr],
      secStatus: [this.gDetailDS.secStatus],
      firstApprUserSysSeq: [this.gDetailDS.firstApprUserSysSeq],

      secndApprUserSysSeq: [this.gDetailDS.secndApprUserSysSeq],

      isApprStp: [this.gDetailDS.isApprStp],
      stpRuleSysSeq: [this.gDetailDS.stpRuleSysSeq],
      isRefrReq: [this.gDetailDS.isRefrReq || 0],
      moveToHistDate: [this.gDetailDS.moveToHistDate],
      trxPbSysSeq: [this.gDetailDS.trxPbSysSeq],
      trxPbAmdSysSeq: [this.gDetailDS.trxPbSysSeq],
      versionNo: [this.gDetailDS.versionNo],
      gernalSysSeq: [this.gDetailDS.gernalSysSeq],
      maxTrxAmount: [this.gDetailDS.maxTrxAmount || this.dealBalanceAmount],
      maxTrxAmountCv: [this.gDetailDS.maxTrxAmountCv || this.dealTrxAmountCv],
      status: [this.gDetailDS.status],
      //Insurance premium amount
      insPremAmt: [this.gDetailDS.insPremAmt || this.localizedZero],
      //Insurance premium amount Counter Value
      insPremAmtCntrval: [
        this.gDetailDS.insPremAmtCntrval || this.localizedZero
      ],
      //Annualize insurance premium bppa
      anulizeInsPremBppa: [
        this.gDetailDS.anulizeInsPremBppa || this.localizedZero
      ],
      //Insurance skim bppa
      insSkimBppa: [this.gDetailDS.insSkimBppa || this.localizedZero],
      //Asset annualize fee bpppa
      asstAnulizeFeeBppa: [
        this.gDetailDS.asstAnulizeFeeBppa || this.localizedZero
      ],
      //Insurance skim amount
      insSkimAmt: [this.gDetailDS.insSkimAmt || this.localizedZero],
      //Insurance skim amount counter value
      insSkimAmtCntrval: [
        this.gDetailDS.insSkimAmtCntrval || this.localizedZero
      ],
      amdModeAmount: [this.gDetailDS.amdModeAmount || this.localizedZero],
      amdModeAmountCv: [this.gDetailDS.amdModeAmountCv || this.localizedZero],
      lstActnStatus: [this.gDetailDS.lstActnStatus || ''],
      trxDistSysSeq: [this.gDetailDS.trxDistSysSeq || ''],
      amdMode: [this.gDetailDS.amdMode || 1],

      isMerged: [this.gDetailDS.isMerged || ''],
      // prntDlStDate: [
      //   (this.gDetailDS.prntDlStDate = this.datePipe.transform(
      //     this.gDetailDS.prntDlStDate,
      //     'yyyy-MM-dd'
      //   ))

      // ],
      prntDlStDate: [
        (this.gDetailDS.prntDlStDate =
          this.datePipe.transform('', 'yyyy-MM-dd') ||
          this.datePipe.transform(this.gDetailDS.prntDlStDate, 'yyyy-MM-dd') ||
          this.datePipe.transform(
            this.originalExposureDate.getFullYear() +
              '-' +
              (this.originalExposureDate.getMonth() + 1) +
              '-' +
              this.originalExposureDate.getDate(),
            'yyyy-MM-dd'
          )),
        Validators.required
      ],
      isSettleWithPrnt: [this.gDetailDS.isSettleWithPrnt || ''],

      custCode: [this.gDetailDS.custCode || ''],
      custName: [this.gDetailDS.custName || ''],
      pcpCode: [this.gDetailDS.pcpCode || ''],
      pcpName: [this.gDetailDS.pcpName || ''],
      icrCode: [this.gDetailDS.icrCode || ''],
      icrName: [this.gDetailDS.icrName || ''],
      icr2Code: [this.gDetailDS.icr2Code || ''],
      icr2Name: [this.gDetailDS.icr2Name || ''],
      regnCode: [this.gDetailDS.regnCode || ''],
      leCode: [this.gDetailDS.leCode || ''],
      regnName: [this.gDetailDS.regnName || ''],
      cpCustGrpName: [this.gDetailDS.cpCustGrpName || ''],
      custCustGrpName: [this.gDetailDS.custCustGrpName || ''],
      pcpCustGrpName: [this.gDetailDS.pcpCustGrpName || ''],
      dcrCustGrpName: [this.gDetailDS.dcrCustGrpName || ''],
      icrCustGrpName: [this.gDetailDS.icrCustGrpName || ''],
      icr2CustGrpName: [this.gDetailDS.icr2CustGrpName || ''],
      cpCbtierCode: [this.gDetailDS.cpCbtierCode || ''],
      cpCbtierName: [this.gDetailDS.cpCbtierName || ''],
      custCbtierCode: [this.gDetailDS.custCbtierCode || ''],
      custCbtierName: [this.gDetailDS.custCbtierName || ''],
      pcpCbtierCode: [this.gDetailDS.pcpCbtierCode || ''],
      pcpCbtierName: [this.gDetailDS.pcpCbtierName || ''],
      dcrCbtierCode: [this.gDetailDS.dcrCbtierCode || ''],
      dcrCbtierName: [this.gDetailDS.dcrCbtierName || ''],
      icrCbtierCode: [this.gDetailDS.icrCbtierCode || ''],
      icrCbtierName: [this.gDetailDS.icrCbtierName || ''],
      icr2CbtierCode: [this.gDetailDS.icr2CbtierCode || ''],
      icr2CbtierName: [this.gDetailDS.icr2CbtierName || ''],
      firstApprUserName: [this.gDetailDS.firstApprUserName || ''],
      secndApprUserName: [this.gDetailDS.secndApprUserName || ''],
      cpCode: [this.gDetailDS.cpCode || ''],
      cuCode: [this.gDetailDS.cuCode || ''],
      cuName: [this.gDetailDS.cuName || ''],
      dcrCode: [this.gDetailDS.dcrCode || ''],
      dcrName: [this.gDetailDS.dcrName || ''],
      ccyName: [this.gDetailDS.ccyName || ''],
      leName: [this.gDetailDS.leName || ''],
      agrmtSysSeq: [this.gDetailDS.agrmtSysSeq || ''],
      agreementCode: [this.gDetailDS.agreementCode || ''],
      agreementName: [this.gDetailDS.agreementName || ''],
      uwPrtcpnt: [this.gDetailDS.uwPrtcpnt || ''],
      bidInprocessAmount: [
        this.gDetailDS.bidInprocessAmount || this.localizedZero
      ],
      bidInprocessAmountCv: [
        this.gDetailDS.bidInprocessAmountCv || this.localizedZero
      ],
      totallinkedAmount: [
        this.gDetailDS.totallinkedAmount || this.localizedZero
      ],
      totallinkedAmountCv: [
        this.gDetailDS.totallinkedAmountCv || this.localizedZero
      ],
      //payment Fields
      postedPaymentAmount: [
        this.gDetailDS.postedPaymentAmount || this.localizedZero
      ],
      postedPaymentAmountCv: [
        this.gDetailDS.postedPaymentAmountCv || this.localizedZero
      ],
      inProcessPaymentCount: [this.gDetailDS.inProcessPaymentCount || 0],

      // Reservation Required(checkbox)
      isReservationReq: [this.gDetailDS.isReservationReq || 0],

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

      secndApprDate: this.datePipe.transform(
        this.approvalData.secndApprDate,
        'yyyy-MM-dd'
      ),

      secndApprTime: this.datePipe.transform(
        this.approvalData.secndApprDate,
        'hh:mm:ss'
      ),

      secndApprUsername: [this.approvalData.secndApprUsername]
    });
    // if (
    //   this.gDetailDS.isExplicitLock != undefined &&
    //   this.gDetailDS.isExplicitLock === 1
    // ) {
    //   this.gActionDS = this.getSelectActions(140);
    //   this.gDetailForm.controls['secStatusDescr'].setValue('Locked');
    // }
    // debugger
    this.enableOrDisableFormBasedOnStatus();
    // this.toggleConditionBasedonDistType();
    //   this.enableOrDisableFormBasedOnStatus();
    // this.hideOrShowExposureAccordion();
    this.distTypeSelection();
    this.getDistributionExposureGrid();

    // this.calculateAmount();
  };

  setMap() {
    this.detailLocalizeAmountMap = {
      amount: 2,
      amountCv: 2,
      maxTrxAmount: 2,
      maxTrxAmountCv: 2,
      amdModeAmount: 2,
      balAmount: 2,
      balAmountCv: 2,
      tolAmount: 2,
      tolAmountCv: 2,
      feeAmt: 2,
      feeAmtCntrval: 2,
      anulizeFeeBpa: 2,
      anulizeFee: 2,
      insPremAmt: 2,
      insPremAmtCntrval: 2,
      anulizeInsPremBppa: 2,
      insSkimBppa: 2,
      asstAnulizeFeeBppa: 2,
      insSkimAmt: 2,
      insSkimAmtCntrv: 2,
      insSkimAmtCntrval: 2,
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

  CheckedRadio = e => {
    this.uwCurrentSysSeq = e.data.uwCpSysSeq;
    this.store.dispatch(
      this.commonActions.setInputData(
        'UWsysseqForLAC',
        '/' + this.uwCurrentSysSeq
      )
    );
    if (!this.gIsNew) {
      debugger;
      this.store.dispatch<any>(
        this.transactionAction.getDistributionExposureGrid(
          OperationCommonEnums.DISTRIBUTION_AMD,
          this.gDetailDS.sysSeq,
          this.uwCurrentSysSeq // selected UWriter cpSysSeq send in case of Contingent. other wise send -1 based on Asad's requirement
        )
      );
    }
  };
  displayViewMoreInfo = (lookupId, e) => {
    const uwId = e.data.uwCpSysSeq;
    this.store.dispatch(
      this.commonActions.setInputData(
        'dealType',
        this.gDetailForm.controls['prntDlType'].value
      )
    );

    this.store.dispatch<any>(
      this.transactionAction.setCpAndBranchId(
        this.gDetailForm.controls['brSysSeq'].value,
        e.data.uwCpSysSeq
      )
    );

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(lookupId);
  };
  /**
   * This function toogle the value of fields on distributon type selection
   * @param e
   */
  distTypeSelection() {
    this.step = 1;
    this.isContingent = false;
    let msDisType = this.gDetailForm.controls['distType'].value;
    switch (msDisType) {
      case 0:
        this.insuranceTextToggle();
        break;

      case 1:
        this.name = this.corrLocalize('participant');
        this.percentage = this.corrLocalize('percentageParticipated');
        this.ccyAndAmount = this.corrLocalize('participationCcyAmount');
        this.effectiveAmount = this.corrLocalize(
          'effectiveParticipationAmount'
        );
        this.feeAmount = this.corrLocalize('participationFeeAmount');
        this.skimAmount = this.corrLocalize('participationSkimAmount');
        this.skimBpps = this.corrLocalize('participationSkimBpps');
        this.annualizedFee = this.corrLocalize(
          'annualizedParticipationFeeBpps'
        );
        this.totalInprocessAmount = this.corrLocalize(
          'totalInParticipationAmount'
        );
        this.totallinkedAmountLbl = this.corrLocalize(
          'totalLinkedParticipationAmount'
        );
        this.gDetailForm.controls['isFunded'].setValue(0);
        this.is_Insurer = 0;
        this.is_Participation = 1;
        this.is_Gntr = 0;
        this.isInsurer = false;
        this.isUnderWriter = false;

        break;

      case 2:
        this.name = this.corrLocalize('guarantor');
        this.percentage = this.corrLocalize('percentageGuaranteed');
        this.ccyAndAmount = this.corrLocalize('guaranteeCcyAmount');
        this.effectiveAmount = this.corrLocalize('effectiveGuaranteeAmount');
        this.feeAmount = this.corrLocalize('guaranteeFeeAmount');
        this.skimAmount = this.corrLocalize('guaranteeSkimAmount');
        this.skimBpps = this.corrLocalize('guaranteeSkimBppa');
        this.annualizedFee = this.corrLocalize('annualizedGuaranteeFeeBppa');
        this.totalInprocessAmount = this.corrLocalize('totalInGuaranteeAmount');
        this.totallinkedAmountLbl = this.corrLocalize(
          'totalLinkedGuaranteeAmount'
        );

        this.gDetailForm.controls['isFunded'].setValue(0);
        this.is_Insurer = 0;
        this.is_Participation = 0;
        this.is_Gntr = 1;
        this.isInsurer = false;
        this.isUnderWriter = false;
        break;

      case 3:
        this.name = this.corrLocalize('cpName');
        this.percentage = this.corrLocalize('percentageDistribution');
        this.ccyAndAmount = this.corrLocalize('distributionCcyAmount');
        this.effectiveAmount = this.corrLocalize('effectiveDistributionAmount');
        this.feeAmount = this.corrLocalize('distributionFeeAmount');
        this.skimAmount = this.corrLocalize('distributionSkimAmount');
        this.skimBpps = this.corrLocalize('distributionSkimBppa');
        this.annualizedFee = this.corrLocalize('annualizedDistributionFeeBppa');
        this.totalInprocessAmount = this.corrLocalize(
          'totalInDistributionAmount'
        );
        this.totallinkedAmountLbl = this.corrLocalize(
          'totalLinkedDistributionAmount'
        );
        this.gDetailForm.controls['isFunded'].setValue(0);
        this.is_Insurer = 0;
        this.is_Participation = 0;
        this.is_Gntr = 0;
        this.isInsurer = false;
        this.isUnderWriter = false;
        break;

      case 4:
        this.step = 0;
        this.gDetailForm.controls['isFunded'].setValue(0);
        this.isInsurer = true;
        this.isContingent = true;
        this.isUnderWriter = true;

        this.percentage = this.corrLocalize('amndPercentageInsured');
        this.ccyAndAmount = this.corrLocalize('insuranceCcyAmount');
        this.effectiveAmount = this.corrLocalize('effectiveInsuranceAmount');
        this.feeAmount = this.corrLocalize('insurancePremiumAmount');
        this.skimAmount = this.corrLocalize('insuranceSkimAmount');
        this.skimBpps = this.corrLocalize('insuranceSkimBppa');
        this.annualizedFee = this.corrLocalize(
          'annualizedInsurancePremiumBppa'
        );
        // Show and Hide issue opening other accordion
        // Uncommented due to Bug#1784 Reported by QA
        this.dataAccordion.instance.expandItem(3);
        setTimeout(() => {
          this.dataAccordion.instance.expandItem(1);
        }, 0);

        break;
    }
    this.toggleConditionBasedonDistType();
  }
  /**
   * This function contain strings in case of insurance
   * by default this function set string
   */
  insuranceTextToggle() {
    this.name = this.corrLocalize('insurer');
    this.percentage = this.corrLocalize('amndPercentageInsured');
    this.ccyAndAmount = this.corrLocalize('insuranceCcyAmount');
    this.effectiveAmount = this.corrLocalize('effectiveInsuranceAmount');
    this.feeAmount = this.corrLocalize('insurancePremiumAmount');
    this.skimAmount = this.corrLocalize('insuranceSkimAmount');
    this.skimBpps = this.corrLocalize('insuranceSkimBppa');
    this.annualizedFee = this.corrLocalize('annualizedInsurancePremiumBppa');
    this.totalInprocessAmount = this.corrLocalize(
      'totalInProcessInsuranceAmount'
    );
    this.totallinkedAmountLbl = this.corrLocalize('totalLinkedInsuranceAmount');
    this.setInputData('distLookupPrams', 'I');
    this.is_Insurer = 1;
    this.is_Participation = 0;
    this.is_Gntr = 0;
    this.gDetailForm.controls['isFunded'].setValue(0);
    this.isInsurer = true;
    this.isUnderWriter = false;
  }

  toggleConditionBasedonDistType = () => {
    const mCpName = this.gDetailForm.get('cpName');
    const mfName = this.gDetailForm.get('agreementName');
    mCpName.clearValidators();
    mfName.clearValidators();
    if (this.gDetailDS.distType === 4) {
      mfName.setValidators([Validators.required]);
      this.gDetailForm.controls['cpSysSeq'].setValue(null);
      this.gDetailForm.controls['cpCode'].setValue('');
      this.gDetailForm.controls['cpName'].setValue('');
    } else {
      mCpName.setValidators([Validators.required]);
      // this.gDetailForm.controls['uwPrtcpnt'].setValue('');
      this.gDetailForm.controls['agrmtSysSeq'].setValue(null);
      this.gDetailForm.controls['agreementCode'].setValue('');
      this.gDetailForm.controls['agreementName'].setValue('');
      this.setNulUnderWriterArray();
    }

    mCpName.updateValueAndValidity();
    mfName.updateValueAndValidity();
    if (this.gDetailForm.invalid) {
      return;
    }
  };

  setNulUnderWriterArray = () => {
    this.gridUWListDSClone = null;
    this.gridUWListDS = null;
    this.gDetailDS.uwPrtcpnt = null;
  };
  /**
   * getDistTypeList() contains all Distribution Type select box values
   */
  getDistTypeList = (): any => {
    return [
      { id: 0, val: 'INSURANCE' },
      { id: 1, val: 'PARTICIPATION' },
      { id: 2, val: 'INSTITUTIONAL GUARANTEE' },
      { id: 3, val: 'OTHER' },
      { id: 4, val: 'CONTINGENT RISK DISTRIBUTION' }
    ];
  };

  /**
   * getDistAsList() contains all Distribution As select box values
   */
  getDistAsList = (): any => {
    return [
      { id: 1, val: 'Funded' },
      { id: 0, val: 'Unfunded' }
    ];
  };

  /**
   * getRiskCoverList contains all Risk coverage select box values
   */
  getRiskCoverList = (): any => {
    return [
      { id: 1, val: 'Comprehensive' },
      { id: 2, val: 'Country / Cross Border' },
      { id: 3, val: 'Customer / Commercial' },
      { id: 4, val: 'None' }
    ];
  };

  getAmendModeList = (): any => {
    return [
      { id: 1, val: 'Increase By' },
      { id: 2, val: 'Decrease By' }
    ];
  };

  // Check Boxes functions start here
  setReservationRequired = (e: any): void => {
    this.gDetailDS.isReservationReq = e.value ? 1 : 0;
  };

  resetValues() {
    this.currencyDirectiveFunctions.resetTheValues(
      this.distributionValues,
      this.gDetailForm
    );
  }
  /**
   * This function is partially override
   * In this function remove ',' from field,
   *  which is going to submit (save , update)
   * @param e
   */
  onSubmit(e) {
    let values = [
      'maxTrxAmount',
      'maxTrxAmountCv',
      'amount',
      'amdModeAmount',
      'amountCv',
      'balAmount',
      'balAmountCv',
      'insPremAmt',
      'insPremAmtCntrval',
      'anulizeInsPremBppa',
      'insSkimBppa',
      'asstAnulizeFeeBppa',
      'insSkimAmt',
      'insSkimAmtCntrval',
      'bidInprocessAmount',
      'bidInprocessAmountCv',
      'bidDetchAmount',
      'bidDetchAmountCv',
      'totallinkedAmount',
      'totallinkedAmountCv',
      'postedPaymentAmount',
      'postedPaymentAmountCv'
    ];
    values.forEach(element => {
      this.currencyDirectiveFunctions.savePreviousValues(
        element,
        this.distributionValues,
        this.gDetailForm
      );
    });
    // if (this.bussinessValidationSubmit) {
    //   this.bussinessValidationSubmit = false;
    //   return;
    // }

    if (e !== undefined && e === 'save') {
      this.submitted = true;
      this.toggleConditionBasedonDistType();
      if (this.gDetailForm.invalid) {
        // this.dataAccordion.multiple=true;
        //   this.multiple=true;
        // this.expandAccordion();
        this.resetValues();
        return;
      }
      this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
      this.gDetailDS = this.gDetailForm.value;
      this.gDetailDS.sysSeq = '';
      // this.gDetailForm.controls['trxDistSysSeq'].setValue(this.distPrntSysSeq);
      this.gDetailDS.trxDistSysSeq = this.distPrntSysSeq;
      if (this.store.getState().common.inputData.dlDistReqstSysSeq) {
        this.gDetailDS.reqstSysSeq = this.store.getState().common.inputData.dlDistReqstSysSeq;
        // this.store.dispatch<any>(
        //   this.commonActions.setInputData('dlDistReqstSysSeq','')
        // );
      }
      console.log(this.gDetailDS.reqstSysSeq, 'REQUEST');
      this.gDetailDS.uwPrtcpnt = this.gridUWListDSClone;
      this.gDetailDS.isReserveReq == true
        ? (this.gDetailDS.isReserveReq = 1)
        : (this.gDetailDS.isReserveReq = 0);
      // ssk fill deals values in UnderWriter Json
      this.setUnderwriterFieldsBasedOnParent();
      if (this.checkUW100PercentOnDealSave()) {
        return;
      }

      if (this.dealSysSeq != undefined) {
        //on save record release parent deal lock
        this.store.dispatch<any>(
          this.commonActions.releaseParentDealLock(this.dealSysSeq)
        );
      }
      this.showAccordians();
      this.save();
      this.store.dispatch<any>(
        this.commonActions.setInputData('isShowSavePopup', true)
      );
      this.submitted = false;
      // this.collapseAccordion();
      this.selectedIndex = 1;
      this.resetValues();
      return;
    }

    switch (this.gActionSelected) {
      case this.corrLocalize(TaskConstant.SAVE):
        this.submitted = true;
        this.toggleConditionBasedonDistType();
        if (this.gDetailForm.invalid) {
          //  this.expandAccordion();
          return;
        }
        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        // //commentRemoved("In save..!")
        this.gDetailDS = this.gDetailForm.value;
        this.gDetailDS.isReserveReq == true
          ? (this.gDetailDS.isReserveReq = 1)
          : (this.gDetailDS.isReserveReq = 0);
        this.showAccordians();
        this.save();
        this.submitted = false;
        // this.collapseAccordion();
        this.selectedIndex = 1;
        this.currencyDirectiveFunctions.resetTheValues(
          this.distributionValues,
          this.gDetailForm
        );

        break;

      case this.corrLocalize(TaskConstant.REFRESH):
        this.submitted = false;
        if (this.gDetailForm.invalid) {
          this.resetValues();
          return;
        }
        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        this.gDetailDS = this.gDetailForm.value;
        this.gDetailDS.isReserveReq == true
          ? (this.gDetailDS.isReserveReq = 1)
          : (this.gDetailDS.isReserveReq = 0);
        this.getDetail();
        this.submitted = false;

        break;
      case TaskConstant.RESUBMIT:
        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        this.resubmit();
        this.store.dispatch<any>(
          this.commonActions.setInputData('isMoveToGrid', true)
        );
        break;

      case TaskConstant.SUBMIT:
        this.submitted = true;
        if (this.gDetailForm.invalid) {
          this.resetValues();
          return;
        }
        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        this.gDetailDS = this.gDetailForm.value;
        this.gDetailDS.isReserveReq == true
          ? (this.gDetailDS.isReserveReq = 1)
          : (this.gDetailDS.isReserveReq = 0);
        this.submit();
        this.store.dispatch<any>(
          this.commonActions.setInputData('isMoveToGrid', true)
        );
        this.submitted = false;
        break;
      case this.corrLocalize(TaskConstant.UPDATE):
        this.submitted = true;
        if (this.gDetailForm.invalid) {
          //   this.expandAccordion();
          this.resetValues();
          return;
        }

        // Unformatting Work for UWAmounts
        // this.unFormatUWValues();
        // this.gDetailDS.uwPrtcpnt = this.gridUWListDSClone;
        // END
        this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        this.gDetailDS = this.gDetailForm.value;
        this.gDetailDS.uwPrtcpnt = this.gridUWListDSClone;
        this.gDetailDS.isReserveReq == true
          ? (this.gDetailDS.isReserveReq = 1)
          : (this.gDetailDS.isReserveReq = 0);

        this.setUnderwriterFieldsBasedOnParent();
        if (this.checkUW100PercentOnDealSave()) {
          this.resetValues();
          return;
        }
        this.update();
        this.submitted = false;
        //     this.collapseAccordion();
        this.selectedIndex = 1;
        this.currencyDirectiveFunctions.resetTheValues(
          this.distributionValues,
          this.gDetailForm
        );
        break;
      // case this.corrLocalize(TaskConstant.DECLINE):
      //   this.submitted = true;
      //   if (this.gDetailForm.invalid) {
      //     this.resetValues();
      //     return;
      //   }
      //   this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
      //   this.gDetailDS = this.gDetailForm.value;
      //   this.decline();
      //   this.store.dispatch<any>(
      //     this.commonActions.setInputData('isMoveToGrid', true)
      //   );
      //   this.submitted = false;
      //   break;
      // case TaskConstant.REBOUND:
      // this.submitted = true;
      // if (this.gDetailForm.invalid) {
      //   this.resetValues();
      //   return;
      // }

      // this.store.dispatch(
      //   this.commonActions.setInputData('InsComtType', 'D')
      // );
      // this.store.dispatch<any>(
      //   this.commonActions.setInputData('isMoveToGrid', true)
      // );
      // this.viewCommentShowLookup('reboundCommentWindow');
      // this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
      // this.rebound();
      // this.store.dispatch<any>(
      //   this.commonActions.setInputData('isMoveToGrid', true)
      // );
      // break;
      // case this.corrLocalize(TaskConstant.PULLBACK):
      //   this.submitted = true;
      //   if (this.gDetailForm.invalid) {
      //     this.resetValues();
      //     return;
      //   }

      //   this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
      //   this.gDetailDS = this.gDetailForm.value;
      //   this.pullBack();
      //   this.store.dispatch<any>(
      //     this.commonActions.setInputData('isMoveToGrid', true)
      //   );
      //   this.submitted = false;
      //   break;
      case this.corrLocalize(TaskConstant.DELETE):
        this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        this.confirmationPopup();

        // this.delete();
        // this.store.dispatch<any>(
        //   this.commonActions.setInputData('isMoveToGrid', true)
        // );
        break;

      case TaskConstant.VIEW_AMENTDMENT_EFFECTS:
        this.showDistributionAmendmentEffectsWindow('distAmendmentEffects');

        break;
      // case this.corrLocalize(TaskConstant.BOOK):
      //   this.submitted = true;
      //   if (this.gDetailForm.invalid) {
      //     this.resetValues();
      //     return;
      //   }
      //   console.log(
      //     'distPrntStatus=',
      //     this.store.getState().common.inputData.distPrntStatus
      //   );
      //   if (this.store.getState().common.inputData.distPrntStatus != 590) {
      //     let msg = this.corrLocalize('distBookValidation');
      //     notify(msg);
      //     this.resetValues();
      //     return;
      //   }

      //   this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
      //   this.gDetailDS = this.gDetailForm.value;
      //   this.book();
      //   this.store.dispatch<any>(
      //     this.commonActions.setInputData('isMoveToGrid', true)
      //   );
      //   this.submitted = false;
      //   break;

      // case this.corrLocalize(TaskConstant.APPROVE):
      //   this.submitted = true;
      //   if (this.gDetailForm.invalid) {
      //     this.resetValues();
      //     return;
      //   }

      //   console.log(
      //     'distPrntStatus=',
      //     this.store.getState().common.inputData.distPrntStatus
      //   );
      //   if (
      //     ![560, 590].includes(
      //       this.store.getState().common.inputData.distPrntStatus
      //     ) &&
      //     this.gDetailDS.isBidDeal === 0
      //   ) {
      //     let msg = this.corrLocalize('distApproveValidation');
      //     notify(msg);
      //     this.resetValues();
      //     return;
      //   }

      //   this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
      //   this.gDetailDS = this.gDetailForm.value;
      //   this.approve();
      //   this.store.dispatch<any>(
      //     this.commonActions.setInputData('isMoveToGrid', true)
      //   );
      //   this.submitted = false;
      //   break;

      // case this.corrLocalize(TaskConstant.CANCELRECORD):
      //   this.submitted = true;
      //   if (this.gDetailForm.invalid) {
      //     this.resetValues();
      //     return;
      //   }

      //   this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
      //   this.gDetailDS = this.gDetailForm.value;

      //   if (this.vldBidDistCancel(this.gDetailDS)) {
      //     notify(this.corrLocalize('vldBidDistCancel'));
      //     this.resetValues();
      //     return;
      //   }

      //   this.cancelRecord();
      //   this.store.dispatch<any>(
      //     this.commonActions.setInputData('isMoveToGrid', true)
      //   );
      //   this.submitted = false;
      //   break;

      // case this.corrLocalize(TaskConstant.RESERVELIMIT):
      //   this.submitted = true;
      //   if (this.gDetailForm.invalid) {
      //     this.resetValues();
      //     return;
      //   }

      //   this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
      //   this.gDetailDS = this.gDetailForm.value;

      //   if (this.gDetailDS.isResrvLmt == 1) {
      //     notify(this.corrLocalize('vldReserveLmt'));
      //     this.resetValues();
      //     return;
      //   }

      //   this.reserveLimit();
      //   this.submitted = false;
      //   break;

      // case this.corrLocalize(TaskConstant.REBOUNDRESERVELIMIT):
      //   ////commentRemoved
      //   this.submitted = true;
      //   if (this.gDetailForm.invalid) {
      //     this.resetValues();
      //     return;
      //   }

      //   this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
      //   this.gDetailDS = this.gDetailForm.value;

      //   if (this.gDetailDS.isResrvLmt == 1) {
      //     notify(this.corrLocalize('vldReserveLmt'));
      //     this.resetValues();
      //     return;
      //   }

      //   this.reboundReserveLimit();
      //   this.store.dispatch<any>(
      //     this.commonActions.setInputData('isMoveToGrid', true)
      //   );
      //   this.submitted = false;
      //   break;

      // case this.corrLocalize(TaskConstant.UNBOUND):
      //   this.submitted = true;
      //   if (this.gDetailForm.invalid) {
      //     this.resetValues();
      //     return;
      //   }

      //   this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
      //   this.gDetailDS = this.gDetailForm.value;
      //   console.log(this.gDetailDS, 'dataa');
      //   if (this.gDetailDS.status === 850) {
      //     this.unboundConfirmationPopup();
      //   } else {
      //     this.unbound();
      //   }

      //   this.store.dispatch<any>(
      //     this.commonActions.setInputData('isMoveToGrid', true)
      //   );
      //   this.submitted = false;
      //   break;

      // case this.corrLocalize(TaskConstant.ROLLBACK):
      //   this.submitted = true;
      //   if (this.gDetailForm.invalid) {
      //     //  this.expandAccordion();
      //     this.resetValues();
      //     return;
      //   }
      //   this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
      //   this.gDetailDS = this.gDetailForm.value;
      //   this.rollBack();
      //   this.store.dispatch<any>(
      //     this.commonActions.setInputData('isMoveToGrid', true)
      //   );
      //   this.submitted = false;
      //   break;
      // case this.corrLocalize(TaskConstant.UNRESERVE_LIMIT):
      //   this.submitted = true;
      //   if (this.gDetailForm.invalid) {
      //     //  this.expandAccordion();
      //     this.resetValues();
      //     return;
      //   }
      //   this.unReserveLimitconfirmationPopup();
      //   // this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
      //   // this.gDetailDS = this.gDetailForm.value;
      //   // this.unReserve();
      //   this.submitted = false;
      //   break;
      // case this.corrLocalize(TaskConstant.MATURED):
      //   this.submitted = true;
      //   if (this.gDetailForm.invalid) {
      //     this.resetValues();
      //     return;
      //   }
      //   this.gDetailDS = this.gDetailForm.value;
      //   this.matured();
      //   this.store.dispatch<any>(
      //     this.commonActions.setInputData('isMoveToGrid', true)
      //   );
      //   this.submitted = false;
      //   break;
      case this.corrLocalize(TaskConstant.VIEW_LIMIT_AVAILABILITY): //ISKO CORRLOCALIZE SY KRNA HAI .. TODO:
        this.viewLimitAvailabilityShowLookup('lacLookup');
        break;
      case this.corrLocalize(TaskConstant.BACKTOPREVIOUSSCREEN):
        this.router.navigate([AppLinks.BASE_APP_URL + '/search/globalsearch'], {
          skipLocationChange: false
        });
        break;
      // case this.corrLocalize(TaskConstant.MANUAL_LOCK_DEAL):
      //   this.addDealLockData(DeallockConstant.EXPLICIT_LOCK); // 30 for Explicit lock
      //   break;
      // case this.corrLocalize(TaskConstant.UNLOCK_MANUAL_LOCK_DEAL):
      //   this.submitted = true;
      //   this.releaseManualLock();
      //   this.submitted = false;
      //   break;
      // case this.corrLocalize(TaskConstant.FORCE_UNLOCK_MANUAL_LOCK_DEAL):
      //   this.submitted = true;
      //   this.releaseManualLock();
      //   this.submitted = false;
      //   break;
      // case this.corrLocalize(TaskConstant.INSERT_VIEW_COMMENTS): //ISKO CORRLOCALIZE SY KRNA HAI .. TODO:
      //   this.viewCommentShowLookup('viewCommentWindow');
      //   break;

      // case this.corrLocalize(TaskConstant.VIEW_APPROVED_EXCEPTIONS):
      //   this.viewApprovedExceptions('viewApprExcptns');
      //   break;

      default:
        this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        this.goSelectedAction();
        this.resetValues();
        break;
    }

    this.resetValues();
  }
  /**
   * This function is specifically for CounterParty lookup,
   * lookupid get the unique id for lookup
   * @param {lookupId}
   * subscribe lookup resultset and get cpSysSeq and,
   * send call to cpviewmore  and set some fields detail form
   */
  ShowLookupCounterParty = (lookupId: string) => {
    this.k = 0;
    this.l = 0;
    /** calling the lookup with the given lookupArgs */
    /** setting lookup args with ctrySysSeq */
    this.store.getState().common.csLookupObject.lookupArgs = {
      legalEntitySysSeq: this.leSysSeq,
      is_Insurer: this.is_Insurer,
      is_Gntr: this.is_Gntr,
      is_Participation: this.is_Participation
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(
      lookupId,
      this.store.getState().common.csLookupObject.lookupArgs
    );

    return this.lookupResultSet1$.subscribe(data1 => {
      if (data1 !== 'lookupResultSet' && data1 && data1.cpSysSeq != undefined) {
        this.toogleCpViewmoreLabel = true;
        ////commentRemoved("CpViewData:",data1)
        this.store.dispatch<any>(
          this.transactionAction.setCpViewMoreData(
            OperationCommonEnums.CPVIEWMORE_URL,
            this.gDetailForm.controls['brSysSeq'].value,
            parseInt(data1.cpSysSeq)
          )
        );

        this.cpViewMoreDataSource = this.cpViewMoreData$.subscribe(
          cpViewdata => {
            if (cpViewdata.corrdata != undefined) {
              ////commentRemoved2:', cpViewdata.corrdata);
              this.cpViewMoreSetDataInDetailForm(cpViewdata.corrdata);
            }
          }
        );
      }
    });
  };
  ShowLookupCPView = (lookupId: string) => {
    this.store.dispatch(
      this.commonActions.setInputData(
        'dealType',
        this.gDetailForm.controls['prntDlType'].value
      )
    );

    this.store.dispatch<any>(
      this.transactionAction.setCpAndBranchId(
        this.gDetailForm.controls['brSysSeq'].value,
        this.gDetailForm.controls['cpSysSeq'].value
      )
    );

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(lookupId);
  };

  cpViewMoreSetDataInDetailForm(povData) {
    this.gDetailForm.controls['leSysSeq'].setValue(povData.leSysSeq);
    this.gDetailForm.controls['leCode'].setValue(povData.leCode);
    this.gDetailForm.controls['leName'].setValue(povData.leName);

    this.gDetailForm.controls['cuSysSeq'].setValue(povData.cuSysSeq);
    this.gDetailForm.controls['cuCode'].setValue(povData.cuCode);
    this.gDetailForm.controls['cuName'].setValue(povData.cuName);

    this.gDetailForm.controls['cpSysSeq'].setValue(povData.cpSysSeq);
    this.gDetailForm.controls['cpCode'].setValue(povData.cpCode);
    this.gDetailForm.controls['cpName'].setValue(povData.cpName);

    this.gDetailForm.controls['custSysSeq'].setValue(povData.custSysSeq);
    this.gDetailForm.controls['custCode'].setValue(povData.custCode);
    this.gDetailForm.controls['custName'].setValue(povData.custName);

    this.gDetailForm.controls['pcpSysSeq'].setValue(povData.pcpSysSeq);
    this.gDetailForm.controls['pcpCode'].setValue(povData.pcpCode);
    this.gDetailForm.controls['pcpName'].setValue(povData.pcpName);

    this.gDetailForm.controls['dcrSysSeq'].setValue(povData.dcrSysSeq);
    this.gDetailForm.controls['dcrCode'].setValue(povData.dcrCode);
    this.gDetailForm.controls['dcrName'].setValue(povData.dcrName);

    this.gDetailForm.controls['icrSysSeq'].setValue(povData.icrSysSeq);
    this.gDetailForm.controls['icrCode'].setValue(povData.icrCode);
    this.gDetailForm.controls['icrName'].setValue(povData.icrName);

    this.gDetailForm.controls['icr2SysSeq'].setValue(povData.icr2SysSeq);
    this.gDetailForm.controls['icr2Code'].setValue(povData.icr2Code);
    this.gDetailForm.controls['icr2Name'].setValue(povData.icr2Name);

    this.gDetailForm.controls['cpCustGrpSysSeq'].setValue(
      povData.cpCustGrpSysSeq
    );
    this.gDetailForm.controls['cpCustGrpName'].setValue(povData.cpCustGrpName);
    this.gDetailForm.controls['cpIsLclRisk'].setValue(povData.cpIsLclRisk);

    this.gDetailForm.controls['dcrIsLclRisk'].setValue(povData.dcrIsLclRisk);

    this.gDetailForm.controls['icrCustGrpSysSeq'].setValue(
      povData.icrCustGrpSysSeq
    );
    this.gDetailForm.controls['icrCustGrpName'].setValue(
      povData.icrCustGrpName
    );
    this.gDetailForm.controls['icrIsLclRisk'].setValue(povData.icrIsLclRisk);

    this.gDetailForm.controls['icr2CustGrpSysSeq'].setValue(
      povData.icr2CustGrpSysSeq
    );
    this.gDetailForm.controls['icr2CustGrpName'].setValue(
      povData.icr2CustGrpName
    );
    this.gDetailForm.controls['icr2IsLclRisk'].setValue(povData.icr2IsLclRisk);

    this.gDetailForm.controls['pcpCustGrpSysSeq'].setValue(
      povData.pcpCustGrpSysSeq
    );
    this.gDetailForm.controls['pcpCustGrpName'].setValue(
      povData.pcpCustGrpName
    );
    this.gDetailForm.controls['pcpIsLclRisk'].setValue(povData.pcpIsLclRisk);

    this.gDetailForm.controls['custCustGrpSysSeq'].setValue(
      povData.custCustGrpSysSeq
    );
    this.gDetailForm.controls['custCustGrpName'].setValue(
      povData.custCustGrpName
    );
    this.gDetailForm.controls['custIsLclRisk'].setValue(povData.custIsLclRisk);

    this.gDetailForm.controls['dcrCustGrpSysSeq'].setValue(
      povData.dcrCustGrpSysSeq
    );
    this.gDetailForm.controls['dcrCustGrpName'].setValue(
      povData.dcrCustGrpName
    );

    this.gDetailForm.controls['cpCbtierSysSeq'].setValue(
      povData.cpCbtierSysSeq
    );
    this.gDetailForm.controls['custCbtierSysSeq'].setValue(
      povData.custCbtierSysSeq
    );
    this.gDetailForm.controls['dcrCbtierSysSeq'].setValue(
      povData.dcrCbtierSysSeq
    );
    this.gDetailForm.controls['pcpCbtierSysSeq'].setValue(
      povData.pcpCbtierSysSeq
    );
    this.gDetailForm.controls['icr2CbtierSysSeq'].setValue(
      povData.icr2CbtierSysSeq
    );
    this.gDetailForm.controls['icrCbtierSysSeq'].setValue(
      povData.icrCbtierSysSeq
    );
  }

  showAutolookupCp = (lookupId: string, e) => {
    if (e.value.length == 1) {
      ////commentRemoved
    }
    this.store.getState().common.csAutoLookupParams.lookupArgs = {
      lookupArgs: {
        legalEntitySysSeq: this.leSysSeq,
        is_Insurer: this.is_Insurer,
        is_Gntr: this.is_Gntr,
        is_Participation: this.is_Participation
      },
      lookupUrl: lookupId
    };
    this.getlookupData(
      this.store.getState().common.csAutoLookupParams.lookupArgs,
      e,
      '/lookupForDist'
    );
  };

  enableOrDisableFormBasedOnStatus = () => {
    let currentStatus = this.gDetailForm.controls['secStatus'].value;
    let menuSysSeq = this.store.getState().menu.currentMenuSysSeq;
    this.detailLocking();

    if (currentStatus === 10) {
      this.hideOrShowLookupButton = false;
      setTimeout(() => this.gDetailForm.enable());
    }
    this.isRebndWithRsrveDisableRiskCover = false;
    if (currentStatus === 850) {
      this.isRebndWithRsrveDisableRiskCover = true;
    }
    //currentStatus !== 410 && this.store.getState().menu.currentMenuSysSeq!== 58 this is fixtation of Bug #1158
    if (
      currentStatus >= 30 &&
      currentStatus !== 410 &&
      menuSysSeq !== 108 &&
      menuSysSeq !== 112
    ) {
      this.hideOrShowLookupButton = false;
      this.isgridDisabled = true;
      setTimeout(() => this.gDetailForm.disable());
    }
    // If not in enter new and Entered Queue
    if (menuSysSeq !== 112 && menuSysSeq !== 108) {
      this.hideAndShowFields = true;
    } else {
      this.hideAndShowFields = false;
    }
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

  showAutolookupFacilityAgreement = (lookupId: string, e) => {
    if (e.value.length === 1) {
      ////commentRemoved
    }
    this.store.getState().common.csAutoLookupParams.lookupArgs = {
      lookupUrl: lookupId
    };
    this.getlookupData(
      this.store.getState().common.csAutoLookupParams.lookupArgs,
      e
    );
  };

  ShowLookupFacilityAgreement = (lookupId: string) => {
    this.k = 0;
    this.l = 0;
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.gDetailForm.controls['agreementName'].value
    };
    /** calling the lookup with the given lookupArgs */
    const prntDealType =
      this.gDetailForm.controls['prntDlType'].value === 'T'
        ? DealTypeConstants.T
        : DealTypeConstants.PB;

    this.store.getState().common.csLookupObject.lookupArgs = {
      dealSysSeq: this.dealSysSeq,
      dealTypeSysSeq: prntDealType
    };

    this.ShowLookup(
      lookupId,
      this.store.getState().common.csLookupObject.lookupArgs
    );

    return this.lookupResultSet1$.subscribe(facData => {
      if (
        this.gDetailForm.controls['distType'].value === 4 &&
        facData !== 'lookupResultSet' &&
        facData
      ) {
        // this.store.dispatch<any>(this.transactionAction.getDistUWGrid('/externallimit/exuwgrid', facData.agrmtSysSeq));
        // + '/' +this.gDetailForm.controls['brSysSeq'].value
        if (facData.agrmtSysSeq) {
          let data = {
            stringData: {},
            intData: {
              dealTypeSysSeq: prntDealType
            },
            longData: {
              agrSysSeq: this.gDetailForm.controls['agrmtSysSeq'].value,
              brSysSeq: this.gDetailForm.controls['brSysSeq'].value,
              dealSysSeq: this.dealSysSeq
            }
          };

          this.store.dispatch<any>(
            this.transactionAction.getDistUWGrid('/uwprtcpnt/exuwgrid', data)
          );
        }
      }
    });
  };

  autolookupCalls() {
    this.k = 0;
    this.l = 0;
    ////commentRemoved
    this.autoLookupDS$.subscribe(data1 => {
      if (data1 !== 'lookupResultSet' && this.k === 0) {
        this.k = 1;
        this.toogleCpViewmoreLabel = true;
        ////commentRemoved("CpViewData:",data1)
        this.store.dispatch<any>(
          this.transactionAction.setCpViewMoreData(
            OperationCommonEnums.CPVIEWMORE_URL,
            this.gDetailForm.controls['brSysSeq'].value,
            parseInt(this.gDetailForm.controls['cpSysSeq'].value)
          )
        );

        this.cpViewMoreDataSource = this.cpViewMoreData$.subscribe(
          cpViewdata => {
            if (cpViewdata.corrdata != undefined) {
              //  //commentRemoved("CpViewData2:",cpViewdata.corrdata)

              this.cpViewMoreSetDataInDetailForm(cpViewdata.corrdata);
            }
          }
        );
      }
    });
  }

  confirmationPopup() {
    let result = confirm('Are you sure you want to perform this action?', '');
    result.then(dialogResult => {
      if (dialogResult) {
        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        this.gDetailDS = this.gDetailForm.value;

        this.delete();
        this.store.dispatch<any>(
          this.commonActions.setInputData('isMoveToGrid', true)
        );
        this.submitted = false;
      }
    });
  }

  /**
   * Get Exposure Grid Here
   */
  getDistributionExposureGrid = () => {
    ////commentRemoved
    debugger;

    if (
      this.gDetailDS.sysSeq != undefined &&
      this.gDetailDS.sysSeq !== '' &&
      !this.gIsNew
    ) {
      if (this.gDetailForm.controls['distType'].value !== 4) {
        this.uwCurrentSysSeq = -1;
      }
      this.store.dispatch<any>(
        this.transactionAction.getDistributionExposureGrid(
          OperationCommonEnums.DISTRIBUTION_AMD,
          this.gDetailDS.sysSeq,
          this.uwCurrentSysSeq // selected UWriter cpSysSeq send in case of Contingent. other wise send -1 based on Asad's requirement
        )
      );
    }
  };

  validatePrntDistExpDate = () => {
    // debugger
    let matDate = this.parentDistMatDate; // parent mat date
    let credMatDate = this.gDetailForm.controls['matDate'].value; // child mat date
    let credStDate = this.gDetailForm.controls['prntDlStDate'].value; // child exposure date
    if (
      (this.bussinessValidationSubmit = this.dealCommon.checkDateLessThanOrEqualCheck(
        credMatDate,
        credStDate
      ))
    ) {
      this.errorForMatCheck = {
        isError: true,
        message: this.corrLocalize('childDistExpDateCannotBeLessThanMatDate')
      };
    } else {
      this.errorForMatCheck = {
        isError: false,
        message: ''
      };
    }
  };

  /**
   * This function applied business validation of exposure date
   * In this function we get control date and chheck valodation correspond to that
   */
  exposureDateValidation() {
    this.gDetailForm.controls['origStDate'].setValue(
      this.gDetailForm.controls['stDate'].value
    );
    const exposureDate = new Date(this.gDetailForm.controls['stDate'].value);
    const origExposureDate = new Date(this.prntOrigExposureDate);
    const purchaseDte = new Date(this.prntPurchaseDte);
    // //commentRemoved(
    //   'Parent Deal tyep:',
    //   this.gDetailForm.controls['prntDlType'].value
    // );
    switch (this.gDetailForm.controls['prntDlType'].value) {
      case 'T':
        if (
          (this.bussinessValidationSubmit = this.dealCommon.checkDateLessThanCheck(
            origExposureDate,
            exposureDate
          ))
        ) {
          this.dealCommon.ErrorForExposureDateCheckByTransOrigExpDte.isError = true;
          this.dealCommon.ErrorForExposureDateCheckByTransOrigExpDte.message =
            'Exposure Date CANNOT be < Transaction Original Exposure Date.Please update the Exposure Date value.';
          //this.bussinessValidationSubmit = true;
        }
        break;
      case 'PB':
        // ////commentRemoved
        //////commentRemoved
        if (
          (this.bussinessValidationSubmit = this.dealCommon.checkDateLessThanCheck(
            purchaseDte,
            exposureDate
          ))
        ) {
          //////commentRemoved!');
          this.dealCommon.ErrorForExposureDateCheckByPurchaseDte.isError = true;
          this.dealCommon.ErrorForExposureDateCheckByPurchaseDte.message =
            'Exposure Date CANNOT be < Purchase Date.  Please update the Exposure Date value';
          //   this.bussinessValidationSubmit = true;
        }
        break;
      default:
    }
  }

  // Validation for child distribution from parent distribution
  validatePrntDistStDateChldDistStDate = () => {
    let stDate = this.gDetailForm.controls['stDate'].value; // parent exposure date
    let credStDate = this.gDetailForm.controls['prntDlStDate'].value; // child exposure date

    if (
      (this.bussinessValidationSubmit = this.dealCommon.checkDateLessThanCheck(
        stDate,
        credStDate
      ))
    ) {
      this.errorForBidStDateCheck = {
        isError: true,
        message: this.corrLocalize(
          'childDistAmndExpDateCannotBeLessThanParentDistExpDate'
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
   * This function applied business validation of maturity date
   * In this function we get entered date and check validation corresponds to that
   */
  maturityDateValidation() {
    //  //commentRemoved(this.prntMaturityDate);
    const maturityDate = new Date(this.gDetailForm.controls['matDate'].value);
    const origExpDate = new Date(this.gDetailForm.controls['origStDate'].value);
    let currentDate = new Date();
    const bussinessDate = new Date(
      this.datePipe.transform(
        currentDate.getFullYear() +
          '-' +
          (currentDate.getMonth() + 1) +
          '-' +
          currentDate.getDay()
      )
    );
    ////commentRemoved

    if (
      (this.bussinessValidationSubmit = this.dealCommon.checkDateLessThanOrEqualCheck(
        maturityDate,
        bussinessDate
      ))
    ) {
      this.dealCommon.ErrorForMaturityDate.isError = true;
      this.dealCommon.ErrorForMaturityDate.message =
        'Maturity Date CANNOT be <= Original Exposure Date.  Please update the Maturity Date value.';
      //this.bussinessValidationSubmit = true;
    } else if (
      (this.bussinessValidationSubmit = this.dealCommon.checkDateLessThanBusinessDate(
        maturityDate,
        bussinessDate
      ))
    ) {
      this.dealCommon.ErrorForMaturityDateByBussinessDate.isError = true;
      this.dealCommon.ErrorForMaturityDateByBussinessDate.message =
        'Maturity Date CANNOT be < Current Business Date.  Please update the Maturity Date value';
      //this.bussinessValidationSubmit = true;
    } else if (
      (this.bussinessValidationSubmit = this.dealCommon.checkDateGreaterThanCheck(
        maturityDate,
        this.prntMaturityDate
      ))
    ) {
      this.dealCommon.ErrorForMaturityDate.isError = true;
      this.dealCommon.ErrorForMaturityDate.message =
        'Maturity Date CANNOT be > Parent (Transaction or Participation Bought).  Please update the Maturity Date value';
      // this.bussinessValidationSubmit = true;
    }
  }
  /**
   * @param pMatDate Date passed from the HTML form control.
   *
   * @summary This method displays the message if the validation fails.
   * @summary Maturity Date CANNOT be < Current Business Date. Please update the Maturity Date value.
   */
  validateMaturityDate_AmendExposureDate = () => {
    let matDate = this.parentDistMatDate; // parent mat date
    let credMatDate = this.gDetailForm.controls['matDate'].value; // child mat date
    let credStDate = this.gDetailForm.controls['prntDlStDate'].value; // child exposure date
    if (
      (this.bussinessValidationSubmit = this.dealCommon.checkDateLessThanOrEqualCheck(
        credMatDate,
        credStDate
      ))
    ) {
      this.dealCommon.ErrorForMaturityDateCheckByExposure = {
        isError: true,
        message: this.corrLocalize('matDateCannotBeLessThanExpDate')
      };
    } else {
      this.dealCommon.ErrorForMaturityDateCheckByExposure = {
        isError: false,
        message: ''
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
      (this.bussinessValidationSubmit = this.dealCommon.checkDateLessThanCheck(
        CurrentBusinessDate,
        new Date(matDate)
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

  // Validation for child distribution from parent distribution
  validatePrntDistMatChldDistMat = () => {
    let matDate = this.parentDistMatDate; // parent mat date
    let credMatDate = this.gDetailForm.controls['matDate'].value; // child mat date

    if (
      (this.bussinessValidationSubmit = this.dealCommon.checkDateLessThanCheck(
        credMatDate,
        matDate
      ))
    ) {
      this.errorForBidMatCheck = {
        isError: true,
        message: this.corrLocalize(
          'tenorPeriodOfChildDistIsGreaterThanParentDistTenorPeriod'
        )
      };
    } else {
      this.errorForBidMatCheck = {
        isError: false,
        message: ''
      };
    }
  };

  // validation for child distribution from parent transaction
  validatePrntTransMatChldDistMat = () => {
    let matDate = this.parentTransMatDate; // parent trans mat date
    let credMatDate = this.gDetailForm.controls['matDate'].value; // child mat date

    if (
      (this.bussinessValidationSubmit = this.dealCommon.checkDateLessThanCheck(
        credMatDate,
        matDate
      ))
    ) {
      this.errorForPrntTransMatDateCheck = {
        isError: true,
        message: this.corrLocalize(
          'tenorPeriodOfChildDistIsGreaterThanParentTransTenorPeriod'
        )
      };
    } else {
      this.errorForPrntTransMatDateCheck = {
        isError: false,
        message: ''
      };
    }
  };

  /**
   * This is used to calculate  expected Settlment date,
   * get days from grace days control and add those days with maturity days
   */
  updateExpSettleDate = (): void => {
    this.gDetailDS = this.gDetailForm.value;
    //  ////commentRemoved
    if (
      (this.gDetailDS.matGraceDays !== undefined &&
        this.gDetailDS.matDate !== undefined) ||
      (this.gDetailDS.matGraceDays !== null && this.gDetailDS.matDate !== null)
    ) {
      this.gDetailForm.controls['expSettleDate'].setValue(
        this.datePipe.transform(
          this.addDays(
            new Date(this.gDetailDS.matDate),
            this.gDetailDS.matGraceDays
          ),
          'yyyy-MM-dd'
        )
      );
    }
  };

  /**
   * This function add days in Date and return
   * @param date  this param get Date
   * @param days this param get days
   */
  addDays(date: Date, days: number): Date {
    date.setDate(date.getDate() + days);
    return date;
  }

  /**
   * this function get text box id as parameters,
   * and call function corresponds to that
   * @param poSource
   */
  ValidateDealAmount(poSource) {
    switch (poSource.target ? poSource.target.id : poSource.id) {
      case 'txtDistributionPercentage':
        this.gDetailForm.controls['distPcnt'].setValue(
          this.currencyDirectiveFunctions.localizePercenatge(
            poSource.target ? poSource.target.value : poSource.value,
            10
          )
        );
        this.calculateAmount();
        break;
      case 'txtDistributionAmount':
        this.calculatePercent();
        break;
    }
  }

  /**
   * This function is used to calculate distribution amount value,
   * from given percentage and Deal amount
   */
  calculateAmount() {
    this.dealCommon.AmountValueCheckWithPercentageValidation.isError = false;

    this.gDetailForm.controls['balAmount'].setValue(
      this.currencyDirectiveFunctions.localizeAmount(
        this.gDetailForm.controls['amount'].value,
        2
      )
    );
    this.gDetailForm.controls['balAmount'].setValue(
      this.currencyDirectiveFunctions.convertToSimpleValue(
        this.dealBalanceAmount
      ) *
        (this.gDetailForm.controls['distPcnt'].value / 100)
    );

    // console.log(this.gDetailDS.amdModeAmount,'AmndAmount')
    // console.log(this.gDetailDS.distPcnt,'percnt')
    // console.log(parseInt(this.gDetailForm.controls['distPcnt'].value),'percntform')
    if (
      this.gDetailDS.distPcnt ===
      parseInt(this.gDetailForm.controls['distPcnt'].value)
    ) {
      this.gDetailForm.controls['balAmount'].setValue(this.gDetailDS.balAmount);
      this.gDetailForm.controls['amdModeAmount'].setValue(
        this.gDetailDS.amdModeAmount
      );
      return;
    }

    // let calAmt = this.gDetailForm.controls['balAmount'].value

    this.amendModeAmount();
    this.updateCounterValue();
    this.reCalculateUWAmount();
  }

  /**
   * This function calculate percentage to given amount value,
   *  and set to that control
   */
  calculatePercent() {
    var mdSource = Number.parseInt(
      this.currencyDirectiveFunctions.convertToSimpleValue(
        this.dealBalanceAmount
      )
    );
    var mdTarget = Number.parseInt(
      this.currencyDirectiveFunctions.convertToSimpleValue(
        this.gDetailForm.controls['amount'].value
      )
    );
    this.dealCommon.AmountValueCheckWithPercentageValidation.isError = false;
    if (
      (this.bussinessValidationSubmit = this.dealCommon.checkAmountIsGreaterThan(
        mdTarget,
        mdSource
      ))
    ) {
      this.dealCommon.AmountValueCheckWithPercentageValidation.isError = true;
      this.dealCommon.AmountValueCheckWithPercentageValidation.message =
        "Amount can't greater than Asset Value";
      // this.bussinessValidationSubmit = true;
    } else {
      var mdPercent = (mdTarget / mdSource) * 100; // ssk
      if (mdSource == 0) mdPercent = 0;
      this.gDetailForm.controls['distPcnt'].setValue(mdPercent);
      this.gDetailForm.controls['balAmount'].setValue(
        this.currencyDirectiveFunctions.localizeAmount(mdTarget, 2)
      );
      this.amendModeAmount();
      this.updateCounterValue();
      this.reCalculateUWAmount();
    }
    //commentRemoved(this.gridUWListDSClone);
    this.dxUWDataList.instance.refresh();
  }

  /**
   * This function is used to calculate counter value and update controls
   */
  updateCounterValue() {
    let amountValue = Number.parseInt(
      this.currencyDirectiveFunctions.convertToSimpleValue(
        this.gDetailForm.controls['amount'].value
      )
    );
    let balanceAmount = Number.parseInt(
      this.currencyDirectiveFunctions.convertToSimpleValue(
        this.gDetailForm.controls['balAmount'].value
      )
    );

    // let maxTrxAmount = Number.parseInt(
    //   this.currencyDirectiveFunctions.convertToSimpleValue(
    //     this.gDetailForm.controls['maxTrxAmount'].value
    //   )
    // );

    const currencyRate = this.gDetailForm.controls['ccyRate'].value;

    // this.gDetailForm.controls['maxTrxAmountCv'].setValue(
    //   maxTrxAmount / currencyRate
    // );
    ////commentRemoved!!!', currencyRate);
    this.gDetailForm.controls['amountCv'].setValue(
      this.currencyDirectiveFunctions.localizeAmount(
        amountValue / currencyRate,
        2
      )
    );
    this.gDetailForm.controls['balAmountCv'].setValue(
      this.currencyDirectiveFunctions.localizeAmount(
        balanceAmount / currencyRate,
        2
      )
    );

    this.gDetailForm.controls['amount'].setValue(
      this.currencyDirectiveFunctions.localizeAmount(amountValue, 2)
    );
  }

  reCalculateUWAmount() {
    if (this.gDetailDS.distType === 4) {
      this.gridUWListDSClone.forEach(element => {
        let e = {
          currentTarget: {
            id: 'ID#' + element.uwCpSysSeq,
            value: element.uwPcnt
          }
        };

        this.calculateRiskCoverAmount(e);
      });
    }
  }
  calculateRiskCoverAmount = e => {
    const msID = e.currentTarget.id;
    const msUWSysSeq = e.currentTarget.id.split('#')[1];
    const msValue = this.commonActions.convertToSimpleValue(
      e.currentTarget.value
    );

    // this.checkUW100Percent(msValue);

    // if (msValue > 100) {
    //   notify(
    //     'The sum of Risk Cover percentage should be less than equal 100.',
    //     'warning',
    //     500
    //   );
    //   return;
    // }

    const msCurrentAmt =
      this.commonActions.convertToSimpleValue(
        this.gDetailForm.controls['balAmount'].value
      ) *
      (msValue / 100);
    const currencyRate = this.gDetailForm.controls['ccyRate'].value; // ssk
    const msCurrentAmtCV = msCurrentAmt / currencyRate;

    for (let i = 0; i < this.gridUWListDSClone.length; i++) {
      if (this.gridUWListDSClone[i].uwCpSysSeq === Number(msUWSysSeq)) {
        this.gridUWListDSClone[
          i
        ].uwAmount = this.currencyDirectiveFunctions.localizeAmount(
          msCurrentAmt,
          2
        );
        this.gridUWListDSClone[
          i
        ].uwAmountCv = this.currencyDirectiveFunctions.localizeAmount(
          msCurrentAmtCV,
          2
        );
        this.gridUWListDSClone[i].uwPcnt = msValue;
      }
    }

    this.checkUW100Percent();
    this.dxUWDataList.instance.refresh();
  };

  checkUW100Percent = () => {
    if (this.gDetailForm.controls['distType'].value === 4) {
      let totalPercent = 0;

      // for (let j = 0; j < this.gridUWListDSClone.length; j++) {
      //   if (
      //     Number.parseInt(this.gridUWListDSClone[j].uwPcnt) != NaN &&
      //     Number.parseInt(this.gridUWListDSClone[j].uwPcnt) > 0
      //   ) {
      //     totalPercent += Number.parseInt(this.gridUWListDSClone[j].uwPcnt);
      //   }
      // }
      totalPercent = this.calculateSumOfRiskCover();
      if (totalPercent > 100) {
        notify(
          'The sum of Risk Cover percentage should be less than equal 100.',
          'warning',
          2000
        );
        return true;
      } else {
        return false;
      }
    }
  };

  calculateSumOfRiskCover = () => {
    let totalPercent = 0;
    for (let j = 0; j < this.gridUWListDSClone.length; j++) {
      if (
        Number.parseInt(this.gridUWListDSClone[j].uwPcnt) != NaN &&
        Number.parseInt(this.gridUWListDSClone[j].uwPcnt) > 0
      ) {
        totalPercent += Number.parseInt(this.gridUWListDSClone[j].uwPcnt);
      }
    }
    return totalPercent;
  };

  // validation for child distribution amount from parent transaction
  validateChildDistAmount_ParentTransAmount = () => {
    let amount = this.gDetailForm.controls['amount'].value;

    let bidAmount = this.parentTransBalAmount;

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
      this.dealCommon.ErrorForChildDistAmountByParentTransaction = {
        isError: true,
        message: this.corrLocalize(
          'ChildDistAmountCannotBeGreaterThanParentTransAmount'
        )
      };
    } else {
      this.dealCommon.ErrorForChildDistAmountByParentTransaction = {
        isError: false,
        message: ''
      };
    }
  };

  localizeDistPercent(event) {
    console.log(
      'HERE',
      this.gDetailDS.bankSharePcnt,
      this.gDetailDS.invstrShare
    );
    if (this.gDetailDS.bankSharePcnt) {
      let allowedPrcnt = 100 - this.gDetailDS.bankSharePcnt;
      if (
        Number.parseFloat(
          this.currencyDirectiveFunctions.convertToSimpleValue(event.value)
        ) > allowedPrcnt
      ) {
        notify('The percentage entered is not valid for this agreement type');
        this.gDetailForm.controls['distPcnt'].setValue(
          this.gDetailDS.invstrShare ? this.gDetailDS.invstrShare : 0.0
        );
      }
    }

    let val = event.value.split('.');
    if (val[1] && val[1].length > 10) {
      console.log(event.value, 'PERCENT CONTROL');
      this.gDetailForm.controls['distPcnt'].setValue(
        this.currencyDirectiveFunctions.localizePercenatge(event.value, 10)
      );
    }
    // console.log(event.value,"PERCENT CONTROL");
    // this.gDetailForm.controls['distPcnt'].setValue( this.currencyDirectiveFunctions.localizePercenatge(event.value,10));
  }

  percentageChange(event) {
    if (event.target.value) {
      // debugger
      this.list.push('hello');
      setTimeout(() => {
        this.list.pop();
        if (this.list.length == 0) {
          // debugger
          this.ValidateDealAmount(event);
        }
      }, 1);
    } else {
      this.gDetailForm.controls['distPcnt'].setValue(this.gDetailDS.distPcnt);
      this.gDetailForm.controls['balAmount'].setValue(this.gDetailDS.balAmount);
      this.gDetailForm.controls['amdModeAmount'].setValue(
        this.gDetailDS.amdModeAmount
      );
    }
  }

  feeAmntCalculation = (controlName: any) => {
    this.dealCommon.feeAmntCalculationDist(controlName, this.gDetailForm);
  };

  ShowTransactionLookup = (lookupId: string) => {
    //if (this.isShowTransactionlookup){
    this.j = 0;
    /** setting lookup args with ctrySysSeq */
    this.store.getState().common.csLookupObject.lookupArgs = {
      leSysSeq: this.leSysSeq
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(
      lookupId,
      this.store.getState().common.csLookupObject.lookupArgs
    );
    //    //commentRemoved("Transaction Sys:",this.gDetailDS.tranSysSeq)

    //this.isShowTransactionlookup=false;
  };

  ShowDistributionLookup = (lookupId: string) => {
    //if (this.isShowTransactionlookup){
    this.j = 0;
    /** setting lookup args with ctrySysSeq */
    this.store.getState().common.csLookupObject.lookupArgs = {
      leSysSeq: this.leSysSeq,
      dealType: this.dealType = 'D'
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(
      lookupId,
      this.store.getState().common.csLookupObject.lookupArgs
    );
    //    //commentRemoved("Transaction Sys:",this.gDetailDS.tranSysSeq)

    //this.isShowTransactionlookup=false;
  };
  getHideOrShow() {
    return this.store.getState().common.inputData.hideActionList;
  }

  showDistributionAmendmentEffectsWindow = id => {
    this.showLookupIncreamentAccordionLevel();

    this.ShowLookup(id);
  };

  newComponentload() {
    this.store.dispatch<any>(
      this.commonActions.setInputData(
        'newWindowSysSeq',
        this.store.getState().common.inputData.prntTrxSysSeq
      )
    );
    this.store.dispatch<any>(
      this.commonActions.setInputData('newWindowActionUrl', '/transaction')
    );

    this.windowReference = window.open(
      '',
      '_blank',
      'toolbar=0, width=800, height=400'
    );
    // create the component dynamically
    const factory = this.componentFactoryResolver.resolveComponentFactory(
      TransactionDetailComponent
    );
    const comp: ComponentRef<TransactionDetailComponent> = this.viewContainerRef.createComponent(
      factory
    );
    // in case you also need to inject an input to the child,
    // like the windows reference
    //  comp.instance.someInputField = this.windowReference.document.body;
    // add you freshly baked component on the windows
    this.windowReference.document.body.appendChild(comp.location.nativeElement);
  }

  parentDealDetailScreen = () => {
    this.showLookupIncreamentAccordionLevel();
    if (this.gDetailForm.controls['prntDlType'].value === 'T') {
      this.TransDetailShowLookup('TransDetailLookup');
    } else {
      this.PBDetailShowLookup('pbLookup');
    }
  };

  /**
   * This lookup will Show parent transaction
   * Detail Screen
   */
  TransDetailShowLookup = (lookupId: string) => {
    /** calling the lookup with the given lookupArgs */

    this.store.dispatch<any>(
      this.commonActions.setInputData('CurrentRoute', '')
    );

    // for Transaction Detail
    this.store.dispatch<any>(
      this.commonActions.setInputData(
        'newWindowSysSeq',
        this.store.getState().common.inputData.prntTrxSysSeq
      )
    );

    // for Transaction Detail
    this.store.dispatch<any>(
      this.commonActions.setInputData('newWindowActionUrl', '/transaction')
    );

    // for guarantor
    this.store.dispatch<any>(
      this.commonActions.setInputData(
        'newWindowGuaranterUrl',
        '/transaction/' +
          this.store.getState().common.inputData.prntTrxSysSeq +
          '/guarantor'
      )
    );
    // for collateral
    this.store.dispatch<any>(
      this.transactionActions.getTransDetailLookup(
        '/transaction',
        this.gDetailForm.controls['trxSysSeq'].value
      )
    );

    this.ShowLookup(
      lookupId,
      this.store.getState().common.csLookupObject.lookupArgs
    );
  };

  PBDetailShowLookup = (lookupId: string) => {
    this.store.dispatch<any>(
      this.commonActions.setInputData('CurrentRoute', '')
    );

    // for Transaction Detail
    this.store.dispatch<any>(
      this.commonActions.setInputData(
        'newWindowSysSeq',
        this.store.getState().common.inputData.prntTrxSysSeq
      )
    );

    // for Transaction Detail
    this.store.dispatch<any>(
      this.commonActions.setInputData('newWindowActionUrl', '/partbought')
    );

    this.store.dispatch<any>(
      this.commonActions.setInputData('hideInsertComment', true)
    );
    this.store.dispatch<any>(
      this.commonActions.setInputData('gActionDsPb', [
        {
          prvValue: 1780,
          action: this.corrLocalize(TaskConstant.INSERT_VIEW_COMMENTS)
        },
        {
          prvValue: 1510,
          action: this.corrLocalize(TaskConstant.VIEW_LIMIT_AVAILABILITY)
        }
      ])
    );

    this.store.dispatch<any>(
      this.commonActions.setInputData(
        'pbDetailLookupSysSeq',
        this.store.getState().common.inputData.prntTrxSysSeq
      )
    );

    this.ShowLookup(lookupId);
  };

  viewParentLimitAvailabilityShowLookup = (Id: string) => {
    /** setting the value to property of lookupArgs */

    switch (this.gDetailForm.controls['prntDlType'].value) {
      case 'T':
        this.store.dispatch<any>(
          this.commonActions.setLookupParamData(
            'lacLookupUrl',
            '/transaction/' + this.gDetailForm.controls['trxSysSeq'].value
          )
        );
        //this.store.getState().common.csLookupObject.lookupUrl = '/transaction/' + this.gDetailForm.controls['trxSysSeq'].value;
        break;
      case 'PB':
        // this.store.getState().common.csLookupObject.lookupUrl = '/partbought/' + this.gDetailForm.controls['trxPbSysSeq'].value;
        this.store.dispatch<any>(
          this.commonActions.setLookupParamData(
            'lacLookupUrl',
            '/partbought/' + this.gDetailForm.controls['trxPbSysSeq'].value
          )
        );
        break;
    }
    // //commentRemoved(this.store.getState().common.csLookupObject.lookupUrl);
    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(Id, this.store.getState().common.csLookupObject.lookupArgs);
  };

  viewLimitAvailabilityShowLookup = (Id: string) => {
    /** setting the value to property of lookupArgs */
    // this.store.getState().common.csLookupObject.lookupArgs = {
    //   //   searchedText: this.gDetailForm.controls['sctrName'].value
    //   TransSysSeqForViewLimitAvailabilityLookup: this.store.getState().common
    //     .inputData.sysSeq
    // };
    this.store.dispatch<any>(
      this.commonActions.setLookupParamData(
        'lacLookupUrl',
        '/distribution/' + this.store.getState().common.inputData.sysSeq
      )
    );
    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(Id, this.store.getState().common.csLookupObject.lookupArgs);
  };

  setUnderwriterFieldsBasedOnParent() {
    if (this.gDetailForm.controls['distType'].value === 4) {
      for (let i = 0; i <= this.gridUWListDSClone.length - 1; i++) {
        this.gridUWListDSClone[i].uwCcySysSeq = this.gDetailForm.controls[
          'ccySysSeq'
        ].value;
        this.gridUWListDSClone[i].uwCcyRate = this.gDetailForm.controls[
          'ccyRate'
        ].value;
        this.gridUWListDSClone[i].coverType = this.gDetailForm.controls[
          'coverType'
        ].value;
        this.gridUWListDSClone[i].uwEftvAmount = this.gridUWListDSClone[
          i
        ].uwAmount;
        this.gridUWListDSClone[i].uwEftvAmountCv = this.gridUWListDSClone[
          i
        ].uwAmountCv;
      }
      this.unFormatUWAmountValues();
      // this.gDetailDS.uwPrtcpnt = this.gridUWListDSClone;
    } else {
      // this.gridUWListDSClone = null;
      // this.gridUWListDS = null;
      // this.gDetailDS.uwPrtcpnt = null;
      this.setNulUnderWriterArray();
    }
    this.gDetailDS.uwPrtcpnt = this.gridUWListDSClone;
  }

  unFormatUWAmountValues() {
    if (this.gDetailForm.controls['distType'].value === 4) {
      for (let j = 0; j < this.gridUWListDSClone.length; j++) {
        this.gridUWListDSClone[
          j
        ].uwAmount = this.currencyDirectiveFunctions.convertToSimpleValue(
          this.gridUWListDSClone[j].uwAmount
        );
        this.gridUWListDSClone[
          j
        ].uwAmountCv = this.currencyDirectiveFunctions.convertToSimpleValue(
          this.gridUWListDSClone[j].uwAmountCv
        );
        this.gridUWListDSClone[
          j
        ].uwEftvAmount = this.currencyDirectiveFunctions.convertToSimpleValue(
          this.gridUWListDSClone[j].uwEftvAmount
        );
        this.gridUWListDSClone[
          j
        ].uwEftvAmountCv = this.currencyDirectiveFunctions.convertToSimpleValue(
          this.gridUWListDSClone[j].uwEftvAmountCv
        );
      }
    }
  }

  checkUW100PercentOnDealSave = () => {
    if (this.gDetailForm.controls['distType'].value === 4) {
      let totalPercent = 0;

      totalPercent = this.calculateSumOfRiskCover();
      if (totalPercent > 100 || totalPercent < 100) {
        notify(
          'The sum of Risk Cover percentage should not be LESS / GREATER than 100.',
          'warning',
          2500
        );
        return true;
      } else {
        return false;
      }
    }
  };
  disableFields = () => {
    console.log(
      'deal data ',
      this.store.getState().common.inputData.DealData.contrRefNo
    );
    if (this.store.getState().common.inputData.isDealDistribution) {
      this.gDetailDS.trxSysSeq = this.store.getState().common.inputData.DealData.sysSeq;
      this.gDetailDS.isBidDeal = this.store.getState().common.inputData.DealData.isBidDeal;
      this.bidContrRefNo = this.store.getState().common.inputData.DealData.contrRefNo;
    }

    // this.bidContrRefNo = this.store.getState().common.inputData.DealData.contrRefNo;
    this.gDetailDS.bidTrxDistSysSeq = this.gDetailDS.sysSeq;

    this.gDetailDS.sysSeq = '';
    this.gDetailDS.status = '';
    this.gDetailDS.statusDescr = '';
    this.gDetailDS.secStatus = '';
    this.gDetailDS.secStatusDescr = '';
    this.disableFieldsForBid = true;
    this.fromPendingNotification = false;
  };

  defaultRadioCheck = e => {
    //commentRemoved(e);
    //commentRemoved(this.dxUWDataList);

    let moRdo = document.getElementsByName('rdoUW');
    // console.log(this.gridUWListDS.uwCpSysSeq);
    // abc.checked = true;
    this.store.dispatch(
      this.commonActions.setInputData(
        'UWsysseqForLAC',
        '/' + this.gridUWListDSClone[0].uwCpSysSeq
      )
    );
  };
  // Deal Locking mechanism
  //Add Deallock while acquire any type of lock
  addDealLockData(lockid: number) {
    //debugger
    let gDealLock = new Object() as DealLock;
    if (this.store.getState().common.inputData.sysSeq !== 0) {
      gDealLock.trxPbSysSeq = null;
      gDealLock.trxDistSysSeq = null;
      gDealLock.sysSeq = 0;
      gDealLock.trxSysSeq = null;
      gDealLock.trxDistAmndSysSeq = this.gDetailDS.sysSeq;
      gDealLock.lockId = lockid;
      gDealLock.dlTypeSysSeq = 1;
      this.userData$.subscribe(usrData => {
        gDealLock.lockBySysSeq = usrData.sysSeq;
      });
      gDealLock.expireOn = new Date();
      gDealLock.lockOn = new Date();
      this.store.dispatch<any>(this.commonActions.addDealLockRecord(gDealLock));
    }
  }
  cancel = () => {
    this.store.dispatch<any>(this.commonActions.setIsNewFromMenu(false));
    this.submitted = false;
    this.store.dispatch<any>(this.commonActions.errormsg(null));
    if (this.dealSysSeq != undefined) {
      //on cancel record release parent deal lock
      this.store.dispatch<any>(
        this.commonActions.releaseParentDealLock(this.dealSysSeq)
      );
    }
    if (this.gIsNew) {
      this.store.dispatch<any>(this.commonActions.isNewRecord(false));
      this.showGrid();
      this.store.dispatch<any>(
        this.menuActions.setCurrentFldrKey('operationsEnteredDistributionAmend')
      );
    }
    this.showAccordians();
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  };
  /** The ngOnDestroy function is one of an Angular component's life-cycle methods.
   *A lifecycle hook that is called when a directive, pipe, or service is destroyed.
   *Use for any custom cleanup that needs to occur when the instance is destroyed.
   *This method destroy DetailDataSet and lookuphost, and unsubcribe the NewRecord,
   * DetailDataSet,AutoLookupDataSet and LookupResultSet of detail-component
   */
  ngOnDestroy() {
    this.store.dispatch<any>(
      this.transactionAction.setInputData('FromDistForAccordian', false)
    );
    // ////commentRemoved!');
    this.store.dispatch<any>(
      this.commonActions.setInputData('IsLimitAcces', false)
    );
    if (this.msgSubscriber) {
      this.msgSubscriber.unsubscribe();
    }
    if (this.limitExceptionWindowSubscriber) {
      this.limitExceptionWindowSubscriber.unsubscribe();
    }
    if (this.approvalSubscriber) {
      this.approvalSubscriber.unsubscribe();
    }
    if (this.errorSubscriber) {
      this.errorSubscriber.unsubscribe();
    }
    this.setInputData('distLookupPrams', '');
    super.ngOnDestroy();
    this.userData$.unsubscribe();
    if (this.obDealInfo) {
      this.obDealInfo.unsubscribe();
    }
    // this.cpViewMoreDataSource.unsubscribe();
    this.detailGrid$.unsubscribe();
    this.isNewRecord$.unsubscribe();
    this.sysParams$.unsubscribe();
    this.lookupResultSet1$.unsubscribe();
    // this.isNewDistRecord$.unsubscribe();
    this.detailDS$.unsubscribe();
    this.autoLookupDS$.unsubscribe();
    this.$errorMsg.unsubscribe();
    if (this.obLookupResultSet) {
      this.obLookupResultSet.unsubscribe();
    }

    if (this.obDealType) {
      this.obDealType.unsubscribe();
    }
    this.store.dispatch<any>(
      this.commonActions.setInputData('dlDistReqstSysSeq', '')
    );
    this.store.dispatch(
      this.commonActions.setInputData('isDealDistribution', false)
    );

    this.store.dispatch(
      this.commonActions.resetLoadedDetail()
      // this.transactionAction.setDistUWGridData({})
    );

    this.store.dispatch(this.transactionAction.setDistUWGridData(''));
  }
  lookupResultSetData() {
    this.obLookupResultSet = this.lookupResultSet$.subscribe(data => {
      if (data !== 'lookupResultSet' && this.j === 0) {
        this.j = 1;
        if (this.store.getState().common.inputData.bidValue == 1) {
          this.gDetailForm.controls['isReserveReq'].setValue(1);
          this.gDetailForm.controls['isReserveReq'].disable();
        }

        this.obDealType = this.isDealType$.subscribe(dealT => {
          if (data.gernalSysSeq != undefined) {
            this.dealSysSeq = data.gernalSysSeq; // for cancel release parentdeallock
            this.distPrntSysSeq = data.gernalSysSeq;

            this.gDetailForm.controls['trxSysSeq'].setValue(data.trxSysSeq);
            this.gDetailForm.controls['trxPbSysSeq'].setValue(null);
            debugger;
            if (dealT == 'T') {
              this.gDetailForm.controls['prntDlType'].setValue('T');
              this.addParentDealLockData(data.gernalSysSeq, null);
              this.store.dispatch<any>(
                this.transactionAction.getDealInfo(
                  OperationCommonEnums.TRANSACTION_DIST_URL,
                  data.trxSysSeq
                )
              );
            } else if (dealT == 'PB') {
              this.gDetailForm.controls['trxPbSysSeq'].setValue(
                data.gernalSysSeq
              );
              this.gDetailForm.controls['trxSysSeq'].setValue(null);
              this.gDetailForm.controls['prntDlType'].setValue('PB');
              this.addParentDealLockData(null, data.gernalSysSeq);
              this.store.dispatch<any>(
                this.transactionAction.getDealInfo(
                  OperationCommonEnums.PARTICIPATION_DIST_URL,
                  data.gernalSysSeq
                )
              );
            }
          }
        });
        if (data.gernalSysSeq !== undefined) {
          this.store.dispatch<any>(
            this.transactionAction.getDistDetailGrid(
              OperationCommonEnums.DISTRIBUTION_AMD,
              data.gernalSysSeq
            )
          );
        }
        if (this.isCreateRecord) {
          debugger;
          this.obDealInfo = this.dealInfo$.subscribe(dealData => {
            if (dealData) {
              if (
                this.gDetailForm.controls['prntDlType'].value == 'T' &&
                this.isCreateRecord
              ) {
                this.prntOrigExposureDate = dealData.origStDate;
                this.gDetailForm.controls['origStDate'].setValue(
                  this.datePipe.transform(dealData.origStDate, 'yyyy-MM-dd')
                );
                this.gDetailForm.controls['stDate'].setValue(
                  this.datePipe.transform(dealData.stDate, 'yyyy-MM-dd')
                );
                this.dealBalanceAmount = dealData.maxTrxAmount;
                this.gDetailForm.controls['maxTrxAmount'].setValue(
                  dealData.maxTrxAmount
                );
                this.gDetailForm.controls['isBidDeal'].setValue(
                  dealData.isBidDeal
                );
                if (dealData.isBidDeal == 1) {
                  this.isBidDeal = true;
                } else {
                  this.isBidDeal = false;
                }
                console.log('>>>This isBidDeal: ', dealData.isBidDeal);
                this.prntMaturityDate = new Date(dealData.matDate);
                this.gDetailForm.controls['stDate'].setValue(
                  this.datePipe.transform(dealData.stDate, 'yyyy-MM-dd')
                );
                this.gDetailForm.controls['matDate'].setValue(
                  this.datePipe.transform(dealData.matDate, 'yyyy-MM-dd')
                );
              } else if (this.isCreateRecord) {
                this.dealBalanceAmount = dealData.partBoughtamount;
                this.gDetailForm.controls['maxTrxAmount'].setValue(
                  dealData.partBoughtamount
                );
                this.gDetailForm.controls['maxTrxAmountCv'].setValue(
                  dealData.partBoughtamountCv
                );
                this.prntPurchaseDte = dealData.purchaseDate;
                // this.gDetailForm.controls['stDate'].setValue(
                //   this.datePipe.transform(
                //     dealData.origPurchaseDate,
                //     'yyyy-MM-dd'
                //   )
                // );
                this.prntMaturityDate = new Date(dealData.purchaseMatDate);
                this.gDetailForm.controls['stDate'].setValue(
                  this.datePipe.transform(dealData.purchaseDate, 'yyyy-MM-dd')
                );
                this.gDetailForm.controls['origStDate'].setValue(
                  this.datePipe.transform(dealData.purchaseDate, 'yyyy-MM-dd')
                );
                this.gDetailForm.controls['matDate'].setValue(
                  this.datePipe.transform(
                    dealData.purchaseMatDate,
                    'yyyy-MM-dd'
                  )
                );
                if (dealData.isBidDeal == 1) {
                  this.isBidDeal = true;
                } else {
                  this.isBidDeal = false;
                }
              }

              this.gDetailForm.controls['ccyCode'].setValue(dealData.ccyCode);
              this.gDetailForm.controls['ccyRate'].setValue(dealData.ccyRate);
              this.gDetailForm.controls['brSysSeq'].setValue(
                dealData.branchSysSeq
              );
              this.gDetailForm.controls['coverType'].setValue(
                dealData.incdntDlIndctr
              );

              // this.dealBalanceAmount = dealData.maxTrxAmount;
              //this.gDetailForm.controls['amount'].setValue(  dealData.balAmount*(this.gDetailForm.controls['distPcnt'].value/100));
              // this.gDetailForm.controls['maxTrxAmount'].setValue(
              //   dealData.maxTrxAmount
              // );
              //   this.gDetailForm.controls['amount'].setValue(dealData.maxTrxAmount);
              //  this.gDetailForm.controls['balAmount'].setValue(dealData.maxTrxAmount);

              this.updateCounterValue();
            }
          });
        }
      }
    });
  }
  addParentDealLockData(trxSysSeq: number, trxPBSysSeq: number) {
    let gDealLock = new Object() as DealLock;
    gDealLock.trxPbSysSeq = trxPBSysSeq;
    gDealLock.trxDistSysSeq = null;
    gDealLock.sysSeq = 0;
    gDealLock.trxSysSeq = trxSysSeq;

    gDealLock.lockId = DeallockConstant.PARENT_LOCK;
    if (trxPBSysSeq) {
      gDealLock.dlTypeSysSeq = DealTypeConstants.PB;
    } else {
      gDealLock.dlTypeSysSeq = DealTypeConstants.T;
    }

    this.userData$.subscribe(usrData => {
      gDealLock.lockBySysSeq = usrData.sysSeq;
    });
    gDealLock.expireOn = new Date();
    gDealLock.lockOn = new Date();
    this.store.dispatch<any>(
      this.commonActions.addParentDealLockRecord(gDealLock)
    );
  }

  amendMode(event) {
    console.log(event, 'amend mode');
    if (event.itemData.id === 1) {
      this.isIncreased = true;
    } else {
      this.isIncreased = false;
    }
    this.calculatePercentFromIncDecAmount();
  }
  amendModeAmount() {
    let insCcyAmount = this.currencyDirectiveFunctions.convertToSimpleValue(
      this.gDetailForm.controls['amount'].value
    );
    // this.ValidateDealAmount(this.dxAmount.nativeElement);

    let amndAmountIns = parseInt(insCcyAmount);
    let amndAmount = parseInt(this.gDetailForm.controls['balAmount'].value);
    if (amndAmount > amndAmountIns) {
      // console.log(event.target.value,'value')
      let sumAmndAmount = amndAmount - amndAmountIns;

      // this.gDetailForm.controls['balAmount'].setValue(
      //   this.currencyDirectiveFunctions.convertToSimpleValue(sumAmndAmount)
      // );

      this.gDetailForm.controls['amdModeAmount'].setValue(
        this.currencyDirectiveFunctions.localizeAmount(sumAmndAmount, 2)
      );
      this.gDetailForm.controls['amdMode'].setValue(1);
    } else if (amndAmount < amndAmountIns) {
      let diffAmndAmount = amndAmountIns - amndAmount;

      this.gDetailForm.controls['amdModeAmount'].setValue(
        this.currencyDirectiveFunctions.localizeAmount(diffAmndAmount, 2)
      );
      this.gDetailForm.controls['amdMode'].setValue(2);
    }
    console.log(this.gDetailForm.controls['balAmount'].value, 'balAmount');
    let calAmt = this.gDetailForm.controls['balAmount'].value;
    this.gDetailForm.controls['balAmount'].setValue(
      this.currencyDirectiveFunctions.localizeAmount(calAmt, 2)
    );
  }

  calculatePercentFromIncDecAmount() {
    // debugger
    let totalAmount = parseInt(
      this.currencyDirectiveFunctions.convertToSimpleValue(
        this.gDetailForm.controls['maxTrxAmount'].value
      )
    );

    let distAmount = parseInt(
      this.currencyDirectiveFunctions.convertToSimpleValue(
        this.gDetailForm.controls['amount'].value
      )
    );

    let amendAmount = parseInt(
      this.currencyDirectiveFunctions.convertToSimpleValue(
        this.gDetailForm.controls['amdModeAmount'].value
      )
    );
    if (this.isIncreased) {
      let sumAmount = distAmount + amendAmount;
      let calPer = (sumAmount / totalAmount) * 100;
      this.gDetailForm.controls['distPcnt'].setValue(calPer);
      // this.gDetailForm.controls['balAmount'].setValue(sumAmount);

      this.gDetailForm.controls['balAmount'].setValue(
        this.currencyDirectiveFunctions.localizeAmount(sumAmount, 2)
      );

      if (calPer > 100) {
        notify('Amended Insurance Amount Cannot be > Parent deal Amount');
        this.gDetailForm.controls['distPcnt'].setValue(this.gDetailDS.distPcnt);
        this.gDetailForm.controls['balAmount'].setValue(
          this.gDetailDS.balAmount
        );
        this.gDetailForm.controls['amdModeAmount'].setValue(
          this.gDetailDS.amdModeAmount
        );
      }
    } else {
      let difAmount = distAmount - amendAmount;
      let calPer = (difAmount / totalAmount) * 100;
      this.gDetailForm.controls['distPcnt'].setValue(calPer);
      // this.gDetailForm.controls['balAmount'].setValue(difAmount);

      this.gDetailForm.controls['balAmount'].setValue(
        this.currencyDirectiveFunctions.localizeAmount(difAmount, 2)
      );
      if (difAmount < 0) {
        notify('Amended Insurance Amount Cannot be <= 0');
        this.gDetailForm.controls['distPcnt'].setValue(this.gDetailDS.distPcnt);
        this.gDetailForm.controls['balAmount'].setValue(
          this.gDetailDS.balAmount
        );
        this.gDetailForm.controls['amdModeAmount'].setValue(
          this.gDetailDS.amdModeAmount
        );
      }
      if (this.gDetailForm.controls['balAmount'].value <= 0) {
        notify('Amended Insurance Amount Cannot be <= 0');
        this.gDetailForm.controls['distPcnt'].setValue(this.gDetailDS.distPcnt);
        this.gDetailForm.controls['balAmount'].setValue(
          this.gDetailDS.balAmount
        );
        this.gDetailForm.controls['amdModeAmount'].setValue(
          this.gDetailDS.amdModeAmount
        );
        console.log('Zero hai');
      }
    }
  }
  calculateSelectedRow = options => {
    // let totalSumUWAmountCv = 0;

    if (options.name === 'customizeSumUWAmountCv') {
      if (options.summaryProcess === 'start') {
        options.totalValue = 0;
      } else if (options.summaryProcess === 'calculate') {
        options.totalValue =
          Number.parseInt(
            this.commonActions.convertToSimpleValue(options.totalValue)
          ) +
          Number.parseInt(
            this.commonActions.convertToSimpleValue(options.value.uwAmountCv)
          );
        options.totalValue = this.currencyDirectiveFunctions.localizeAmount(
          options.totalValue,
          2
        );
      }
    }
    if (options.name === 'customizeSumUWAmount') {
      if (options.summaryProcess === 'start') {
        options.totalValue = 0;
      } else if (options.summaryProcess === 'calculate') {
        options.totalValue =
          Number.parseInt(
            this.commonActions.convertToSimpleValue(options.totalValue)
          ) +
          Number.parseInt(
            this.commonActions.convertToSimpleValue(options.value.uwAmount)
          );
        options.totalValue = this.currencyDirectiveFunctions.localizeAmount(
          options.totalValue,
          2
        );
      }
    }
  };
  // hideAccordians() {
  //   this.store.dispatch<any>(
  //     this.commonActions.setInputData('hideAccordianHtml', true)
  //   );
  //   if (this.dataGrid && this.dataGrid.instance) {
  //     this.dataGrid.instance.refresh();
  //   }
  //   this.hideExposureAccordionBasedOnStatus = true;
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
  //   this.hideExposureAccordionBasedOnStatus = false;
  //   this.isHidden = true;
  //   this.isExpand = false;
  //   this.selectindex = '0';
  // }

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

    this.selectindex = '1';
  }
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
