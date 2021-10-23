import {
  Component,
  OnInit,
  ComponentFactoryResolver,
  ViewChild
} from '@angular/core';

import { NgRedux } from '@angular-redux/store';

import { Router, ActivatedRoute } from '@angular/router';
import { HttpClient } from '@angular/common/http';

import { DxDataGridComponent } from 'devextreme-angular';

import { Autoapproval } from '../autoapproval';
import { CustomDateFormatService } from '../../../../common/directives/custom-date-format.service';
import { CommonActions } from '../../../../../appstore/common/common.actions';
import { GridComponent } from '../../../../common/components/CoreScripts/grid.component';

@Component({
  selector: 'corr-autoapproval-grid',
  templateUrl: './autoapproval-grid.component.html',
  styleUrls: []
})
export class AutoapprovalGridComponent extends GridComponent<Autoapproval>
  implements OnInit {
  @ViewChild(DxDataGridComponent) dataGrid: DxDataGridComponent;

  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public route: ActivatedRoute,
    private httpCLient: HttpClient,
    public customDateFormatService: CustomDateFormatService
  ) {
    super(store, commonActions, componentFactoryResolver, router, route);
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
          icon: 'refresh',
          hint: this.corrLocalize('refresh'),
          onClick: this.refreshDataGrid.bind(this)
        }
      }
    );
  }
  /**This method use to refresh the applicant grid data
   */

  refreshDataGrid() {
    this.dataGrid.instance.refresh();
  }
}
