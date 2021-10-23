import { Component, OnInit, ComponentFactoryResolver } from '@angular/core';
import { LookupComponent } from 'app/modules/common/components/CoreScripts/lookup.component';
import { NgRedux } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { IncidentalDealIndicator } from '../IncidentalDealIndicator';
@Component({
  selector: 'corr-incidental-deal-indicator',
  templateUrl: './incidental-deal-indicator.component.html',
  styleUrls: ['./incidental-deal-indicator.component.scss']
})
export class IncidentalDealIndicatorComponent
  extends LookupComponent<IncidentalDealIndicator>
  implements OnInit {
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
      'IncidentalDealIndicator'
    );
    ////commentRemoved
  }
}
