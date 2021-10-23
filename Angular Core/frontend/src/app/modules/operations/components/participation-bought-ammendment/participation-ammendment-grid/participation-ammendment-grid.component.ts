import { Component, ViewChild, ComponentFactoryResolver } from '@angular/core';

import { NgRedux, select } from '@angular-redux/store';

import { Router, ActivatedRoute } from '@angular/router';
import { DecimalPipe } from '@angular/common';

import { DxDataGridComponent } from 'devextreme-angular';

import { CommonActions } from 'app/appstore/common/common.actions';
import { GridComponent } from 'app/modules/common/components/CoreScripts/grid.component';

import CustomStore from 'devextreme/data/custom_store';

import { ParticipationBoughtAmmendment } from '../participation-bought-ammendment';
import { CurrencyDirectiveFunctions } from '../../../../common/directives/currency-directive-functions';
import { CustomDateFormatService } from '../../../../common/directives/custom-date-format.service';
@Component({
  selector: 'corr-participation-ammendment-grid',
  templateUrl: './participation-ammendment-grid.component.html',
  styleUrls: ['./participation-ammendment-grid.component.scss']
})
export class ParticipationBoughtAmmendmentGridComponent extends GridComponent<
  ParticipationBoughtAmmendment
> {
  @select(['userData', 'userDetailData']) userData$;
  @ViewChild(DxDataGridComponent) dataGrid: DxDataGridComponent;
  directiveValues: {};
  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public route: ActivatedRoute,
    public currencyDirectiveFunctions: CurrencyDirectiveFunctions,
    public decimalPipe: DecimalPipe,
    public customDateFormatService: CustomDateFormatService
  ) {
    super(store, commonActions, componentFactoryResolver, router, route);
    // this.directiveValues = ['amount'];
    this.AmountValues = {
      maxTrxAmount: 2
    };
  }
  ngOnInit() {
    //  this.dataGrid.instance.refresh();
    this.setInputData('actionUrl', this.store.getState().menu.currentUrl);
    this.store.dispatch<any>(
      this.commonActions.setInputData('CurrentRoute', '')
    );
    let text = '';
    if ((text = this.store.getState().common.inputData.filterText)) {
      this.searchText = text;
    } else {
      this.searchText = '';
    }
    ////commentRemoved
    //commentRemoved(this.store.getState().menu.currentUrl);
    this.gridDataSource.store = new CustomStore({
      // key: 'sysSeq',

      load: (loadOptions: any) => {
        ////commentRemoved
        this.params.page = loadOptions.skip / loadOptions.take || 0;
        this.params.size = loadOptions.take || 5;
        this.params.requireTotalCount = loadOptions.requireTotalCount || true;
        this.params.requireGroupCount = loadOptions.requireGroupCount || false;

        // this.params.searchExpr = loadOptions.searchExpr
        // this.params.searchOperation = loadOptions.searchOperation
        // this.params.searchValue = loadOptions.searchValue

        // This is for Enternew issue back to enter Queue
        if (this.store.getState().menu.currentMenuSysSeq === 85) {
          this.params.menuSysSeq = 84;
        } else {
          this.params.menuSysSeq = this.store.getState().menu.currentMenuSysSeq;
        }

        //debugger
        if (this.store.getState().common.inputData.PbSysSeq != undefined) {
          this.params.dealSysSeq = this.store.getState().common.inputData.PbSysSeq;
        }

        this.userData$.subscribe(usrdata => {
          this.params.userSysSeq = usrdata.sysSeq;
        });

        if (loadOptions.sort) {
          this.params.sort = loadOptions.sort[0];
        }
        if (loadOptions.filter) {
          if (Array.isArray(loadOptions.filter[0])) {
            this.params.filter = this.getFilterJson(loadOptions.filter);
            //commentRemoved(this.params.filter);
          } else {
            this.params.filter = [
              {
                field: loadOptions.filter[0],
                operator: loadOptions.filter[1],
                value: loadOptions.filter[2],
                logicalOperator: null
              }
            ];
          }

          // this.params.filter = loadOptions.filter;
        }
        if (loadOptions.totalSummary) {
          this.params.totalSummary = loadOptions.totalSummary;
        }
        if (loadOptions.group) {
          this.params.group = loadOptions.group;
        }
        if (loadOptions.groupSummary) {
          this.params.groupSummary = loadOptions.groupSummary;
        }

        // //commentRemoved(this.params)
        return Promise.all([
          this.store.dispatch<any>(this.commonActions.loadGrid(this.params))
        ])
          .then(() => {
            const gridData = this.store.getState().common.csGridData;
            // debugger;

            let myData = this.localizeData(gridData.content, this.AmountValues);
            this.gGridDS = this.store.getState().common.csGridData;

            // This will jump to create component in 'Create New Case' Operation

            if (this.store.getState().common.isNewFromMenu == true) {
              this.store.dispatch<any>(
                this.commonActions.toggleMenuOnGridClick()
              );
              this.create();
            }

            return {
              data: myData || {},
              totalCount: gridData.totalElements || 0,
              groupCount: gridData.groupCount || 0,
              summary: gridData.summary || 0
            };
          })
          .catch(err => {
            return { data: {}, totalCount: 0, groupCount: 0, summary: 0 };
          });
      }
    });

    const stt = this.store.getState().login.sysTableTask;
    const tbl = this.store.getState().common.inputData.tableId;

    const objectActions = stt.filter(node => node.tblId === tbl);
    const createNewAction = objectActions.find(node => node.tskId === 10);

    if (createNewAction) {
      this.isDisplayAdd = true;
    }
  }
  onToolbarPreparing(e) {
    e.toolbarOptions.items.unshift(
      {
        location: 'after',
        template: ' '
      },
      {
        location: 'after',
        widget: 'dxButton',
        options: {
          icon: 'plus',
          hint: this.corrLocalize('new'),
          visible: this.isDisplayAdd,
          onClick: this.create
        }
      },
      {
        location: 'after',
        widget: 'dxButton',
        options: {
          icon: 'refresh',
          hint: this.corrLocalize('refresh'),
          onClick: this.refreshDataGrid.bind(this)
        }
      }
    );
  }

  // localizeAmount = (rowData, e) => {
  //   let column = rowData.dataField;
  //   let value = e[column];

  //   if (this.AmountValues[value] === undefined) {
  //     this.AmountValues[value] = this.currencyDirectiveFunctions.localizeAmount(
  //       value,
  //       2
  //     );
  //   }
  //   return this.AmountValues[value] + ' [' + e.ccyCode + ']';
  // };
  /**
   * For customizing DevExtreme DataGrid Toolbar
   * @param e  Information about the event that caused the function's execution.
   */
  onRowPrepared(e) {
    super.onRowPrepared(e);
    if (e.rowType !== 'data') {
      return;
    }
    if (
      (e.rowType == 'data' && e.data.islockByOtherUser == 1) ||
      (e.data.isLock != undefined && e.data.isLock == 1)
    ) {
      e.rowElement.style.backgroundColor = 'yellow';
      e.rowElement.className = e.rowElement.className.replace('dx-row-alt', '');
    }
  }
  refreshDataGrid() {
    this.dataGrid.instance.refresh();
  }
}
