import { Component, OnInit, ComponentFactoryResolver } from '@angular/core';
import { LookupComponent } from 'app/modules/common/components/CoreScripts/lookup.component';
import { NgRedux } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { AgreementGrid } from '../agreementLimit-grid';
import CustomStore from 'devextreme/data/custom_store';

@Component({
  selector: 'corr-facility-agreement-lookup',
  templateUrl: './facility-agreement-lookup.component.html'
})
export class FacilityAgreementLookupComponent
  extends LookupComponent<AgreementGrid>
  implements OnInit {
  /** This contains only the beneficiaryName that we are setting from sender object(where lookup is being called), so we need this */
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
      'Facility Agreement'
    );
    this.store.dispatch<any>(this.commonActions.setHostReference(false));
  }
  /** Setting the value of incomingSearchText in Beneficiary-lookup.component.html search-panel
   *  @param incomingSearchText
   */

  noSelectionclosePopup = e => {
    this.store.dispatch<any>(
      this.commonActions.setInputData('IsClosePopup', true)
    );
    this.decideAction();

    this.store.dispatch<any>(this.commonActions.setHostReference(true));
  };
  // closePopup() {
  //   ////commentRemoved
  //   //   //commentRemoved(this.store.getState().common.csLookupObject.lookupResultSet);
  //   const lookupResultSet = this.store.getState().common.csLookupObject
  //     .lookupResultSet;
  //   ////commentRemoved().common.csDetailData);
  //   this.store.dispatch<any>(
  //     this.commonActions.setLookupParamData(lookupResultSet, this.lookupDS)
  //   );

  //   ////commentRemoved().common.csDetailData);
  //   this.store.dispatch<any>(
  //     this.commonActions.setInputData('IsClosePopup', true)
  //   );

  //   this.store.dispatch<any>(this.commonActions.hideLookup());

  //   this.inputLookupData$();

  // }

  setTextForSearchPanel(incomingSearchText: string) {
    this.incomingSearchText = incomingSearchText;
  }
}
