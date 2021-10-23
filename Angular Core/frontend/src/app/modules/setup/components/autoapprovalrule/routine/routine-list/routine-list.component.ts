import {
  Component,
  OnInit,
  ComponentFactoryResolver,
  ViewChild
} from '@angular/core';

import { NgRedux, select } from '@angular-redux/store';

import { Router, ActivatedRoute } from '@angular/router';

import { DxDataGridComponent } from 'devextreme-angular';

import { ComponentItem } from 'app/modules/common/components/Host/component-host-item';

import { Autoapproval } from '../../autoapproval';
import { RoutineLookupComponent } from '../routine-lookup/routine-lookup.component';
import { CommonActions } from '../../../../../../appstore/common/common.actions';
import { ListComponent } from '../../../../../common/components/CoreScripts/list.component';

@Component({
  selector: 'corr-routine-list',
  templateUrl: './routine-list.component.html',
  styleUrls: []
})
export class RoutineListComponent extends ListComponent<Autoapproval>
  implements OnInit {
  @select(['common', 'csListData']) listData1$;
  @select(['routine', 'controllingRoutineList']) routineList$;

  private listSubscribtion: any;
  routineId: string;

  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public route: ActivatedRoute
  ) {
    super(store, commonActions, componentFactoryResolver, router, route);
  }

  ngOnInit() {
    this.gListURL = '/routine';
    this.routineId = 'routineList';

    this.store.dispatch<any>(
      this.commonActions.setInputData('listUrl', this.gListURL)
    );
    this.listNewLookup = [
      new ComponentItem('routineList', RoutineLookupComponent, {
        lookupUrl: this.gListURL,
        targetControls: 'sysSeq, wfLimitCheckRoutineModel.lcRoutineDescr',
        targetFields: 'sysSeq, wfLimitCheckRoutineModel.lcRoutineDescr'
      })
    ];
    this.routineList$.subscribe(data => {
      ////commentRemoved(data));
      this.gListDS = data;
    });
  }

  ngAfterViewInit() {
    this.store.dispatch<any>(this.commonActions.getList());
    this.listSubscribtion = this.listData1$.subscribe(data => {
      if (data.length != undefined && data != null && data.length >= 1) {
        // this.hideToolbarAddButton(true);
      }
    });
  }
  hideToolbarAddButton(hidePlusButton) {
    // debugger
    if (this.routineId == 'routineList') {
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
    }
    this.routineId = '';
  }
  newRecord = () => {
    this.routineId = 'routineList';
    this.store.dispatch<any>(this.commonActions.showLookup());
    this.loadListComponent(0);
  };

  disassociateItem = e => {
    //commentRemoved(e);
    this.routineId = 'routineList';
    this.hideToolbarAddButton(false);
    if (
      e.data.wfLimitCheckRoutineModel.sysSeq === null ||
      e.data.wfLimitCheckRoutineModel.sysSeq === undefined
    ) {
      return;
    }
    this.store.dispatch<any>(
      this.commonActions.specificDisassociateRecord(
        this.gListURL,
        e.data.wfLimitCheckRoutineModel.sysSeq
      )
    );
  };
  ngOnDestroy() {
    ////commentRemoved!');
    this.listSubscribtion.unsubscribe();
    this.listData1$.unsubscribe();
    this.listSubscribtion = null;
    //this.store.dispatch<any>(this.commonActions.loadedList(null));
    super.ngOnDestroy();
  }
}
