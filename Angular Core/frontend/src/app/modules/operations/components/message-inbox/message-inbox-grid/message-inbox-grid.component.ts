import { Component, ViewChild, ComponentFactoryResolver } from '@angular/core';
import { DxDataGridComponent } from 'devextreme-angular';
import { NgRedux, select } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { GridComponent } from 'app/modules/common/components/CoreScripts/grid.component';
import { MessageInbox } from '../message-inbox';
import { MenuActions } from 'app/appstore/menu/menu.actions';
import { from } from 'rxjs';
import { MessageInboxLookupComponent } from '../message-inbox-lookup/message-inbox-lookup.component';
import { ComponentItem } from 'app/modules/common/components/Host/component-host-item';
import { LookupHostDirective } from 'app/modules/common/components/Host/lookup-host.directive';
import { DynamicLookupComponent } from 'app/modules/common/components/Lookups/dynamic-lookup.component';
import { RoutineActions } from 'app/appstore/setup/Routine/routine.actions';
import { AppLinks } from 'app/modules/common/enums-constants/app-links.const';
import { CustomDateFormatService } from '../../../../common/directives/custom-date-format.service';

@Component({
  selector: 'corr-message-inbox-grid',
  templateUrl: './message-inbox-grid.component.html',
  styleUrls: ['./message-inbox-grid.component.scss']
})
export class MessageInboxGridComponent extends GridComponent<MessageInbox> {
  @ViewChild(DxDataGridComponent) dataGrid: DxDataGridComponent;
  @select(['common', 'lookupCounter']) lookupCounter$;
  @select(['common', 'csAutoLookupData']) autoLookupDS$;
  @select(['common', 'csLookupObject', 'lookupResultSet']) lookupResultSet$;
  @select(['common', 'isShowLookup']) isLookup$;

