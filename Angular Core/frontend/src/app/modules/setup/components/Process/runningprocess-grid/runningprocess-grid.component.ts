import {
  Component,
  OnInit,
  ViewChild,
  ComponentFactoryResolver,
  OnDestroy
} from '@angular/core';
import { GridComponent } from 'app/modules/common/components/CoreScripts/grid.component';
import { Schedule } from '../../schedule/schedule';
import { DxDataGridComponent } from 'devextreme-angular';
import { NgRedux, select } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { HttpClient } from '@angular/common/http';

@Component({
  selector: 'corr-runningprocess-grid',
  templateUrl: './runningprocess-grid.component.html'
})
export class RunningprocessGridComponent extends GridComponent<Schedule>
  implements OnDestroy {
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
  forceStop(data) {
    console.log(data);

    this.manualCancellation(data);
    this.errorSubscriber = this.$errorMsg.subscribe(msg => {
      if (msg == 'Stop successfully.') {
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
