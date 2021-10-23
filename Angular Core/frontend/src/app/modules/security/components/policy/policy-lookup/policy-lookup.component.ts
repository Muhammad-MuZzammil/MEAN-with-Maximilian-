import { Component, ComponentFactoryResolver } from '@angular/core';
import { LookupComponent } from 'app/modules/common/components/CoreScripts/lookup.component';

import { NgRedux } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { Policy } from '../policy';

@Component({
  selector: 'corr-policy-lookup',
  templateUrl: './policy-lookup.component.html',
  styleUrls: []
})
export class PolicyLookupComponent extends LookupComponent<Policy> {
  /** This contains only the policyName that we are setting from sender object(where lookup is being called), so we need this */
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
      'Policy'
    );
  }

  /** Setting the value of incomingSearchText in policy-lookup.component.html search-panel */
  setTextForSearchPanel(incomingSearchText: string) {
    this.incomingSearchText = incomingSearchText;
  }
}
