import {
  Component,
  OnInit,
  ComponentFactoryResolver,
  AfterViewInit,
  ViewChildren,
  QueryList
} from '@angular/core';
import { CounterParty } from '../counterparty';
import { CoreContainerComponent } from 'app/modules/common/components/CoreScripts/core-container.component';
import { NgRedux } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { AccordianItemComponent } from '../../../../common/components/accordian-item/accordian-item.component';
import { AccordianComponent } from '../../../../common/components/accordian/accordian.component';

@Component({
  selector: 'corr-counterparty-detail-container',
  templateUrl: './counterparty-detail-container.component.html',
  styleUrls: [],
  providers: [AccordianComponent]
})
export class CounterpartyDetailContainerComponent
  extends CoreContainerComponent<CounterParty>
  implements OnInit, AfterViewInit {
  @ViewChildren(AccordianItemComponent) containerAccordians: QueryList<
    AccordianItemComponent
  >; //accordian variable
  selectindex = '0'; //accordian variable
  isWorkDone = false;
  isClicked = true;
  isHidden = true; // accordian variable
  isExpand = false; // accordian variable
  isMultiple = true; // accordian variable
  isCollapsible = true; // accordian variable
  boolOffice = false; // accordian variable
  showAccordian = false; // accordian variable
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
    public route: ActivatedRoute,
    public mainAccordian: AccordianComponent
  ) {
    super(store, commonActions, componentFactoryResolver, router, route);
  }

  /**The ngOnInit function is one of an Angular component's life-cycle methods.
   * Life cycle methods (or hooks) in Angular components allow you to run a piece of code at
   * different stages of the life of a component.
   * The ngOnInit method is called shortly after the component is created.
   * This method cantains some specific code of CounterParty-detail-container-component like initialize Tab's
   */

  ngOnInit() {
    this.route.params.subscribe(params => {
      // tslint:disable-next-line:radix
      this.setInputData('sysSeq', parseInt(params['id']));
    });

    this.detailContainerDS = [
      {
        id: 'divDetail',
        label: '1. ' + this.corrLocalize('tabDetail'),
        actionUrl: this.store.getState().menu.currentUrl
      },
      {
        id: 'divLog',
        label: '2. ' + this.corrLocalize('tabLog'),
        actionUrl: 'log'
      }
    ];
  }

  ngAfterViewInit() {
    console.log('Container ngAfterViewInit');

    this.containerAccordians.changes.subscribe(containerAccordian => {
      // debugger;

      console.log(containerAccordian, 'containerAccordian 1');
      if (containerAccordian.length > 0) {
        this.mainAccordian.accordianItemObj = containerAccordian;
        this.mainAccordian.parentAccordian = 1;
        this.mainAccordian.selectedIndex = '0';
        this.mainAccordian.multiple = true;
        this.mainAccordian.collapsible = true;
      }
    });
  }
  // For accordian

  btnClicked() {
    // this.dataGridCU.instance.refresh()
    this.boolOffice = !this.boolOffice;
  }
  // For accordian

  showHideAccordian() {
    this.showAccordian = !this.showAccordian;
    this.isHidden = !this.isHidden;
    this.isExpand = !this.isExpand;

    console.log(
      'this.mainAccordian.accordianItemObj',
      this.mainAccordian.accordianItemObj
    );
  }
}
