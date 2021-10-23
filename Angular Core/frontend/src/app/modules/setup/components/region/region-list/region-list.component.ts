import {
  Component,
  OnInit,
  ComponentFactoryResolver,
  OnDestroy
} from '@angular/core';
import { ListComponent } from 'app/modules/common/components/CoreScripts/list.component';

import { NgRedux, select } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { ComponentItem } from 'app/modules/common/components/Host/component-host-item';

import { Region } from '../region';
import { RegionLookupComponent } from '../region-lookup/region-lookup.component';

@Component({
  selector: 'corr-region-list',
  templateUrl: './region-list.component.html',
  styleUrls: []
})
export class RegionListComponent extends ListComponent<Region>
  implements OnInit, OnDestroy {
  @select(['common', 'csListData']) listData1$;
  private listSubscribtion: any;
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

  *Super
 * @param {store}
 * @param {commonActions} 
 * @param {activatedRoute} 
 * @param {router} 
 * @param {route} 
 */
  regionId: string;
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
   * This method cantains some specific code of region-list-component ,
   * Dispatch input data to store and initialize region list
   */

  ngOnInit() {
    this.gListURL = '/region';
    this.regionId = 'regionList';

    this.store.dispatch<any>(
      this.commonActions.setInputData('listUrl', this.gListURL)
    );
    this.listNewLookup = [
      new ComponentItem('regionList', RegionLookupComponent, {
        lookupUrl: this.gListURL,
        targetControls: 'sysSeq, regionCode, regionName',
        targetFields: 'sysSeq, regionCode, regionName'
      })
    ];

    let path = window.location.pathname.split('/').pop();
    this.store.dispatch<any>(this.commonActions.setInputData('path', path));
  }

  ngAfterViewInit() {
    // super.ngAfterViewInit();
    // debugger
    // this.hideToolbarAddButton(false)
    this.store.dispatch<any>(this.commonActions.getList());
    this.ngAfterChildViewInit();
    this.listSubscribtion = this.listData1$.subscribe(data => {
      // debugger
      // if (data[0].ccyCode=!undefined)
      // {
      //   this.hideToolbarAddButton(true);
      // return
      // }
      if (data.length != undefined && data != null && data.length >= 1) {
        if (data[0].regionCode) {
          this.regionId = 'regionList';
          this.hideToolbarAddButton(true);
        } else {
          this.hideToolbarAddButton(false);
        }
      }
    });
  }
  hideToolbarAddButton(hidePlusButton) {
    if (this.regionId == 'regionList') {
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
    this.regionId = '';
  }
  newRecord = () => {
    this.regionId = 'regionList';
    this.store.dispatch<any>(this.commonActions.showLookup());
    this.loadListComponent(0);
  };

  dissociate = e => {
    this.regionId = 'regionList';
    if (this.store.getState().common.inputData.isDeactivated) {
      return;
    }
    if (e.data.sysSeq === null || e.data.sysSeq === undefined) {
      return;
    }
    this.hideToolbarAddButton(false);
    this.store.dispatch<any>(
      this.commonActions.dissociateRecord(this.gListURL, e.data.sysSeq)
    );
  };
  ngOnDestroy() {
    //this.store.dispatch<any>(this.commonActions.loadedList(null));
    ////commentRemoved!');
    if (this.listSubscribtion) this.listSubscribtion.unsubscribe();
    // this.listData1$.unsubscribe();
    // this.listSubscribtion = null;
    //this.store.dispatch<any>(this.commonActions.loadedList(null));
    super.ngOnDestroy();
  }
}
