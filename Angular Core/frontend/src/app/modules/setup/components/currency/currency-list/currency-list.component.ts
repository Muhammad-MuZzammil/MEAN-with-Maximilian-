import {
  Component,
  OnInit,
  ComponentFactoryResolver,
  ViewChild,
  OnDestroy
} from '@angular/core';
import { ListComponent } from 'app/modules/common/components/CoreScripts/list.component';
import { Currency } from '../currency';
import { NgRedux, select } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { ComponentItem } from 'app/modules/common/components/Host/component-host-item';
import { CurrencyLookupComponent } from '../currency-lookup/currency-lookup.component';
import notify from 'devextreme/ui/notify';
import { DxDataGridComponent, getElement } from 'devextreme-angular';
@Component({
  selector: 'corr-currency-list',
  templateUrl: './currency-list.component.html',
  styleUrls: []
})
export class CurrencyListComponent extends ListComponent<Currency>
  implements OnInit, OnDestroy {
  @select(['common', 'csListData']) listData$;
  @ViewChild(DxDataGridComponent) dataGrid: DxDataGridComponent;
  id: string;
  private currListSubscription: any;
  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public route: ActivatedRoute
  ) {
    super(store, commonActions, componentFactoryResolver, router, route);
    //
  }

  ngOnInit() {
    this.gListURL = '/currency';
    this.id = 'currencyList';
    this.store.dispatch<any>(
      this.commonActions.setInputData('listUrl', this.gListURL)
    );
    this.currListSubscription = this.listData$.subscribe(data => {
      if (data && data[0] && data[0].ccyName) {
        this.hideToolbarAddButton1(true);
      } else {
        this.hideToolbarAddButton1(false);
      }
    });

    this.listNewLookup = [
      new ComponentItem('currencyList', CurrencyLookupComponent, {
        lookupUrl: this.gListURL,
        targetControls: 'sysSeq, ccyCode, ccyName',
        targetFields: 'sysSeq, ccyCode, ccyName'
      })
    ];

    let path = window.location.pathname.split('/').pop();
    this.store.dispatch<any>(this.commonActions.setInputData('path', path));
  }

  ngAfterViewInit() {
    this.id = 'currencyList';
    // debugger;
    // super.ngAfterViewInit();
    this.store.dispatch<any>(this.commonActions.getList());
    this.ngAfterChildViewInit();
  }
  hideToolbarAddButton1(hidePlusButton) {
    if (this.id == 'currencyList') {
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
    this.id = '';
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
          icon: 'arrowleft',
          hint: this.corrLocalize('back'),
          onClick: this.showGrid
        }
      },
      {
        location: 'after',
        widget: 'dxButton',
        options: {
          // disabled: this.disableAddButton,
          id: 'btnAdd',
          icon: 'plus',
          hint: this.corrLocalize('new'),
          onClick: this.newRecord
        }
      }
    );
  }
  newRecord = () => {
    this.id = 'currencyList';
    this.store.dispatch<any>(this.commonActions.showLookup());
    this.loadListComponent(0);
  };

  dissociate = e => {
    this.id = 'currencyList';

    if (this.store.getState().common.inputData.isDeactivated) {
      return;
    }

    if (e.data.sysSeq === null || e.data.sysSeq === undefined) {
      return;
    }
    this.hideToolbarAddButton1(false);
    this.store.dispatch<any>(
      this.commonActions.dissociateRecord(this.gListURL, e.data.sysSeq)
    );
  };
  ngOnDestroy() {
    //debugger
    ////commentRemoved!');

    if (this.currListSubscription) this.currListSubscription.unsubscribe();
    // this.listData$.unsubscribe();
    // this.currListSubscription = null;
    //this.store.dispatch<any>(this.commonActions.loadedList(null));
    super.ngOnDestroy();
  }
}
