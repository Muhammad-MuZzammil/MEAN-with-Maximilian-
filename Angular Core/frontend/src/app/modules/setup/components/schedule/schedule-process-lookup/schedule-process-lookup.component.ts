import { Component, OnInit, ComponentFactoryResolver } from '@angular/core';
import { LookupComponent } from 'app/modules/common/components/CoreScripts/lookup.component';
import { NgRedux } from '@angular-redux/store/lib/src/components/ng-redux';
import { CommonActions } from '../../../../../appstore/common/common.actions';
import { Schedule } from '../schedule';
import { Router, ActivatedRoute } from '@angular/router';

@Component({
  selector: 'corr-schedule-process-lookup',
  templateUrl: './schedule-process-lookup.component.html'
})
export class ScheduleProcessLookupComponent extends LookupComponent<Schedule>
  implements OnInit {
  incomingSearchText: string = this.store.getState().common.csLookupObject
    .lookupArgs.searchedText;
  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public route: ActivatedRoute
  ) {
    super(
      store,
      commonActions,
      componentFactoryResolver,
      router,
      route,
      'Process'
    );
  }

  setTextForSearchPanel = (incomingSearchText: string) => {
    this.incomingSearchText = incomingSearchText;
    if (
      this.store.getState().common.csLookupObject.lookupArgs.searchedText !=
      undefined
    ) {
      this.incomingSearchText = this.store.getState().common.csLookupObject.lookupArgs.searchedText;
    }
  };
}