  @ViewChild('dxDataList') dxDataList: DxDataGridComponent;
  @ViewChild(LookupHostDirective) lookupHost: LookupHostDirective;
  hideShowLookup = false;
  directiveValues: {};
  dealSysSeq;
  sysVal = [];
  // isSelectedAll = true;
  selectedIndex;
  lookupGridData;
  id = [];
  lookupData: any;
  lookupComponents: ComponentItem[];

  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    public componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public menuActions: MenuActions,
    public routineActions: RoutineActions,
    public route: ActivatedRoute,
    public customDateFormatService: CustomDateFormatService
  ) {
    super(store, commonActions, componentFactoryResolver, router, route);
  }

  ngAfterViewInit() {
    this.lookupComponents = [
      new ComponentItem('messagelookup', MessageInboxLookupComponent, {
        lookupUrl: '',
        targetControls: '',
        targetFields: ''
      })
    ];
  }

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
          text: this.corrLocalize('mkAsRead'),
          onClick: this.markAsRead.bind(this)
        }
      },
      {
        location: 'after',
        widget: 'dxButton',
        options: {
          width: 100,
          text: this.corrLocalize('mkUnRead'),
          onClick: this.markAsUnRead.bind(this)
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

  /**this method use to perform for displaying detail from GridComponent. when user 
  click on any row of grid , it takes only one parameter (events argument) and using this 
  parameter systems routes to detail component.
  * @param {any} e about the event that caused the function's execution.
   */
  loadRecord = e => {
    const elements = document.getElementsByClassName(
      'dx-row dx-data-row dx-row-lines dx-column-lines dx-selection'
    );
    // console.log(elements);
    // elements[0].style.backgroundColor = "white";

    // e.rowElement.getElementsByClassName(
    //     'dx-row dx-data-row dx-row-lines dx-column-lines dx-selection'
    //      )[0].style.display = 'none';
    // console.log (elements)
    // debugger;

    if (e.columnIndex === 0) {
      this.multipleSelection(e);
    }
    if (e.columnIndex === 5) {
      ////commentRemoved
      this.store.dispatch<any>(
        this.commonActions.setInputData('actionUrl', e.data.actionUrl)
      );
      this.store.dispatch<any>(
        this.menuActions.setCurrentMenuSysSeq(e.data.id)
      );

      this.store.dispatch<any>(
        this.menuActions.setCurrentFldrKey(e.data.fldrKey)
      );
      this.store.dispatch<any>(
        this.menuActions.setCurrentFldrCode(e.data.fldrCod)
      );
      this.store.dispatch<any>(
        this.commonActions.setInputData('CurrentRoute', '')
      );
      this.store.dispatch(this.menuActions.setMenuModule(e.data.routerPath));
      let msActionUrl = e.data.actionUrl.split('?');

      this.store.dispatch(this.menuActions.setMenuUrl(msActionUrl[0]));

      ////commentRemoved
      this.navigateDetail(e);

      this.router.navigate(
        [
          AppLinks.BASE_APP_URL +
            e.data.routerPath +
            e.data.actionUrl +
            '/' +
            this.dealSysSeq
        ],
        { skipLocationChange: false }
      );
    }

    // else{
    //   this.selectAll(e)
    // }
    // debugger
    if (e.columnIndex === 1) {
      this.sysVal = [];
      this.store.dispatch<any>(this.commonActions.loadedChildDetail(e.data));
      this.sysVal.push(e.data.sysSeq);
      this.read(this.sysVal);
      //commentRemoved(e.data.sysSeq, '>>>In cell click');
      //commentRemoved(e.row.isSelected, '>>>In cell click');
      this.ShowLookup('messagelookup');
      this.refreshDataGrid();
    } else {
      return;
    }
  };

  navigateDetail(e) {
    // debugger;
    // console.log(e.data.dealTypeSysSeq,'Deal Sys')

    switch (e.data.dealTypeSysSeq) {
      case 1:
        this.dealSysSeq = e.data.trxSysSeq;
        break;
      case 3:
        this.dealSysSeq = e.data.trxPbSysSeq;
        break;
      case 5:
        this.dealSysSeq = e.data.trxDistSeq;
        break;
      case 2:
        this.dealSysSeq = e.data.trxAmendSysSeq;
        break;
      case 4:
        this.dealSysSeq = e.data.trxPbAmendSysSeq;
        break;
      case 6:
        this.dealSysSeq = e.data.trxDistAmendSysSeq;
        break;
      case 13:
        this.dealSysSeq = e.data.trxSysSeq;
        break;
    }
    // console.log(this.dealSysSeq,'Deal Sys')
    // return this.dealSysSeq;
  }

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

  read = sysValArray => {
    //commentRemoved(this.sysVal, 'sysSeq');
    this.store.dispatch<any>(this.commonActions.readAsRecord(sysValArray));
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
    // notify('Verified successfully', 'success', 3000);
  };

  unRead = sysValArray => {
    this.store.dispatch<any>(this.commonActions.UnReadRecord(sysValArray));
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  };

  multipleSelection(event) {
    //commentRemoved(event.row, 'multiselection');
    // var lookupObj = {
    //   sysSeq: event.data.sysSeq

    // };
    // //commentRemoved(lookupObj,'lookupobj');

    if (event.value) {
      // this.isSelectedAll = true;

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

  markAsRead() {
    //commentRemoved(this.sysVal.length, 'length');
    if (this.sysVal.length > 0) {
      ////commentRemoved
      //commentRemoved(this.sysVal, 'idsss');
      setTimeout(() => {
        //commentRemoved(this.sysVal, 'idsss');
        this.read(this.sysVal);
        this.sysVal = [];
      }, 1);
      this.refreshDataGrid();
    }
  }
  markAsUnRead(sysValArray) {
    ////commentRemoved
    //commentRemoved(this.sysVal, 'sysSeq');
    if (this.sysVal.length > 0) {
      setTimeout(() => {
        //commentRemoved(this.sysVal, 'idsss');
        this.unRead(this.sysVal);
        this.sysVal = [];
      }, 1);
      this.refreshDataGrid();
    }
  }

  /**
   * For customizing DevExtreme DataGrid Toolbar
   * @param e  Information about the event that caused the function's execution.
   */
  onRowPrepared(e) {
    super.onRowPrepared(e);
    if (e.rowType == 'data' && e.data.read == 1) {
      e.rowElement.style.backgroundColor = 'yellow';
      e.rowElement.className = e.rowElement.className.replace('dx-row-alt', '');
    }
  }

  refreshDataGrid() {
    this.dataGrid.instance.refresh();
  }
}
