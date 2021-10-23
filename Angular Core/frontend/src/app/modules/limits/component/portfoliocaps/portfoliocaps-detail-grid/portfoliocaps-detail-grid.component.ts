import {
  Component,
  OnInit,
  OnDestroy,
  ViewChild,
  ComponentFactoryResolver
} from '@angular/core';
import { DetailComponent } from 'app/modules/common/components/CoreScripts/detail.component';
import { cbLimitTypeDetail } from '../../cblimit/cblimit-detail-grid/cblimit-detail-grid';
import { DxDataGridComponent } from 'devextreme-angular';
import { select, NgRedux } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { SubtabActions } from 'app/appstore/subtab/subtab.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { DataService } from 'app/appstore/data.service';
import { ComponentItem } from 'app/modules/common/components/Host/component-host-item';
import { DecimalPipe } from '@angular/common';
import DataSource from 'devextreme/data/data_source';
import { LimitCommonEnums } from '../../common/common-limit.enums';
import ArrayStore from 'devextreme/data/array_store';
import { PortfoliocapsActions } from 'app/appstore/limit/portfoliocaps/portfolio.actions';
import { PortfoliocapsDetailAllocationsetupComponent } from '../portfoliocaps-detail-allocationsetup/portfoliocaps-detail-allocationsetup.component';
import { localizeData } from '../../../../common/directives/currency-directive-functions';
import { DynamicComponentLoadingComponent } from 'app/modules/common/components/CoreScripts/dynamicComponentLoading';

