import { Component, OnInit, ComponentFactoryResolver } from '@angular/core';
import { ListComponent } from '../../../../common/components/CoreScripts/list.component';
import { CrossReferencing } from '../cross-referencing';
import { NgRedux } from '@angular-redux/store';
import { CommonActions } from '../../../../../appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { TaskConstant } from 'app/modules/common/enums-constants/task-const.const';

@Component({
  selector: 'corr-cross-referencing-list',
  templateUrl: './cross-referencing-list.component.html',
  styleUrls: ['./cross-referencing-list.component.scss']
})
export class CrossReferencingListComponent
  extends ListComponent<CrossReferencing>
  implements OnInit {
  gActionDS: any;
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

  ngAfterViewInit() {
    this.ngAfterChildViewInit();
  }

  /**The ngOnInit function is one of an Angular component's life-cycle methods.
   * Life cycle methods (or hooks) in Angular components allow you to run a piece of code at
   * different stages of the life of a component.
   * The ngOnInit method is called shortly after the component is created.
   * This method cantains some specific code of CrossReferencing-list-component ,
   * Dispatch input data to store
   */

  ngOnInit() {
    this.gListURL = '/crossreferencing';
    this.gActionDS = this.getSelectActions();

    this.store.dispatch<any>(
      this.commonActions.setInputData('listUrl', this.gListURL)
    );
  }

  getSelectActions = (): any => {
    return [
      { id: 1, val: this.corrLocalize(TaskConstant.BACK) },
      // { id: 2, val: this.corrLocalize(TaskConstant.UPDATE) },
      // { id: 3, val: this.corrLocalize(TaskConstant.SAVE) },
      { id: 4, val: this.corrLocalize(TaskConstant.CLEAR) }
    ];
  };
}
