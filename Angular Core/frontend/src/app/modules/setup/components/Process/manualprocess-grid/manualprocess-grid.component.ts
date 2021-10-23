import {
  Component,
  OnInit,
  ComponentFactoryResolver,
  ViewChild,
  OnDestroy
} from '@angular/core';
import { NgRedux, select } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { HttpClient } from '@angular/common/http';
import { GridComponent } from 'app/modules/common/components/CoreScripts/grid.component';
import { Process } from '../process';
import { DxDataGridComponent } from 'devextreme-angular';

@Component({
  selector: 'corr-manualprocess-grid',
  templateUrl: './manualprocess-grid.component.html'
})
export class ManualprocessGridComponent extends GridComponent<Process>
  implements OnDestroy {
  isActivateButton: boolean;
  private errorSubscriber: any;
  @ViewChild(DxDataGridComponent) dxDataGrid: DxDataGridComponent;
  @select(['common', 'errormsg']) $errorMsg: any;
  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public route: ActivatedRoute,
    private httpCLient: HttpClient
  ) {
    super(store, commonActions, componentFactoryResolver, router, route);
  }

  onToolbarPreparing(e) {
    e.toolbarOptions.items.unshift(
      {
        location: 'after',
        template: ' '
      },
      // {
      //   location: 'after',
      //   widget: 'dxButton',
      //   options: {
      //     icon: 'plus',
      //     hint: this.corrLocalize('new'),
      //     visible: this.isDisplayAdd,
      //     onClick: this.create
      //   }
      // },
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
    this.dxDataGrid.instance.refresh();
  }

  executeProcess(data) {
    this.isActivateButton = true;

    console.log(data);
    this.manulaExecution(data);
    this.errorSubscriber = this.$errorMsg.subscribe(msg => {
      if (msg == 'Execute successfully.') {
        this.isActivateButton = false;
        this.refreshDataGrid();
      }
      if (msg == 'This process is already in running state') {
        this.isActivateButton = false;
        this.refreshDataGrid();
      }
    });
  }

  stopProcess(data) {
    this.manualCancellation(data);

    this.errorSubscriber = this.$errorMsg.subscribe(msg => {
      if (msg == 'Stop successfully.') {
        this.refreshDataGrid();
      }
      if (msg == 'This process is not in running state') {
        this.refreshDataGrid();
      }
    });
  }
  ngOnDestroy() {
    if (this.errorSubscriber) {
      this.errorSubscriber.unsubscribe();
    }
    super.ngOnDestroy();
  }
}
