import {
  Component,
  OnInit,
  ViewChild,
  ComponentFactoryResolver,
  AfterViewInit
} from '@angular/core';
import { NgRedux, select } from '@angular-redux/store';
import { CoreComponent } from 'app/modules/common/components/CoreScripts/core.component';
import { DxDataGridComponent } from 'devextreme-angular';
import { ComponentItem } from 'app/modules/common/components/Host/component-host-item';
import { LookupHostDirective } from 'app/modules/common/components/Host/lookup-host.directive';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import {
  CurrencyDirectiveFunctions,
  localizeData
} from 'app/modules/common/directives/currency-directive-functions';
import { DecimalPipe } from '@angular/common';
import { LmtAndprtfoliocapDetail } from '../../limitAvailabilityCheck/lac-check/lac';
import { CurrencyLookupComponent } from 'app/modules/setup/components/currency/currency-lookup/currency-lookup.component';
import { CommitedLookupComponent } from 'app/modules/operations/components/common/commited-lookup/commited-lookup.component';
import { RestrictionLookupComponent } from 'app/modules/operations/components/common/restriction-lookup/restriction-lookup.component';
import { DrillDownLACComponent } from '../../drill-down-lac/drill-down-lac.component';
import { DynamicLookupComponent } from 'app/modules/common/components/Lookups/dynamic-lookup.component';
import { DataService } from 'app/appstore/data.service';
import { HttpErrorResponse } from '@angular/common/http';
import notify from 'devextreme/ui/notify';
import { AppLinks } from 'app/modules/common/enums-constants/app-links.const';

