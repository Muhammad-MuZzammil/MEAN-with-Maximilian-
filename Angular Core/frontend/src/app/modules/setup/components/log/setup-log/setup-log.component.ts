import {
  Component,
  OnInit,
  ComponentFactoryResolver,
  ViewChild
} from '@angular/core';
import { Router, ActivatedRoute } from '@angular/router';
import { select, NgRedux } from '@angular-redux/store';

import { AppLinks } from 'app/modules/common/enums-constants/app-links.const';
import { CommonActions } from 'app/appstore/common/common.actions';
import CustomStore from 'devextreme/data/custom_store';
import { CoreComponent } from '../../../../common/components/CoreScripts/core.component';
import { formatMessage } from 'devextreme/localization';
import { DxDataGridComponent } from 'devextreme-angular';

@Component({
  selector: 'corr-setup-log',
  templateUrl: './setup-log.component.html',
  styleUrls: []
})
export class SetupLogComponent implements OnInit {
  @ViewChild(DxDataGridComponent) dataGrid: DxDataGridComponent;
  @select(['menu', 'currentUrl']) currentUrl$;
  currentObjectUrl: any;

  gridDataSource: any = {};
  params: any = {};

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
 */

  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public route: ActivatedRoute
  ) {}

  /**The ngOnInit function is one of an Angular component's life-cycle methods.
   * Life cycle methods (or hooks) in Angular components allow you to run a piece of code at
   * different stages of the life of a component.
   * The ngOnInit method is called shortly after the component is created.
   * This method cantains some specific code of Setup-log-component like initialize default variables,
   * , initialize reactive form dataset or fill Grid etc.
   */

  ngOnInit() {
    this.currentUrl$.subscribe(url => {
      this.currentObjectUrl = url;
    });

    this.gridDataSource.store = new CustomStore({
      // key: 'sysSeq',

      load: (loadOptions: any) => {
        this.params.page = loadOptions.skip / loadOptions.take || 0;
        this.params.size = loadOptions.take || 5;
        this.params.requireTotalCount = loadOptions.requireTotalCount || true;
        this.params.requireGroupCount = loadOptions.requireGroupCount || false;

        if (loadOptions.sort) {
          this.params.sort = loadOptions.sort;
        }
        if (loadOptions.filter) {
          this.params.filter = loadOptions.filter;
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
          this.store.dispatch<any>(
            this.commonActions.loadLogGrid(this.params, 'setuplog')
          )
        ])
          .then(() => {
            const gridData = this.store.getState().common.csLogData;
            ////commentRemoved
            ////commentRemoved
            return {
              data: gridData.content || {},
              totalCount: gridData.totalElements || 0,
              groupCount: gridData.groupCount || 0,
              summary: gridData.summary || 0
            };
          })
          .catch(err => {
            ////commentRemoved
            //commentRemoved(err);
            return null;
          });
      }
    });
  }

  corrLocalize = key => {
    // //commentRemoved(key);
    // //commentRemoved(formatMessage(key, ''));

    return formatMessage(key, '');
  };

  /**this method use to perform for displaying Grid from GridComponent. when user 
  click on any Log tab.
   */

  showGrid = pBackUrl => {
    ////commentRemoved
    const moduleUrl = this.store.getState().menu.currentModule;
    this.router.navigate(
      [AppLinks.BASE_APP_URL + moduleUrl + this.currentObjectUrl],
      { skipLocationChange: false }
    );
  };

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
          icon: 'arrowleft',
          hint: this.corrLocalize('back'),
          onClick: this.showGrid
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

  /**This method use to refresh the Setuplog grid data
   */

  refreshDataGrid() {
    this.dataGrid.instance.refresh();
  }
}
