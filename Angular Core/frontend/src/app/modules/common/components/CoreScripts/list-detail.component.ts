import {
  Component,
  OnInit,
  OnDestroy,
  ViewChild,
  ComponentFactoryResolver,
  AfterViewInit
} from '@angular/core';

import { Router, ActivatedRoute } from '@angular/router';
import { NgRedux, select } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';

import { HttpClient } from '@angular/common/http';
import { CoreComponent } from './core.component';
import { ComponentItem } from '../Host/component-host-item';
import { DynamicLookupComponent } from '../Lookups/dynamic-lookup.component';
import { LookupHostDirective } from '../Host/lookup-host.directive';
import { DxDataGridComponent } from 'devextreme-angular';
import { TaskConstant } from '../../enums-constants/task-const.const';
import { FormGroup } from '@angular/forms';
import {
  clearLookupData,
  getlookupData,
  itemClick
} from '../../../../modules/common/components/Lookups/auto-lookup-functions';

@Component({
  template: ''
})
export class ListDetailComponent<T> extends CoreComponent
  implements OnInit, AfterViewInit, OnDestroy {
  @select(['common', 'csListData']) listDS$;
  @select(['common', 'csLookupObject', 'listResultSet']) listLookupResultSet$;

  @select(['common', 'csAutoLookupData']) autoLookupDS$;
  @select(['common', 'csLookupObject', 'lookupResultSet']) lookupResultSet$;

  @ViewChild('dxDataList') dxDataList: DxDataGridComponent;
  @ViewChild(LookupHostDirective) lookupHost: LookupHostDirective;
  @select(['common', 'isShowLookup']) isLookup$;

  gLocalListDS: any = new Object() as T;
  gListDetailForm: FormGroup;
  gActionbuttonVisible = false;
  obsListDS: any;
  count: number;
  lookupData: any;
  obsAutoLookupDS: any;
  clearLookupData: any;
  listNewLookup: ComponentItem[];
  lookupComponents: ComponentItem[];
  formName: any;
  detailName: any;
  autoLookupDS: any;
  gListDS: any = new Object() as T;
  gListURL: string;
  hideShowLookup = false;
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
    this.clearLookupData = clearLookupData;
    this.count = 0;
    this.formName = 'gListDetailForm';
    this.detailName = 'gLocalListDS';
    this.isLookup$.subscribe(data => {
      if (data === false) {
        this.hideShowLookup = false;
      }
    });
    this.obsListDS = this.listDS$.subscribe(data => {
      // //commentRemoved(data);
      this.gListDS = data;
      this.initializeListDataSet();
    });

    this.obsAutoLookupDS = this.autoLookupDS$.subscribe(data => {
      this.autoLookupDS = data; // this.UpdateDataSet(this.gDetailDS, data);
    });
  }
  /**The ngAfterViewInit function is one of an Angular component's life-cycle methods
   *A lifecycle hook that is called after Angular has fully initialized a component's view.
   *this method to handle any additional initialization tasks.
   */
  ngAfterViewInit() {
    this.store.dispatch<any>(this.commonActions.getList());
  }

  initializeListDataSet = () => {};

  /**The ngOnDestroy function is one of an Angular component's life-cycle methods.
   *A lifecycle hook that is called when a directive, pipe, or service is destroyed.
   *Use for any custom cleanup that needs to occur when the instance is destroyed.
   *This method destroy ListDataSet ,ListDataSource and unsubscribe the listdataset , lookupdataset of List-detail-component
   */
  ngOnDestroy() {
    this.gListDS = null;
    this.gLocalListDS = null;

    this.obsAutoLookupDS.next();

    this.obsListDS.unsubscribe();
    this.obsAutoLookupDS.unsubscribe();

    this.gListDetailForm.disable();
  }

  // initializeListDataSet = () => {};

  /************************* Lookups Methods ****************************/

  /**this method use to perform for displaying loopkup from Lookup Component. when user 
  click on any lookup, it takes two parameter (lookupId lookupArgs) and using this 
  parameter systems load lookup component.
  * @param {lookupId, lookupArgs}  information about the event that caused the function's execution.
  * @return the lookup component 
   */

  ShowLookup = (lookupId: string, lookupArgs: any = {}) => {
    this.store.dispatch<any>(this.commonActions.showLookup());
    // this.gobjLookupName = objName;
    const lookupIndex = this.lookupComponents.findIndex(element => {
      return element.componentId === lookupId;
    });

    this.loadLookupComponent(lookupIndex, lookupArgs);
  };

  /**Not in use
   * @param {pFilter,pLookupUrl}
   */

  filterAutoLookup = (pFilter, pLookupUrl) => {
    this.store.dispatch<any>(
      this.commonActions.loadAutoLookup({
        filter: pFilter,
        lookupUrl: pLookupUrl
      })
    );
  };

  /**Not in use
   * @param {e}
   */

  updateTargetInfo = e => {
    const targetControls = e.element.attributes['targetControls'].value.split(
      ','
    );
    const targetFields = e.element.attributes['targetFields'].value.split(',');
    const that = this;
    let i = 0;

    targetControls.forEach(element => {
      that.gListDS[element.trim()] = e.itemData[targetFields[i].trim()];
      i++;
    });
  };
  /**The UpdateDetailDataSet function is one of Lookup methods.
   * this method update list detail form value and lookup data
   * @param {dataSet,lookupData}
   */

  UpdateDetailDataSet = (dataSet, lookupData): any => {
    if (this.gListDetailForm) {
      dataSet = this.gListDetailForm.value;
    }
    const targetControls = this.store.getState().common.csLookupObject
      .targetControls;
    if (targetControls === undefined) {
      return dataSet;
    }

    targetControls.split(',').forEach(element => {
      dataSet[element.trim()] = lookupData[element.trim()];
    });

    return dataSet;
  };
  /**this method use to perform for displaying lookup from Lookup Component. when user 
  click on any lookup, it takes two parameter (clickIndex lookupArgs) and using this 
  parameter systems load lookup component.
  * @param {clickIndex} 
   */
  loadLookupComponent = (clickIndex, lookupArgs: any = {}) => {
    const componentItem = this.lookupComponents[clickIndex];
    const componentObject =
      componentItem.component === null
        ? DynamicLookupComponent
        : componentItem.component;
    const componentFactory = this.componentFactoryResolver.resolveComponentFactory(
      componentObject
    );

    const viewContainerRef = this.lookupHost.viewContainerRef;
    viewContainerRef.clear();

    const componentRef = viewContainerRef.createComponent(componentFactory);
    this.gDynamicComponents.push(viewContainerRef);

    // this.appState.setInputLookupData('actionUrl', componentItem.data.actionUrl);
    // this.SetCommonStoreObject('LookupParams', 'csLookupParamsObject', 'lookupUrl', componentItem.data.actionUrl);
    this.store.dispatch<any>(
      this.commonActions.setLookupParamData(
        'lookupResultSet',
        'lookupResultSet'
      )
    );
    this.store.dispatch<any>(
      this.commonActions.setLookupParamData(
        'lookupUrl',
        componentItem.data.lookupUrl
      )
    );
    this.store.dispatch<any>(
      this.commonActions.setLookupParamData(
        'targetControls',
        componentItem.data.targetControls
      )
    );
    this.store.dispatch<any>(
      this.commonActions.setLookupParamData(
        'targetFields',
        componentItem.data.targetFields
      )
    );
    this.store.dispatch<any>(
      this.commonActions.setLookupParamData('lookupArgs', lookupArgs)
    );
  };

  /************************* Lookups Methods ****************************/
  showAutolookup = (lookupId: string, e) => {
    this.store.getState().common.csAutoLookupParams.lookupArgs = {
      lookupUrl: lookupId
    };
    this.getlookupData(
      this.store.getState().common.csAutoLookupParams.lookupArgs,
      e
    );
  };

  getlookupData = (lookupUrlParam, event, additionalUrl?) => {
    this.count++;
    //  ;
    if (
      lookupUrlParam.lookupUrl !== this.lookupData &&
      event.value.length > 0
    ) {
      getlookupData(
        lookupUrlParam,
        event,
        this.store,
        this.commonActions,
        additionalUrl
      );
      this.lookupData = lookupUrlParam.lookupUrl;
    }
  };
  /****************************** Lookups Methods END ***************************/
}
