import {
  Component,
  OnInit,
  ComponentFactoryResolver,
  ViewChild
} from '@angular/core';

import { NgRedux, select } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
//import { LmtAndprtfoliocapDetail } from './lmt-andprtfoliocap-detail';
import { ComponentItem } from 'app/modules/common/components/Host/component-host-item';
import { DynamicLookupComponent } from 'app/modules/common/components/Lookups/dynamic-lookup.component';
import { LookupHostDirective } from 'app/modules/common/components/Host/lookup-host.directive';
import { CoreComponent } from 'app/modules/common/components/CoreScripts/core.component';
import { CurrencyLookupComponent } from 'app/modules/setup/components/currency/currency-lookup/currency-lookup.component';
import CustomStore from 'devextreme/data/custom_store';
import { DxDataGridComponent } from 'devextreme-angular';
import {
  CurrencyDirectiveFunctions,
  localizeData
} from 'app/modules/common/directives/currency-directive-functions';
import { DecimalPipe } from '@angular/common';
import { CommitedLookupComponent } from 'app/modules/operations/components/common/commited-lookup/commited-lookup.component';
import { RestrictionLookupComponent } from 'app/modules/operations/components/common/restriction-lookup/restriction-lookup.component';
import { LmtAndprtfoliocapDetail } from '../limitAvailabilityCheck/lac-check/lac';

@Component({
  selector: 'corr-lac',
  templateUrl: './lac.component.html',
  styleUrls: ['./lac.component.scss']
})
export class LacComponent extends CoreComponent implements OnInit {
  @ViewChild('lookupGrid') lookupGrid: DxDataGridComponent;
  dynamicLookupVisibleCond: boolean;
  lookupComponents: ComponentItem[];
  inputLookupData$;

  @ViewChild(LookupHostDirective) lookupHost: LookupHostDirective;
  @select(['common', 'LacListData']) listDS$;
  @select(['common', 'LacGlobalPositionListData']) LacGlobalPositionListDS$;
  @select(['sysParams', 'sysParamsDetailData']) sysParams$;

  amountValues;
  localizeData;

