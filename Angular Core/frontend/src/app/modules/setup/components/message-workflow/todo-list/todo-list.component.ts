import {
  Component,
  OnInit,
  ComponentFactoryResolver,
  OnDestroy,
  ViewChild
} from '@angular/core';
import { ListComponent } from 'app/modules/common/components/CoreScripts/list.component';

import { NgRedux, select } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { ComponentItem } from 'app/modules/common/components/Host/component-host-item';
import { Messageworkflow } from '../message-work';
import { GroupLookupComponent } from '../group-lookup/group-lookup.component';
import { DxDataGridComponent } from 'devextreme-angular';

@Component({
  selector: 'corr-todo-list',
  templateUrl: './todo-list.component.html',
  styleUrls: ['./todo-list.component.scss']
})
export class TodoListComponent extends ListComponent<Messageworkflow>
  implements OnInit, OnDestroy {
  @select(['common', 'csListData']) listData$;
  @ViewChild(DxDataGridComponent) dataGrid: DxDataGridComponent;
  id: string;
  lookupUrlMsg: any;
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
  // todoId: string;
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
   * This method cantains some specific code of todo-list-component ,
   * Dispatch input data to store and initialize todo list
   */

  ngOnInit() {
    this.gListURL = '/todoRecipient';
    this.id = 'todoList';
    this.lookupUrlMsg = '/messageworkflow';

    this.store.dispatch<any>(
      this.commonActions.setInputData('listUrl', this.gListURL)
    );
    //commentRemoved(this.gListURL, 'urlslist');
    this.listNewLookup = [
      new ComponentItem('todoList', GroupLookupComponent, {
        additionalUrl: '/lookupForGroupsFromMessageTemplate',
        lookupUrl: this.lookupUrlMsg,
        targetControls: 'sysSeq, groupCode, groupDescr',
        targetFields: 'groupSysSeq, groupCode, groupDescr'
      })
    ];
  }

  ngAfterViewInit() {
    // debugger;
    // super.ngAfterViewInit();
    // this.hideToolbarAddButton1(false);
    this.store.dispatch<any>(this.commonActions.getList());
    this.listSubscribtion = this.listData$.subscribe(data => {
      if (data != null && data.length != undefined && data.length >= 1) {
        // this.hideToolbarAddButton1(true);
      }
    });
    this.ngAfterChildViewInit();
  }
  // hideToolbarAddButton1(hidePlusButton) {
  //   // debugger
  //   if (this.id == 'todoList') {
  //     var toolBarButtonofGrid = document.getElementsByClassName(
  //       'dx-button dx-button-normal dx-button-mode-contained dx-widget dx-button-has-icon'
  //     );
  //     // this.dataGrid.editing.allowAdding=this.disableAddButton;
  //     for (let i = 0; i < toolBarButtonofGrid.length; i++) {
  //       // toolBarButtonofGrid[i].attributes['title']
  //       if (
  //         toolBarButtonofGrid[i].attributes['title'] != undefined &&
  //         toolBarButtonofGrid[i].attributes['title'].value == 'Create New' &&
  //         hidePlusButton
  //       ) {
  //         toolBarButtonofGrid[i].className =
  //           'dx-button dx-button-normal dx-button-mode-contained dx-widget dx-state-disabled dx-button-has-icon';
  //       } else if (
  //         toolBarButtonofGrid[i].attributes['title'] != undefined &&
  //         toolBarButtonofGrid[i].attributes['title'].value == 'Create New' &&
  //         !hidePlusButton
  //       ) {
  //         toolBarButtonofGrid[i].className =
  //           'dx-button dx-button-normal dx-button-mode-contained dx-widget dx-button-has-icon';
  //       } else {
  //         toolBarButtonofGrid[i].className =
  //           'dx-button dx-button-normal dx-button-mode-contained dx-widget dx-button-has-icon';
  //       }
  //     }
  //   }
  //   this.id = '';
  // }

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
          // disabled: this.disableAddButton,
          id: 'btnAdd',
          icon: 'plus',
          hint: this.corrLocalize('new'),
          onClick: this.newRecord
        }
      }
    );
  }
  newRecord = () => {
    this.id = 'todoList';
    this.store.dispatch<any>(this.commonActions.showLookup());
    this.loadListComponent(0);
  };

  dissociate = e => {
    this.id = 'todoList';
    // this.hideToolbarAddButton1(false);
    if (this.store.getState().common.inputData.isDeactivated) {
      return;
    }
    if (e.data.sysSeq === null || e.data.sysSeq === undefined) {
      return;
    }
    this.store.dispatch<any>(
      this.commonActions.dissociateRecord(this.gListURL, e.data.sysSeq)
    );
  };
  ngOnDestroy() {
    ////commentRemoved!');
    this.listSubscribtion.unsubscribe();
    this.listData$.unsubscribe();
    this.listSubscribtion = null;
    //  this.store.dispatch<any>(this.commonActions.loadedList(null));
    super.ngOnDestroy();
  }
}
