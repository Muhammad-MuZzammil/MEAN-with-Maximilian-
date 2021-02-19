import {
  Component,
  OnInit,
  ViewChild,
  ComponentFactoryResolver,
  OnDestroy
} from '@angular/core';
import { CoreComponent } from 'app/modules/common/components/CoreScripts/core.component';
import { ComponentItem } from 'app/modules/common/components/Host/component-host-item';
import { DxDataGridComponent } from 'devextreme-angular';
import { LookupHostDirective } from 'app/modules/common/components/Host/lookup-host.directive';
import { select, NgRedux } from '@angular-redux/store';
import { FormGroup, FormBuilder } from '@angular/forms';
import { OverrideInfoDto } from '../dto/override-info-dto';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { TransactionActions } from 'app/appstore/transaction/transaction.actions';
import {
  CurrencyDirectiveFunctions,
  localizeData
} from 'app/modules/common/directives/currency-directive-functions';
import { DataService } from 'app/appstore/data.service';
import { RestrictionLookupComponent } from '../restriction-lookup/restriction-lookup.component';
import { CommitedLookupComponent } from '../commited-lookup/commited-lookup.component';
import { DynamicLookupComponent } from 'app/modules/common/components/Lookups/dynamic-lookup.component';
import { DecimalPipe } from '@angular/common';
import DataSource from 'devextreme/data/data_source';
import ArrayStore from 'devextreme/data/array_store';

