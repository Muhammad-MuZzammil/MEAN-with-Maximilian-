import {
  Component,
  ViewChild,
  enableProdMode,
  ComponentFactoryResolver,
  OnDestroy,
  OnInit,
  AfterViewInit,
  Inject
} from '@angular/core';
import { Router, ActivatedRoute } from '@angular/router';
import { NgRedux, select } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { GridComponent } from 'app/modules/common/components/CoreScripts/grid.component';
import { HttpClient } from '@angular/common/http';
import { TableEnums } from 'app/modules/common/enums-constants/table-enum.enum';
import { CounterParty } from '../counterparty';
import { DxDataGridComponent } from 'devextreme-angular';
@Component({
  selector: 'corr-counterparty-grid',
  templateUrl: './counterparty-grid.component.html',
  styleUrls: []
})

/**
 * CounterParty GridComponent contains Grid of CounterParty Object.
 */
export class CounterpartyGridComponent extends GridComponent<CounterParty> {
  @ViewChild(DxDataGridComponent) dataGrid: DxDataGridComponent;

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


 * @param {store}
*@param {commonActions} 
 * @param {activatedRoute} 
 * @param {router} 
 * @param {route} 
 */

  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public route: ActivatedRoute,
    private httpCLient: HttpClient
  ) {
    super(store, commonActions, componentFactoryResolver, router, route);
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

  /**This method use to refresh the CounterParty grid data
   */

  refreshDataGrid() {
    this.dataGrid.instance.refresh();

    this.dataGrid.instance.clearFilter();
  }
}
