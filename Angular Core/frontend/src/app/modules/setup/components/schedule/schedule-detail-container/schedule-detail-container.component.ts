import {
  Component,
  OnInit,
  OnChanges,
  ComponentFactoryResolver
} from '@angular/core';
import { Schedule } from '../schedule';
import { CoreContainerComponent } from 'app/modules/common/components/CoreScripts/core-container.component';
import { NgRedux } from '@angular-redux/store/lib/src/components/ng-redux';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';

@Component({
  selector: 'corr-schedule-detail-container',
  templateUrl: './schedule-detail-container.component.html'
})
export class ScheduleDetailContainerComponent
  extends CoreContainerComponent<Schedule>
  implements OnInit, OnChanges {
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
    this.route.params.subscribe(params => {
      this.setInputData('sysSeq', this.getParamId(params['id']));
    });

    this.detailContainerDS = [
      {
        id: 'divDetail',
        label: '1. ' + this.corrLocalize('tabDetail'),
        actionUrl: this.store.getState().menu.currentUrl
      },
      {
        id: 'divLog',
        label: '2. ' + this.corrLocalize('tabLog'),
        actionUrl: 'log'
      }
    ];
  }
}
