import { Component, OnInit, ComponentFactoryResolver } from '@angular/core';

import { ListComponent } from 'app/modules/common/components/CoreScripts/list.component';

import { NgRedux, select } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { ComponentItem } from 'app/modules/common/components/Host/component-host-item';

import { UCR } from '../ucr';
import { UcrLookupComponent } from '../ucr-lookup/ucr-lookup.component';
import { UcrLookupIGComponent } from '../ucr-lookupIG/ucr-lookupIG.component';
import { RatingActions } from 'app/appstore/setup/Rating/rating.actions';
@Component({
  selector: 'corr-ucr-list',
  templateUrl: './ucr-list.component.html',
  styleUrls: ['./ucr-list.component.scss']
})
export class UcrListComponent extends ListComponent<UCR> implements OnInit {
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
    public ratingActions: RatingActions,
    componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public route: ActivatedRoute
  ) {
    super(store, commonActions, componentFactoryResolver, router, route);
  }
  @select(['rating', 'controllingRatingList']) ratingList$;

  ngAfterViewInit() {
    this.ngAfterChildViewInit();
  }

  /**The ngOnInit function is one of an Angular component's life-cycle methods.
   * Life cycle methods (or hooks) in Angular components allow you to run a piece of code at
   * different stages of the life of a component.
   * The ngOnInit method is called shortly after the component is created.
   * This method cantains some specific code of UCR-list-component ,
   * Dispatch input data to store and initialize UCR list
   */

  ngOnInit() {
    this.gListURL = '/ucr';
    this.store.dispatch<any>(
      this.commonActions.setInputData('listUrl', this.gListURL)
    );
    ////commentRemoved121=> ', this.store.getState().gListDS);
    this.listNewLookup = [
      new ComponentItem('UcrList', UcrLookupIGComponent, {
        lookupUrl: this.gListURL,
        targetControls: 'sysSeq, rrtcode, rrtname',
        targetFields: 'sysSeq, rrtcode, rrtname'
      })
    ];

    this.ratingList$.subscribe(data => {
      ////commentRemoved(data));
      // this.ratingList = data;
      this.gListDS = data;
      //  // //commentRemoved("ucccccccrrrrrrrrrr"+JSON.stringify(data.ucrCode));
      //  // this.gListDS.controls['ucrCode'].setValue(data.ucrCode);
      //   // this.gListDS.controls['cbSysSeq'].setValue(data.cbSysSeq);
      //   // this.gListDS.controls['masterLmtVersioNo'].setValue(data.versionNo);
    });
  }
}
