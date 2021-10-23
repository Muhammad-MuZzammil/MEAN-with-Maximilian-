import {
  Component,
  OnInit,
  ComponentFactoryResolver,
  ViewChild,
  AfterViewInit
} from '@angular/core';
import { ListComponent } from 'app/modules/common/components/CoreScripts/list.component';

import { NgRedux } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { ComponentItem } from 'app/modules/common/components/Host/component-host-item';
import { CityPlace } from '../city-place';
import { CurrencyLookupComponent } from '../../currency/currency-lookup/currency-lookup.component';
import { CityPlaceSimpleFormComponent } from '../city-place-simple-form/city-place-simple-form.component';
import notify from 'devextreme/ui/notify';
import { DxDataGridComponent, DxButtonComponent } from 'devextreme-angular';

@Component({
  selector: 'corr-city-place-list',
  templateUrl: './city-place-list.component.html',
  styleUrls: []
})
export class CityPlaceListComponent extends ListComponent<CityPlace>
  implements OnInit, AfterViewInit {
  @ViewChild('dxDataList') dxDataList: DxDataGridComponent;
  @ViewChild(DxButtonComponent) dxButton: DxButtonComponent;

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
   * This method cantains some specific code of CityPlace-list-component like initialize Fields,
   *
   */

  ngOnInit() {
    this.gListURL = '/cityplace';

    this.store.dispatch<any>(
      this.commonActions.setInputData('listUrl', this.gListURL)
    );
    this.listNewLookup = [
      new ComponentItem('cityPlace', CityPlaceSimpleFormComponent, {
        lookupUrl: this.gListURL,
        targetControls:
          'cityPlaceForm.sysSeq, cityPlaceForm.cpCode, cityPlaceForm.cpName',
        targetFields: 'sysSeq, cpCode, cpName'
      })
    ];

    let path = window.location.pathname.split('/').pop();
    this.store.dispatch<any>(this.commonActions.setInputData('path', path));
  }

  ngAfterViewInit() {
    this.store.dispatch<any>(this.commonActions.getList());
    this.hideToolbarAddButton(false);
    this.ngAfterChildViewInit();
    // this.dxButton.disabled = true;
    // console.log(this.dxButton)
    // this.dxButton.disabled)
  }

  /**A function that is executed when a cell is clicked or tapped in City-place-list,
   * Executed before onRowClick.
   * @param {e} Information about the event that caused the function's execution.
   */

  loadChildDetail = e => {
    if (e.columnIndex !== 1 || e.rowType !== 'data') {
      return;
    }

    this.store.dispatch<any>(this.commonActions.loadedChildDetail(e.data));
    this.newRecord();
  };

  /**This action is enable after performing Create New / Modify action.
   * this function provide  to Delete the record
   * @param {e} Information about the event that caused the function's execution.
   */

  delete = e => {
    // const currentRecord = this.dxDataList.instance.getSelectedRowsData();
    // if (
    //   currentRecord === null ||
    //   currentRecord === undefined ||
    //   currentRecord[0] === undefined
    // ) {
    //   return;
    // }

    // this.store.dispatch<any>(
    //   this.commonActions.deleteChildRecord(currentRecord[0].sysSeq)
    // );
    if (e.data.sysSeq === null || e.data.sysSeq === undefined) {
      return;
    }
    this.store.dispatch<any>(
      this.commonActions.deleteChildRecord(e.data.sysSeq)
    );
    // notify('Deleted successfully', 'success', 3000);
  };

  deleteAll = () => {};

  hideToolbarAddButton(hidePlusButton) {
    // if (this.regionId == 'regionList') {
    var toolBarButtonofGrid1 = document.getElementsByClassName(
      'dx-button dx-button-normal dx-button-mode-contained dx-widget dx-button-has-icon'
    );
    // this.dataGrid.editing.allowAdding=this.disableAddButton;
    for (let i = 0; i < toolBarButtonofGrid1.length; i++) {
      // toolBarButtonofGrid1[i].attributes['title']
      if (
        toolBarButtonofGrid1[i].attributes['title'] != undefined &&
        toolBarButtonofGrid1[i].attributes['title'].value == 'Create New' &&
        hidePlusButton
      ) {
        toolBarButtonofGrid1[i].className =
          'dx-button dx-button-normal dx-button-mode-contained dx-widget dx-state-disabled dx-button-has-icon';
      } else if (
        toolBarButtonofGrid1[i].attributes['title'] != undefined &&
        toolBarButtonofGrid1[i].attributes['title'].value == 'Create New' &&
        !hidePlusButton
      ) {
        toolBarButtonofGrid1[i].className =
          'dx-button dx-button-normal dx-button-mode-contained dx-widget dx-button-has-icon';
      } else {
        toolBarButtonofGrid1[i].className =
          'dx-button dx-button-normal dx-button-mode-contained dx-widget dx-button-has-icon';
      }
    }
    toolBarButtonofGrid1 = null;
  }
  // this.regionId = '';

  //  onToolbarPreparing(e) {
  //   e.toolbarOptions.items.unshift({
  //       location: 'after',
  //       template: ' '
  //   }, {
  //           location: 'after',
  //           widget: 'dxButton',
  //           options: {
  //               icon: 'arrowleft',
  //               onClick: this.showGrid
  //           }

  //     }, {
  //       location: 'after',
  //       widget: 'dxButton',
  //       options: {
  //           icon: 'plus',
  //           onClick: this.loadChildDetail
  //       }
  //   }
  //   );
  // }
}
