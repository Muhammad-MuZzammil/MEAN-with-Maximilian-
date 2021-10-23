import { Component, OnInit, ComponentFactoryResolver } from '@angular/core';
import { UCR } from '../ucr';
import { LookupComponent } from 'app/modules/common/components/CoreScripts/lookup.component';
import { NgRedux } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { RatingActions } from 'app/appstore/setup/Rating/rating.actions';

@Component({
  selector: 'corr-ucr-lookupIG',
  templateUrl: './ucr-lookupIG.component.html',
  styleUrls: ['./ucr-lookupIG.component.scss']
})
export class UcrLookupIGComponent extends LookupComponent<UCR>
  implements OnInit {
  rrVal = [];
  selectedIndex;
  id = [];

  /** This contains only the ucrName that we are setting from sender object(where lookup is being called), so we need this */
  // incomingSearchText: string = this.store.getState().common.csLookupObject.lookupArgs.searchedText;
  multiSelectIndex;
  selectedYear;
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
*@param {commonActions} 
 * @param {activatedRoute} 
 * @param {router} 
 * @param {route} 
 */
  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    public ratingActions: RatingActions,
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
      'Risk Rating (IG)'
    );
  }

  /** Setting the value of incomingSearchText in product-type-lookup.component.html search-panel */
  // setTextForSearchPanel(incomingSearchText: string) {
  //   this.incomingSearchText = incomingSearchText;
  // }

  // ngOnInit(){
  //   this.lookupTitle = this.title
  // }
  selectRecord = event => {
    //commentRemoved(event);
    this.rrVal.push(event.data);
    //commentRemoved(this.rrVal);
    this.id.push(event.data.sysSeq);
  };

  /**
   * This Method use to dispatch selected Risk Rating IG code from multiselectbox
   */

  select() {
    // this.rrVal

    this.store.dispatch<any>(
      this.ratingActions.setUcrLookupParamData(this.rrVal)
    );
    this.store.dispatch<any>(this.ratingActions.associateRecord(this.id));
    ////commentRemoved1=> ', this.rrVal);
    this.closePopup();
  }
  /**
   * This Method use to remove selected Risk Rating IG code from multiselectbox
   */

  unSelect() {
    //commentRemoved(this.multiSelectIndex);
    //commentRemoved(this.rrVal);

    this.rrVal.splice(this.multiSelectIndex, 1);
    this.id.splice(this.multiSelectIndex, 1);
    //commentRemoved(this.rrVal);
  }
  /**
   * This Method use to unselect all Risk Rating IG code from multiselectbox
   */
  unSelectAll() {
    this.rrVal = [];
    this.id = [];
  }

  onItemSelector(index, item) {
    //commentRemoved(item.ucrCode);
    this.multiSelectIndex = index;
    this.selectedIndex = index;
  }
  /**
   * This Method use to close the lookup
   */

  closePopup = () => {
    //  ////commentRemoved
    //   //commentRemoved(this.store.getState().common.csLookupObject.lookupResultSet);
    // const lookupResultSet = this.store.getState().common.csLookupObject
    //   .lookupResultSet;

    // this.store.dispatch<any>(
    //   this.ratingActions.setUcrLookupParamData(lookupResultSet, this.lookupDS)
    // );
    // //commentRemoved(lookupResultSet)
    // //commentRemoved(this.lookupDS)
    // //commentRemoved("UCR LOOK up")

    this.store.dispatch<any>(this.commonActions.hideLookup());

    this.inputLookupData$();
  };
}
