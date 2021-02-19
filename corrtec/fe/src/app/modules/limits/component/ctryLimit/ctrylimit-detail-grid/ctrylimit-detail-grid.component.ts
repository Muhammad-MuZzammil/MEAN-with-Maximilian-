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
import { CblimitDetailAllocationsetupComponent } from '../../cblimit/cblimit-detail-allocationsetup/cblimit-detail-allocationsetup.component';
import DataSource from 'devextreme/data/data_source';
import { LimitCommonEnums } from '../../common/common-limit.enums';
import ArrayStore from 'devextreme/data/array_store';
import { CtrylimitDetailAllocationsetupComponent } from '../ctrylimit-detail-allocationsetup/ctrylimit-detail-allocationsetup.component';
import { localizeData } from '../../../../common/directives/currency-directive-functions';
import { DecimalPipe } from '@angular/common';
import { DynamicComponentLoadingComponent } from 'app/modules/common/components/CoreScripts/dynamicComponentLoading';

@Component({
  selector: 'corr-ctrylimit-detail-grid',
  templateUrl: './ctrylimit-detail-grid.component.html',
  styleUrls: ['./ctrylimit-detail-grid.component.scss']
})
export class CtrylimitDetailGridComponent
  extends DynamicComponentLoadingComponent
  implements OnInit, OnDestroy {
  @ViewChild(DxDataGridComponent) dataGrid: DxDataGridComponent;

  @select(['subtab', 'subGridDetailData']) gridDetailData$;
  @select(['common', 'isUnlmtd']) isUnlmtd$;
  @select(['common', 'csDetailData']) parentdetailDS$;
  @select(['sysParams', 'sysParamsDetailData']) sysParams$;
  // @select(['common', 'csDetailData']) parent11detailDS$;
  localizeData: any;
  amountValues: any;
  parentSysSeq: number;
  globalLimit = [];
  tenorLimit = [];
  sortTenorLmt = [];
  tenorDataSourceStorage: any;
  tempStorage: any;
  isUnlmtd1: number;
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
    // this.route.params.subscribe(params => {
    //   this.setInputData(
    //     'sysSeq',
    //     this.store.getgetGridDatatate().common.inputData.sysSeq
    //   );
    // this.setInputData(getGridDataactionUrl', '/cblimitdetail/');
    // });
    //  ;
    // this.detailDS$.subgetGridDatacribe(data=>{
    //   //commentRemoved("IngetGridDatann:", data.isUnlmtd)
    //   this.isUtilize = data.isUnlmtd;
    // });
    this.sysParams$.subscribe(data => {
      this.sysCurrency = data.sbcCode;
    });
    this.parentdetailDS$.subscribe(dataoriginal => {
      const data = dataoriginal[dataoriginal.length - 1];
      if (data.ccyCode != null || data.ccyCode != undefined)
        this.allocCurrency = data.ccyCode;
    });
    // this.store.dispatch<any>(
    //   this.subtabActions.getDetailGrid(
    //     LimitCommonEnums.CTRYLIMIT_DETAIL_GRID_URL
    //   )
    // );

    this.DynamicComponents = [
      new ComponentItem(
        'allocationSetupLookup',
        CtrylimitDetailAllocationsetupComponent,
        {}
      )
    ];

    this.getGridData();
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  }

  ngOnDestroy() {
    this.gridDetailData$.unsubscribe();
  }
  getGridData() {
    this.isUnlmtd$.subscribe(data1 => {
      this.isUnlmtd1 = 0;
      ////commentRemoved(data1);
      if (data1) {
        this.isUnlmtd1 = 1;
      }
      this.store.dispatch<any>(
        this.subtabActions.getDetailGrid(
          LimitCommonEnums.CTRYLIMIT_DETAIL_GRID_URL
        )
      );

      this.gridDetailData$.subscribe(data => {
        if (data) {
          this.expandAllDetailRows();
        }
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
      });
    });
  }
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
        ctrylimitAllocSysSeq: e.data.sysSeq
      };

      /** calling the lookup with the given lookupArgs */
      this.ShowLookup(
        'allocationSetupLookup',
        this.store.getState().common.csLookupObject.lookupArgs
      );
    }
  };
  // Expand all detail Rows
  expandAllDetailRows() {
    if (this.dataGrid) {
      this.dataGrid.instance.expandAll(-1);
    }
  }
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

    // this.store.dispatch<any>(this.subtabActions.getDetailGrid());
    this.getGridData();
  }
}
