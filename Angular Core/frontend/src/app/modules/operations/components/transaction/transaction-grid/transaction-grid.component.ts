import {
  Component,
  OnInit,
  ComponentFactoryResolver,
  ViewChild
} from '@angular/core';

import { NgRedux, select } from '@angular-redux/store';

import { Router, ActivatedRoute } from '@angular/router';
import { DecimalPipe } from '@angular/common';

import { GridComponent } from 'app/modules/common/components/CoreScripts/grid.component';
import { CommonActions } from 'app/appstore/common/common.actions';

import { DxDataGridComponent } from 'devextreme-angular';

import CustomStore from 'devextreme/data/custom_store';

import { Transaction } from '../transaction';
import { CurrencyDirectiveFunctions } from '../../../../common/directives/currency-directive-functions';
import { CustomDateFormatService } from '../../../../common/directives/custom-date-format.service';

@Component({
  selector: 'corr-transaction-grid',
  templateUrl: './transaction-grid.component.html',
  styleUrls: []
})
export class TransactionGridComponent extends GridComponent<Transaction> {
  @ViewChild(DxDataGridComponent) dataGrid: DxDataGridComponent;
  @select(['userData', 'userDetailData']) userData$;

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
    this.AmountValues = { maxTrxAmount: 2 };
    this.store.dispatch<any>(this.commonActions.errormsg('NULL'));
  }

  /**
   *The ngOnInit function is one of an Angular component's life-cycle methods.
   *Life cycle methods (or hooks) in Angular components allow you to run a piece
   *of code at different stages of the life of a component.
   *The ngOnInit method is called savailableAmthortly after the component is created.
   *This method cantains Core code of Grid-component like initialize default variables,
   *initialize reactive form dataset or fill grid etc.
   */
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
      load: (loadOptions: any) => {
        ////commentRemoved
        this.params.page = loadOptions.skip / loadOptions.take || 0;
        this.params.size = loadOptions.take || 5;
        this.params.requireTotalCount = loadOptions.requireTotalCount || true;
        this.params.requireGroupCount = loadOptions.requireGroupCount || false;

        // This is for Enternew issue back to enter Queue
        if (this.store.getState().menu.currentMenuSysSeq === 168) {
          this.params.menuSysSeq = 140;
        } else {
          this.params.menuSysSeq = this.store.getState().menu.currentMenuSysSeq;
        }

        this.userData$.subscribe(usrdata => {
          ////commentRemoved<<<<userData:', usrdata);
          this.params.userSysSeq = usrdata.sysSeq;
        });

        if (this.store.getState().common.inputData.TransactionData != undefined)
          this.params.trxSysSeq = this.store.getState().common.inputData.TransactionData.sysSeq;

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
            console.log('MYDATA_+_+_+_', myData);
            // console.log(myData,"myData=-=-=-=-=-=-=-=->>>>>")
            // myData = this.customizeDateFormat(myData)
            // console.log("myData",myData)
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
  /**
   * For customizing DevExtreme DataGrid Toolbar
   * @param e  Information about the event that caused the function's execution.
   */
  onRowPrepared(e) {
    // debugger;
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
  //   customizeDateFormat(data){
  //     for (let i = 0; i < data.length; i++) {
  //     // debugger
  //     const dataObj = data[i];
  //     for (const key in dataObj) {
  //       if (dataObj.hasOwnProperty(key)) {
  //         const dateField = dataObj[key];
  //         let v = parseInt(dateField);
  //         if(dateField === null || !isNaN(v)){
  //           // console.log(dateField,"INT")
  //         } else{

  //           console.log("IF VALUE",parseInt(dateField),"V",v)
  //           let u = dateField.split('-');
  //           if(u.length == 3 && u[0].length == 3 && u[1].length == 2 && u[2].length == 4)
  //           {

  //           }
  //           else
  //           {
  //             continue;
  //           }

  //           if (Date.parse(dateField)) {
  //             let test = this.customDateFormatService.customDateFormat(dateField)
  //             console.log("KEY",key,dateField,"VAL","TEST",test)
  //             data[i][key] = test;
  //             console.log(data,"data")
  // debugger;

  //             // console.log(data[i][key],"data========>")
  //             // console.log(data[i],"data========>")
  //             // console.log(data[i].statusDescr,"data========>")
  //           }
  //     }
  //      }
  //    }

  //   }
  //   return data;
  //   }
}
