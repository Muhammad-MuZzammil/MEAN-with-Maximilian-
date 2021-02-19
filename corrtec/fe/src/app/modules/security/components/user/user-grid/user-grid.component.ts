import { Component, ViewChild, OnInit, ComponentFactoryResolver } from '@angular/core';
import { GridComponent } from 'app/modules/common/components/CoreScripts/grid.component';

import { NgRedux } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';

import { User } from '../user';
import { HttpClient } from '@angular/common/http';
import { TableEnums } from 'app/modules/common/enums-constants/table-enum.enum';
import { DxDataGridComponent, DxTemplateModule } from 'devextreme-angular';

@Component({
  selector: 'corr-user-grid',
  templateUrl: './user-grid.component.html',
  styleUrls: []
})
export class UserGridComponent extends GridComponent<User> {

  @ViewChild(DxDataGridComponent) dataGrid: DxDataGridComponent;

  constructor(public store: NgRedux<any>,
    public commonActions: CommonActions,
    componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public route: ActivatedRoute) {

     super(store, commonActions, componentFactoryResolver, router, route);

}

onToolbarPreparing(e) {
  e.toolbarOptions.items.unshift({
      location: 'after',
      template: ' '
  }, {
          location: 'after',
          widget: 'dxButton',
          options: {
              icon: 'plus',
              hint: this.corrLocalize('new'),
              visible: this.isDisplayAdd,
              onClick: this.create
          }

    }, {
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
