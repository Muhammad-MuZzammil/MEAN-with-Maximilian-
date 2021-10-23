import {
  Component,
  OnInit,
  ComponentFactoryResolver,
  AfterViewInit,
  ViewChild
} from '@angular/core';
import { CoreComponent } from 'app/modules/common/components/CoreScripts/core.component';
import { NgRedux, select } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import {
  CurrencyDirectiveFunctions,
  localizeData
} from 'app/modules/common/directives/currency-directive-functions';
import { DecimalPipe } from '@angular/common';
import { formatMessage } from 'devextreme/localization';
import { BreadcrumbsModule } from 'app/ngModules/ng6-breadcrumbs/ng6-breadcrumbs';
import { ComponentItem } from 'app/modules/common/components/Host/component-host-item';
import { DynamicLookupComponent } from 'app/modules/common/components/Lookups/dynamic-lookup.component';
import { LookupHostDirective } from 'app/modules/common/components/Host/lookup-host.directive';
import { TransactionActions } from 'app/appstore/transaction/transaction.actions';
import { TransactionDetailLookupComponent } from 'app/modules/operations/components/transaction/transaction-detail-lookup/transaction-detail-lookup.component';
import { ParticipationBoughtDetailLookupComponent } from 'app/modules/operations/components/participation-bought/participation-bought-detail-lookup/participation-bought-detail-lookup.component';
import { DistributionDetailLookupComponent } from 'app/modules/operations/components/distribution/distribution-detail/distribution-detail-lookup/distribution-detail-lookup.component';