@Component({
  selector: 'corr-portfolio-detail-grid',
  templateUrl: './portfoliocaps-detail-grid.component.html'
})
export class PortfoliocapsDetailGridComponent
  extends DynamicComponentLoadingComponent
  implements OnInit, OnDestroy {
  @ViewChild(DxDataGridComponent) dataGrid: DxDataGridComponent;

  @select(['portfoliocap', 'GridDetailData']) gridDetailData$;
  @select(['common', 'csDetailData']) parentdetailDS$;
  @select(['sysParams', 'sysParamsDetailData']) sysParams$;
  localizeData: any;
  amountValues: any = {};
  parentSysSeq: number;
  globalLimit = [];
  tenorLimit = [];
  sortTenorLmt = [];
  tenorDataSourceStorage: any;
  tempStorage: any;
  isUnlmtd1: number;
  sysCurrency: string;
  allocCurrency: string;
  cgTargetControls: any;
  cgTargetFields: any;
  gridInstance: any;
  directiveValues: any;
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
* @param {portfoliocapActions} portfoliocapActions is portfolio Store action object 
 */
  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    componentFactoryResolver: ComponentFactoryResolver,
    public portfoliocapActions: PortfoliocapsActions,
    public decimalPipe: DecimalPipe,
    public router: Router,
    public route: ActivatedRoute
  ) {
    super(store, componentFactoryResolver, commonActions);
    this.tenorDataSourceStorage = [];
    this.localizeData = localizeData;
    this.amountValues = {
      cummAlloc: 2,
      cummAllocCV: 2,
      blkAmtCV: 2,
      utlzAmtCV: 2,
      mtgAmtCv: 2,
      availableAmtCV: 2,
      nonCummAllocCV: 2,
      unsoldAmtCv: 2
    };
  }
  /**
   *The ngOnInit function is one of an Angular component's life-cycle methods.
   *Life cycle methods (or hooks) in Angular components allow you to run a piece
   *of code at different stages of the life of a component.
   *The ngOnInit method is called shortly after the component is created.
   *This method cantains code of portfolio component like initialize default variables,
   *initialize reactive form dataset etc.
   */
  ngOnInit() {
    this.directiveValues = [
      'cummAlloc',
      'cummAllocCV',
      'blkAmtCV',
      'utlzAmtCV',
      'mtgAmtCv',
      'availableAmtCV',
      'nonCummAllocCV',
      'unsoldAmtCv'
    ];

    this.sysParams$.subscribe(data => {
      this.sysCurrency = data.sbcCode;
    });
    this.parentdetailDS$.subscribe(dataoriginal => {
      const data = dataoriginal[dataoriginal.length - 1];
      this.allocCurrency = data.ccyCode;
    });
    this.store.dispatch<any>(
      this.portfoliocapActions.getPortfolioDetailGrid(
        LimitCommonEnums.PORTFOLIO_DETAIL_GRID_URL
      )
    );
    this.DynamicComponents = [
      new ComponentItem(
        'allocationSetupLookup',
        PortfoliocapsDetailAllocationsetupComponent,
        {}
      )
    ];

    this.getGridData();
  }

  ngOnDestroy() {
    this.gridDetailData$.unsubscribe();
  }
  /**
   * In this function oportfolio detail grid call is dipatching after
   * and subscribing same data to separate two stremes of data one for global grid,
   * another for tenor limit we are using Master child grid we have to seperate data in
   * tenorLimit and globalLimit on certain conditions
   */
  getGridData() {
    this.store.dispatch<any>(
      this.portfoliocapActions.getPortfolioDetailGrid(
        LimitCommonEnums.PORTFOLIO_DETAIL_GRID_URL
      )
    );

    this.gridDetailData$.subscribe(origData => {
      let data = this.localizeData(origData, this.amountValues);

      while (this.tenorLimit.length != 0) {
        this.tenorLimit.pop();
      }
      while (this.globalLimit.length != 0) {
        this.globalLimit.pop();
      }
      while (this.tenorDataSourceStorage.length != 0) {
        this.tenorDataSourceStorage.pop();
      }
      if (data != '' || data != undefined || data.length != 0) {
        for (let i = 0; i < data.length; i++) {
          if (
            data[i].lmtEntityCode === 'TN' ||
            data[i].lmtEntitySysSeq == 100
          ) {
            this.tenorLimit.push(data[i]);
          } else {
            this.globalLimit.push(data[i]);
          }
        }
      }
    });
  }
  /**
   * This function get sysseq as key and filter all child record corresponds
   * to that key or paerent
   * @param key
   */
  getTenors(key) {
    let item = this.tenorDataSourceStorage.find(i => i.key === key);

    if (!item) {
      item = {
        key: key,
        dataSourceInstance: new DataSource({
          store: new ArrayStore({
            data: this.tenorLimit,
            key: 'sysSeq'
          }),
          filter: ['prntDETSysSeq', '=', key]
        })
      };

      this.tenorDataSourceStorage.push(item);
    }
    return item.dataSourceInstance;
  }

  masterGridColumnResized() {
    var detailContainers = this.gridInstance.element().find('.internal-grid');
    if (detailContainers.length) {
      for (var j = 0; j < detailContainers.length; j++) {
        var detailGridInstance = detailContainers.get(j).dxDataGrid('instance');
        detailGridInstance.beginUpdate();
        for (var i = 0; i < this.gridInstance.columnCount(); i++) {
          detailGridInstance.columnOption(
            i,
            'width',
            this.gridInstance.columnOption(i, 'width')
          );
          detailGridInstance.columnOption(
            i,
            'visibleWidth',
            this.gridInstance.columnOption(i, 'visibleWidth')
          );
        }
        detailGridInstance.endUpdate();
      }
    }
  }
  onContentReady(a) {
    a.component.columnOption('command:select', 'visibleIndex', 999);
  }
  onContentReadyM(b) {
    b.component.columnOption('command:select', 'visibleIndex', 999);
    b.component
      .getView('columnHeadersView')
      .resizeCompleted.remove(this.masterGridColumnResized);
    b.component
      .getView('columnHeadersView')
      .resizeCompleted.add(this.masterGridColumnResized);
    this.masterGridColumnResized();
  }

  /**
   * In this function we are loading Tenor lookup on selection of tenor
   * from child grid this function invoke on cell click of tenor record
   */
  loadTenorLookup = aa => {
    if (aa.rowType !== 'data') {
      return;
    }
    ////commentRemoved("tenorlokup",e.data.sysSeq);

    if (aa.columnIndex === 0) {
      /** setting lookup args with ctrySysSeq */
      this.store.getState().common.csLookupObject.lookupArgs = {
        portfoliolimitAllocSysSeq: aa.data.sysSeq
      };

      /** calling the lookup with the given lookupArgs */
      this.ShowLookup(
        'allocationSetupLookup',
        this.store.getState().common.csLookupObject.lookupArgs
      );
    }
  };
  /**
   * This function invoke on onToolbarPreparing action in dx-grid,
   * this function basically shows refersh buttion on top of grid
   * @param e
   */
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
  /**
   * This function call on each click of grid referesh button,
   * in this function we empty all datasources and resign all datasource
   */

  refreshDataGrid() {
    this.dataGrid.instance.refresh();
    this.gridDetailData$.unsubscribe();
    //   ;
    while (this.tenorLimit.length != 0) {
      this.tenorLimit.pop();
    }
    while (this.globalLimit.length != 0) {
      this.globalLimit.pop();
    }
    while (this.tenorDataSourceStorage.length != 0) {
      this.tenorDataSourceStorage.pop();
    }
    this.getGridData();
  }
}
