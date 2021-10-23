import {
  Component,
  OnInit,
  OnDestroy,
  ComponentFactoryResolver,
  ViewChild
} from '@angular/core';
import { GridComponent } from 'app/modules/common/components/CoreScripts/grid.component';
import { FailedEmailInbox } from '../failed-email-inbox';
import { NgRedux, select } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { HttpClient } from '@angular/common/http';
import { TableEnums } from 'app/modules/common/enums-constants/table-enum.enum';
import { DxDataGridComponent } from 'devextreme-angular';
import { ComponentItem } from 'app/modules/common/components/Host/component-host-item';
import { LookupHostDirective } from 'app/modules/common/components/Host/lookup-host.directive';
import { FailedEmailInboxLookupComponent } from '../failed-email-inbox-lookup/failed-email-inbox-lookup.component';
import { DynamicLookupComponent } from 'app/modules/common/components/Lookups/dynamic-lookup.component';
import { CustomDateFormatService } from '../../../../common/directives/custom-date-format.service';
@Component({
  selector: 'corr-failed-email-inbox-grid',
  templateUrl: './failed-email-inbox-grid.component.html',
  styleUrls: ['./failed-email-inbox-grid.component.scss']
})
export class FailedEmailInboxGridComponent extends GridComponent<
  FailedEmailInbox
> {
  @ViewChild(DxDataGridComponent) dataGrid: DxDataGridComponent;
  @select(['common', 'isShowGrid']) isShowGrid$;
  @select(['common', 'lookupCounter']) lookupCounter$;
  @select(['common', 'csAutoLookupData']) autoLookupDS$;
  @select(['common', 'csLookupObject', 'lookupResultSet']) lookupResultSet$;
  @select(['common', 'isShowLookup']) isLookup$;

  @ViewChild('dxDataList') dxDataList: DxDataGridComponent;
  @ViewChild(LookupHostDirective) lookupHost: LookupHostDirective;
  hideShowLookup = false;
  lookupGridData;
  sysVal = [];
  lookupData: any;
  lookupComponents: ComponentItem[];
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


 * @param {store}
*@param {commonActions} 
 * @param {activatedRoute} 
 * @param {router} 
 * @param {route} 
 */

  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    public componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public route: ActivatedRoute,
    public customDateFormatService: CustomDateFormatService
  ) {
    super(store, commonActions, componentFactoryResolver, router, route);
  }

  ngAfterViewInit() {
    this.lookupComponents = [
      new ComponentItem(
        'failedEmailInboxlookup',
        FailedEmailInboxLookupComponent,
        {
          lookupUrl: '',
          targetControls: '',
          targetFields: ''
        }
      )
    ];
  }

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
          icon: 'plus',
          hint: this.corrLocalize('new'),
          visible: this.isDisplayAdd,
          onClick: this.create
        }
      },
      {
        location: 'after',
        widget: 'dxButton',
        options: {
          width: 100,
          text: this.corrLocalize('delete'),
          onClick: this.failedEmail.bind(this)
        }
      },
      {
        location: 'after',
        widget: 'dxButton',
        options: {
          icon: 'refresh',
          hint: this.corrLocalize('refresh'),
          onClick: this.refreshDataGrid.bind(this)
        }
      }
    );
  }

  loadRecord = e => {
    //commentRemoved(e);
    // debugger;

    if (e.columnIndex === 0) {
      this.multipleSelection(e);
    }

    if (e.columnIndex === 1) {
      this.sysVal = [];
      this.store.dispatch<any>(this.commonActions.loadedChildDetail(e.data));
      this.sysVal.push(e.data.sysSeq);
      // this.read(this.sysVal);
      //commentRemoved(e.data.sysSeq, '>>>In cell click');
      //commentRemoved(e.row.isSelected, '>>>In cell click');
      this.ShowLookup('failedEmailInboxlookup');
    } else {
      return;
    }
  };

  multipleSelection(event) {
    //commentRemoved(event.row, 'multiselection');
    if (event.value) {
      this.sysVal.push(event.data.sysSeq);
      //commentRemoved(this.sysVal, 'arrayyy');
    }
    if (event.value === false) {
      // this.isSelectedAll = true;

      //commentRemoved(event.data);
      let index = this.sysVal.findIndex(i => i.sysSeq === event.data.sysSeq);
      this.sysVal.splice(index, 1);
      //commentRemoved(this.sysVal, 'arrayyy');
    }
  }

  deleteEmail = sysValArray => {
    //commentRemoved(this.sysVal, 'sysSeq');
    this.store.dispatch<any>(this.commonActions.failedEmailRecord(sysValArray));
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
    this.sysVal = [];
    // notify('Verified successfully', 'success', 3000);
  };

  ShowLookup = (lookupId: string, lookupArgs: any = {}) => {
    //commentRemoved(this.hideShowLookup, 'SHOW LOOKUP');
    this.hideShowLookup = true;
    //commentRemoved(this.hideShowLookup, 'SHOW LOOKUP');
    this.store.dispatch<any>(
      this.commonActions.forLookupLevel(
        this.store.getState().common.lookupLevel + 1
      )
    );
    ////commentRemoved
    this.lstHideShowLookup[this.lookupLevel] = true;
    let stack = this.store.getState().common.inputData.lookupStack;
    if (stack) {
      stack.push(
        this.lookupLevel + ',LF,' + window.location.pathname.split('/').pop()
      );
    } else {
      stack = [];
      stack.push(
        this.lookupLevel + ',LF,' + window.location.pathname.split('/').pop()
      );
    }

    //commentRemoved(stack, this.lookupLevel, 'LOOKUPS');

    this.store.dispatch<any>(
      this.commonActions.setInputData('lookupStack', stack)
    );

    setTimeout(() => {
      // debugger
      this.lookupData = '';
      this.store.dispatch<any>(this.commonActions.showLookup());
      const lookupIndex = this.lookupComponents.findIndex(element => {
        return element.componentId === lookupId;
      });

      this.loadLookupComponent(lookupIndex, lookupArgs);
    }, 0);
  };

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
  /**This method use to refresh the Currency grid data
   */

  refreshDataGrid() {
    this.dataGrid.instance.refresh();
  }

  failedEmail(sysValArray) {
    ////commentRemoved
    //commentRemoved(this.sysVal, 'sysSeq');
    if (this.sysVal.length > 0) {
      setTimeout(() => {
        //commentRemoved(this.sysVal, 'idsss');
        this.deleteEmail(this.sysVal);
      }, 1);
      this.refreshDataGrid();
    }
  }
}
