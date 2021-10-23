import {
  Component,
  OnInit,
  ComponentFactoryResolver,
  ViewChild
} from '@angular/core';
import { ListComponent } from 'app/modules/common/components/CoreScripts/list.component';
import { Region } from '../../region/region';
import { NgRedux } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { ComponentItem } from 'app/modules/common/components/Host/component-host-item';
import { RegionLookupComponent } from '../../region/region-lookup/region-lookup.component';
import { Country } from 'app/modules/setup/components/country/country';
import { CountryLookupComponent } from 'app/modules/setup/components/country/country-lookup/country-lookup.component';
import { DxDataGridComponent } from 'devextreme-angular';

@Component({
  selector: 'corr-country-list',
  templateUrl: './country-list-for-region.component.html',
  styleUrls: ['./country-list-for-region.component.scss']
})
export class CountryListForRegionComponent extends ListComponent<Country>
  implements OnInit {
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
    public route: ActivatedRoute
  ) {
    super(store, commonActions, componentFactoryResolver, router, route);
  }

  /**The ngOnInit function is one of an Angular component's life-cycle methods.
   * Life cycle methods (or hooks) in Angular components allow you to run a piece of code at
   * different stages of the life of a component.
   * The ngOnInit method is called shortly after the component is created.
   * This method cantains some specific code of country-list-component like initialize Fields,
   *
   */
  ngOnInit() {
    this.gListURL = '/country';

    this.store.dispatch<any>(
      this.commonActions.setInputData('listUrl', this.gListURL)
    );
    this.listNewLookup = [
      new ComponentItem('ctryLookupList', CountryLookupComponent, {
        lookupUrl: this.gListURL,
        targetControls: 'sysSeq, ctryCode, ctryName',
        targetFields: 'sysSeq, ctryCode, ctryName'
      })
    ];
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
          icon: 'arrowleft',
          hint: this.corrLocalize('back'),
          onClick: this.showGrid
        }
      }
      // {
      //   location: 'after',
      //   widget: 'dxButton',
      //   options: {
      //     icon: 'refresh',
      //     hint: this.corrLocalize('refresh'),
      //     onClick: this.refreshDataGrid.bind(this)
      //   }
      // },
      // {
      //   location: 'after',
      //   widget: 'dxButton',
      //   options: {
      //     icon: 'plus',
      //     hint: this.corrLocalize('new'),
      //     onClick: this.newRecord
      //   }
      // }
    );
  }

  /**This method use to refresh the Countery grid data
   */

  refreshDataGrid() {
    this.dataGrid.instance.refresh();
  }
}
