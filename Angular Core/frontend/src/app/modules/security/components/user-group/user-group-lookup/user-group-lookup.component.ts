
import { Component, OnInit, ComponentFactoryResolver } from '@angular/core';
import { LookupComponent } from 'app/modules/common/components/CoreScripts/lookup.component';

import { NgRedux } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { UserGroup } from '../user-group';

@Component({
  selector: 'corr-user-group-lookup',
  templateUrl: './user-group-lookup.component.html',
  styleUrls: []
})
export class UserGroupLookupComponent extends LookupComponent<UserGroup> implements OnInit {

  constructor(public store: NgRedux<any>, 
              public commonActions: CommonActions, 
              componentFactoryResolver: ComponentFactoryResolver,
              public router: Router,
              public route: ActivatedRoute) { 

                super(store, commonActions, componentFactoryResolver, router, route, 'Unassigned User Group');

              }

}

