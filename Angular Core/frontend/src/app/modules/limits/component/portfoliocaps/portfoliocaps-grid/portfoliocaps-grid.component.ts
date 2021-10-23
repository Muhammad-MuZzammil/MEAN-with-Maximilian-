import {
  Component,
  OnInit,
  ViewChild,
  ComponentFactoryResolver
} from '@angular/core';
import { GridComponent } from 'app/modules/common/components/CoreScripts/grid.component';
import { Portfoliocaps, PortfoliocapsGrid } from '../portfoliocaps';
import { DxDataGridComponent } from 'devextreme-angular';
import { select, NgRedux } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import CustomStore from 'devextreme/data/custom_store';
import { HttpClient } from '@angular/common/http';
import { CurrencyDirectiveFunctions } from 'app/modules/common/directives/currency-directive-functions';
import { DecimalPipe } from '@angular/common';

@Component({
  selector: 'corr-portfoliocaps-grid',
  templateUrl: './portfoliocaps-grid.component.html',
  styleUrls: ['./portfoliocaps-grid.component.scss']
})
export class PortfoliocapsGridComponent extends GridComponent<PortfoliocapsGrid>
  implements OnInit {
  @ViewChild(DxDataGridComponent) dataGrid: DxDataGridComponent;

  gridPortfolioDataSource;
  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public route: ActivatedRoute,
    private httpCLient: HttpClient,
    public currencyDirectiveFunctions: CurrencyDirectiveFunctions,
    public decimalPipe: DecimalPipe
  ) {
    super(store, commonActions, componentFactoryResolver, router, route);
    this.AmountValues = {
      blkAmtCV: 2,
      cummAllocCV: 2,
      utlzAmtCV: 2,
      mtgAmtCv: 2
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

    this.gridDataSource.store = new CustomStore({
      load: (loadOptions: any) => {
        this.params.page = loadOptions.skip / loadOptions.take || 0;
        this.params.size = loadOptions.take || 5;
        this.params.requireTotalCount = loadOptions.requireTotalCount || true;
        this.params.requireGroupCount = loadOptions.requireGroupCount || false;

        this.params.menuSysSeq = this.store.getState().menu.currentMenuSysSeq;

        if (loadOptions.sort) {
          this.params.sort = loadOptions.sort[0];
        }
        if (loadOptions.filter) {
          if (Array.isArray(loadOptions.filter[0])) {
            this.params.filter = this.getFilterJson(loadOptions.filter);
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

            let myData = this.localizeData(gridData, this.AmountValues);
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

  refreshDataGrid() {
    this.dataGrid.instance.refresh();
  }

  customizeTextFun(e) {
    if (e.value == 30) {
      return 'Verified';
    }
    if (e.value == 20) {
      return 'Modified';
    }
    if (e.value == 10) {
      return 'Entered';
    }
    if (e.value == 120) {
      return 'Deactivated';
    }
  }
}
