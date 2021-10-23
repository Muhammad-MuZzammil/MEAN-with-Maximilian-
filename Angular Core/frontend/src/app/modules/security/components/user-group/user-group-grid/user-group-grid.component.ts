import {
  Component,
  OnInit,
  ComponentFactoryResolver,
  ViewChild
} from '@angular/core';
import { GridComponent } from 'app/modules/common/components/CoreScripts/grid.component';

import { NgRedux } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';

import { UserGroup } from '../user-group';
import { DxDataGridComponent } from 'devextreme-angular';

@Component({
  selector: 'corr-user-group-grid',
  templateUrl: './user-group-grid.component.html',
  styleUrls: []
})
export class UserGroupGridComponent extends GridComponent<UserGroup>
  implements OnInit {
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
          visible: this.isDisplayAdd,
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

  displayValue = id => {
    switch (id) {
      case '0':
        return 'Local Group';
      case '1':
        return 'Global Group';

      default:
        return 'null';
    }
  };

  refreshDataGrid() {
    this.dataGrid.instance.refresh();
    //////commentRemoved3', this.dataNatesh);
  }
}
