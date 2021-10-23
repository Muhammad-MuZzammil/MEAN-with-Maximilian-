import { Component, OnInit, ComponentFactoryResolver } from '@angular/core';
import { LookupComponent } from 'app/modules/common/components/CoreScripts/lookup.component';

import { NgRedux } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { User } from '../user';

@Component({
  selector: 'corr-user-lookup',
  templateUrl: './user-lookup.component.html',
  styleUrls: []
})
export class UserLookupComponent extends LookupComponent<User>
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
      'User'
    );
  }
}