@Component({
  selector: 'corr-lac-check',
  // templateUrl: './lac-check-forheader.component.html',
  templateUrl: './lac-check.component.html',
  styleUrls: ['./lac-check.component.scss']
})
export class LacCheckComponent extends CoreComponent
  implements OnInit, AfterViewInit {
  @ViewChild('LimitAndPortfolioDetail')
  LimitAndPortfolioDetail: DxDataGridComponent;

  dynamicLookupVisibleCond: boolean;
  lookupComponents: ComponentItem[];
  inputLookupData$;
  masterDetailProp;

  @ViewChild(LookupHostDirective) lookupHost: LookupHostDirective;
  @select(['common', 'LacListData']) listDS$;
  @select(['common', 'LacGlobalPositionListData']) LacGlobalPositionListDS$;
  @select(['sysParams', 'sysParamsDetailData']) sysParams$;
  @select(['userData', 'userDetailData']) userData$;
  amountValues;
  localizeData;

  lookupTitle: any;
  lookupDS: any;
  GlobalPositionlookupDS: any;
  params: any = {};
  systemBaseCurrency: any;

  AllData;
  isShowCommitedLookup;

  drillDownPathBrdCr;

  visibleSortColumn;

  slac;

  ForReport: any;
  AllDataForgrid: any;

  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    public router: Router,
    public activatedRoute: ActivatedRoute,
    public componentFactoryResolver: ComponentFactoryResolver,
    public route: ActivatedRoute,
    private currencyDirectiveFunctions: CurrencyDirectiveFunctions,
    public decimalPipe: DecimalPipe,
    public dataService: DataService
  ) {
    super(store, router, activatedRoute, commonActions);
    this.OnInitCond();

    this.amountValues = {
      totalAllocationCountervalue: 2,
      totalAllocation: 2,
      availableReservedAmt: 2,
      blockedAmtCountervalue: 2,
      utilizedAmtCountervalue: 2,
      mitigatedAmtCountervalue: 2,
      availableAmt: 2,
      futureAvailableAmt: 2,
      submitedAmt: 2
    };

    this.localizeData = localizeData;

    this.sysParams$.subscribe(data => {
      this.systemBaseCurrency = '[' + data.sbcCode + ']';
    });

    this.listDS$.subscribe(data => {
      if (data) {
        console.log('++', data);
        this.ForReport = data.map(x => Object.assign({}, x));
        this.AllDataForgrid = data.map(x => Object.assign({}, x));

        this.AllData = this.localizeData(
          this.AllDataForgrid,
          this.amountValues
        );

        console.log('==', this.AllData);

        console.log(this.ForReport);
      }
    });

    this.LacGlobalPositionListDS$.subscribe(data => {
      this.GlobalPositionlookupDS = data;
    });
  }

  getNormalValue(t) {
    return Number.parseFloat(
      this.currencyDirectiveFunctions.convertToSimpleValue(t)
    );
  }

  ngOnInit() {
    this.visibleSortColumn = false;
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

    this.lookupComponents = [
      new ComponentItem('numberlookup', CurrencyLookupComponent, {
        lookupUrl: '/currency',
        targetControls: '',
        targetFields: ''
      }),
      new ComponentItem('Commited', CommitedLookupComponent, {
        lookupUrl: '',
        // lookupUrl: this.store.getState().common.inputData.actionUrl + '/',
        targetControls: '',
        targetFields: ''
      }),
      new ComponentItem('Restriction', RestrictionLookupComponent, {
        // lookupUrl: this.store.getState().common.csLookupObject.lacLookupUrl,
        lookupUrl: '',
        targetControls: '',
        targetFields: ''
      }),
      new ComponentItem('drillDown', DrillDownLACComponent, {
        lookupUrl: '/limitdrilldown/drilldown',
        targetControls: '',
        targetFields: ''
      })
    ];
  }
  ngAfterViewInit() {
    if (this.store.getState().menu.currentUrl !== '/slac') {
      this.store.dispatch<any>(this.commonActions.getLacLookup());
      this.store.dispatch<any>(this.commonActions.getlacglobalpositionLookup());
      this.slac = true;
    } else {
      this.slac = false;
    }
  }
  OnInitCond = () => {
    setTimeout(() => {
      this.ngOnInit();
    }, 0);
  };

  closePopupCond() {
    //console.log('closePopupCond');
    this.store.dispatch<any>(this.commonActions.hideLookupCond());

    this.store.dispatch<any>(this.commonActions.loadedLacList(''));
    this.store.dispatch<any>(
      this.commonActions.loadedglobalpositionLacList('')
    );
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
    this.LimitAndPortfolioDetail.instance.expandAll(1);
  };

  collapseAll = () => {
    this.LimitAndPortfolioDetail.instance.collapseAll(1);
  };

  AllCommitedLimitsLookup = () => {
    if (this.store.getState().common.inputData.actionUrl === '/slac') {
      this.store.dispatch<any>(
        this.commonActions.setLookupParamData('lookupUrlCmtdResSinglActr', '')
      );
    } else {
      this.store.dispatch<any>(
        this.commonActions.setLookupParamData(
          'lookupUrlComtd',
          this.store.getState().common.csLookupObject.lacLookupUrl
        )
      );

      this.store.dispatch<any>(
        this.commonActions.setLookupParamData(
          'committedLimitLookup',

          // this.store.getState().common.inputData.sysSeq +
          '/commitedrestrictions/' + this.AllData[0].legalEntitySysSeq
        )
      );
    }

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
    if (this.store.getState().common.inputData.actionUrl === '/slac') {
      this.store.dispatch<any>(
        this.commonActions.setLookupParamData('lookupUrlCmtdResSinglActr', '')
      );
    } else {
      this.store.dispatch<any>(
        this.commonActions.setLookupParamData(
          'lookupUrlRes',
          this.store.getState().common.csLookupObject.lacLookupUrl
        )
      );

      this.store.dispatch<any>(
        this.commonActions.setLookupParamData(
          'CommittedRes',

          // this.store.getState().common.inputData.sysSeq +
          '/commitedrestrictions/' + this.AllData[0].legalEntitySysSeq
        )
      );
    }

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
    if (this.store.getState().common.inputData.actionUrl === '/slac') {
      this.store.dispatch<any>(
        this.commonActions.setLookupParamData(
          'lookupUrlCmtdResSinglActr',
          '/transaction/'
        )
      );

      this.store.dispatch<any>(
        this.commonActions.setLookupParamData(
          'committedLimitLookup',

          e.data.items[0].items[0].items[0].items[0].actorSysSeq +
            '/commitedrestrictions/' +
            e.data.items[0].items[0].items[0].items[0].legalEntitySysSeq
        )
      );
    } else {
      this.store.dispatch<any>(
        this.commonActions.setLookupParamData(
          'lookupUrlComtd',
          this.store.getState().common.inputData.actionUrl + '/'
        )
      );

      this.store.dispatch<any>(
        this.commonActions.setLookupParamData(
          'committedLimitLookup',

          e.data.items[0].items[0].items[0].items[0].actorSysSeq +
            '/commitedrestrictions/' +
            e.data.items[0].items[0].items[0].items[0].legalEntitySysSeq
        )
      );
    }

    this.showComLookup('Commited');
  };

  showRestrictionLookup = e => {
    if (this.store.getState().common.inputData.actionUrl === '/slac') {
      this.store.dispatch<any>(
        this.commonActions.setLookupParamData(
          'lookupUrlCmtdResSinglActr',
          '/transaction/'
        )
      );

      this.store.dispatch<any>(
        this.commonActions.setLookupParamData(
          'committedLimitLookup',

          e.data.items[0].items[0].items[0].items[0].actorSysSeq +
            '/commitedrestrictions/' +
            e.data.items[0].items[0].items[0].items[0].legalEntitySysSeq
        )
      );
    } else {
      this.store.dispatch<any>(
        this.commonActions.setLookupParamData(
          'lookupUrlRes',
          this.store.getState().common.inputData.actionUrl + '/'
        )
      );

      this.store.dispatch<any>(
        this.commonActions.setLookupParamData(
          'CommittedRes',

          e.data.items[0].items[0].items[0].items[0].actorSysSeq +
            '/commitedrestrictions/' +
            e.data.items[0].items[0].items[0].items[0].legalEntitySysSeq
        )
      );
    }
    this.showResLookup('Restriction');
  };

  /********************************DRILLDOWN WORKING**************************************/

  getDrillDownLookup(e) {
    console.log(e);

    let drillDownTypeLAC;
    switch (e.column.caption) {
      case 'Blocked':
        drillDownTypeLAC = 40;
        break;
      case 'Mitigated':
        drillDownTypeLAC = 30;
        break;
      case 'Submitted':
        drillDownTypeLAC = 10;
        break;
      case 'Utilized':
        drillDownTypeLAC = 20;
        break;
    }

    let splitString = e.data.actorName.split(';');
    let headerActorname = '';
    console.log(splitString);
    console.log(splitString[splitString.length - 1]);
    for (let i = 0; i < splitString.length - 1; i++) {
      //   ;
      headerActorname += splitString[i];
    }
    console.log(headerActorname);
    if (e.data.prntSysSeq === null) {
      this.drillDownPathBrdCr =
        e.data.actorName4DDBreadCrumb +
        ' > ' +
        e.data.groupKey +
        ' > ' +
        e.data.subKey +
        ' > ' +
        'Global' +
        ' (' +
        e.column.caption +
        ')';
    } else if (e.data.prntSysSeq !== null) {
      this.drillDownPathBrdCr =
        e.data.actorName4DDBreadCrumb +
        ' > ' +
        e.data.groupKey +
        ' > ' +
        e.data.subKey +
        ' > ' +
        e.data.tenors +
        ' (' +
        e.column.caption +
        ')';
    }

    this.store.getState().common.csLookupObject.lookupArgs = {
      drillDownPath: this.drillDownPathBrdCr,

      actorType: e.data.actorType,
      limitDetailSysSeq: e.data.limitDetailSysSeq,
      drillDownType: drillDownTypeLAC
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(
      'drillDown',
      this.store.getState().common.csLookupObject.lookupArgs
    );

    console.log('Drilldawn');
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

  printLac() {
    console.log(this.ForReport);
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
      .downloadFileLac('/lac/report', this.ForReport, {
        currentUserName: userName,
        currentName: name,
        currentSiteId: siteCode,
        currentLeName: leName,
        currentUserSysSeq: userSysSeq
      })
      .subscribe(
        (data: any) => {
          if (data) {
            notify('Downloaded', 'success', 3000);

            // let blob: any = new Blob([data.blob()], {
            //   type: 'text/json; charset=utf-8'
            // });
            console.log('dataaaaaaa', data.corrdata);

            window.location.href =
              AppLinks.BASE_API_URL + '/lac/report?fileName=' + data.corrdata;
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

  myfunc(e) {
    console.log('aff', e);
  }
}