  lookupTitle: any;
  lookupDS: any;
  GlobalPositionlookupDS: any;
  params: any = {};
  systemBaseCurrency: any;

  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    public router: Router,
    public activatedRoute: ActivatedRoute,
    public componentFactoryResolver: ComponentFactoryResolver,
    public route: ActivatedRoute,
    private currencyDirectiveFunctions: CurrencyDirectiveFunctions,
    public decimalPipe: DecimalPipe
  ) {
    super(store, router, activatedRoute, commonActions);
    this.OnInitCond();

    this.localizeData = localizeData;
    ////commentRemoved
    this.sysParams$.subscribe(data => {
      this.systemBaseCurrency = '[' + data.sbcCode + ']';
    });

    this.listDS$.subscribe(data => {
      // //commentRemoved(data);
      this.lookupDS = this.localizeData(data, this.amountValues);
      // this.lookupDS = data;
      //commentRemoved(data);
    });

    this.LacGlobalPositionListDS$.subscribe(data => {
      // //commentRemoved(data);
      this.GlobalPositionlookupDS = data;
      // this.lookupDS = data;
      //commentRemoved(data);
    });
  }

  getNormalValue(t) {
    return Number.parseFloat(
      this.currencyDirectiveFunctions.convertToSimpleValue(t)
    );
  }

  ngOnInit() {
    this.amountValues = [
      'totalAllocation',
      'availableReservedAmt',
      'blockedAmtCountervalue',
      'utilizedAmtCountervalue',
      'mitigatedAmtCountervalue',
      'availableReservedAmt',
      'futureAvailableAmt',
      'submitedAmt'
    ];
    ////commentRemoved
    this.lookupTitle = 'Limit and Portfolio Cap Details';
    this.lookupDS = new Object() as LmtAndprtfoliocapDetail;

    this.store.dispatch<any>(this.commonActions.showLookupCond());
    this.inputLookupData$ = this.store.subscribe(() => {
      this.dynamicLookupVisibleCond = this.store.getState().common.isShowLookupCond;
    });
    this.store.dispatch<any>(
      this.commonActions.setInputData('listUrl', '/lac')
    );
    this.store.dispatch<any>(
      this.commonActions.setInputData(
        'lacglobalpositionURL',
        '/lacglobalposition'
      )
    );
    //commentRemoved(this.store.getState().common.csLookupObject.lookupUrl);
    this.store.dispatch<any>(this.commonActions.getLacLookup());
    this.store.dispatch<any>(this.commonActions.getlacglobalpositionLookup());

    this.lookupComponents = [
      new ComponentItem('numberlookup', CurrencyLookupComponent, {
        lookupUrl: '/currency',
        targetControls: '',
        targetFields: ''
      }),
      new ComponentItem('Commited', CommitedLookupComponent, {
        lookupUrl: this.store.getState().common.inputData.actionUrl + '/',
        targetControls: '',
        targetFields: ''
      }),
      new ComponentItem('Restriction', RestrictionLookupComponent, {
        lookupUrl: this.store.getState().common.inputData.actionUrl + '/',
        targetControls: '',
        targetFields: ''
      })
    ];
  }
  OnInitCond = () => {
    setTimeout(() => {
      this.ngOnInit();
    }, 0);
  };

  closePopupCond() {
    ////commentRemoved
    this.store.dispatch<any>(this.commonActions.hideLookupCond());
  }

  loadLookupComponent = (clickIndex, lookupArgs: any = {}) => {
    const componentItem = this.lookupComponents[clickIndex];
    const componentObject =
      componentItem.component === null
        ? DynamicLookupComponent
        : componentItem.component;
    const componentFactory = this.componentFactoryResolver.resolveComponentFactory(
      componentObject
    );
    //commentRemoved(this.lookupHost);
    const viewContainerRef = this.lookupHost.viewContainerRef;
    //commentRemoved(viewContainerRef);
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
    ////commentRemoved
    this.store.dispatch<any>(this.commonActions.showLookup());
    const lookupIndex = this.lookupComponents.findIndex(element => {
      return element.componentId === lookupId;
    });

    this.loadLookupComponent(lookupIndex, lookupArgs);
  };

  filterAutoLookup = (pFilter, pLookupUrl) => {
    this.store.dispatch<any>(
      this.commonActions.loadAutoLookup({
        filter: pFilter,
        lookupUrl: pLookupUrl
      })
    );
  };

  // ----------------end

  showNoLookup = (lookupId: string) => {
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: ''
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(
      lookupId,
      this.store.getState().common.csLookupObject.lookupArgs
    );
  };

  expandAll = () => {
    this.lookupGrid.instance.expandAll();
  };

  collapseAll = () => {
    this.lookupGrid.instance.collapseAll();
  };

  AllCommitedLimitsLookup = () => {
    this.store.dispatch<any>(
      this.commonActions.setLookupParamData(
        'limitCheckdealViolationSysSeq',
        this.store.getState().common.inputData.sysSeq
      )
    );
    this.store.dispatch<any>(
      this.commonActions.setLookupParamData(
        'lookupUrlComActor',
        '/commitedrestrictions'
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

  AllRestrictionsLookup = () => {
    this.store.dispatch<any>(
      this.commonActions.setLookupParamData(
        'limitCheckdealViolationSysSeq',
        this.store.getState().common.inputData.sysSeq
      )
    );
    this.store.dispatch<any>(
      this.commonActions.setLookupParamData(
        'lookupUrlResActor',
        '/commitedrestrictions'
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

  showCommitedLookup = e => {
    ////commentRemoved
    this.store.dispatch<any>(
      this.commonActions.setLookupParamData(
        'limitCheckdealViolationSysSeq',
        e.row.data.items[0].items[0].items[0].actorSysSeq
      )
    );
    this.store.dispatch<any>(
      this.commonActions.setLookupParamData(
        'lookupUrlComActor',
        '/commitedrestrictions'
      )
    );
    this.showComLookup('Commited');
  };
}
