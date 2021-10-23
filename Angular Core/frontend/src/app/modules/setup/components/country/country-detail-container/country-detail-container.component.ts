import {
  Component,
  enableProdMode,
  ComponentFactoryResolver,
  OnChanges,
  OnInit,
  Inject
} from '@angular/core';
import { CoreContainerComponent } from '../../../../common/components/CoreScripts/core-container.component';

import { Router, ActivatedRoute } from '@angular/router';

import { NgRedux, select } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Country } from '../country';
import { CorrLocaleService } from 'app/modules/common/services/corr-locale.service';

if (!/localhost/.test(document.location.host)) {
  enableProdMode();
}

@Component({
  selector: 'corr-detail-container',
  templateUrl: './country-detail-container.component.html'
})
export class CountryDetailContainerComponent
  extends CoreContainerComponent<Country>
  implements OnInit, OnChanges {
  // @select(['common', 'isShowGrid']) isShowGrid$;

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

    // this.detailContainerDS = [{id: 'divDetail', label: this.corrLocalize('detail'), actionUrl: this.store.getState().menu.currentUrl},
    //     {id: 'divRegion', label: this.corrLocalize('region') , actionUrl: 'region'},
    //     {id: 'divCurrency', label: this.corrLocalize('currency') , actionUrl: 'currency'},
    //     {id: 'divCityPlace', label: this.corrLocalize('cityPlace') , actionUrl: 'cityplace'},
    //     {id: 'divLog', label: this.corrLocalize('log') , actionUrl: 'log'}];
  }

  /**The ngOnInit function is one of an Angular component's life-cycle methods.
   * Life cycle methods (or hooks) in Angular components allow you to run a piece of code at
   * different stages of the life of a component.
   * The ngOnInit method is called shortly after the component is created.
   * This method cantains some specific code of Countery-detail-container-component like initialize Tab's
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
        id: 'divRegion',
        label: '2. ' + this.corrLocalize('tabRegion'),
        actionUrl: 'region'
      },
      {
        id: 'divCurrency',
        label: '3. ' + this.corrLocalize('tabCurrency'),
        actionUrl: 'currency'
      },
      {
        id: 'divCityPlace',
        label: '4. ' + this.corrLocalize('tabCityPlace'),
        actionUrl: 'cityplace'
      },
      {
        id: 'divLog',
        label: '5. ' + this.corrLocalize('tabLog'),
        actionUrl: 'log'
      }
    ];
  }
}
