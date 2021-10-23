import {
  Component,
  OnInit,
  ViewChild,
  ComponentFactoryResolver,
  OnDestroy
} from '@angular/core';
import { GridComponent } from 'app/modules/common/components/CoreScripts/grid.component';
import { DxDataGridComponent } from 'devextreme-angular';
import { NgRedux, select } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import {
  GlobalLimit,
  TenorLimit,
  cbLimitTypeDetail
} from './cblimit-detail-grid';
import { localizeData } from '../../../../common/directives/currency-directive-functions';
import { DataService } from 'app/appstore/data.service';
import { filter } from 'rxjs/operators';
import { delay } from 'q';
import DataSource from 'devextreme/data/data_source';
import ArrayStore from 'devextreme/data/array_store';
import { DetailComponent } from 'app/modules/common/components/CoreScripts/detail.component';
import { ComponentItem } from 'app/modules/common/components/Host/component-host-item';
import { CblimitDetailAllocationsetupComponent } from '../cblimit-detail-allocationsetup/cblimit-detail-allocationsetup.component';
import { SubtabActions } from 'app/appstore/subtab/subtab.actions';
import { LimitCommonEnums } from '../../common/common-limit.enums';
import { DecimalPipe } from '@angular/common';
import { DynamicComponentLoadingComponent } from 'app/modules/common/components/CoreScripts/dynamicComponentLoading';
import * as _ from 'lodash';
//import _ = require('lodash');
@Component({
  selector: 'corr-cblimit-detail-grid',
  templateUrl: './cblimit-detail-grid.component.html'
}) //extends GridComponent<GlobalLimit>
export class CblimitDetailGridComponent extends DynamicComponentLoadingComponent
  implements OnInit, OnDestroy {
  @ViewChild(DxDataGridComponent) dataGrid: DxDataGridComponent;

  @select(['subtab', 'subGridDetailData']) gridDetailData$;
  @select(['common', 'isUnlmtd']) isUnlmtd$;
  @select(['sysParams', 'sysParamsDetailData']) sysParams$;
  @select(['common', 'csDetailData']) parentdetailDS$;
  @select(['common', 'isNewRecord']) isNewRecord$;
  // @select(['common', 'csDetailData']) parent11detailDS$;
  localizeData: any;
  amountValues: any;
  parentSysSeq: number;
  globalLimit: any = [];
  globalLimitAfterSorting: any = [];
  tenorLimit = [];
  sortTenorLmt = [];
  tenorDataSourceStorage: any;
  isUnlmtd1: number;
  isUtilize: any;
  sysCurrency: string;
  allocCurrency: string;
  directiveValues: any;
  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    componentFactoryResolver: ComponentFactoryResolver,
    public subtabActions: SubtabActions,
    public router: Router,
    public route: ActivatedRoute,
    public service: DataService,
    public decimalPipe: DecimalPipe
  ) {
    //super(store, commonActions, componentFactoryResolver, router, route);
    super(store, componentFactoryResolver, commonActions);
    this.tenorDataSourceStorage = [];
    this.localizeData = localizeData;
    this.amountValues = {
      cummAlloc: 2,
      cummAllocCV: 2,
      tempAllocCV: 2,
      totalAllocCV: 2,
      availableReserveAmtCV: 2,
      blkAmtCV: 2,
      utlzAmtCV: 2,
      mtgAmtCv: 2,
      availableAmtCV: 2,
      submitAmtCV: 2,
      nonCummAllocCV: 2
    };
  }
  ngOnInit() {
    // this.route.params.subscribe(params => {
    //   this.setInputData(
    //     'sysSeq',
    //     this.store.getState().common.inputData.sysSeq
    //   );
    // this.setInputData('actionUrl', '/cblimitdetail/');
    // });
    //  ;
    this.directiveValues = [
      'cummAlloc',
      'cummAllocCV',
      'tempAllocCV',
      'totalAllocCV',
      'availableReserveAmtCV',
      'blkAmtCV',
      'utlzAmtCV',
      'mtgAmtCv',
      'availableAmtCV',
      'submitAmtCV',
      'nonCummAllocCV'
    ];
    this.sysParams$.subscribe(data => {
      this.sysCurrency = data.sbcCode;
    });

    this.parentdetailDS$.subscribe(dataoriginal => {
      const data = dataoriginal[dataoriginal.length - 1];
      if (data && data.ccyCode) {
        this.allocCurrency = data.ccyCode;
      }
    });

    this.isNewRecord$.subscribe(newRec => {
      if (newRec) {
        this.allocCurrency = this.sysCurrency;
      }
    });
    // this.store.dispatch<any>(
    //   this.subtabActions.getDetailGrid(LimitCommonEnums.CBLIMIT_DETAIL_GRID_URL)
    // );

    this.DynamicComponents = [
      new ComponentItem(
        'allocationSetupLookup',
        CblimitDetailAllocationsetupComponent,
        {}
      )
    ];

    this.getGridData();
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  }

  getGridData() {
    // this.detailDS$.subscribe(detailData => {
    //   this.isUnlmtd1 = detailData.isUnlmtd;
    // });
    this.isUnlmtd$.subscribe(data1 => {
      this.isUnlmtd1 = 0;
      ////commentRemoved(data1);
      if (data1) {
        this.isUnlmtd1 = 1;
      }

      this.store.dispatch<any>(
        this.subtabActions.getDetailGrid(
          LimitCommonEnums.CBLIMIT_DETAIL_GRID_URL
        )
      );

      this.gridDetailData$.subscribe(data => {
        // ////commentRemoved!!!', data);
        if (data) {
          this.expandAllDetailRows();

          let allData = this.localizeData(data, this.amountValues);

          while (this.tenorLimit.length != 0) {
            this.tenorLimit.pop();
            this.tenorLimit = this.tenorLimit.slice();
          }
          while (this.globalLimit.length != 0) {
            this.globalLimit.pop();
            this.globalLimit = this.globalLimit.slice();
          }
          while (this.tenorDataSourceStorage.length != 0) {
            this.tenorDataSourceStorage.pop();
            this.tenorDataSourceStorage = this.tenorDataSourceStorage.slice();
          }
          if (allData != '' || allData != undefined || allData.length != 0) {
            for (let i = 0; i < allData.length; i++) {
              if (this.isUnlmtd1 == 1 && typeof data != typeof 'string') {
                allData[i].cummAlloc = LimitCommonEnums.UNLIMITED;
                allData[i].cummAllocCV = LimitCommonEnums.UNLIMITED;
                allData[i].tempAllocCV = LimitCommonEnums.UNLIMITED;
                allData[i].totalAllocCV = LimitCommonEnums.UNLIMITED;
                allData[i].availableReserveAmtCV = LimitCommonEnums.UNLIMITED;
                allData[i].availableAmtCV = LimitCommonEnums.UNLIMITED;
                allData[i].nonCummAllocCV = LimitCommonEnums.UNLIMITED;
                allData[i].lmtName = LimitCommonEnums.MAX_TENOR;
              }

              if (
                allData[i].lmtEntityCode === 'TN' ||
                allData[i].lmtEntitySysSeq == 100
              ) {
                this.tenorLimit.push(allData[i]);
                this.tenorLimit = this.tenorLimit.slice();
              } else {
                this.globalLimit.push(allData[i]);
                this.globalLimit = this.globalLimit.slice();
              }
            }
          }
          this.globalLimitAfterSorting = _.sortBy(
            this.globalLimit,
            'sortOrder'
          );
        }
        ////commentRemoved
      });
    });
  }
  calculateGroupValue(data) {
    ////commentRemoved
    return data.groupName;
  }
  calculateSortValue(data) {
    ////commentRemoved
    return this.dataGrid.instance.columnOption('sortOrder', 'sortOrder', 'asc');

    //return dataGrid.groupName;
  }
  ngOnDestroy() {
    // this.tenorLimit = null;
    // // this.gridDetailData$=null;
    // this.globalLimit = null;
    this.gridDetailData$.unsubscribe();
  }

  getTenors(key) {
    let item = this.tenorDataSourceStorage.find(i => i.key === key);

    if (!item) {
      //   debugger;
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
      this.tenorDataSourceStorage = this.tenorDataSourceStorage.slice();
    }
    return item.dataSourceInstance;
  }

  loadTenorLookup = e => {
    if (this.isUnlmtd1 == 1) {
      return;
    }

    if (e.rowType !== 'data') {
      return;
    }
    if (e.columnIndex === 0) {
      /** setting lookup args with ctrySysSeq */
      this.store.getState().common.csLookupObject.lookupArgs = {
        cblimitAllocSysSeq: e.data.sysSeq
      };

      /** calling the lookup with the given lookupArgs */
      this.ShowLookup(
        'allocationSetupLookup',
        this.store.getState().common.csLookupObject.lookupArgs
      );
    }
  };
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
    this.dataGrid.instance.refresh();
    ////commentRemoved(this.dataGrid.instance);
    this.store.dispatch<any>(this.subtabActions.loadDataGrid(this.dataGrid));
  }
  // Expand all detail Rows
  expandAllDetailRows() {
    if (this.dataGrid) {
      this.dataGrid.instance.expandAll(-1);
    }
  }
  onCellPrepared(e) {
    if (e.rowType == 'data') e.cellElement.css('text-align', 'right');
  }
  /**
   * This method will remove grouping row
   * for sorting purpose
   * @param e
   */
  onRowPrepared(e) {
    if (e.rowType === 'group' && e.groupIndex === 0) {
      e.rowElement.style.display = 'none';
    }
  }

  refreshDataGrid() {
    this.dataGrid.instance.refresh();
    // this.store.dispatch<any>(
    // this.subtabActions.loadDataGrid( this.dataGrid));

    this.gridDetailData$.unsubscribe();
    //   ;
    while (this.tenorLimit.length != 0) {
      this.tenorLimit.pop();
      this.tenorLimit = this.tenorLimit.slice();
    }
    while (this.globalLimit.length != 0) {
      this.globalLimit.pop();
      this.globalLimit = this.globalLimit.slice();
    }
    while (this.tenorDataSourceStorage.length != 0) {
      this.tenorDataSourceStorage.pop();
      this.tenorDataSourceStorage = this.tenorDataSourceStorage.slice();
    }
    this.store.dispatch<any>(
      this.subtabActions.getDetailGrid(LimitCommonEnums.CBLIMIT_DETAIL_GRID_URL)
    );
    this.getGridData();
  }
}
