import {
  Input,
  Component,
  Output,
  EventEmitter,
  OnDestroy,
  OnInit,
  Inject,
  ComponentFactoryResolver,
  ViewChild,
  ViewChildren,
  AfterViewInit
} from '@angular/core';
import { Observable } from 'rxjs';

import { NgRedux, select } from '@angular-redux/store';
import { formatMessage } from 'devextreme/localization';

import { AppLinks } from 'app/modules/common/enums-constants/app-links.const';
import { Router, ActivatedRoute } from '@angular/router';
import { CommonActions } from 'app/appstore/common/common.actions';
import { LookupHostDirective } from '../Host/lookup-host.directive';
import { ComponentItem } from '../Host/component-host-item';
import { AccordianItemComponent } from '../accordian-item/accordian-item.component';
import notify from 'devextreme/ui/notify';

/*
if (!/localhost/.test(document.location.host)) {
    enableProdMode();
}*/

@Component({
  template: ''
})
export class CoreComponent implements OnInit, OnDestroy {
  public gInputData: { [k: string]: any } = {};
  selectindex = '0';

  // ******* Observables *********************
  public gIsShowGrid$;
  public gIsShowLookup$;
  public gInputData$;
  public gInputLookupData$;
  public gOutputLookupData$;

  formatMessage = formatMessage;

  gGridPageSize = 15;
  gGridPageOptions = [5, 10, 15, 100];

  gDynamicComponents = [];

