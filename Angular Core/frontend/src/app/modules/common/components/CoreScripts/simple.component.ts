import {
  Component,
  OnInit,
  OnDestroy,
  ComponentFactoryResolver
} from '@angular/core';
import { CoreComponent } from './core.component';
import { NgRedux } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';

import notify from 'devextreme/ui/notify';

@Component({
  template: ''
})
export class SimpleComponent<T> extends CoreComponent
  implements OnInit, OnDestroy {
  gDetailDS: any;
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
    public componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public activatedRoute: ActivatedRoute
  ) {
    super(store, router, activatedRoute, commonActions);
  }
  /**The ngOnInit function is one of an Angular component's life-cycle methods.
   * Life cycle methods (or hooks) in Angular components allow you to run a piece
   * of code at different stages of the life of a component.
   * The ngOnInit method is called shortly after the component is created.
   * This method cantains Core code of simple-component like initialize default variables,
   * initialize reactive form dataset or fill  etc.
   */
  ngOnInit() {}
  /**This action is enable after performing Create New / Modify action.
   */
  cancel = () => {};
  /**This action is enable after performing Create New / Modify action.
   * this function provide to Save the record
   *
   */
  save = () => {
    this.store.dispatch<any>(this.commonActions.addRecord(this.gDetailDS));
    // notify('Add successfully', 'success', 3000);
  };
  /**This action is enable after performing Create New / Modify action.
   * this function provide  to Delete the record
   */
  delete = () => {
    this.store.dispatch<any>(this.commonActions.deleteRecord());
    // notify('Deleted successfully', 'success', 3000);
  };
}
