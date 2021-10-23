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
import { DxDataGridComponent, DxButtonComponent } from 'devextreme-angular';
import { TaskConstant } from '../../enums-constants/task-const.const';
import { FormGroup } from '@angular/forms';

@Component({
  template: ''
})
export class ListComponent<T> extends CoreComponent
  implements OnInit, AfterViewInit, OnDestroy {
  @select(['common', 'csListData']) listDS$;
  @select(['common', 'csLookupObject', 'listResultSet']) listLookupResultSet$;

  @select(['common', 'csAutoLookupData']) autoLookupDS$;
  @select(['common', 'csLookupObject', 'lookupResultSet']) lookupResultSet$;

  @ViewChild('dxDataList') dxDataList: DxDataGridComponent;
  @ViewChild(LookupHostDirective) lookupHost: LookupHostDirective;
  @select(['common', 'isShowLookup']) isLookup$;

  hideShowLookup = false;
  associateCount: number;
  gActionbuttonVisible = false;
  obsListDS: any;
  obsListLookupResultSet: any;
  obsAutoLookupDS: any;
  obsLookupResultSet: any;
  multiTabsLookupHandler: any;
  listNewLookup: ComponentItem[];
  lookupComponents: ComponentItem[];

  autoLookupDS: any;
  gListDS: any = new Object() as T;
  gListURL: string;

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

    this.isLookup$.subscribe(data => {
      if (data === false) {
        this.hideShowLookup = false;
      }
    });

    this.obsListDS = this.listDS$.subscribe(data => {
      // //commentRemoved(data);
      this.gListDS = data;
      console.log(
        'ISDEACTIVATED',
        this.store.getState().common.inputData.isDeactivated
      );
      if (this.store.getState().common.inputData.isDeactivated) {
        console.log('INSIDE DEACTIVATED');
        // debugger;
        // console.log(this.dxButton);
        this.hideToolbarAddButton(true);

        // this.hideToolbarDeleteButton(true);
      }
    });

    this.obsAutoLookupDS = this.autoLookupDS$.subscribe(data => {
      this.autoLookupDS = data; // this.UpdateDataSet(this.gDetailDS, data);
    });

    this.obsLookupResultSet = this.lookupResultSet$.subscribe(data => {
      this.gListDS = this.UpdateDataSet(this.gListDS, data);
    });

    this.obsListLookupResultSet = this.listLookupResultSet$.subscribe(data => {
      // debugger;
      if (
        this.gListURL === null ||
        this.gListURL === undefined ||
        this.gListURL[0] === undefined
      ) {
        return;
      }

      if (data === null || data === undefined || data.sysSeq === undefined) {
        return;
      }

      if (this.gListDS.includes(data.sysSeq)) {
        return;
      }
      // //commentRemoved("in Parent ResultSet")
      if (this.associateCount === 0) {
        this.associateCount = 1;
        this.associate(data.sysSeq);
      }

      // this.gListDS = this.UpdateDataSet(this.gListDS, data);
    });
  }

  /**
   *The ngOnInit function is one of an Angular component's life-cycle methods.
   *Life cycle methods (or hooks) in Angular components allow you to run a piece
   *of code at different stages of the life of a component.
   *The ngOnInit method is called shortly after the component is created.
   *This method cantains Core code of Grid-component like initialize default variables,
   *initialize reactive form dataset or fill grid etc.
   */

  ngOnInit() {
    //  this.associateCount = 1;
  }

  ngAfterChildViewInit() {
    if (
      this.dxDataList &&
      this.dxDataList.instance &&
      this.store.getState().common.inputData.isDeactivated
    ) {
      this.dxDataList.instance.columnOption(0, 'visible', false);
      console.log(
        this.store.getState().common.inputData.isDeactivated,
        'DEACTIVATED'
      );
    }
    this.store.dispatch<any>(this.commonActions.getList());
  }

  /**The ngAfterViewInit function is one of an Angular component's life-cycle methods
   *A lifecycle hook that is called after Angular has fully initialized a component's view.
   *this method to handle any additional initialization tasks.
   */

  ngAfterViewInit() {
    this.store.dispatch<any>(this.commonActions.getList());
  }

  /** The ngOnDestroy function is one of an Angular component's life-cycle methods.
   *A lifecycle hook that is called when a directive, pipe, or service is destroyed.
   *Use for any custom cleanup that needs to occur when the instance is destroyed.
   *This method destroy DetailDataSet and lookuphost, and unsubcribe the NewRecord,
   * DetailDataSet,AutoLookupDataSet and LookupResultSet of detail-component
   */

  ngOnDestroy() {
    this.gListDS = null;
    // alert('TEST DESTROY');
    this.obsListDS.next();
    this.obsAutoLookupDS.next();
    //this.obsLookupResultSet.next();
    this.obsListLookupResultSet.next();
    this.obsListDS.unsubscribe();
    this.obsAutoLookupDS.unsubscribe();
    this.obsLookupResultSet.unsubscribe();
    this.obsListLookupResultSet.unsubscribe();
  }

  hideToolbarAddButton(hidePlusButton) {
    var toolBarButtonofGrid = document.getElementsByClassName(
      'dx-button dx-button-normal dx-button-mode-contained dx-widget dx-button-has-icon'
    );
    // this.dataGrid.editing.allowAdding=this.disableAddButton;
    for (let i = 0; i < toolBarButtonofGrid.length; i++) {
      // toolBarButtonofGrid[i].attributes['title']
      if (
        toolBarButtonofGrid[i].attributes['title'] != undefined &&
        toolBarButtonofGrid[i].attributes['title'].value == 'Create New' &&
        hidePlusButton
      ) {
        toolBarButtonofGrid[i].className =
          'dx-button dx-button-normal dx-button-mode-contained dx-widget dx-state-disabled dx-button-has-icon';
      } else if (
        toolBarButtonofGrid[i].attributes['title'] != undefined &&
        toolBarButtonofGrid[i].attributes['title'].value == 'Create New' &&
        !hidePlusButton
      ) {
        toolBarButtonofGrid[i].className =
          'dx-button dx-button-normal dx-button-mode-contained dx-widget dx-button-has-icon';
      } else {
        toolBarButtonofGrid[i].className =
          'dx-button dx-button-normal dx-button-mode-contained dx-widget dx-button-has-icon';
      }
    }
    toolBarButtonofGrid = null;
  }

  hideToolbarDeleteButton(hidePlusButton) {
    var toolBarButtonofGrid = document.querySelectorAll('dx-button');

    // this.dataGrid.editing.allowAdding=this.disableAddButton;
    for (let i = 0; i < toolBarButtonofGrid.length; i++) {
      // toolBarButtonofGrid[i].attributes['title']
      // debugger;
      // let v = toolBarButtonofGrid[i].attributes['title'];
      // if (
      //   toolBarButtonofGrid[i].attributes['title']
      // ) {

      // } else if (hidePlusButton) {
      //   debugger;
      toolBarButtonofGrid[i].setAttribute(
        'class',
        'dx-button dx-button-normal dx-button-mode-contained dx-widget disabled dx-button-has-icon'
      );
      console.log(toolBarButtonofGrid[i].attributes['class']);
      //  toolBarButtonofGrid[i].attributes['class'])

      // toolBarButtonofGrid[i].setAttribute('hidden','true');
      // console.log(toolBarButtonofGrid[i].getAttribute('disabled'));
      // v = toolBarButtonofGrid[i].attributes;
      // }
    }
    toolBarButtonofGrid = null;
  }

  /************************* List Methods *****************************/

  /**This method check the privilege when user login the system
   * @param {number} tsk  information about the task that caused the function's execution.
   */

  checkPrv = (tsk: number) => {
    let stt = this.store.getState().login.sysTableTask;
    const tbl = this.store.getState().common.inputData.tableId;
    let prvFlag = false;
    let stsFlag = false;
    stt = stt.filter(node => {
      return node.tblId === tbl && node.tskId === tsk;
    });

    if (stt.length > 0) {
      stsFlag = stt[0].appStatus.split(',').includes('10');
      prvFlag = true;
    }

    return prvFlag && stsFlag;
  };

  toggleActions = () => {
    // //commentRemoved(e);
    // this.gActionbuttonTarget = e.srcElement;
    this.gActionbuttonVisible = true;
  };

  /** this function fiter action based on user privelege and current record status.
   *
   * @param status current record status like Entered, Modify, Verified etc.
   */

  getSelectActions = (status): any => {
    let stsFlag = false;

    const actionList = [
      // { prvValue : 0, action: '' },
      { prvValue: -9999, action: this.corrLocalize(TaskConstant.BACK) },
      { prvValue: 10, action: this.corrLocalize(TaskConstant.CREATENEW) },
      { prvValue: 30, action: this.corrLocalize(TaskConstant.VERIFY) },
      { prvValue: 20, action: this.corrLocalize(TaskConstant.UPDATE) },
      { prvValue: -1, action: this.corrLocalize(TaskConstant.SAVE) },
      { prvValue: -1, action: this.corrLocalize(TaskConstant.CANCEL) },
      { prvValue: 40, action: this.corrLocalize(TaskConstant.DELETE) },
      { prvValue: 70, action: this.corrLocalize(TaskConstant.ACTIVATE) },
      { prvValue: 80, action: this.corrLocalize(TaskConstant.DEACTIVATE) }
    ];

    const stt = this.store.getState().login.sysTableTask;
    const tbl = this.store.getState().common.inputData.tableId;

    const actionList2 = actionList.reduce((arr, cv) => {
      const stt2 = stt.filter(node => {
        return (
          (node.tblId === tbl && node.tskId === cv.prvValue) ||
          cv.prvValue === 0 ||
          cv.prvValue === -9999
        );
      });

      if (stt2.length > 0) {
        stsFlag = stt2[0].appStatus.split(',').includes(status);
        arr.push(
          actionList.filter(actionNode => {
            return actionNode.prvValue === cv.prvValue; // && stsFlag;
          })[0]
        );
      }

      return arr;
    }, []);

    return actionList2;
  };

  /**A newRecord function that is executed When insert new record.
   * this function provide us to Create the new record and initialized the Dataset
   * and notify response After record is successfully Create.
   */

  newRecord = () => {
    this.store.dispatch<any>(this.commonActions.showLookup());

    this.loadListComponent(0);
  };

  /**An associate function that is executed When a record with interlink with any other record.
   * this function provide us to linked the two record each other and initialized the Dataset
   * and notify response After record is successfully associate.
   * @param {number} sysSeq
   */

  associate = (sysSeq: number) => {
    //debugger;
    this.store.dispatch<any>(
      this.commonActions.associateRecord(this.gListURL, sysSeq)
    );
    //commentRemoved(this.gListURL, 'urlss');
  };

  /**Not in use
   * @param {e}
   */

  dissociate = e => {
    // ////commentRemoved// for testing purpose only
    // const currentRecord = this.dxDataList.instance.getSelectedRowsData();
    // //commentRemoved(currentRecord); // for testing purpose only
    // if (
    //   currentRecord === null ||
    //   currentRecord === undefined ||
    //   currentRecord[0] === undefined
    // ) {
    //   return;
    // }

    // this.store.dispatch<any>(
    //   this.commonActions.dissociateRecord(
    //     this.gListURL,
    //     currentRecord[0].sysSeq
    //   )
    // );

    if (this.store.getState().common.inputData.isDeactivated) {
      return;
    }

    if (e.data.sysSeq === null || e.data.sysSeq === undefined) {
      return;
    }
    this.store.dispatch<any>(
      this.commonActions.dissociateRecord(this.gListURL, e.data.sysSeq)
    );
  };

  /**An dissociateAll function that is executed When a record with interlink with any other record.
   * this function provide us to dissociate the two record each other and delete the Dataset
   * and notify response After record is successfully delete.
   */

  dissociateAll = () => {
    this.gListDS.forEach(element => {
      this.store.dispatch<any>(
        this.commonActions.dissociateRecord(this.gListURL, element.sysSeq)
      );
    });
  };

  /**this method use to perform for displaying list from List Component. when user 
  click on any row of grid , it takes two parameter (clickIndex lookupArgs) and using this 
  parameter systems load lookup component.
  * @param {clickIndex, lookupArgs}  information about the event that caused the function's execution.
   */

  loadListComponent = (clickIndex, lookupArgs: any = {}) => {
    // debugger;
    this.associateCount = 0;
    const componentItem = this.listNewLookup[clickIndex];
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
      this.commonActions.setLookupParamData('lookupResultSet', 'listResultSet')
    );
    this.store.dispatch<any>(
      this.commonActions.setInputData(
        'listUrl',
        this.store.getState().common.inputData.listUrl
      )
    );
    this.store.dispatch<any>(
      this.commonActions.setLookupParamData(
        'additionalUrl',
        componentItem.data.additionalUrl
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
  /**********************viewContainerReft Methods END ***************************/

  /**********************viewContainerRefkups Methods ****************************/

  /**
   * For customizing DevExtreme DataGrid Toolbar
   * @param e  Information about the event that caused the function's execution.
   */

  onToolbarPreparing(e) {
    e.toolbarOptions.items.unshift(
      {
        location: 'after',
        template: ' '
      },
      {
        location: 'after',
        widget: 'dxButton',
        options: {
          icon: 'arrowleft',
          hint: this.corrLocalize('back'),
          onClick: this.showGrid
        }
      },
      {
        location: 'after',
        widget: 'dxButton',
        options: {
          icon: 'plus',
          hint: this.corrLocalize('new'),
          onClick: this.newRecord
        }
      }
    );
  }

  /**this method use to perform for displaying loopkup from Lookup Component. when user 
  click on any lookup, it takes two parameter (lookupId lookupArgs) and using this 
  parameter systems load lookup component.
  * @param {lookupId, lookupArgs}  information about the event that caused the function's execution.
  * @return the lookup component 
   */

  ShowLookup = (lookupId: string, lookupArgs: any = {}) => {
    this.associateCount = 0;
    this.store.dispatch<any>(this.commonActions.showLookup());
    // this.gobjLookupName = objviewContainerRefName;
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

  /**this method use to perform to manipulate dataset by adding lookup arguments or lookup data. 
   * when user click on any lookup, it takes two parameter (lookupId lookupArgs) and using this 
  parameter systems load lookup component.
  * @param {dataSet,lookupData} 
  */

  UpdateDataSet = (dataSet, lookupData): any => {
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
  * @param {clickIndex, lookupArgs}  information about the event that caused the function's execution.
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
        'additionalUrl',
        componentItem.data.additionalUrl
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
  /****************************** Lookups Methods END ***************************/
}