  gLookupDS: any = {};
  gLookupArgs: any = {};
  gModelObject: any;
  gIsNew: boolean;
  gObjName: string;
  gobjLookupName: string;
  lookupLevel = -1;
  lstHideShowLookup = {};
  @select(['menu', 'currentUrl']) currentUrl$;
  currentObjectUrl: string;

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
    public router: Router,
    public activatedRoute: ActivatedRoute,
    public commonActions: CommonActions
  ) {
    this.currentUrl$.subscribe(url => {
      this.currentObjectUrl = url;
    });
  }

  contructAction = action => {
    return (...args) => {
      this.store.dispatch(action.apply(null, args));
    };
  };

  /**
   *The ngOnInit function is one of an Angular component's life-cycle methods.
   *Life cycle methods (or hooks) in Angular components allow you to run a piece
   *of code at different stages of the life of a component.
   *The ngOnInit method is called shortly after the component is created.
   *This method cantains Core code of Grid-component like initialize default variables,
   *initialize reactive form dataset or fill grid etc.
   */
  ngOnInit() {}

  /** The ngOnDestroy function is one of an Angular component's life-cycle methods.
   *A lifecycle hook that is called when a directive, pipe, or service is destroyed.
   *Use for any custom cleanup that needs to occur when the instance is destroyed.
   *This method destroy DetailDataSet and lookuphost, and unsubcribe the NewRecord,
   * DetailDataSet,AutoLookupDataSet and LookupResultSet of detail-component
   */
  ngOnDestroy() {
    if (this.gIsShowLookup$) {
      this.gIsShowLookup$.unsubscribe();
    }
    if (this.gIsShowLookup$) {
      this.gInputData$.unsubscribe();
    }
    if (this.gIsShowLookup$) {
      this.gInputLookupData$.unsubscribe();
    }
    if (this.gIsShowLookup$) {
      this.gOutputLookupData$.unsubscribe();
    }

    this.gDynamicComponents.forEach(element => {
      element.clear();
    });
  }

  getFieldFromSysParam(fieldName) {
    // //commentRemoved(this.store.getState().sysParams);
    // //commentRemoved(this.store.getState().sysParams.sysParamsDetailData);
    // //commentRemoved(this.store.getState().sysParams.sysParamsDetailData[fieldName]);
    return this.store.getState().sysParams.sysParamsDetailData[fieldName];
  }

  corrNotify(msg, type?, duration?) {
    notify(msg, type, duration);
    this.store.dispatch<any>(this.commonActions.setValidationMsg(msg));
  }

  corrLocalize = key => {
    // //commentRemoved(key);
    // //commentRemoved(formatMessage(key, ''));

    return formatMessage(key, '');
  };
  /**this method use to perform for displaying Grid from GridComponent. when user 
  click on any menu of menubar.
   */
  showGrid = () => {
    const moduleUrl = this.store.getState().menu.currentModule;
    this.router.navigate(
      [AppLinks.BASE_APP_URL + moduleUrl + this.currentObjectUrl],
      { skipLocationChange: false }
    );
  };

  setClientStorage = (key, value) => {
    localStorage.setItem(key, value);
  };

  /**
   * Not in use
   */

  getClientStorage = key => {
    return localStorage.getItem(key);
  };

  /**
   * Not in use
   */

  setClientStorageObject = (key, value) => {
    localStorage.setItem(key, JSON.stringify(value));
  };

  /**
   * Not in use
   */

  getClientStorageObject = key => {
    return JSON.parse(localStorage.getItem(key));
  };

  /**
   * @param {pObjType, pcsObjStoreName, pKey, pValue}
   */

  SetCommonStoreObject = (pObjType, pcsObjStoreName, pKey, pValue) => {
    // const jsonData = this.store.getState().common[pcsObjStoreName]
    // jsonData[pKey] = pValue;

    // if (jsonData[pKey] !== undefined) {
    //  jsonData[pKey] = pValue;
    // } else{
    //  jsonData[pKey] = pValue;
    // }

    switch (pObjType.toLowerCase()) {
      case 'lookupparams':
        // this.store.dispatch(CommonActions.setLookupParamsObjectAction(jsonData));
        break;

      default:
        break;
    }
  };

  /**
   *
   */

  getFilterJson = (gridFilter): any => {
    const filterArray: any = [];
    if (Array.isArray(gridFilter[0][0])) {
      for (let n = 0; n < gridFilter[0].length; n++) {
        if (n % 2 === 0 && n + 1 < gridFilter[0].length) {
          filterArray.push({
            field: gridFilter[0][n][0],
            operator: gridFilter[0][n][1],
            value: gridFilter[0][n][2],
            logicalOperator: gridFilter[0][n + 1]
          });
        } else if (n % 2 === 0) {
          filterArray.push({
            field: gridFilter[0][n][0],
            operator: gridFilter[0][n][1],
            value: gridFilter[0][n][2],
            logicalOperator: 'and'
          });
        }
      }

      for (let n = 0; n < gridFilter[2].length; n++) {
        if (n % 2 === 0 && n + 1 < gridFilter[2].length) {
          filterArray.push({
            field: gridFilter[2][n][0],
            operator: gridFilter[2][n][1],
            value: gridFilter[2][n][2],
            logicalOperator: gridFilter[2][n + 1]
          }); // gridFilter[2][n + 1]}
        } else if (n % 2 === 0) {
          filterArray.push({
            field: gridFilter[2][n][0],
            operator: gridFilter[2][n][1],
            value: gridFilter[2][n][2],
            logicalOperator: null
          });
        }
      }
    } else {
      for (let k = 0; k < gridFilter.length; k++) {
        if (k % 2 === 0 && k + 1 < gridFilter.length) {
          filterArray.push({
            field: gridFilter[k][0],
            operator: gridFilter[k][1],
            value: gridFilter[k][2],
            logicalOperator: gridFilter[k + 1]
          });
        } else if (k % 2 === 0) {
          filterArray.push({
            field: gridFilter[k][0],
            operator: gridFilter[k][1],
            value: gridFilter[k][2],
            logicalOperator: null
          });
        }
      }
    }

    return filterArray;
  };

  accordianClick(item: AccordianItemComponent, arrow) {
    console.log('CORE COMPONENT ITEM CLICKED', item, arrow);
    // let {index,isExpand,isHidden,title,grid} = item;
    // let accordionItem = {
    //   "index" : index,
    //   "isExpand" : isExpand,
    //   "isHidden" : isHidden,
    //   "title" : title,
    //   "arrow" : arrow,
    //   "grid" : grid
    // }
    item.arrow = arrow;
    console.log('CORE COMPONENT ITEM CLICKED', item, arrow);

    item.isWorkDone = false;
    item.isClicked = true;

    this.store.dispatch(
      this.commonActions.emitAccordianItem('accordianItem', item)
    );
  }
  accordianCreateNew(item: AccordianItemComponent, arrow, childAccordian) {
    console.log('CORE COMPONENT ITEM CLICKED', item, arrow);

    item.arrow = arrow;
    item.index = '0';
    item.childAccordian = childAccordian;

    console.log('CORE COMPONENT ITEM CLICKED', item, arrow);

    item.isWorkDone = false;
    item.isClicked = true;

    this.store.dispatch(
      this.commonActions.emitAccordianItem('accordianItem', item)
    );
  }
  showLookupIncreamentAccordionLevel(component?) {
    this.store.dispatch(this.commonActions.incrementLevel()); //will increase accordion level

    let accordianStack = []; // for selected Index

    if (this.store.getState().common.inputData.accordionSelectedIndexStack) {
      accordianStack = this.store.getState().common.inputData
        .accordionSelectedIndexStack;
    }

    accordianStack.push(this.selectindex);
    this.store.dispatch(
      this.commonActions.setInputData(
        'accordionSelectedIndexStack',
        accordianStack
      )
    );
  }

  closePopupDecreamentAccordionLevel() {
    this.store.dispatch(this.commonActions.decrementLevel());

    let previousAccordionSelectedIndex = this.store.getState().common.inputData
      .accordionSelectedIndexStack;
    if (previousAccordionSelectedIndex) {
      let getSelectedIndex = previousAccordionSelectedIndex.pop();

      this.store.dispatch(
        this.commonActions.setInputData(
          'accordionSelectedIndexStack',
          previousAccordionSelectedIndex
        )
      );
      this.store.dispatch(
        this.commonActions.setInputData('lastSelectedIndex', getSelectedIndex)
      );
    }
  }
}
