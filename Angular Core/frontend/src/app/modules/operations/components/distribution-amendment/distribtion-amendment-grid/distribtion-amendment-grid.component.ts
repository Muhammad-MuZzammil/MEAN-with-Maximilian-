import {
  Component,
  OnInit,
  ViewChild,
  ComponentFactoryResolver
} from '@angular/core';

import { GridComponent } from 'app/modules/common/components/CoreScripts/grid.component';
import { DxDataGridComponent } from 'devextreme-angular';
import { NgRedux, select } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { HttpClient } from '@angular/common/http';
import { TransactionActions } from 'app/appstore/transaction/transaction.actions';
import { CurrencyDirectiveFunctions } from 'app/modules/common/directives/currency-directive-functions';
import { DecimalPipe } from '@angular/common';
import { DistributionAmendment } from '../distribution-amendment';
import CustomStore from 'devextreme/data/custom_store';
import { CustomDateFormatService } from '../../../../common/directives/custom-date-format.service';

@Component({
  selector: 'corr-distribtion-amendment-grid',
  templateUrl: './distribtion-amendment-grid.component.html',
  styleUrls: ['./distribtion-amendment-grid.component.scss']
})
export class DistribtionAmendmentGridComponent extends GridComponent<
  DistributionAmendment
> {
  @ViewChild(DxDataGridComponent) dataGrid: DxDataGridComponent;
  @select(['userData', 'userDetailData']) userData$;

  distGridValues: any;

  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public route: ActivatedRoute,
    private httpCLient: HttpClient,
    public transactionAction: TransactionActions,
    public currencyDirectiveFunctions: CurrencyDirectiveFunctions,
    public decimalPipe: DecimalPipe,
    public customDateFormatService: CustomDateFormatService
  ) {
    super(store, commonActions, componentFactoryResolver, router, route);
    this.AmountValues = {
      amount: 2
    };

    console.log(this.store.getState().menu.currentfFldrCod);
  }

  ngOnInit() {
    this.distGridValues = ['amount'];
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
        let menuSysSeq = this.store.getState().menu.currentMenuSysSeq;
        // This is for Enternew issue back to enter Queue
        if (menuSysSeq === 108 || menuSysSeq === 156) {
          this.params.menuSysSeq = 112;
        } else {
          this.params.menuSysSeq = this.store.getState().menu.currentMenuSysSeq;
        }

        if (this.store.getState().common.inputData.DistSysSeq != undefined) {
          this.params.dealSysSeq = this.store.getState().common.inputData.DistSysSeq;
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

  /**A create function is executed When perform create new action.
   * this function provide us to create the new record and initialized the dataset
   * with its default value based on privilege.
   */
  create = () => {
    this.store.dispatch<any>(this.commonActions.toggleMenuOnGridClick());
    this.store.dispatch<any>(this.transactionAction.setIsNewDistRecord(true));
    this.router.navigate([0], {
      relativeTo: this.activatedRoute,
      skipLocationChange: false
    });
  };

  // localizeAmount = rowData => {
  //   //commentRemoved(rowData, 'RowData');
  //   // //commentRemoved(this.currencyDirectiveFunctions,"UNDEFINED")
  //   if (this.AmountValues[rowData.amount] === undefined) {
  //     this.AmountValues[
  //       rowData.amount
  //     ] = this.currencyDirectiveFunctions.localizeAmount(rowData.amount, 2);
  //   }
  //   return this.AmountValues[rowData.amount] + ' [' + rowData.ccyCode + ']';
  // };

  loadDetail = e => {
    if (e.columnIndex === 1 || e.columnIndex === 3) {
      if (e.data.prntDlType == 'T') {
        this.store.dispatch<any>(this.transactionAction.isDealType('T'));
        this.store.dispatch<any>(
          this.transactionAction.getDealInfo(
            '/transaction/distribution',
            e.data.trxSysSeq
          )
        );
        this.store.dispatch<any>(
          this.transactionAction.getDistDetailGrid(
            '/distribution',
            e.data.trxSysSeq
          )
        );
      } else if (e.data.prntDlType == 'TA') {
        this.store.dispatch<any>(this.transactionAction.isDealType('TA'));
        this.store.dispatch<any>(
          this.transactionAction.getDealInfo(
            '/transactionamendment/distribution',
            e.data.trxAmdSysSeq
          )
        );
        this.store.dispatch<any>(
          this.transactionAction.getDistDetailGrid(
            '/distribution',
            e.data.trxAmdSysSeq
          )
        );
      } else if (e.data.prntDlType == 'PB') {
        this.store.dispatch<any>(this.transactionAction.isDealType('PB'));
        this.store.dispatch<any>(
          this.transactionAction.getDealInfo(
            '/partbought/distribution',
            e.data.trxPbSysSeq
          )
        );
        this.store.dispatch<any>(
          this.transactionAction.getDistDetailGrid(
            '/distribution',
            e.data.trxPbSysSeq
          )
        );
      }
      // else {
      //   this.store.dispatch<any>(this.transactionAction.isDealType(false));
      //   this.store.dispatch<any>(
      //     this.transactionAction.getDealInfo(
      //       '/partbought/distribution',
      //       e.data.trxPbSysSeq
      //     )
      //   );
      //   this.store.dispatch<any>(
      //     this.transactionAction.getDistDetailGrid(
      //       '/distribution',
      //       e.data.trxPbSysSeq
      //     )
      //   );
      // }
      this.store.dispatch<any>(this.commonActions.toggleMenuOnGridClick());
      this.router.navigate([e.data.sysSeq], {
        relativeTo: this.activatedRoute,
        skipLocationChange: false
      });
    }
  };
  refreshDataGrid() {
    this.dataGrid.instance.refresh();
  }
  DisplayNA = value => {
    // debugger;
    if (value === undefined || value === '') {
      return 'N/A'; // '<div style="color:black;"> N/A </div>';
    } else {
      return value; // '<div style="color:blue; cursor:pointer">' + value + '</div';
    }
  };

  onRowPrepared(e) {
    super.onRowPrepared(e);
    // get sorted data provided by grid to
    //detail navigation functionality from detail
    if (e.rowType === 'group') {
      this.gridSortedArray.push(e.data.items[0]);
      this.setInputData('sortedGridData', this.gridSortedArray);
    }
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
  getClass(value) {
    let color = 'ct-divWithHyperLink';
    if (value === undefined || value === '') {
      color = 'ct-divNormal';
    }
    return color;
  }
}
