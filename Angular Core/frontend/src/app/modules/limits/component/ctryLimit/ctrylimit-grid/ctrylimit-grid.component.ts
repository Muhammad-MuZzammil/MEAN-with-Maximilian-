import {
  Component,
  OnInit,
  ViewChild,
  ComponentFactoryResolver
} from '@angular/core';
import { GridComponent } from 'app/modules/common/components/CoreScripts/grid.component';
import { CtrylimitGrid } from '../ctrylimit-grid';
import { DxDataGridComponent } from 'devextreme-angular';
import { select, NgRedux } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import CustomStore from 'devextreme/data/custom_store';
import { DecimalPipe } from '@angular/common';

/**
 * CountryBankLimit GridComponent contains Grid of CountryBankLimit Object.
 */
@Component({
  selector: 'corr-ctrylimit-grid',
  templateUrl: './ctrylimit-grid.component.html',
  styleUrls: ['./ctrylimit-grid.component.scss']
})
export class CtrylimitGridComponent extends GridComponent<CtrylimitGrid>
  implements OnInit {
  @ViewChild(DxDataGridComponent) dataGrid: DxDataGridComponent;

  @select(['common', 'isShowGrid']) isShowGrid$;
  @select(['common', 'csGridData']) gData$;

  /**
   * The constructor is feature of Typescript class, which is called when class is instantiated.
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
   * @param store
   * @param commonActions
   * @param componentFactoryResolver
   * @param router
   * @param route
   */
  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public route: ActivatedRoute,
    public decimalPipe: DecimalPipe
  ) {
    super(store, commonActions, componentFactoryResolver, router, route);
    this.AmountValues = {
      cummAllocCV: 2,
      tempAllocCV: 2,
      totalAlloc: 2,
      availableRes: 2,
      blkAmtCV: 2,
      utlzAmtCV: 2,
      mtgAmtCv: 2,
      availableAmt: 2,
      submitAmtCV: 2,
      nonCummAllocCV: 2
    };
  }
  ngOnInit() {
    let text = '';
    if ((text = this.store.getState().common.inputData.filterText)) {
      this.searchText = text;
    } else {
      this.searchText = '';
    }

    this.setInputData('actionUrl', this.store.getState().menu.currentUrl);
    //commentRemoved(this.store.getState().menu.currentUrl);
    this.gridDataSource.store = new CustomStore({
      load: (loadOptions: any) => {
        this.params.page = loadOptions.skip / loadOptions.take || 0;
        this.params.size = loadOptions.take || 5;
        this.params.requireTotalCount = loadOptions.requireTotalCount || true;
        this.params.requireGroupCount = loadOptions.requireGroupCount || false;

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

        return Promise.all([
          this.store.dispatch<any>(this.commonActions.loadGrid(this.params))
        ])
          .then(() => {
            const gridData = this.store.getState().common.csGridData;

            for (let i = 0; i < gridData.content.length; i++) {
              if (gridData.content[i].isUnlmtd === 1) {
                gridData.content[i].cummAllocCV = 'Unlimited Limits';
                gridData.content[i].tempAllocCV = 'Unlimited Limits';
                gridData.content[i].totalAlloc = 'Unlimited Limits';
                gridData.content[i].availableRes = 'Unlimited Limits';

                //this.limitInfoGridData =
              }
            }

            let myData = this.localizeData(gridData.content, this.AmountValues);
            this.gGridDS = this.store.getState().common.csGridData;

            // for (let i = 0; i < gridData.content.length; i++) {
            //   if (gridData.content[i].status == 10)
            //     gridData.content[i].groupStatus = -1;
            //   if (gridData.content[i].status == 20)
            //     gridData.content[i].groupStatus = 2;
            //   if (gridData.content[i].status == 30)
            //     gridData.content[i].groupStatus = 3;
            // }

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

  /**
   * For customizing DevExtreme DataGrid Toolbar
   * @param e  Information about the event that caused the function's execution.
   */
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
          //  visible: this.isDisplayAdd,
          onClick: this.create
        }
      },
      {
        location: 'after',
        widget: 'dxButton',
        options: {
          icon: 'refresh',
          hint: this.corrLocalize('refresh')
        }
      }
    );
  }
  // get sorted data provided by grid to
  //detail navigation functionality from detail
  onRowPrepared = e => {
    if (e.rowType === 'group') {
      this.gridSortedArray.push(e.data.items[0]);
      this.setInputData('sortedGridData', this.gridSortedArray);
    }
  };
  /**
   * For Customizing Grid's Column value
   * @param e
   */
  customizeTextFun(e) {
    //setTimeout( () => {//commentRemoved("DS:"+this.gGridDS)}, 2000 );
    // //commentRemoved("Custom text:",e)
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
