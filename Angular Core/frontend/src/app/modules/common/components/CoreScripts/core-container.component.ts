import {
  Component,
  ViewChildren,
  QueryList,
  SimpleChanges,
  SimpleChange,
  OnChanges,
  OnDestroy,
  OnInit,
  AfterContentInit,
  Inject,
  ComponentFactoryResolver
} from '@angular/core';
import { CoreComponent } from './core.component';
import { TabHostDirective } from '../Host/tab-host.directive';
import { ComponentItem } from '../Host/component-host-item';

import { Router, ActivatedRoute } from '@angular/router';
import { NgRedux, select } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { AppLinks } from 'app/modules/common/enums-constants/app-links.const';

/*
if (!/localhost/.test(document.location.host)) {
    enableProdMode();
}*/

@Component({
  template: ''
})
export class CoreContainerComponent<T> extends CoreComponent
  implements OnInit, AfterContentInit, OnChanges, OnDestroy {
  @ViewChildren(TabHostDirective) componentHost: QueryList<TabHostDirective>;
  detailContainerDS: any;
  tabComponents: ComponentItem[];
  showBasicInfo = false;
  selectedIndex = 0;

  @select(['common', 'csDetailData']) gBasicInfoDS$;
  @select(['common', 'isNewRecord']) isNewRecord$;
  @select(['common', 'isUnlmtd']) isUnlmtd$;
  gBasicInfoDS: any;

  setInputData: (key, value) => void = this.contructAction(
    this.commonActions.setInputData
  );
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
    componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public activatedRoute: ActivatedRoute
  ) {
    super(store, router, activatedRoute, commonActions);
    let dt = {
      show: false
    };

    this.store.dispatch<any>(
      this.commonActions.setInputData('PAYMENTDATA', dt)
    );
    this.gBasicInfoDS = {};
    this.gBasicInfoDS$.subscribe(dataoriginal => {
      if (dataoriginal) {
        const data = dataoriginal[dataoriginal.length - 1];
        if (data) {
          this.gBasicInfoDS = data;
        }
      }
    });
  }
  /**The ngOnInit function is one of an Angular component's life-cycle methods.
   * Life cycle methods (or hooks) in Angular components allow you to run a piece
   * of code at different stages of the life of a component.
   * The ngOnInit method is called shortly after the component is created.
   * This method cantains Core code of Lookup-component like initialize default variables,
   * initialize reactive form dataset or fill lookup etc.
   */
  ngOnInit() {}

  /**A lifecycle hook that is called after Angular has fully initialized all content of a directive.
   * A callback method that is invoked immediately after Angular has completed initialization of all of the directive's content.
   * It is invoked only once when the directive is instantiated.
   */

  ngAfterContentInit() {
    this.isNewRecord$.subscribe(data => {
      if (this.detailContainerDS !== null) {
        for (let index = 1; index < this.detailContainerDS.length; index++) {
          let obj = this.detailContainerDS[index];
          if (
            obj.actionUrl.includes(window.location.pathname.split('/').pop())
          ) {
            this.detailContainerDS[0].disabled = data;
            continue;
          }
          this.detailContainerDS[index].disabled = data;
        }
      }
    });

    // this.isNewRecord$.subscribe(data => {
    //   for (let index = 1; index < this.detailContainerDS.length; index++) {
    //     this.detailContainerDS[index].disabled = data;
    //   }
    // });
  }

  /** A function that is executed when the widget's content is ready and each time the content is changed.
   * The ContentReady event raises each time the grid rendering is changed.
   * When you switch a cell into Edit mode, grid rendering is also changed partially
   * (a corresponding row is re-rendered) and so the event raises.
   * @param {e} Event Information about the event that caused the function's execution.
   */
  ngOnDestroy() {
    this.tabComponents = null;
    this.componentHost = null;
    this.detailContainerDS = null;
  }

  /**A lifecycle hook that is called when any data-bound property of a directive changes.
   * A callback method that is invoked immediately after the default change detector has checked data-bound properties if at least one has changed,
   * and before the view and content children are checked.
   * @param {changes} SimpleChanges
   */
  ngOnChanges(changes: SimpleChanges) {
    const _inputData: SimpleChange = changes.gInputData;
    if (
      _inputData.currentValue !== _inputData.previousValue &&
      _inputData.currentValue != null
    ) {
      this.gInputData = _inputData.currentValue;
      this.gInputData = this.gInputData;
    }
  }

  /**A function that is executed when a tab is clicked or tapped.
   * and return sysSeq of selected tab
   * @param {id}
   */

  getParamId = (id: any): number => {
    if (isNaN(id)) {
      return 0;
    } else {
      // tslint:disable-next-line:radix
      return parseInt(id);
    }
  };

  /** A function that is executed when a tab is clicked or tapped.
   * @param {e} Information about the event that caused the function's execution.
   */
  selectTab = e => {
    //commentRemoved(e);
    // //commentRemoved("y bhi chala")
    // if (e.itemIndex === 0) {
    //   this.showBasicInfo = false;
    // } else {
    //   this.showBasicInfo = true;
    // }
    this.store.dispatch<any>(
      this.commonActions.setInputData('actionUrl', e.itemData.actionUrl)
    );

    const moveTo =
      AppLinks.BASE_APP_URL +
      this.store.getState().menu.currentModule +
      this.store.getState().menu.currentUrl +
      '/' +
      this.store.getState().common.inputData.sysSeq;

    ////commentRemoved
    // this.router.navigate([{ outlets: { detailContainer: [ e.itemIndex ] }}]);
    if (e.itemData.label === '1. Detail') {
      ////commentRemoved
      this.router.navigate([moveTo], { skipLocationChange: false });
    } else {
      ////commentRemoved==========================', moveTo);
      this.router.navigate([moveTo + '/' + e.itemData.actionUrl], {
        skipLocationChange: false
      });
    }
  };

  /** A function that is executed when a  swipe tab is selected or selection is canceled.
   * @param {e} Information about the event that caused the function's execution.
   */

  swipeTab(e) {
    if (e.addedItems.length === 0) {
      return;
    }

    const val = e.addedItems[0];

    if (val.label === '1. Detail') {
      this.showBasicInfo = false;
    } else {
      this.showBasicInfo = true;
    }

    this.store.dispatch<any>(
      this.commonActions.setInputData('actionUrl', val.actionUrl)
    );

    const moveTo =
      AppLinks.BASE_APP_URL +
      this.store.getState().menu.currentModule +
      this.store.getState().menu.currentUrl +
      '/' +
      this.store.getState().common.inputData.sysSeq;

    ////commentRemoved
    // this.router.navigate([{ outlets: { detailContainer: [ e.itemIndex ] }}]);
    if (val.label === '1. Detail') {
      ////commentRemoved
      this.router.navigate([moveTo], { skipLocationChange: false });
    } else {
      ////commentRemoved=======================', moveTo);
      this.router.navigate([moveTo + '/' + val.actionUrl], {
        skipLocationChange: false
      });
    }
  }

  /**During LifeCycle Hooks, application could not able to view another Dynamic Component
   * Once a proper solution provided in Angular we will change it here in Parent Classes.
   * https://github.com/angular/angular/issues/18797
   */

  onInit = () => {
    setTimeout(() => {}, 0);
  };
}
