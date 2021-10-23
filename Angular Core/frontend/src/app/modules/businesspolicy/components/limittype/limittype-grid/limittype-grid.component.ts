import {
  Component,
  OnInit,
  ComponentFactoryResolver,
  ViewChild
} from '@angular/core';

import { NgRedux } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';

import { LimitType } from '../limittype';
import { HttpClient } from '@angular/common/http';
import { TableEnums } from 'app/modules/common/enums-constants/table-enum.enum';
import { GridComponent } from 'app/modules/common/components/CoreScripts/grid.component';
import { DxDataGridComponent } from 'devextreme-angular';

@Component({
  selector: 'corr-limittype-grid',
  templateUrl: './limittype-grid.component.html',
  styleUrls: []
})
export class LimittypeGridComponent extends GridComponent<LimitType> {
  @ViewChild(DxDataGridComponent) dataGrid: DxDataGridComponent;

  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public route: ActivatedRoute
  ) {
    super(store, commonActions, componentFactoryResolver, router, route);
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
          onClick: this.create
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

  refreshDataGrid() {
    this.dataGrid.instance.refresh();
  }
}
