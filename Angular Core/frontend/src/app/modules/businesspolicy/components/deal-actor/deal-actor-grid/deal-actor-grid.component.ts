import {
  Component,
  OnInit,
  ViewChild,
  ComponentFactoryResolver
} from '@angular/core';
import { DealActor } from '../deal-actor';
import { GridComponent } from 'app/modules/common/components/CoreScripts/grid.component';
import { DxDataGridComponent } from 'devextreme-angular';
import { NgRedux } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';

@Component({
  selector: 'corr-deal-actor-grid',
  templateUrl: './deal-actor-grid.component.html',
  styleUrls: []
})
export class DealActorGridComponent extends GridComponent<DealActor> {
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