@Component({
  selector: 'corr-drill-down-lac',
  templateUrl: './drill-down-lac.component.html',
  styleUrls: ['./drill-down-lac.component.scss']
})
export class DrillDownLACComponent extends CoreComponent
  implements OnInit, AfterViewInit {
  @select(['common', 'drillDownData']) drillDownDatalistDS$;
  @select(['sysParams', 'sysParamsDetailData']) sysParams$;

  @ViewChild(LookupHostDirective) lookupHost: LookupHostDirective;

  lookupTitle;
  DrillDownLookupVisible;
  drillDownDataSource;
  drillDownDataSourcebeforeLocalization;

  drillDownlookupContentheight;
  drillDownlookupheight;
  drilllookupwidth;

  sysCurrency;

  localizeData;

  amountValues;

  BreadcrumbsDrlDwn;

  isdistFacilityNameVisible;

  lookupComponents: ComponentItem[];

  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    public router: Router,
    public activatedRoute: ActivatedRoute,
    public componentFactoryResolver: ComponentFactoryResolver,
    public route: ActivatedRoute,
    private currencyDirectiveFunctions: CurrencyDirectiveFunctions,
    public transactionActions: TransactionActions,
    public decimalPipe: DecimalPipe
  ) {
    super(store, router, activatedRoute, commonActions);
    this.OnInitCond();
    this.amountValues = {
      exposureAmount: 2,
      exposureAmountCv: 2
    };

    if (!this.store.getState().common.inputData.newWindowActionUrl) {
      if (
        this.store.getState().common.inputData.actionUrl === '/distribution'
      ) {
        this.isdistFacilityNameVisible = true;
      } else {
        this.isdistFacilityNameVisible = false;
      }
    } else {
      if (
        this.store.getState().common.inputData.newWindowActionUrl ===
        '/distribution'
      ) {
        this.isdistFacilityNameVisible = true;
      } else {
        this.isdistFacilityNameVisible = false;
      }
    }

    this.BreadcrumbsDrlDwn = this.store.getState().common.csLookupObject.lookupArgs.drillDownPath;
    this.localizeData = localizeData;

    this.store.subscribe(() => {
      this.DrillDownLookupVisible = this.store.getState().common.isShowLookupDrillDawn;
    });

    this.drillDownDatalistDS$.subscribe(data => {
      this.drillDownDataSourcebeforeLocalization = this.localizeData(
        data,
        this.amountValues
      );
      this.drillDownDataSource = this.drillDownDataSourcebeforeLocalization;
      console.log(data);
    });

    this.sysParams$.subscribe(data => {
      this.sysCurrency = '[' + data.sbcCode + ']';
    });
  }

  ngAfterViewInit() {
    this.store.dispatch<any>(this.commonActions.getDrillDownLookup());
  }

  OnInitCond = () => {
    setTimeout(() => {
      this.ngOnInit();
    }, 0);
  };

  ngOnInit() {
    this.drillDownlookupheight = window.innerHeight;
    this.drilllookupwidth = window.innerWidth;
    this.drillDownlookupContentheight = this.drillDownlookupheight - 150;

    console.log('I AM IN DRILL DAWN');
    this.lookupTitle = 'Limit and Portfolio Cap Details - Drill Down';
    this.store.dispatch<any>(this.commonActions.showLookupDrillDown());

    this.lookupComponents = [
      new ComponentItem('Transaction', TransactionDetailLookupComponent, {
        lookupUrl: '/transaction',
        targetControls: '',
        targetFields: ''
      }),
      new ComponentItem('pbLookup', ParticipationBoughtDetailLookupComponent, {
        lookupUrl: '/partbought',
        targetControls: '',
        targetFields: ''
      }),
      new ComponentItem('Distribution', DistributionDetailLookupComponent, {
        lookupUrl: '',
        targetControls: '',
        targetFields: ''
      })
    ];
  }

  closeDrillDownPopup() {
    this.store.dispatch<any>(this.commonActions.hideLookupDrillDown());
    this.store.dispatch<any>(this.commonActions.loadDrillDownData(''));
  }

  CVFieldLocalizationCrncy(key) {
    return formatMessage(key, '') + ' ' + this.sysCurrency;
  }

  // ******************************DYNAMIC LOOKUP***************************************//
  loadLookupComponent = (clickIndex, lookupArgs: any = {}) => {
    const componentItem = this.lookupComponents[clickIndex];
    const componentObject =
      componentItem.component === null
        ? DynamicLookupComponent
        : componentItem.component;
    const componentFactory = this.componentFactoryResolver.resolveComponentFactory(
      componentObject
    );
    //console.log(this.lookupHost);
    const viewContainerRef = this.lookupHost.viewContainerRef;
    //console.log(viewContainerRef);
    viewContainerRef.clear();

    const componentRef = viewContainerRef.createComponent(componentFactory);
    this.gDynamicComponents.push(viewContainerRef);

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

  ShowLookup = (lookupId: string, lookupArgs: any = {}) => {
    //console.log('yahan aya');
    this.store.dispatch<any>(this.commonActions.showLookup());
    const lookupIndex = this.lookupComponents.findIndex(element => {
      return element.componentId === lookupId;
    });

    this.loadLookupComponent(lookupIndex, lookupArgs);
  };

  //**************************************************************************************** */
  dealLookup(e) {
    console.log(e);
    if (e.data.dealTypeName === 'Transaction') {
      this.showLookupIncreamentAccordionLevel();
      this.TransDetailShowLookup(e.data.dealSysSeq, 'Transaction');
    } else if (e.data.dealTypeName === 'Participation Bought') {
      this.showLookupIncreamentAccordionLevel();
      this.PBDetailShowLookup(e.data.dealSysSeq, 'pbLookup');
    } else if (e.data.dealTypeName === 'Distribution') {
      this.showLookupIncreamentAccordionLevel();
      this.DistDetailShowLookup(e.data.dealSysSeq, 'Distribution');
    }
  }

  TransDetailShowLookup = (sysseq, lookupId: string) => {
    /** calling the lookup with the given lookupArgs */

    this.store.dispatch<any>(
      this.commonActions.setInputData('trxDetailLookupSysSeq', sysseq)
    );

    this.store.dispatch<any>(
      this.commonActions.setInputData('CurrentRoute', '')
    );

    // for Transaction Detail
    this.store.dispatch<any>(
      this.commonActions.setInputData('newWindowSysSeq', sysseq)
    );

    // for Transaction Detail
    this.store.dispatch<any>(
      this.commonActions.setInputData('newWindowActionUrl', '/transaction')
    );

    // for guarantor
    this.store.dispatch<any>(
      this.commonActions.setInputData(
        'newWindowGuaranterUrl',
        '/transaction/' + sysseq + '/guarantor'
      )
    );
    // for collateral
    this.store.dispatch<any>(
      this.transactionActions.getTransDetailLookup('/transaction', sysseq)
    );

    this.ShowLookup(
      lookupId,
      this.store.getState().common.csLookupObject.lookupArgs
    );
  };

  PBDetailShowLookup = (sysseq, lookupId: string) => {
    this.store.dispatch<any>(
      this.commonActions.setInputData('CurrentRoute', '')
    );

    // for Transaction Detail
    this.store.dispatch<any>(
      this.commonActions.setInputData('newWindowSysSeq', sysseq)
    );

    // for Transaction Detail
    this.store.dispatch<any>(
      this.commonActions.setInputData('newWindowActionUrl', '/partbought')
    );

    this.store.dispatch<any>(
      this.commonActions.setInputData('pbDetailLookupSysSeq', sysseq)
    );

    this.ShowLookup(lookupId);
  };

  DistDetailShowLookup = (sysseq, lookupId: string) => {
    this.store.dispatch<any>(
      this.commonActions.setInputData('CurrentRoute', '')
    );

    // for Transaction Detail
    this.store.dispatch<any>(
      this.commonActions.setInputData('newWindowSysSeq', sysseq)
    );

    // for Transaction Detail
    this.store.dispatch<any>(
      this.commonActions.setInputData('newWindowActionUrl', '/distribution')
    );

    this.store.dispatch<any>(
      this.commonActions.setInputData('fromDistribution', true)
    );

    this.store.dispatch<any>(
      this.commonActions.setInputData('gActionDsDist', [])
    );

    this.store.dispatch<any>(
      this.commonActions.setInputData('hideActionList', true)
    );
    // this.store.dispatch<any>(
    //   this.commonActions.setInputData('pbDetailLookupSysSeq', sysseq)
    // );

    this.ShowLookup(lookupId);
  };
}
