import {
  Component,
  OnInit,
  enableProdMode,
  ComponentFactoryResolver
} from '@angular/core';
import { CoreContainerComponent } from '../../../../common/components/CoreScripts/core-container.component';
import { Product } from '../product';
import { NgRedux } from '@angular-redux/store';
import { CommonActions } from '../../../../../appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';

if (!/localhost/.test(document.location.host)) {
  enableProdMode();
}

@Component({
  selector: 'corr-product-detail-container',
  templateUrl: './product-detail-container.component.html',
  styleUrls: ['./product-detail-container.component.scss']
})
export class ProductDetailContainerComponent
  extends CoreContainerComponent<Product>
  implements OnInit {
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
*
*Super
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
   * This method cantains some specific code of Product-detail-container-component like initialize Tab's
   */

  ngOnInit() {
    this.route.params.subscribe(params => {
      this.setInputData('sysSeq', this.getParamId(params['id']));
    });

    this.detailContainerDS = [
      {
        id: 'divDetail',
        label: '1. ' + this.corrLocalize('tabDetail'),
        actionUrl: this.store.getState().menu.currentUrl
      },
      {
        id: 'divapplicablefee',
        label: '2. ' + this.corrLocalize('tabApplicableFee'),
        actionUrl: 'applicablefee'
      },
      {
        id: 'divfeepriority',
        label: '3. ' + this.corrLocalize('tabFeePriority'),
        actionUrl: 'feepriority'
      },
      {
        id: 'divCityPlace',
        label: '4. ' + this.corrLocalize('tabCrossReferencing'),
        actionUrl: 'crossreferencing'
      },
      {
        id: 'divLog',
        label: '5. ' + this.corrLocalize('tabLog'),
        actionUrl: 'log'
      }
    ];
  }
}