@Component({
  selector: 'corr-approved-limit-excess-violation',
  templateUrl: './approved-limit-excess-violation.component.html',
  styleUrls: ['./approved-limit-excess-violation.component.scss']
})
export class ApprovedLimitExcessViolationComponent extends CoreComponent
  implements OnInit, OnDestroy {
  dynamicLookupVisibleCond: boolean;
  lookupComponents: ComponentItem[];

  @ViewChild('approvedLimitexceptionRowGrid')
  approvedLimitexceptionRowGrid: DxDataGridComponent;
  @ViewChild(LookupHostDirective) ReslookupHost: LookupHostDirective;

  @select(['sysParams', 'sysParamsDetailData']) sysParams$;

  @select(['common', 'errormsg']) $errorMsg: any;

  @select(['common', 'apprLmtExcepViolListData']) apprLmtExcepViolListDataDS$;

  @select(['common', 'isShowLookupApprExcsViol']) isShowLookupDS$;

  isShowLookupApprLmtExcptnsVar;

  violationlookupheight;
  violationlookupwidth;
  violationlookupContentheight;
  lookupDS: any;
  localizeData;
  amountValues;

  sysParamsSubscriber: any;

  systemBaseCurrency;
  lookupTitle: any;
  limitCheckDetailWindowDtos: any;
  limitCheckMasterWindowDto: any;
  limitCheckdealViolationSysSeq: any;

  inputLookupData$;
  limitExcessWindowForm: FormGroup;
  submitted: boolean = false;
  overrideInfoDto = new Object() as OverrideInfoDto;
  operationActionType: any;
  msgSubscriber: any;

  limitCheckDetailWindowDtosLocalized;
  amountValuesMasterChild;

  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    public router: Router,
    public route: ActivatedRoute,
    public componentFactoryResolver: ComponentFactoryResolver,
    public transactionAction: TransactionActions,
    private currencyDirectiveFunctions: CurrencyDirectiveFunctions,
    public dataService: DataService,
    private formBuilder: FormBuilder,
    public decimalPipe: DecimalPipe
  ) {
    super(store, router, route, commonActions);

    this.OnInitCond();
    this.localizeData = localizeData;

    this.amountValuesMasterChild = {
      totalAllocation: 2,
      availableReservedAmt: 2,
      blockedAmtCountervalue: 2,
      utilizedAmtCountervalue: 2,
      mitigatedAmtCountervalue: 2,
      availableAmt: 2,
      futureAvailableAmt: 2,
      submitedAmt: 2,
      amountExcess: 2,
      thresholdExcessAmtPercent: 2
    };

    this.isShowLookupDS$.subscribe(data => {
      this.isShowLookupApprLmtExcptnsVar = data;
    });

    this.sysParamsSubscriber = this.sysParams$.subscribe(data => {
      this.systemBaseCurrency = '[' + data.sbcCode + ']';
    });

    this.apprLmtExcepViolListDataDS$.subscribe(data => {
      this.limitCheckMasterWindowDto = data.limitCheckMasterWindowDto;
      this.limitCheckDetailWindowDtos = data.limitCheckDetailWindowDtos;
      this.overrideInfoDto = data;
      this.limitCheckdealViolationSysSeq = data.dealViolationSysSeq;

      this.initializeDataSet();

      if (this.limitCheckDetailWindowDtos !== undefined) {
        for (let i = 0; i < this.limitCheckDetailWindowDtos.length; i++) {
          if (
            this.limitCheckDetailWindowDtos[i].thresholdExcessAmtPercent !==
            'N/A'
          ) {
            this.limitCheckDetailWindowDtos[
              i
            ].thresholdExcessAmtPercent = parseFloat(
              this.limitCheckDetailWindowDtos[i].thresholdExcessAmtPercent
            );
          }
        }
        if (this.limitCheckDetailWindowDtos) {
          console.log(this.limitCheckDetailWindowDtos);
          this.limitCheckDetailWindowDtosLocalized = this.localizeData(
            this.limitCheckDetailWindowDtos,
            this.amountValuesMasterChild
          );
        }
      }
    });
  }

  ngOnInit() {
    this.amountValues = [
      'totalAllocation',
      'availableReservedAmt',
      'blockedAmtCountervalue',
      'utilizedAmtCountervalue',
      'mitigatedAmtCountervalue',
      'availableAmt',
      'futureAvailableAmt',
      'submitedAmt',
      'amountExcess'
    ];

    this.violationlookupheight = window.innerHeight;
    this.violationlookupwidth = window.innerWidth;

    this.violationlookupContentheight = this.violationlookupheight - 110;

    this.lookupTitle = 'Limit and Portfolio Caps Exceptions';

    this.store.dispatch<any>(
      this.commonActions.getApprovedLmtExceptionsViolLookup()
    );

    this.initializeDataSet();

    this.store.dispatch<any>(this.commonActions.showlookupApprLmtExcsViol());

    this.inputLookupData$ = this.store.subscribe(() => {
      this.dynamicLookupVisibleCond = this.store.getState().common.isShowLookupCond;
    });

    this.lookupComponents = [
      new ComponentItem('Restriction', RestrictionLookupComponent, {
        lookupUrl: '/limitcheck/restricts/',
        targetControls: '',
        targetFields: ''
      }),
      new ComponentItem('Commited', CommitedLookupComponent, {
        lookupUrl: '/limitcheck/committed/',
        targetControls: '',
        targetFields: ''
      })
    ];
  }

  getNormalValue(t) {
    return Number.parseFloat(
      this.currencyDirectiveFunctions.convertToSimpleValue(t)
    );
  }

  ngOnDestroy() {
    super.ngOnDestroy();

    if (this.sysParamsSubscriber) {
      this.sysParamsSubscriber.unsubscribe();
    }
  }

  initializeDataSet = () => {
    this.limitExcessWindowForm = this.formBuilder.group({
      override: [this.overrideInfoDto.override],
      comments: [this.overrideInfoDto.comments],
      extApprover: [this.overrideInfoDto.extApprover],
      externalComments: [this.overrideInfoDto.externalComments],
      dealViolationSysSeq: [this.overrideInfoDto.dealViolationSysSeq]
    });
  };

  OnInitCond = () => {
    setTimeout(() => {
      this.ngOnInit();
    }, 0);
  };

  closePopupCond() {
    this.store.dispatch<any>(this.commonActions.hidelookupApprLmtExcsViol());
  }

  ShowLookup = (lookupId: string, lookupArgs: any = {}) => {
    const lookupIndex = this.lookupComponents.findIndex(element => {
      return element.componentId === lookupId;
    });

    this.loadLookupComponent(lookupIndex, lookupArgs);
  };

  /**Not in use
   * @param {pFilter,pLookupUrl}
   */

  filterAutoLookup = (pFilter, pLookupUrl) => {
    this.store.dispatch<any>(
      this.commonActions.loadAutoLookup({
        filter: pFilter,
        lookupUrl: pLookupUrl
      })
    );
  };

  loadLookupComponent = (clickIndex, lookupArgs: any = {}) => {
    const componentItem = this.lookupComponents[clickIndex];
    const componentObject =
      componentItem.component === null
        ? DynamicLookupComponent
        : componentItem.component;
    const componentFactory = this.componentFactoryResolver.resolveComponentFactory(
      componentObject
    );

    const viewContainerRef = this.ReslookupHost.viewContainerRef;

    viewContainerRef.clear();

    const componentRef = viewContainerRef.createComponent(componentFactory);
    this.gDynamicComponents.push(viewContainerRef);

    this.store.dispatch<any>(this.commonActions.showLookupRes());

    this.store.dispatch<any>(
      this.commonActions.setLookupParamData(
        'lookupUrl',
        componentItem.data.lookupUrl
      )
    );

    this.store.dispatch<any>(
      this.commonActions.setLookupParamData('lookupArgs', lookupArgs)
    );
  };

  expandAll = () => {
    this.approvedLimitexceptionRowGrid.instance.expandAll(1);
  };

  collapseAll = () => {
    this.approvedLimitexceptionRowGrid.instance.collapseAll(1);
  };

  AllCommitedLimitsLookup = () => {
    this.store.dispatch<any>(
      this.commonActions.setLookupParamData(
        'committedLimitLookup',

        this.limitCheckdealViolationSysSeq + '/all'
      )
    );
    this.showComLookup('Commited');
  };
  AllRestrictionsLookup = () => {
    this.store.dispatch<any>(
      this.commonActions.setLookupParamData(
        'CommittedRes',
        this.limitCheckdealViolationSysSeq + '/all'
      )
    );
    this.showResLookup('Restriction');
  };

  showCommitedLookup = e => {
    this.store.dispatch<any>(
      this.commonActions.setLookupParamData(
        'committedLimitLookup',

        this.limitCheckdealViolationSysSeq +
          '/actor/' +
          e.row.data.items[0].items[0].items[0].items[0].actorTypeSysSeq
      )
    );
    this.showComLookup('Commited');
  };

  showComLookup = (lookupId: string) => {
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: ''
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(
      lookupId,
      this.store.getState().common.csLookupObject.lookupArgs
    );
  };

  showRestrictionLookup = e => {
    console.log(e);
    this.store.dispatch<any>(
      this.commonActions.setLookupParamData(
        'CommittedRes',
        this.limitCheckdealViolationSysSeq +
          '/actor/' +
          e.row.data.items[0].items[0].items[0].items[0].actorTypeSysSeq
      )
    );
    this.showResLookup('Restriction');
  };

  showResLookup = (lookupId: string) => {
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: ''
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(
      lookupId,
      this.store.getState().common.csLookupObject.lookupArgs
    );
  };

  tenorExcessformat(e) {
    if (e === '0') {
      return null;
    } else {
      return e + ' Days';
    }
  }

  onRowPrepared(e) {
    if (e.rowType === 'group' && e.groupIndex === 0) {
      e.rowElement.style.display = 'none';
    } else if (e.rowType === 'group' && e.groupIndex === 2) {
      e.rowElement.style.display = 'none';
    } else if (e.rowType === 'group' && e.groupIndex === 4) {
      e.rowElement.style.display = 'none';
    }
  }
}
