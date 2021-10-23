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
import { Country } from '../country';

import { Router, ActivatedRoute } from '@angular/router';
import { NgRedux, select } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { GridComponent } from 'app/modules/common/components/CoreScripts/grid.component';
import { HttpClient } from '@angular/common/http';
import { TableEnums } from 'app/modules/common/enums-constants/table-enum.enum';
import { DxDataGridComponent } from 'devextreme-angular';
import notify from 'devextreme/ui/notify';
import { TupleTypeReference } from 'typescript';

if (!/localhost/.test(document.location.host)) {
  enableProdMode();
}

@Component({
  selector: 'corr-country-grid',
  templateUrl: './country-grid.component.html',
  styleUrls: []
})
export class CountryGridComponent extends GridComponent<Country>
  implements OnInit, OnDestroy {
  @ViewChild(DxDataGridComponent) dataGrid: DxDataGridComponent;

  // @select() common$: Observable<any>;
  @select(['common', 'isShowGrid']) isShowGrid$;
  // @select(['common', 'csGridData']) gridDS$;

  selectedItemCode: any;
  countryDS: Country[];
  collapsed = false;
  isDisplayPaginationBar = false;

  /** A function that is executed when the widget's content is ready and each time the content is changed.
   * The ContentReady event raises each time the grid rendering is changed.
   * When you switch a cell into Edit mode, grid rendering is also changed partially
   * (a corresponding row is re-rendered) and so the event raises.
   * @param {e} Information about the event that caused the function's execution.
   */

  contentReady(e) {
    if (!this.collapsed) {
      this.collapsed = true;
      e.component.expandRow(['EnviroCare']);
    }
    //debugger;

    if (this.isDisplayPaginationBar) {
      const slides = document.getElementsByClassName('dx-page dx-selection');

      for (let i = 0; i < slides.length; i++) {
        const slide = slides[i] as HTMLElement;
        slide.style.display = 'none';
      }
    }
    super.contentReady(e);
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
    public route: ActivatedRoute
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
      //   , {
      //     locateInMenu: 'always',
      //     text: 'Save',
      //     onClick: () => {
      //         notify('Save option has been clicked!');
      //     }
      // }, {
      //     locateInMenu: 'always',
      //     text: 'Print',
      //     onClick: () => {
      //         notify('Print option has been clicked!');
      //     }
      // }, {
      //     locateInMenu: 'always',
      //     text: 'Settings',
      //     onClick: () => {
      //         notify('Settings option has been clicked!');
      //     }
      // }
    );
  }

  /**This method use to refresh the Countery grid data
   */

  refreshDataGrid() {
    this.dataGrid.instance.refresh();
  }
}
