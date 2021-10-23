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

import { Distribution } from '../distribution';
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
import {
  DealTypeEnums,
  OperationCommonEnums
} from '../../../../common/enums-constants/operation-common.enums';
import { ReboundRequestPopupComponent } from '../../common/comment/rebound-request-popup/rebound-request-popup.component';
import { ApprovedExceptionsComponent } from '../../common/approved-exceptions/approved-exceptions.component';
import { ParticipationBoughtDetailLookupComponent } from '../../participation-bought/participation-bought-detail-lookup/participation-bought-detail-lookup.component';
import { LacCheckComponent } from 'app/modules/limits/component/limitAvailabilityCheck/lac-check/lac-check.component';
import { AccordianItemComponent } from 'app/modules/common/components/accordian-item/accordian-item.component';
import { DealSummaryLookupComponent } from '../../common/deal-summary-lookup/deal-summary-lookup.component';
import { DistributionDetailLookupComponent } from './distribution-detail-lookup/distribution-detail-lookup.component';
import { DistributionAmendmentDetailLookupComponent } from '../../distribution-amendment/distribution-amendment-detail-lookup/distribution-amendment-detail-lookup.component';
import { DealDetailCommon } from '../../common/deal-detail-common';
@Component({
  selector: 'corr-distribution-detail',
  templateUrl: './distribution-detail.component.html',
  styleUrls: ['./distribution-detail.component.scss'],
  providers: [DatePipe, DecimalPipe]
})
export class DistributionDetailComponent extends DealDetailCommon<Distribution>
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
  isShowAccordianItem: boolean = false;
  isShowAccordianItemOnApproved: boolean = false;
  private localizeDetailData: any;
  detailLocalizeAmountMap = {};
  private limitExceptionWindowSubscriber: any;
  private msgSubscriber;
  obLookupResultSet: any;
  obDealType: any;
  obDealInfo: any;
  private openParentLookup: any = false;
  parentDistExposureDate: any;
  parentDistMatDate: any;
  parentTransExposureDate: any;
  parentTransMatDate: any;
  parentTransBalAmount: any;
  private errorForBidStDateCheck: any = { isError: false, message: '' };
  private errorForBidMatCheck: any = { isError: false, message: '' };
  private errorForPrntTransMatDateCheck: any = { isError: false, message: '' };
  private errorForPrntTransStDateCheck: any = { isError: false, message: '' };
  dealTypeCond;
  amndSysSeq;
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
  isgridDisabled: boolean;
  gridListDS: any;
  gridUWListDS: any;
  gridUWListDSClone: any;
  lookupControlsMAp: any = {};
  insertCommentFields: any;
  insertCommentControls: any;
  viewCommentControls: any;
  viewCommentFields: any;
  transDetailControls: any;
  transDetailFields: any;
  directiveValues: any;
  accordionSelectedItems: any;
  bussinessValidationSubmit: boolean;
  private hideOrShowLookupButton: boolean;
  isRebndWithRsrveDisableRiskCover = false;
  isCreateRecord = true;
  isdlDistReq = false;
  isShowTransactionlookup: boolean;
  isBackFromlookup: boolean;
  cpViewMoreDataSource: any;
  uwCurrentSysSeq: any;
  first: boolean = true;
  parentCPSysSeq: number;
  isContingent: boolean = false;
  isInsurer = false;
  currentUserSysSeq: any; // this is for locking mechanism
  isDetailLock: boolean;
  detailLockScreenMessage: string; //lockbyotheruser message
  private step = 1;
  private exposureGridDirectiveValues: any;
  //fields to filter Cp lookup
  is_Insurer = 0;
  is_Gntr = 0;
  is_Participation = 0;

  private reboundCommentControls: any;
  private reboundCommentFields: any;

  isUnderWriter = false; // Hide/Show underwriter accordion
  isBidDeal: boolean;
  hideOrShowApprovalDetails: boolean;
  approvalSubscriber: any;
  isDistTypeDisabled: boolean;
  private localizedZero: any;
  hideAndShowFields: boolean;

  dealList: any; // in the case of isbid=true
  bidContrRefNo: any;
  prntDealAmndSysSeq: any;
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
    this.dealCommon = new DealCommonComponent();
    this.dealCommon.setCurrencyDirective(this.currencyDirectiveFunctions);
    this.isNewRecord$.subscribe(data => {
      if (data) {
        this.createBubbleBar();
        this.hideAccordians();
      } else {
        this.showAccordians();
      }
    });
    //work for accordian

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
    this.gObjName = 'DISTRIBUTION';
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
      if (dataoriginal) {
        // debugger
        const data = dataoriginal[dataoriginal.length - 1];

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
          // debugger;
          this.gDetailDS = data;
          this.hideApprovedAccordian();

          console.log('parent dist ', data);
          this.parentDistExposureDate = data.stDate;
          this.parentDistMatDate = data.matDate;
          this.store.dispatch<any>(
            this.transactionAction.setInputData('FromDist', true)
          );

          this.store.dispatch<any>(
            this.transactionAction.setInputData('TransactionDataDist', data)
          );
          this.selectedIndex = 1;
          this.selectindex = '1';
          this.createBubbleBar();
          this.Down(1);
          this.getApprovalDetails(this.gDetailDS.status);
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
            this.setBidValues();
          }
          // debugger;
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
            // debugger;
            this.store.dispatch<any>(
              this.transactionAction.getDistributionExposureGrid(
                OperationCommonEnums.DISTRIBUTION_URL,
                data.sysSeq,
                this.uwCurrentSysSeq // selected UWriter cpSysSeq send in case of Contingent. other wise send -1 based on Asad's requirement
              )
            );
          }
          // console.log(this.gDetailDS.sysSeq, 'distsys');
          //commentRemoved(this.gDetailDS, 'gDetail');

          if (
            data &&
            data.trxSysSeq != undefined &&
            this.gDetailDS.prntDlType == 'T'
          ) {
            this.store.dispatch<any>(
              this.transactionAction.getDistDetailGrid(
                OperationCommonEnums.DISTRIBUTION_URL,
                data.trxSysSeq
              )
            );
            // this.dataGrid.instance.refresh();
          }
          if (
            this.gDetailDS.trxAmdSysSeq &&
            this.gDetailDS.prntDlType == 'TA'
          ) {
            // debugger
            this.store.dispatch<any>(
              this.transactionAction.getDistDetailGrid(
                OperationCommonEnums.DISTRIBUTION_URL,
                this.gDetailDS.trxAmdSysSeq
              )
            );
            // this.dataGrid.instance.refresh();
          }
        }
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

  /**
   *The ngOnInit function is one of an Angular component's life-cycle methods.
   *Life cycle methods (or hooks) in Angular components allow you to run a piece
   *of code at different stages of the life of a component.
   *The ngOnInit method is called shortly after the component is created.
   *This method contains distribution component like initialize default variables,
   *initialize drop down list like DistTypeList,DistAsList,riskCoverList
   * we initialize all lookup component and form a list
   *
   */
  ngOnInit() {
    // debugger;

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
    this.dealList = this.getDealList();
    this.selectedIndex = 1;
    this.sysParams$.subscribe(paramdata => {
      this.counterCcyCode = paramdata.sbcCode;
    });
    // Clear reference of Lookup Fix ref Bug #749
    this.clearHostReference$.subscribe(isRefClear => {
      if (isRefClear) {
        this.lookupHost.viewContainerRef.clear();
      }
    });

    this.multiple = false;
    this.gDetailDS = new Object() as Distribution;
    this.approvalData = new Object() as ApprovalDetailDto;
    this.initializeDataSet();
    this.getDetail();
    this.moveToGridOnActionPrfrm();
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
    debugger;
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
      // debugger;
      this.dealDistRequestData(
        prntdealSysSeq,
        this.prntDealAmndSysSeq,
        prntDealType
      );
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

    this.TransTargetControls = 'gernalSysSeq,trxAmdSysSeq,pbamendSysSeq';
    this.TransTargetFields = 'sysSeq,transAmendSysSeq,pbamendSysSeq';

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
        lookupUrl: '/transaction/validation',
        targetControls: this.TransTargetControls,
        targetFields: this.TransTargetFields
      }),
      new ComponentItem('parentLookup', DistributionDetailLookupComponent, {
        lookupUrl: '/distribution',
        targetControls: '',
        targetFields: ''
      }),
      new ComponentItem(
        'amendmentLookup',
        DistributionAmendmentDetailLookupComponent,
        {
          lookupUrl: '/distributionamendment',
          targetControls: '',
          targetFields: ''
        }
      ),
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
      }),
      new ComponentItem('bidSummaryLookup', DealSummaryLookupComponent, {
        lookupUrl: '',
        targetControls: '',
        targetFields: ''
      })
    ];

    this.obDealInfo = this.dealInfo$.subscribe(dealData => {
      // ////commentRemoved
      if (dealData) {
        // debugger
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
        debugger;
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

    this.distUWGridData$.subscribe(uwData => {
      // debugger;
      if (uwData != '' && uwData != undefined) {
        this.gridUWListDS = uwData.corrdata;
        this.gridUWListDSClone = uwData.corrdata;
        // debugger;
        if (uwData.corrdata && uwData.corrdata.length > 0) {
          this.uwCurrentSysSeq = uwData.corrdata[0].uwCpSysSeq;
        }
      }
    });
    this.isCreateRecord = true;
    // this.isNewDistRecord$.subscribe(distRec => {
    //   if (distRec) {
    //     this.ShowTransactionLookup('TransactionLookup');
    //     // this.isCreateRecord = false;
    //     this.store.dispatch<any>(
    //       this.transactionAction.setIsNewDistRecord(false)
    //     );
    //   }
    // });
    //debugger

    // //commentRemoved(
    //   '>> In dist isDealDistribution:',
    //   this.store.getState().common.inputData.isDealDistribution
    // );
    //   //  //commentRemoved(this.isDealDist);

    this.isShowTransactionlookup = true;
    this.isNewRecord$.subscribe(newRecord => {
      if (newRecord) {
        this.isDistTypeDisabled = false;
        //  debugger;
        if (!this.store.getState().common.inputData.isDealDistribution) {
          this.isShowTransactionlookup = true;
          this.ShowTransactionLookup('TransactionLookup');
          //   this.obLookupResultSet.unsubscribe();
        }
        this.gDetailForm.controls['isFunded'].setValue(0);
        this.isInsurer = true;
        this.isgridDisabled = true;
        // this.isCreateRecord = false;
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
  }

  ngAfterViewInit(): void {
    // debugger;
    //work for accordian
    // this.store.dispatch<any>(
    //   this.transactionAction.setInputData('FromDist', true)
    // );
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
  showDealAmendments(isreturn?) {
    console.log(isreturn, 'ISRETURN');
    if (isreturn) {
      return;
    }
    this.store.dispatch<any>(
      this.commonActions.setInputData('fromDistribution', true)
    );
    this.openParentLookup = true;
    this.store.dispatch<any>(this.commonActions.setLoadVisibleTemp(true));
    this.store.dispatch(
      this.commonActions.setInputData('gActionDsDA', [
        {
          prvValue: 1510,
          action: this.corrLocalize(TaskConstant.VIEW_LIMIT_AVAILABILITY)
        }
      ])
    );
    this.store.dispatch<any>(
      this.commonActions.getAmendmentLookupGrid(
        this.gDetailDS.sysSeq,
        '/distributionamend/distributions',
        'DA'
      )
    );
  }

  showLinkedDeals(from, isreturn?) {
    if (isreturn) {
      return;
    }
    this.store.dispatch<any>(
      this.commonActions.setInputData('fromDistribution', true)
    );
    let isDetached = -1;
    let url = '/distribution/parentlookupgrid';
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
        'D'
      )
    );
    // this.ShowLookup('pbLookup');
  }

  moveToGridOnActionPrfrm() {
    this.errorSubscriber = this.$errorMsg.subscribe(msg => {
      if (msg != null) {
        let isMoveToGrid = this.store.getState().common.inputData.isMoveToGrid;
        let isShowSavePopup = this.store.getState().common.inputData
          .isShowSavePopup;

        // if (msg.includes('distLookupGridLoaded')) {
        //   let sysSeq = this.gDetailDS.gernalSysSeq;

        //   if (sysSeq) {
        //     this.store.dispatch<any>(
        //       this.commonActions.setInputData(
        //         'parentCcyCode',
        //         this.gDetailDS.ccyName
        //       )
        //     );
        //     if (this.gDetailDS.prntDlType === 'T') {

        //       this.store.dispatch<any>(this.transactionAction.isDealType(true));
        //       this.store.dispatch<any>(
        //         this.transactionAction.getDealInfo(
        //           OperationCommonEnums.TRANSACTION_DIST_URL,
        //           sysSeq
        //         )
        //       );
        //     } else if (this.gDetailDS.prntDlType === 'PB')
        //     {
        //       this.store.dispatch<any>(this.transactionAction.isDealType(false));
        //       this.store.dispatch<any>(
        //         this.transactionAction.getDealInfo(
        //           OperationCommonEnums.PARTICIPATION_DIST_URL,
        //           sysSeq
        //         )
        //       );
        //     }
        //     this.store.dispatch<any>(
        //       this.transactionAction.getDistDetailGrid('/distribution', sysSeq)
        //     );
        //   }
        //   this.ShowLookup('distLookup');
        //   this.store.dispatch<any>(this.commonActions.errormsg(''));
        //   return;
        // }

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
            this.transactionAction.getTransDetailLookup('/distribution', sysSeq)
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
              '/distributionamend',
              sysSeq
            )
          );

          this.ShowLookup(
            'amendmentLookup',
            this.store.getState().common.csLookupObject.lookupArgs
          );

          this.store.dispatch<any>(this.commonActions.errormsg(''));

          return;
        }

        if (msg === 'Added successfully.' && isShowSavePopup) {
          this.ShowDialogBoxOnSaveRecord();
          this.store.dispatch<any>(
            this.commonActions.setInputData('isShowSavePopup', false)
          );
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
      distRefNo: [
        this.gDetailDS.distRefNo || '',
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
      bidDetchAmountCv: [this.gDetailDS.bidDetchAmountCv || this.localizedZero],
      bidDetchAmount: [this.gDetailDS.bidDetchAmount || this.localizedZero],
      bidTrxDistSysSeq: [this.gDetailDS.bidTrxDistSysSeq],
      isDetached: [this.gDetailDS.isDetached || 0],
      isBidDeal: [this.gDetailDS.isBidDeal || 0],
      trxAmdSysSeq: [this.gDetailDS.trxAmdSysSeq || ''],
      pbAmdSysSeq: [this.gDetailDS.pbAmdSysSeq || ''],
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
      trxPbAmdSysSeq: [this.gDetailDS.pbamendSysSeq],
      versionNo: [this.gDetailDS.versionNo],
      gernalSysSeq: [this.gDetailDS.gernalSysSeq],
      transAmendSysSeq: [this.gDetailDS.transAmendSysSeq],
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
      lstActnStatus: [this.gDetailDS.lstActnStatus || ''],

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
      trxType: ['D'],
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
    this.enableOrDisableFormBasedOnStatus();
    // this.toggleConditionBasedonDistType();
    //   this.enableOrDisableFormBasedOnStatus();
    // this.hideOrShowExposureAccordion();
    this.distTypeSelection();
    // this.calculateAmount();
  };

  toggleConditionBasedonDistType = () => {
    // debugger;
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

  getSelectActions(status) {
    const newAction = super.getSelectActions(status);
    let fldrCode = this.store.getState().menu.currentfFldrCod;

    if (newAction.length > 2) {
      // newAction.push({
      //   prvValue: 1510,
      //   action: this.corrLocalize('viewLimitAvailability')
      // });
      // newAction.push({
      //   prvValue: 720,
      //   action: this.corrLocalize('viewApprovedExceptions')
      // });

      newAction.push({
        prvValue: -9799,
        action: this.corrLocalize('backtopreviousscreen')
      });
      let newActionlist = this.getActionListBasedOnFolderCode(
        newAction,
        fldrCode
      );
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

  setBidValues = () => {
    if (this.store.getState().common.inputData.isDealDistribution) {
      this.gDetailDS.trxSysSeq = this.store.getState().common.inputData.DealData.sysSeq;
      this.gDetailDS.isBidDeal = this.store.getState().common.inputData.DealData.isBidDeal;
      // this.bidContrRefNo = this.store.getState().common.inputData.DealData.contrRefNo;
      this.bidContrRefNo = this.gDetailDS.distRefNo;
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

  delete = () => {
    //////commentRemoved

    // this.store.dispatch<any>(this.commonActions.deleteRecord());
    ////commentRemoved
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
      this.store.dispatch<any>(this.commonActions.setIsNewFromMenu(false));
    });

    // notify('Deleted successfully', 'success', 3000);
  };

  //Add Deallock while acquire any type of lock
  addDealLockData(lockid: number) {
    //debugger
    let gDealLock = new Object() as DealLock;
    if (this.store.getState().common.inputData.sysSeq !== 0) {
      gDealLock.trxPbSysSeq = null;
      gDealLock.trxDistSysSeq = this.gDetailDS.sysSeq;
      gDealLock.sysSeq = 0;
      gDealLock.trxSysSeq = null;
      gDealLock.lockId = lockid;
      gDealLock.dlTypeSysSeq = DealTypeConstants.D;
      this.userData$.subscribe(usrData => {
        gDealLock.lockBySysSeq = usrData.sysSeq;
      });
      gDealLock.expireOn = new Date();
      gDealLock.lockOn = new Date();
      this.store.dispatch<any>(this.commonActions.addDealLockRecord(gDealLock));
    }
  }

  feeAmntCalculation = (controlName: any) => {
    this.dealCommon.feeAmntCalculationDist(controlName, this.gDetailForm);
  };

  /**
   * Overide cancel method when we enter new record.
   * on cancel call it return to main grid component and make isnewRecord false
   */
  // cancel = () => {
  //   if (this.gIsNew) {
  //     this.store.dispatch<any>(this.commonActions.isNewRecord(false));
  //     // this.gIsNew = false;
  //     this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
  //     this.showGrid();
  //     this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  //   }
  // };

  parentDealDetailScreen = () => {
    this.showLookupIncreamentAccordionLevel();
    if (this.gDetailForm.controls['prntDlType'].value === 'T') {
      this.TransDetailShowLookup('TransDetailLookup');
    } else {
      this.PBDetailShowLookup('pbLookup');
    }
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
  /**
   * This function is specifically for transaction lookup,
   * lookupid get the unique id for lookup
   * @param {lookupId}
   *  get the record status in params
   * @param {createNewrecord}
   * In this function subscribe lookup Resultset, get some data from them,
   * and send call to grid and parent detail correspond to lookup selection 'T' or 'PB'
   */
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

  dealDistRequestData(gernalSysSeq, prntDealSysSeq, dealType) {
    debugger;
    if (gernalSysSeq != undefined) {
      this.gDetailForm.controls['trxSysSeq'].setValue(gernalSysSeq);
      this.gDetailForm.controls['trxPbSysSeq'].setValue(null);
      //this.DealType=this.store.getState().common.inputData.isDealType;
      // ////commentRemoved
      if (dealType == 'T') {
        this.gDetailForm.controls['prntDlType'].setValue('T');

        this.store.dispatch<any>(
          this.transactionAction.getDealInfo(
            OperationCommonEnums.TRANSACTION_DIST_URL,
            gernalSysSeq
          )
        );
      } else if (dealType == 'TA') {
        this.gDetailForm.controls['prntDlType'].setValue('TA');
        this.gDetailForm.controls['trxSysSeq'].setValue(null);
        this.gDetailForm.controls['trxPbSysSeq'].setValue(null);
        this.store.dispatch<any>(
          this.transactionAction.getDealInfo(
            OperationCommonEnums.TRANSACTION_AMND_DIST_URL,
            gernalSysSeq
          )
        );
      } else if (dealType == 'PB') {
        this.gDetailForm.controls['trxPbSysSeq'].setValue(gernalSysSeq);
        this.gDetailForm.controls['trxSysSeq'].setValue(null);
        this.gDetailForm.controls['prntDlType'].setValue('PB');
        this.store.dispatch<any>(
          this.transactionAction.getDealInfo(
            OperationCommonEnums.PARTICIPATION_DIST_URL,
            gernalSysSeq
          )
        );
      } else if (dealType == 'PBA') {
        debugger;
        this.gDetailForm.controls['trxPbSysSeq'].setValue(prntDealSysSeq);
        this.gDetailForm.controls['trxPbAmdSysSeq'].setValue(gernalSysSeq);

        this.gDetailForm.controls['trxSysSeq'].setValue(null);
        this.gDetailForm.controls['prntDlType'].setValue('PBA');
        this.store.dispatch<any>(
          this.transactionAction.getDealInfo(
            OperationCommonEnums.PARTICIPATION_AMND_DIST_URL,
            gernalSysSeq
          )
        );
      }
    }

    if (gernalSysSeq != undefined) {
      // debugger;
      this.store.dispatch<any>(
        this.transactionAction.getDistDetailGrid(
          OperationCommonEnums.DISTRIBUTION_URL,
          gernalSysSeq
        )
      );
    }

    if (this.isCreateRecord) {
      this.obDealInfo = this.dealInfo$.subscribe(dealData => {
        // debugger;
        if (dealData) {
          debugger;
          console.log(
            'OBDEALINFO',
            this.gDetailForm.controls['prntDlType'].value,
            this.isCreateRecord
          );
          if (
            (this.gDetailForm.controls['prntDlType'].value == 'T' ||
              this.gDetailForm.controls['prntDlType'].value == 'TA') &&
            this.isCreateRecord
          ) {
            this.dealBalanceAmount = dealData.maxTrxAmount;
            this.gDetailForm.controls['maxTrxAmount'].setValue(
              dealData.maxTrxAmount
            );
            this.prntOrigExposureDate = dealData.origStDate;
            this.gDetailForm.controls['stDate'].setValue(
              this.datePipe.transform(dealData.stDate, 'yyyy-MM-dd')
            );
            this.prntMaturityDate = new Date(dealData.matDate);
            this.gDetailForm.controls['origStDate'].setValue(
              this.datePipe.transform(dealData.origStDate, 'yyyy-MM-dd')
            );
            this.gDetailForm.controls['matDate'].setValue(
              this.datePipe.transform(dealData.matDate, 'yyyy-MM-dd')
            );
            this.gDetailForm.controls['isBidDeal'].setValue(dealData.isBidDeal);
            // remove this block later
            if (dealData.isBidDeal == 1) {
              this.isBidDeal = true;
            } else {
              this.isBidDeal = false;
            }
          } else if (this.isCreateRecord) {
            this.dealBalanceAmount = dealData.partBoughtamount;
            this.gDetailForm.controls['maxTrxAmount'].setValue(
              dealData.partBoughtamount
            );
            this.gDetailForm.controls['maxTrxAmountCv'].setValue(
              dealData.partBoughtamountCv
            );
            this.prntPurchaseDte = dealData.purchaseDate;
            this.gDetailForm.controls['stDate'].setValue(
              this.datePipe.transform(dealData.origPurchaseDate, 'yyyy-MM-dd')
            );
            this.gDetailForm.controls['origStDate'].setValue(
              this.datePipe.transform(dealData.origPurchaseDate, 'yyyy-MM-dd')
            );
            this.prntMaturityDate = new Date(dealData.purchaseMatDate);
            this.gDetailForm.controls['stDate'].setValue(
              this.datePipe.transform(dealData.purchaseDate, 'yyyy-MM-dd')
            );
            this.gDetailForm.controls['matDate'].setValue(
              this.datePipe.transform(dealData.purchaseMatDate, 'yyyy-MM-dd')
            );
            this.gDetailForm.controls['isBidDeal'].setValue(dealData.isBidDeal);
            // remove block
            if (dealData.isBidDeal == 1) {
              this.isBidDeal = true;
            } else {
              this.isBidDeal = false;
            }
          }

          this.gDetailForm.controls['ccyCode'].setValue(dealData.ccyCode);
          this.gDetailForm.controls['ccyRate'].setValue(dealData.ccyRate);
          this.gDetailForm.controls['brSysSeq'].setValue(dealData.branchSysSeq);
          this.parentCPSysSeq = dealData.cpSysSeq;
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
  lookupResultSetData() {
    this.obLookupResultSet = this.lookupResultSet$.subscribe(data => {
      if (data !== 'lookupResultSet' && this.j === 0) {
        this.j = 1;
        if (this.store.getState().common.inputData.bidValue == 1) {
          this.gDetailForm.controls['isReserveReq'].setValue(1);
          this.gDetailForm.controls['isReserveReq'].disable();
        }
        // debugger;
        this.obDealType = this.isDealType$.subscribe(dealT => {
          debugger;
          if (data.gernalSysSeq != undefined) {
            this.dealSysSeq = data.gernalSysSeq; // for cancel release parentdeallock
            if (data.pbamendSysSeq) {
              this.gDetailForm.controls['trxSysSeq'].setValue(null);
              this.gDetailForm.controls['trxPbSysSeq'].setValue(
                data.gernalSysSeq
              );
            } else {
              this.gDetailForm.controls['trxSysSeq'].setValue(
                data.gernalSysSeq
              );
              this.gDetailForm.controls['trxPbSysSeq'].setValue(null);
            }

            //     debugger;
            // this.DealType=this.store.getState().common.inputData.isDealType;
            // ////commentRemoved
            this.dealTypeCond = dealT;
            if (dealT == 'T') {
              this.gDetailForm.controls['prntDlType'].setValue('T');
              this.addParentDealLockData(data.gernalSysSeq, null);
              this.store.dispatch<any>(
                this.transactionAction.getDealInfo(
                  OperationCommonEnums.TRANSACTION_DIST_URL,
                  data.gernalSysSeq
                )
              );
            } else if (dealT == 'TA') {
              // this.amndSysSeq = 315491 ;
              // this.gDetailForm.controls['trxAmdSysSeq'].setValue(
              //   this.amndSysSeq
              // );
              // this.gDetailForm.controls['trxSysSeq'].setValue(null);
              this.gDetailForm.controls['prntDlType'].setValue('TA');

              this.addParentDealLockData(data.gernalSysSeq, null);
              this.store.dispatch<any>(
                this.transactionAction.getDealInfo(
                  OperationCommonEnums.TRANSACTION_AMND_DIST_URL,
                  data.trxAmdSysSeq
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
            } else if (dealT == 'PBA') {
              debugger;
              // this.gDetailForm.controls['trxPbSysSeq'].setValue(
              //   data.gernalSysSeq
              // );
              // this.gDetailForm.controls['trxSysSeq'].setValue(null);
              this.dealSysSeq = data.pbamendSysSeq;
              this.gDetailForm.controls['prntDlType'].setValue('PBA');
              this.addParentDealLockData(null, data.gernalSysSeq);
              this.store.dispatch<any>(
                this.transactionAction.getDealInfo(
                  OperationCommonEnums.PARTICIPATION_AMND_DIST_URL,
                  data.pbamendSysSeq
                )
              );
            }
          }
        });
        if (
          data.gernalSysSeq != undefined &&
          this.dealTypeCond !== 'TA' &&
          this.dealTypeCond !== 'PBA'
        ) {
          // debugger;
          this.store.dispatch<any>(
            this.transactionAction.getDistDetailGrid(
              OperationCommonEnums.DISTRIBUTION_URL,
              data.gernalSysSeq
            )
          );
        }
        if (data.trxAmdSysSeq && this.dealTypeCond == 'TA') {
          // debugger
          this.store.dispatch<any>(
            this.transactionAction.getDistDetailGrid(
              OperationCommonEnums.DISTRIBUTION_URL,
              data.trxAmdSysSeq
            )
          );
          // this.dataGrid.instance.refresh();
        }
        if (data.pbamendSysSeq && this.dealTypeCond == 'PBA') {
          debugger;
          this.store.dispatch<any>(
            this.transactionAction.getDistDetailGrid(
              OperationCommonEnums.DISTRIBUTION_URL,
              data.pbamendSysSeq
            )
          );
          // this.dataGrid.instance.refresh();
        }
        if (this.isCreateRecord) {
          debugger;
          this.obDealInfo = this.dealInfo$.subscribe(dealData => {
            if (dealData) {
              // debugger
              console.log(
                'OBDEALINFO',
                this.gDetailForm.controls['prntDlType'].value,
                this.isCreateRecord
              );
              if (
                (this.gDetailForm.controls['prntDlType'].value == 'T' ||
                  this.gDetailForm.controls['prntDlType'].value == 'TA') &&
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
                // debugger;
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
  ShowLookupLimitExcess = (Id: string) => {
    this.store.dispatch<any>(
      this.commonActions.setLookupParamData(
        'violationLookupUrl',
        '/distribution/' + this.store.getState().common.inputData.sysSeq
      )
    );

    this.ShowLookup(Id, this.store.getState().common.csLookupObject.lookupArgs);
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
      if (data1 !== 'lookupResultSet' && data1.cpSysSeq != undefined) {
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

  ShowLookupFacilityAgreement = (lookupId: string) => {
    //  debugger;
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
          //   this.store.getState().common.csLookupObject.lookupArgs = {
          //     dealSysSeq: this.dealSysSeq,
          //     dealTypeSysSeq:  prntDealType,
          //     agrSysSeq: this.gDetailForm.controls['agrmtSysSeq'].value,
          //     brSysSeq: this.gDetailForm.controls['brSysSeq'].value
          // };
          // debugger;
          // this.store.dispatch<any>(
          //   this.transactionAction.getDistUWGrid(
          //     '/uwprtcpnt/exuwgrid',
          //     facData.agrmtSysSeq +
          //       '/' +
          //       this.gDetailForm.controls['brSysSeq'].value
          //   )
          // );

          this.store.dispatch<any>(
            this.transactionAction.getDistUWGrid('/uwprtcpnt/exuwgrid', data)
          );
        }
      }
    });

    // return this.lookupResultSet1$.subscribe(data1 => {
    //   if (data1 !== 'lookupResultSet' && data1.cpSysSeq !== undefined) {
    //     this.toogleCpViewmoreLabel = true;
    //     // //commentRemoved("CpViewData:",data1)
    //     this.store.dispatch<any>(
    //       this.transactionAction.setCpViewMoreData(
    //         OperationCommonEnums.CPVIEWMORE_URL,
    //         this.gDetailForm.controls['brSysSeq'].value,
    //         parseInt(data1.cpSysSeq)
    //       )
    //     );

    //     this.cpViewMoreDataSource = this.cpViewMoreData$.subscribe(
    //       cpViewdata => {
    //         if (cpViewdata.corrdata != undefined) {
    //           ////commentRemoved2:', cpViewdata.corrdata);
    //           this.cpViewMoreSetDataInDetailForm(cpViewdata.corrdata);
    //         }
    //       }
    //     );
    //   }
    // });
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
    // debugger;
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

  /**
   * This function is specifically for view Comment lookup,
   * lookupid get the unique id for lookup
   * @param {lookupId}
   * set the lookup argument add key and set value 'C' = child
   * send data of distribution
   */
  viewCommentShowLookup = (Id: string) => {
    this.store.dispatch<any>(
      this.commonActions.setInputData('InsComtType', 'D')
    );

    //only for distribution ...
    this.store.dispatch<any>(
      this.commonActions.setInputData(
        'distributionData',
        this.gDetailForm.value
      )
    );
    //--------
    this.store.getState().common.csLookupObject.lookupArgs = {
      commentsType: 'C'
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

  /**
   * show deal is credit or bid deal select box values
   */
  getDealList = (): any => {
    return [
      { id: 0, val: 'Credit' },
      { id: 1, val: 'Bid' }
    ];
  };

  unReserveLimitconfirmationPopup() {
    let result = confirm('Are you sure you want to perform this action?', '');
    result.then(dialogResult => {
      if (dialogResult) {
        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        this.gDetailDS = this.gDetailForm.value;
        this.unReserve();
        this.store.dispatch<any>(
          this.commonActions.setInputData('isMoveToGrid', true)
        );
        this.submitted = false;
      }
    });
  }

  reCalculateUWAmount() {
    if (this.gDetailDS.distType == 4) {
      console.log('LIST', this.gridUWListDSClone);
      // debugger;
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

  /**
   * This function is used to calculate distribution amount value,
   * from given percentage and Deal amount
   */
  calculateAmount() {
    this.dealCommon.AmountValueCheckWithPercentageValidation.isError = false;
    this.gDetailForm.controls['amount'].setValue(
      this.currencyDirectiveFunctions.convertToSimpleValue(
        this.dealBalanceAmount
      ) *
        (this.gDetailForm.controls['distPcnt'].value / 100)
    );

    this.gDetailForm.controls['balAmount'].setValue(
      this.currencyDirectiveFunctions.localizeAmount(
        this.gDetailForm.controls['amount'].value,
        2
      )
    );
    this.updateCounterValue();
    this.reCalculateUWAmount();
  }

  /**
   * This function is used to calculate counter value and update controls
   */
  updateCounterValue() {
    //  ////commentRemoved['ccyRate'].value);
    //;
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

  percentageChange(event) {
    this.list.push('hello');
    setTimeout(() => {
      this.list.pop();
      if (this.list.length == 0) {
        this.ValidateDealAmount(event);
      }
    }, 1);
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
      this.updateCounterValue();
      this.reCalculateUWAmount();
    }
    //commentRemoved(this.gridUWListDSClone);
    this.dxUWDataList.instance.refresh();
  }

  /**
   * this function get text box id as parameters,
   * and call function corresponds to that
   * @param poSource
   */
  ValidateDealAmount(poSource) {
    switch (poSource.target.id) {
      case 'txtDistributionPercentage':
        this.gDetailForm.controls['distPcnt'].setValue(
          this.currencyDirectiveFunctions.localizePercenatge(
            poSource.target.value,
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
        origExpDate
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

        this.percentage = this.corrLocalize('percentageInsured');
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
    // debugger;
    this.toggleConditionBasedonDistType();
  }

  /**
   * This function contain strings in case of insurance
   * by default this function set string
   */
  insuranceTextToggle() {
    this.name = this.corrLocalize('insurer');
    this.percentage = this.corrLocalize('percentageInsured');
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
   * loadData() call when we click in grid record,
   * this function set sysSeq and dispatch detail
   *
   */
  loadData = (e): void => {
    this.setInputData('sysSeq', e.key.sysSeq);
    this.store.dispatch<any>(this.commonActions.getDetail(this.constructor));
    // ////commentRemoved
  };
  // setToGDetailDS = () => {
  //   for (const key in this.cpViewMoreData) {
  //     if (this.cpViewMoreData.hasOwnProperty(key)) {
  //       const element = this.cpViewMoreData[key];
  //       if (element !== '' && element !== null && element !== 0) {
  //         this.gDetailDS[key] = element;
  //       }
  //     }
  //   }
  //};
  expandAccordion() {
    //
    ////commentRemoved
    if (this.dataAccordion.items.length != 0) {
      this.dataAccordion.multiple = true;
      // this.multiple = true;
      for (var i = 0; i < this.dataAccordion.items.length; i++) {
        this.dataAccordion.instance.expandItem(i);
      }
    }
  }

  collapseAccordion() {
    if (this.dataAccordion.items.length != 0) {
      //this.dataAccordion.multiple=false;
      // this.dataAccordion.selectedIndex=0;
      //  this.multiple=false;
      this.selectedIndex = 0;
      for (var i = 0; i < this.dataAccordion.items.length; i++) {
        this.dataAccordion.instance.collapseItem(i);
      }
    }
  }
  setIsReserveReq = (e): void => {
    this.gDetailDS.isReserveReq = e.value ? 1 : 0;
  };
  // expandAccordion() {
  //   for (var i = 0; i < this.dataAccordion.items.length; i++) {
  //     this.dataAccordion.instance.expandItem(i);
  //     // this.dataAccordion.instance.collapseItem(i)
  //   }
  // }
  // collapseAccordion() {
  //   for (var i = 0; i < this.dataAccordion.items.length; i++) {
  //     this.dataAccordion.instance.collapseItem(i);
  //   }
  // }

  goToLink() {
    var center =
      'height=380,width=900,top=' +
      (screen.width - 900) / 2 +
      ',left=' +
      (screen.height - 380) / 2;
    var address = 'www.google.com';
    const url = this.router.serializeUrl(
      this.router.createUrlTree(['/corrrisk/operations/transaction', 0])
    );
    //window.open ('htp://localhost:4200/corrrisk/operations/transaction/0','Transaction Detail', center);
    window.open(url, 'Transaction Detail', center);
    // window.open('www.google.com', "_blank");
  }

  // goSetting() {
  //   var win = new BrowserWindow({
  //     width: 800,
  //     height: 600,
  //     center: true,
  //     resizable: false,
  //     frame: true,
  //     transparent: false
  //   });

  //   win.loadURL(url.format({
  //     pathname: path.join(__dirname, './index.html'),
  //     protocol: 'file:',
  //     slashes: true,
  //     hash: 'setting'
  //   }));
  //   // // Load the page + route
  //   // win.loadURL('file://' + __dirname + '/index.html#/setting');
  //   // this.router.navigateByUrl('setting');
  // }

  /**
   *
   *
   */
  setUnderwriterFieldsBasedOnParent() {
    // debugger;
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
    // debugger;
    this.gDetailDS.uwPrtcpnt = this.gridUWListDSClone;
  }
  setNulUnderWriterArray = () => {
    this.gridUWListDSClone = null;
    this.gridUWListDS = null;
    this.gDetailDS.uwPrtcpnt = null;
  };
  unFormatUWAmountValues() {
    // debugger;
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
      debugger;
      this.submitted = true;
      this.toggleConditionBasedonDistType();
      if (this.gDetailForm.invalid) {
        // this.dataAccordion.multiple=true;
        //   this.multiple=true;
        // this.expandAccordion();
        this.resetValues();
        return;
      }
      // if (this.dealTypeCond == 'TA') {
      //   this.gDetailForm.controls['trxSysSeq'].setValue(null);
      //   this.gDetailForm.controls['trxPbSysSeq'].setValue(null);
      // }
      this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
      this.gDetailDS = this.gDetailForm.value;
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
      // debugger;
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
      this.save();
      this.store.dispatch<any>(
        this.commonActions.setInputData('isShowSavePopup', true)
      );
      this.submitted = false;
      // this.collapseAccordion();
      this.selectedIndex = 1;
      // this.showAccordians();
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
        // this.showAccordians();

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
        // this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        // this.resubmit();
        // this.store.dispatch<any>(
        //   this.commonActions.setInputData('isMoveToGrid', true)
        // );
        this.dealResubmit();
        break;

      case TaskConstant.SUBMIT:
        // this.submitted = true;
        // if (this.gDetailForm.invalid) {
        //   this.resetValues();
        //   return;
        // }
        // this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        // this.gDetailDS = this.gDetailForm.value;
        // this.gDetailDS.isReserveReq == true
        //   ? (this.gDetailDS.isReserveReq = 1)
        //   : (this.gDetailDS.isReserveReq = 0);
        // this.submit();
        // this.store.dispatch<any>(
        //   this.commonActions.setInputData('isMoveToGrid', true)
        // );
        // this.submitted = false;
        this.dealSubmit();
        break;
      case this.corrLocalize(TaskConstant.UPDATE):
        this.submitted = true;
        if (this.gDetailForm.invalid) {
          //   this.expandAccordion();
          this.resetValues();
          return;
        }
        // debugger;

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
      case this.corrLocalize(TaskConstant.DECLINE):
        // this.submitted = true;
        // if (this.gDetailForm.invalid) {
        //   this.resetValues();
        //   return;
        // }
        // this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        // this.gDetailDS = this.gDetailForm.value;
        // this.decline();
        // this.store.dispatch<any>(
        //   this.commonActions.setInputData('isMoveToGrid', true)
        // );
        // this.submitted = false;
        this.dealDecline('');
        break;
      case TaskConstant.REBOUND:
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
        this.dealRebound();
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
      case this.corrLocalize(TaskConstant.DELETE):
        this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        this.delete();
        this.store.dispatch<any>(
          this.commonActions.setInputData('isMoveToGrid', true)
        );
        break;
      case this.corrLocalize(TaskConstant.BOOK):
        this.submitted = true;
        if (this.gDetailForm.invalid) {
          this.resetValues();
          return;
        }
        console.log(
          'distPrntStatus=',
          this.store.getState().common.inputData.distPrntStatus
        );
        if (this.store.getState().common.inputData.distPrntStatus != 590) {
          let msg = this.corrLocalize('distBookValidation');
          notify(msg);
          this.resetValues();
          return;
        }

        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        this.gDetailDS = this.gDetailForm.value;
        this.book();
        this.store.dispatch<any>(
          this.commonActions.setInputData('isMoveToGrid', true)
        );
        this.submitted = false;
        break;

      case this.corrLocalize(TaskConstant.APPROVE):
        this.submitted = true;
        if (this.gDetailForm.invalid) {
          this.resetValues();
          return;
        }

        console.log(
          'distPrntStatus=',
          this.store.getState().common.inputData.distPrntStatus
        );
        if (
          ![560, 590].includes(
            this.store.getState().common.inputData.distPrntStatus
          ) &&
          this.gDetailDS.isBidDeal === 0
        ) {
          let msg = this.corrLocalize('distApproveValidation');
          notify(msg);
          this.resetValues();
          return;
        }

        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        this.gDetailDS = this.gDetailForm.value;
        this.approve();
        this.store.dispatch<any>(
          this.commonActions.setInputData('isMoveToGrid', true)
        );
        this.submitted = false;
        break;

      case this.corrLocalize(TaskConstant.CANCELRECORD):
        // this.submitted = true;
        // if (this.gDetailForm.invalid) {
        //   this.resetValues();
        //   return;
        // }

        // this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        this.gDetailDS = this.gDetailForm.value;

        if (this.vldBidDistCancel(this.gDetailDS)) {
          notify(this.corrLocalize('vldBidDistCancel'));
          this.resetValues();
          return;
        }

        this.dealCancelRecord(DealTypeEnums.D);
        // this.store.dispatch<any>(
        //   this.commonActions.setInputData('isMoveToGrid', true)
        // );
        // this.submitted = false;
        break;

      case this.corrLocalize(TaskConstant.RESERVELIMIT):
        this.submitted = true;
        if (this.gDetailForm.invalid) {
          this.resetValues();
          return;
        }

        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        this.gDetailDS = this.gDetailForm.value;

        if (this.gDetailDS.isResrvLmt == 1) {
          notify(this.corrLocalize('vldReserveLmt'));
          this.resetValues();
          return;
        }

        this.reserveLimit();
        this.submitted = false;
        break;

      case this.corrLocalize(TaskConstant.REBOUNDRESERVELIMIT):
        ////commentRemoved
        this.submitted = true;
        if (this.gDetailForm.invalid) {
          this.resetValues();
          return;
        }

        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        this.gDetailDS = this.gDetailForm.value;

        if (this.gDetailDS.isResrvLmt == 1) {
          notify(this.corrLocalize('vldReserveLmt'));
          this.resetValues();
          return;
        }

        this.reboundReserveLimit();
        this.store.dispatch<any>(
          this.commonActions.setInputData('isMoveToGrid', true)
        );
        this.submitted = false;
        break;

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
          //  this.expandAccordion();
          this.resetValues();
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
        this.submitted = true;
        if (this.gDetailForm.invalid) {
          //  this.expandAccordion();
          this.resetValues();
          return;
        }
        this.unReserveLimitconfirmationPopup();
        // this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        // this.gDetailDS = this.gDetailForm.value;
        // this.unReserve();
        this.submitted = false;
        break;
      case this.corrLocalize(TaskConstant.MATURED):
        this.submitted = true;
        if (this.gDetailForm.invalid) {
          this.resetValues();
          return;
        }
        this.gDetailDS = this.gDetailForm.value;
        this.matured();
        this.store.dispatch<any>(
          this.commonActions.setInputData('isMoveToGrid', true)
        );
        this.submitted = false;
        break;
      case this.corrLocalize(TaskConstant.VIEW_LIMIT_AVAILABILITY): //ISKO CORRLOCALIZE SY KRNA HAI .. TODO:
        this.viewLimitAvailabilityShowLookup('lacLookup');
        break;
      case this.corrLocalize(TaskConstant.BACKTOPREVIOUSSCREEN):
        this.router.navigate([AppLinks.BASE_APP_URL + '/search/globalsearch'], {
          skipLocationChange: false
        });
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
      case this.corrLocalize(TaskConstant.INSERT_VIEW_COMMENTS): //ISKO CORRLOCALIZE SY KRNA HAI .. TODO:
        this.viewCommentShowLookup('viewCommentWindow');
        break;

      case this.corrLocalize(TaskConstant.VIEW_APPROVED_EXCEPTIONS):
        this.viewApprovedExceptions('viewApprExcptns');
        break;

      default:
        this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        this.goSelectedAction();
        this.resetValues();
        break;
    }

    this.resetValues();
  }
  vldBidDistCancel(gDetailDS: any) {
    if (gDetailDS.isBidDeal == 1) {
      let amount = 0;
      amount += parseInt(
        this.currencyDirectiveFunctions.convertToSimpleValue(
          gDetailDS.bidInprocessAmountCv
        )
      );
      amount += parseInt(
        this.currencyDirectiveFunctions.convertToSimpleValue(
          gDetailDS.totallinkedAmountCv
        )
      );

      if (amount > 0) {
        return true;
      }
    }

    return false;
  }

  /**
   * Get Exposure Grid Here
   */
  getDistributionExposureGrid = () => {
    ////commentRemoved
    if (this.gDetailDS.sysSeq != undefined && this.gDetailDS.sysSeq !== '') {
      if (this.gDetailForm.controls['distType'].value !== 4) {
        this.uwCurrentSysSeq = -1;
      }
      this.store.dispatch<any>(
        this.transactionAction.getDistributionExposureGrid(
          OperationCommonEnums.DISTRIBUTION_URL,
          this.gDetailDS.sysSeq,
          this.uwCurrentSysSeq // selected UWriter cpSysSeq send in case of Contingent. other wise send -1 based on Asad's requirement
        )
      );
    }
  };
  // hideOrShowExposureAccordion = () => {
  //   const status = this.gDetailForm.controls['secStatus'].value;
  //   if (status) {
  //     this.hideExposureAccordionBasedOnStatus = true;
  //     if (this.dataAccordion && this.dataAccordion.instance) {
  //     } else {
  //       return;
  //     }

  //     if (this.store.getState().common.isNewRecord === true) {
  //       this.step = 0;
  //       this.dataAccordion.instance.expandItem(8);
  //       setTimeout(() => {
  //         this.dataAccordion.instance.expandItem(1);
  //       }, 0);
  //     }
  //   } else if (this.store.getState().common.isNewRecord === true) {
  //     this.step = 1;
  //     this.hideExposureAccordionBasedOnStatus = false;
  //   }

  //   this.enableOrDisableFormBasedOnStatus();
  // };

  /************* Call Selected Actions From Combo **********************/

  /** this function fiter action based on user privelege and current record status.
   *
   */
  // goSelectedAction = () => {
  //   this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
  //   switch (this.gActionSelected) {
  //     case this.corrLocalize(TaskConstant.BACK):
  //       this.store.dispatch<any>(this.commonActions.isNewRecord(true));
  //       this.showGrid();
  //       this.store.dispatch<any>(this.commonActions.isNewRecord(false));
  //       this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  //       break;

  //     case this.corrLocalize(TaskConstant.REFRESH):
  //       this.getDetail();
  //       break;

  //     case this.corrLocalize(TaskConstant.CREATENEW):
  //       this.ShowTransactionLookup('TransactionLookup');
  //       this.create();
  //       this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  //       break;

  //     case this.corrLocalize(TaskConstant.DELETE):
  //       this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  //       this.delete();
  //       // this.showGrid();
  //       break;

  //     case this.corrLocalize(TaskConstant.CLEAR):
  //       this.clear();
  //       this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  //       break;

  //     case this.corrLocalize(TaskConstant.ACTIVATE):
  //       this.activate();
  //       break;

  //     case this.corrLocalize(TaskConstant.DEACTIVATE):
  //       this.deactivate();
  //       break;

  //     case this.corrLocalize(TaskConstant.VERIFY):
  //       this.verify();
  //       break;

  //     case this.corrLocalize(TaskConstant.REVERTCHANGES):
  //       this.revertchanges();
  //       break;

  //     default:
  //       this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  //   }
  // };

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

  onInitialized(e) {
    // ////commentRemoved
    for (var i = 0; i < 7; i++) {
      e.component.expandItem(i);
    }
    //  //commentRemoved("onInitialize:",e)
  }
  /**
   * This function basically disable and enable fields on basis of status
   */
  disableFieldOnStatus() {
    const status = this.gDetailForm.controls['secStatus'].value;

    switch (status) {
      case 10:
        break;
      case 20:
        break;
      default:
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
        this.menuActions.setCurrentFldrKey('operationsEnteredDistribution')
      );
    }
    this.showAccordians();
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  };

  // isPostEnteredStatus(status:number)
  // {
  //   let postEnteredStatuses = [570,590,560,640,140,610,700];
  //   for (let i =0;i<postEnteredStatuses.length;i++ )
  //   {
  //       if (postEnteredStatuses[i]===status)
  //       {
  //         return true;
  //       }
  //   }
  //   return false;
  // }
  /**
   * This method according to the status of the record
   * disables the entire form OR enables the entire form.
   */
  enableOrDisableFormBasedOnStatus = () => {
    if (this.store.getState().common.inputData.newWindowSysSeq) {
      debugger;
      this.hideOrShowLookupButton = false;
      setTimeout(() => this.gDetailForm.disable());
    } else {
      let currentStatus = this.gDetailForm.controls['secStatus'].value;
      let menuSysSeq = this.store.getState().menu.currentMenuSysSeq;
      this.detailLocking();

      if (currentStatus < 30) {
        this.hideOrShowLookupButton = true;
        setTimeout(() => this.gDetailForm.enable());
      }
      this.isRebndWithRsrveDisableRiskCover = false;
      if (currentStatus === 850) {
        this.isRebndWithRsrveDisableRiskCover = true;
      }
      //currentStatus !== 410 && this.store.getState().menu.currentMenuSysSeq!== 58 this is fixtation of Bug #1158
      if (currentStatus >= 30 && currentStatus !== 410 && menuSysSeq !== 58) {
        this.hideOrShowLookupButton = false;
        this.isgridDisabled = true;
        setTimeout(() => this.gDetailForm.disable());
      }
      // If not in enter new and Entered Queue
      if (menuSysSeq !== 169 && menuSysSeq !== 58) {
        this.hideAndShowFields = true;
      } else {
        this.hideAndShowFields = false;
      }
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

  /**This action is enable after performing  Modify / verified action.
   * this function provide  to Update the record
   */
  update = () => {
    // ////commentRemoved
    this.store.dispatch<any>(
      this.commonActions.updateRecord(this.gDetailDS, this.constructor)
    );
    // this.detailDS$.subscribe(data => {
    //   //  //commentRemoved("In Detail Subscribe..!")
    //   if (data && data.trxSysSeq != undefined) {
    //     this.store.dispatch<any>(
    //       this.transactionAction.getDistDetailGrid(
    //         OperationCommonEnums.DISTRIBUTION_URL,
    //         data.trxSysSeq
    //       )
    //     );
    //     // this.dataGrid.instance.refresh();
    //   }
    // });
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));

    // notify('Updated successfully', 'success', 3000);
  };

  /** The ngOnDestroy function is one of an Angular component's life-cycle methods.
   *A lifecycle hook that is called when a directive, pipe, or service is destroyed.
   *Use for any custom cleanup that needs to occur when the instance is destroyed.
   *This method destroy DetailDataSet and lookuphost, and unsubcribe the NewRecord,
   * DetailDataSet,AutoLookupDataSet and LookupResultSet of detail-component
   */
  ngOnDestroy() {
    //work for accordian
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
    this.store.dispatch(this.transactionAction.isDealType([]));
  }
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

  getExcessViolationWindow = () => {
    this.limitExceptionWindowSubscriber = this.limitExceptionWindow$.subscribe(
      data => {
        // debugger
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

  calculateRiskCoverAmount = e => {
    // debugger;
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

    // //commentRemoved(this.gridUWListDSClone);
    //  debugger;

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

    // let totalPercent = 0;

    // for (let j = 0; j < this.gridUWListDSClone.length; j++) {
    //     if ((Number.parseInt(this.gridUWListDSClone[j].uwPcnt) != NaN) &&
    //           Number.parseInt(this.gridUWListDSClone[j].uwPcnt) > 0) {
    //       totalPercent+= Number.parseInt(this.gridUWListDSClone[j].uwPcnt);
    //     }
    //     debugger;
    //   }
    this.checkUW100Percent();

    //debugger
    //commentRemoved(this.gridUWListDSClone);
    this.dxUWDataList.instance.refresh();
  };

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

  unFormatUWValues() {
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
      }
    }
  }

  calculatePercentage = e => {
    //  debugger;
    const msID = e.currentTarget.id;
    const msUWSysSeq = e.currentTarget.id.split('#')[1];
    const msValue = this.commonActions.convertToSimpleValue(
      e.currentTarget.value
    );

    // this.checkSumOfUWAmount(Number.parseInt(msValue)) ;

    const mdPercent =
      (msValue /
        this.commonActions.convertToSimpleValue(
          this.gDetailForm.controls['balAmount'].value
        )) *
      100;
    const currencyRate = this.gDetailForm.controls['ccyRate'].value; // ssk
    const msCurrentAmtCV =
      this.commonActions.convertToSimpleValue(e.currentTarget.value) /
      currencyRate;

    // //commentRemoved(this.gridUWListDSClone);
    // debugger;
    for (let i = 0; i < this.gridUWListDSClone.length; i++) {
      if (this.gridUWListDSClone[i].uwCpSysSeq === Number(msUWSysSeq)) {
        this.gridUWListDSClone[i].uwAmount = msValue;

        this.gridUWListDSClone[
          i
        ].uwAmountCv = this.currencyDirectiveFunctions.localizeAmount(
          msCurrentAmtCV,
          2
        );
        this.gridUWListDSClone[i].uwPcnt = mdPercent;
      }
    }

    // let totalSum = 0;

    // for (let j = 0; j < this.gridUWListDSClone.length; j++) {
    //     if ((Number.parseInt(this.gridUWListDSClone[j].uwAmount) != NaN) &&
    //           Number.parseInt(this.gridUWListDSClone[j].uwAmount) > 0) {
    //       totalSum+= Number.parseInt(this.gridUWListDSClone[j].uwAmount);
    //     }
    //   }

    this.checkSumOfUWAmount();

    this.dxUWDataList.instance.refresh();
  };

  checkSumOfUWAmount = () => {
    let totalSum = 0;

    for (let j = 0; j < this.gridUWListDSClone.length; j++) {
      if (
        Number.parseInt(
          this.commonActions.convertToSimpleValue(
            this.gridUWListDSClone[j].uwAmount
          )
        ) != NaN &&
        Number.parseInt(
          this.commonActions.convertToSimpleValue(
            this.gridUWListDSClone[j].uwAmount
          )
        ) > 0
      ) {
        totalSum += Number.parseInt(
          this.commonActions.convertToSimpleValue(
            this.gridUWListDSClone[j].uwAmount
          )
        );
      }
    }
    if (totalSum > this.gDetailForm.controls['balAmount'].value) {
      notify(
        'Sum of Risk Cover Amout should be less than equal to Asset Value = ' +
          this.dealBalanceAmount,
        'warning',
        1500
      );
      return true;
    } else return false;
  };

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

  //  calculateSelectedRow(options) {
  //    if (this.gridUWListDS == undefined) return;
  //     for (let i=0; i<=this.gridUWListDS.length; i++){
  //       options.totalValue = options.totalValue +this.gridUWListDSClone[i].uwPcnt;
  // }

  //         // if (options.summaryProcess === "start") {
  //         //     options.totalValue = 0;
  //         // } else if (options.summaryProcess === "calculate") {
  //         //         options.totalValue = options.totalValue + options.value.SaleAmount;

  //         // }

  // }

  // CalculateCellValues  = (e) => {
  //   // (onCellClick)="CalculateCellValues($event)"
  //   // (onSelectionChanged)="testF"

  //   debugger;
  //   //commentRemoved(e.column.dataField);
  //   if (e.column.dataField === "sysSeq"){
  //     debugger;
  //     this.calculatePercentage(e);
  //   }
  //   }

  // testF = () => {
  //   debugger;
  // }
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

  getCheck(sysSeq) {
    // debugger;
    // const yes = this.gridUWListDS[0].uwSysSeq === sysSeq;
    // return yes;
  }

  /**
   * Author: Natesh Kumar
   * This will show message after entered new distribution
   */
  ShowDialogBoxOnSaveRecord() {
    let myDialog = custom({
      title: 'Message',
      messageHtml:
        '<p>Distribution has been added succesfully. <br> Do you want to distribute deal' +
        ' further by creating another distribution for it?</p>',
      buttons: [
        {
          text: 'Yes',
          onClick: e => {
            this.store.dispatch(
              this.commonActions.setInputData('isDealDistribution', true)
            );
            debugger;
            let dealType = this.gDetailForm.controls['prntDlType'].value;
            if (this.gDetailDS.prntDlType === 'PBA') {
              this.prntDealAmndSysSeq = this.gDetailForm.controls[
                'trxPbSysSeq'
              ].value;
            }
            this.gDetailDS = this.gDetailForm.value;
            console.log(this.gDetailDS, 'another dist');
            this.create();

            this.dealDistRequestData(
              this.dealSysSeq,
              this.prntDealAmndSysSeq,
              dealType
            );
            myDialog.hide();
            return { buttonText: e.component.option('text') };
          }
        },
        {
          text: 'No',
          onClick: e => {
            this.store.dispatch(
              this.commonActions.setInputData('isDealDistribution', false)
            );
            return { buttonText: e.component.option('text') };
          }
        }
      ]
    });
    myDialog.show();
  }

  CheckedRadio = e => {
    //debugger;
    //commentRemoved(e);
    //commentRemoved(this.gridUWListDSClone[0].sysSeq);
    this.uwCurrentSysSeq = e.data.uwCpSysSeq;
    this.store.dispatch(
      this.commonActions.setInputData(
        'UWsysseqForLAC',
        '/' + this.uwCurrentSysSeq
      )
    );
    if (!this.gIsNew) {
      this.store.dispatch<any>(
        this.transactionAction.getDistributionExposureGrid(
          OperationCommonEnums.DISTRIBUTION_URL,
          this.gDetailDS.sysSeq,
          this.uwCurrentSysSeq // selected UWriter cpSysSeq send in case of Contingent. other wise send -1 based on Asad's requirement
        )
      );
    }
    // const msCurrentRadioId = e.target.id;
    // const msRadio = e.target.name;
    // // e.target.checked

    // for (let i = 0; i <= msRadio.length; i++) {
    //   msRadio[i].checked = false;
    //   if (msRadio[i].id === Number(msCurrentRadioId) ) {

    //   }
    // }
  };
  displayViewMoreInfo = (lookupId, e) => {
    // debugger;
    const uwId = e.data.uwCpSysSeq;
    // this.gDetailForm.controls['brSysSeq'].value;
    // this.parentCPSysSeq;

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

  setMap() {
    this.detailLocalizeAmountMap = {
      maxTrxAmount: 2,
      maxTrxAmountCv: 2,
      amount: 2,
      amountCv: 2,
      balAmount: 2,
      balAmountCv: 2,
      insPremAmt: 2,
      insPremAmtCntrval: 2,
      anulizeInsPremBppa: 2,
      insSkimBppa: 2,
      asstAnulizeFeeBppa: 2,
      insSkimAmt: 2,
      insSkimAmtCntrval: 2,
      bidInprocessAmount: 2,
      bidInprocessAmountCv: 2,
      bidDetchAmount: 2,
      bidDetchAmountCv: 2,
      totallinkedAmount: 2,
      totallinkedAmountCv: 2,
      postedPaymentAmount: 2,
      postedPaymentAmountCv: 2
    };
  }

  DisplayNA = value => {
    // debugger;
    if (value === undefined || value === '') {
      return 'N/A'; // '<div style="color:black;"> N/A </div>';
    } else {
      return value; // '<div style="color:blue; cursor:pointer">' + value + '</div';
    }
  };
  getClass(value) {
    let color = 'ct-divWithHyperLink';
    if (value === undefined || value === '') {
      color = 'ct-divNormal';
    }
    return color;
  }

  getClassForPaidAmount(value) {
    let color = 'ct-hotLink-ViewMoreDetail-plain';
    if (value > 0) {
      color = 'ct-hotLink-ViewMoreDetail';
    }
    return color;
  }

  getHideOrShow() {
    return this.store.getState().common.inputData.hideActionList;
  }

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
          this.transactionAction.getApprovalDetailsForDist(
            '/translog/approvaldetails/' + DealTypeConstants.D,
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
        //Need to discusss with ASAD GHOURI
        this.initializeDataSet();
      }
    });
  };
  Down(index?) {
    if (index !== undefined) {
      this.selectedIndex = index;
      return;
    }
    if (this.selectedIndex === 3) {
      this.selectedIndex += 1 + this.step;
      return;
    }
    this.selectedIndex += 1;
  }

  Up(index?) {
    if (index) {
      this.selectedIndex = index;
      return;
    }
    if (this.selectedIndex === 5) {
      this.selectedIndex -= 1 + this.step;
      return;
    }
    this.selectedIndex -= 1;
  }

  create = () => {
    this.store.dispatch<any>(this.transactionAction.loadDistExposureGrid(null));

    this.store.dispatch<any>(this.commonActions.isNewRecord(true));
    // this.gIsNew = true;
    this.gDetailDS = new Object() as Distribution;
    this.initializeDataSet();
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));

    if (
      this.store.getState().common.inputData.tableId === TableEnums.DISTRIBUTION
    ) {
      this.Down(1);
    } else {
      this.Down(0); // fixation for bug no 870....Performing the New action for any record does not take display view to the Detail
    }
    // this.gDetailDS.rateUnit = 1;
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

  // Validation for child distribution from parent distribution
  validatePrntDistStDateChldDistStDate = () => {
    let stDate = this.parentDistExposureDate; // parent exposure date
    let credStDate = this.gDetailForm.controls['stDate'].value; // child exposure date

    if (
      (this.bussinessValidationSubmit = this.dealCommon.checkDateLessThanOrEqualCheck(
        credStDate,
        stDate
      ))
    ) {
      this.errorForBidStDateCheck = {
        isError: true,
        message: this.corrLocalize(
          'childDistExpDateCannotBeLessThanParentDistExpDate'
        )
      };
    } else {
      this.errorForBidStDateCheck = {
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

  // validation for child distribution from parent transaction
  validatePrntTransStChldDistSt = () => {
    let matDate = this.parentTransExposureDate; // parent trans exposure date
    let credMatDate = this.gDetailForm.controls['stDate'].value; // child exposure date

    if (
      (this.bussinessValidationSubmit = this.dealCommon.checkDateLessThanCheck(
        credMatDate,
        matDate
      ))
    ) {
      this.errorForPrntTransStDateCheck = {
        isError: true,
        message: this.corrLocalize(
          'childDistExpDateCannotBeLessThanParentTransExpDate'
        )
      };
    } else {
      this.errorForPrntTransStDateCheck = {
        isError: false,
        message: ''
      };
    }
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

  showBidSummary = id => {
    if (this.gDetailForm.controls['bidTrxDistSysSeq'].value) {
      this.store.dispatch<any>(
        this.commonActions.setInputData(
          'bidTrxDistSysSeq',
          this.gDetailForm.controls['bidTrxDistSysSeq'].value
        )
      );
    }

    this.store.dispatch<any>(this.commonActions.setInputData('trxType', 'D'));

    this.ShowLookup(id);
  };

  onRowPrepared(e, des) {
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
