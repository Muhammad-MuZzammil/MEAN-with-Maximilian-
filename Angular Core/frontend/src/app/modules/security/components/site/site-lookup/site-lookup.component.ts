import { Component, ComponentFactoryResolver, OnInit } from '@angular/core';
import { LookupComponent } from 'app/modules/common/components/CoreScripts/lookup.component';

import { NgRedux } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { Site } from '../site';

@Component({
  selector: 'corr-site-lookup',
  templateUrl: './site-lookup.component.html',
  styleUrls: []
})
export class SiteLookupComponent extends LookupComponent<Site>
  implements OnInit {
  /** This contains only the siteName that we are setting from sending object(where lookup is being called), so we need this */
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
      'Site'
    );
  }

  /** Setting the value of incomingSearchText in site-lookup.component.html search-panel */
  setTextForSearchPanel(incomingSearchText: string) {
    this.incomingSearchText = incomingSearchText;
  }

  closePopup() {
    super.closePopup();
    this.store.dispatch<any>(
      this.commonActions.setInputData('isViewMoreChange', false)
    );
  }
}
