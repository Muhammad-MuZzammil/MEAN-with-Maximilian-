import {
  ViewChild,
  Component,
  Input,
  ComponentFactoryResolver,
  Output,
  EventEmitter,
  Type,
  OnDestroy,
  OnInit,
  Inject,
  ElementRef
} from '@angular/core';
import { DxDataGridComponent, getElement } from 'devextreme-angular';
import { localizeData } from '../../../common/directives/currency-directive-functions';
import { CoreComponent } from './core.component';
import { DetailContainerHostDirective } from '../Host/detail-container-host.directive';
import { Router, ActivatedRoute } from '@angular/router';
import { NgRedux, select } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';

import CustomStore from 'devextreme/data/custom_store';
import { JsonPipe } from '@angular/common';
import { callLifecycleHooksChildrenFirst } from '@angular/core/src/view/provider';

/*
if (!/localhost/.test(document.location.host)) {
    enableProdMode();
}*/

@Component({
  template: ''
})
export class GridComponent<T> extends CoreComponent
  implements OnInit, OnDestroy {
  // @ViewChild(DetailContainerHostDirective) detailContainerHost: DetailContainerHostDirective;
  //   @ViewChild(DxDataGridComponent) dataGrid: DxDataGridComponent;

  // @action(this.commonActions.getDetail) getDetail;
  // getGrid: (params: any) => void = this.contructAction(this.commonActions.getGrid);
  setInputData: (key, value) => void = this.contructAction(
    this.commonActions.setInputData
  );
  AmountValues = {};
  searchText: string = '';
  DetailContainerComponent: Type<any>;
  gridDataSource: any = {};
  params: any = {};
  _PKey: any;
  isShowGrid: boolean;
  gridDS: any;
  gGridDS: any;
  decimalPipe: any;
  localizeData: any;
  /// these fields provide sorted data to
  //detail navigation functionality from detail
  gridSortedArray: any = [];
  gSortedArrCount = 0;
  //////////////////////////////
  /************ Subscribed Observables to Unsubscribed ***********/
  gridStore$;
  collapsed = false;
  isDisplayAdd = false;
  contentReady(e) {
    // debugger
    // //commentRemoved(
    //   document.getElementsByClassName(
    //     'dx-row dx-data-row dx-row-lines dx-column-lines'
    //   )
    // );
    if (!this.collapsed) {
      this.collapsed = true;
      e.component.expandRow(['EnviroCare']);
    }

    var selectedDatasUsers = e.component.getDataSource().items();
    //commentRemoved(selectedDatasUsers, 'GRID DATA');
    ////commentRemoved
    this.store.dispatch<any>(
      this.commonActions.setInputData('filterText', this.searchText)
    );
  }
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
*@param {commonActions} 
 * @param {activatedRoute} 
 */
  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public activatedRoute: ActivatedRoute,
    //        public httpClient: HttpClient,
    public _Key: String = 'sysSeq',
    public _actionUrl: String = ''
  ) {
    super(store, router, activatedRoute, commonActions);
    this._PKey = _Key;
    this.isShowGrid = true;
    this.AmountValues = {};
    this.localizeData = localizeData;
    // this.OnInit();
    // this.store.dispatch(this.commonActions.setInputData('globalGridObj', this));
    this.store.dispatch(this.commonActions.setGlobalGridObj(this));
  }
  // OnInit = () => {
  //     setTimeout(() => {
  //       this.ngOnInit();
  //     }, 1000);
  //   };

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
        this.params.menuSysSeq = this.store.getState().menu.currentMenuSysSeq;

        // //commentRemoved(
        //   'In Grid ....!',
        //   this.store.getState().menu.currentMenuSysSeq
        // );

        if (loadOptions.sort) {
          this.params.sort = loadOptions.sort[0];
        }
        if (loadOptions.filter) {
          if (Array.isArray(loadOptions.filter[0])) {
            // tslint:disable-next-line:prefer-const
            // let filterArray: any = [];
            // if (Array.isArray(loadOptions.filter[0][0])) {
            //      //commentRemoved(loadOptions.filter)
            //     for (let n = 0; n < loadOptions.filter[0].length; n++) {
            //         if (n % 2 === 0 && (n + 1) < loadOptions.filter[0].length) {
            //             filterArray.push({field: loadOptions.filter[0][n][0], operator: loadOptions.filter[0][n][1], value: loadOptions.filter[0][n][2], logicalOperator: loadOptions.filter[0][n + 1]})
            //         } else if (n % 2 === 0) {
            //             filterArray.push({field: loadOptions.filter[0][n][0], operator: loadOptions.filter[0][n][1], value: loadOptions.filter[0][n][2], logicalOperator: 'and'})
            //         }
            //     }
            //     ////commentRemoved= ' + loadOptions.filter[2].length)
            //     for (let n = 0; n < loadOptions.filter[2].length; n++) {
            //         if (n % 2 === 0 && (n + 1) < loadOptions.filter[2].length) {
            //             filterArray.push({field: loadOptions.filter[2][n][0], operator: loadOptions.filter[2][n][1], value: loadOptions.filter[2][n][2], logicalOperator: loadOptions.filter[2][n + 1]} ) // loadOptions.filter[2][n + 1]}
            //         } else if (n % 2 === 0) {
            //             filterArray.push({field: loadOptions.filter[2][n][0], operator: loadOptions.filter[2][n][1], value: loadOptions.filter[2][n][2], logicalOperator: null})
            //         }
            //     }

            // } else {
            //     for (let k = 0; k < loadOptions.filter.length; k++) {
            //         if (k % 2 === 0 && (k + 1) < loadOptions.filter.length) {
            //             filterArray.push({field: loadOptions.filter[k][0], operator: loadOptions.filter[k][1], value: loadOptions.filter[k][2], logicalOperator: loadOptions.filter[k + 1]})
            //         } else if (k % 2 === 0) {
            //             filterArray.push({field: loadOptions.filter[k][0], operator: loadOptions.filter[k][1], value: loadOptions.filter[k][2], logicalOperator: null})
            //         }
            //     }

            // }

            // loadOptions.filter.forEach(element => {
            //     if ((element === 'and') || (element === 'or')) {
            //         // filterArray.push([element]);
            //     } else {
            //         filterArray.push({field: element[0], operator: element[1], value: element[2], logicalOperator: 'and'})
            //     }

            // });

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
  /** The ngOnDestroy function is one of an Angular component's life-cycle methods.
   *A lifecycle hook that is called when a directive, pipe, or service is destroyed.
   *Use for any custom cleanup that needs to occur when the instance is destroyed.
   *This method destroy GridDataSet and GridDataSource of Grid-component
   */
  ngOnDestroy() {
    this.gridDS = null;
    // this.gGridDS = null;
    // this.gridDataSource.next();
    this.gridDataSource.store = null;
    this.gridSortedArray = [];
    this.gSortedArrCount = 0;
    //this.gridDataSource.un;
  }
  /**This method return a boolean value when value is not undefined , null value and
   *empty string
   */
  isNotEmpty = (value: any): boolean => {
    return value !== undefined && value !== null && value !== '';
  };

  // getGrid = () => {

  //     this.ngRedux.dispatch<any>(this.commonActions.setInputData('actionUrl', this.ngRedux.getState().menu.currentUrl));
  //     this.ngRedux.dispatch<any>(this.commonActions.getGrid());
  //      this.ngRedux.dispatch<any>(this.commonActions.loginStatus(true));
  // }

  /**A create function is executed When perform create new action.
   * this function provide us to create the new record and initialized the dataset
   * with its default value based on privilege.
   */
  create = () => {
    ////commentRemoved>> Active Route:', this.activatedRoute);
    this.router.navigate([0], {
      relativeTo: this.activatedRoute,
      skipLocationChange: false
    });
  };

  /**this method use to perform for displaying detail from GridComponent. when user 
  click on any row of grid , it takes only one parameter (events argument) and using this 
  parameter systems routes to detail component.
  * @param {any} e about the event that caused the function's execution.
   */
  loadDetail = e => {
    this.store.dispatch<any>(
      this.commonActions.setInputData('backsearch', false)
    );
    //commentRemoved(e);

    if (e.rowType === 'group') {
      // ////commentRemoved

      this.router.navigate([e.data.items[0].sysSeq], {
        relativeTo: this.activatedRoute,
        skipLocationChange: false
      });

      this.store.dispatch<any>(this.commonActions.toggleMenuOnGridClick());
    } else if (e.rowType === 'data' && e.columnIndex === 0) {
      //commentRemoved(e);
      this.router.navigate([e.data.sysSeq], {
        relativeTo: this.activatedRoute,
        skipLocationChange: false
      });

      this.store.dispatch<any>(this.commonActions.toggleMenuOnGridClick());
    } else {
      return;
    }
  };
  // parent refreshDataGrid function
  refreshDataGrid() {}

  /**
   * For customizing DevExtreme DataGrid Toolbar
   * @param e  Information about the event that caused the function's execution.
   */
  onRowPrepared(e) {
    // debugger;
    // //commentRemoved(e.data,"DATA")
    if (e.rowType === 'totalFooter') {
      const gridActionHeader = document.getElementsByClassName(
        'dx-datagrid-action'
      );
      const gridFilterHeader = document.getElementsByClassName(
        'dx-header-filter'
      );
      const gridSortHeader = document.getElementsByClassName('dx-sort');
      const gridSearchHeader = document.getElementsByClassName(
        'dx-menu-item-popout-container'
      );
      for (let i = 0; i < gridFilterHeader.length; i++) {
        gridActionHeader[i].id = 'setupObjGridAction' + e.columns[i].dataField;
        gridFilterHeader[i].id =
          'setupObjHeaderFilter' + e.columns[i].dataField;
        gridSortHeader[i].id = 'setupObjHeaderSort' + e.columns[i].dataField;
        gridSearchHeader[i].id =
          'setupObjHeaderSearch' + e.columns[i].dataField;
      }
    }
    // get sorted data provided by grid to
    //detail navigation functionality from detail
    if (e.rowType === 'data') {
      if (e.rowIndex === 0) {
        this.gSortedArrCount++;
        this.gridSortedArray = [];
        this.gridSortedArray.push(e.data);
        this.setInputData('sortedGridData', this.gridSortedArray);
        // if (this.gSortedArrCount > 1) {
        //   this.setInputData('sortedGridData', this.gridSortedArray);
        // }
      } else {
        // if (this.gSortedArrCount === 1) {
        this.gridSortedArray.push(e.data);
        this.setInputData('sortedGridData', this.gridSortedArray);
      }
    }

    //if (e.rowType === 'group') {
    //let rowElement = document.getElementsByClassName('dx-datagrid-group-opened');
    // //commentRemoved(
    //   e.rowElement.getElementsByClassName('dx-datagrid-group-opened')
    // );
    //  e.rowElement.getElementsByClassName(
    //      'dx-datagrid-group-opened'
    //      )[0].style.display = 'none';
    ////commentRemoved(elements)
    //const removeElements = (elms) => elms.forEach(el => el.remove());
    //const elements = document.getElementsByClassName("dx-datagrid-group-opened");

    // while (elements.length > 0) elements[0].remove();
    // Use like:
    //removeElements( document.querySelectorAll('.dx-datagrid-group-opened') );

    //  for (let j=0;j<rowElement.length;j++)
    //  {
    //   //commentRemoved( rowElement[j].outerHTML)
    //  }
    //    }
    // if(e.rowType === "totalFooter"){
    //     const gridActionHeader = document.getElementsByClassName('dx-datagrid-action')
    //     const gridFilterHeader = document.getElementsByClassName('dx-header-filter')
    //     const gridSortHeader = document.getElementsByClassName('dx-sort')
    //     const gridSearchHeader = document.getElementsByClassName('dx-menu-item-popout-container')
    //     for( var i=0; i<gridFilterHeader.length;i++){
    //         gridActionHeader[i].id = 'setupObjGridAction' + e.columns[i].dataField;
    //         gridFilterHeader[i].id = 'setupObjHeaderFilter' + e.columns[i].dataField;
    //         gridSortHeader[i].id = 'setupObjHeaderSort' + e.columns[i].dataField;
    //         gridSearchHeader[i].id = 'setupObjHeaderSearch' + e.columns[i].dataField;
    //     }
    // }
  }
  manulaExecution = data => {
    // debugger;

    console.log(data.processSysSeq);
    let params = {
      scheduleSysSeq: data.sysSeq === null ? '' : data.sysSeq,
      processSysSeq: data.processSysSeq
    };

    this.store.dispatch<any>(this.commonActions.executeManualProcees(params));
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  };

  manualCancellation(data) {
    let params = {
      scheduleSysSeq: data.sysSeq === null ? '' : data.sysSeq,
      processSysSeq: data.processSysSeq
    };
    this.store.dispatch<any>(this.commonActions.stopManualProcees(params));
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  }
}
