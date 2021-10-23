import { Component, OnInit, ComponentFactoryResolver } from '@angular/core';
import { LookupComponent } from '../../../../common/components/CoreScripts/lookup.component';
import { RiskFeeType } from '../risk-fee-type';
import { NgRedux } from '@angular-redux/store';
import { CommonActions } from '../../../../../appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';

@Component({
  selector: 'corr-risk-fee-type-lookup',
  templateUrl: './risk-fee-type-lookup.component.html',
  styleUrls: ['./risk-fee-type-lookup.component.scss']
})
export class RiskFeeTypeLookupComponent extends LookupComponent<RiskFeeType>
  implements OnInit {
  /** This contains only the siteName that we are setting from sending object(where lookup is being called), so we need this */
  incomingSearchText: string = this.store.getState().common.csLookupObject
    .lookupArgs.searchedText;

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

  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public route: ActivatedRoute
  ) {
    super(
      store,
      commonActions,
      componentFactoryResolver,
      router,
      route,
      'RiskFeeType'
    );
  }

  displayValue = id => {
    switch (id) {
      case '0':
        return 'No';
      case '1':
        return 'Yes';

      default:
        return 'null';
    }
  };

  // InterestFee = (e): void => {
  //   this.lookupDS.isInterestFee = e.value ? 1 : 0;

  //   //commentRemoved(this.lookupDS.isInterestFee);
  // };
  /** Setting the value of incomingSearchText in risk-fee-type-lookup.component.html search-panel */
  setTextForSearchPanel(incomingSearchText: string) {
    this.incomingSearchText = incomingSearchText;
  }

  AllInTypeFee = (e): void => {
    this.lookupDS.isAllInTypeFee = e.value ? 1 : 0;

    //commentRemoved(this.lookupDS.isAllInTypeFee);
  };
}
