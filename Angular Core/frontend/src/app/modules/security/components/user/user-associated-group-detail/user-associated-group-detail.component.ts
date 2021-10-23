import { Component, OnInit, ComponentFactoryResolver } from '@angular/core';
import { extend } from 'webdriver-js-extender';
import { CoreContainerComponent } from 'app/modules/common/components/CoreScripts/core-container.component';
import { UserGroup } from '../../user-group/user-group';
import { NgRedux } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';

@Component({
  selector: 'corr-user-associated-group-detail',
  templateUrl: './user-associated-group-detail.component.html',
  styleUrls: []
})
export class UserAssociatedGroupDetailComponent extends CoreContainerComponent<UserGroup> implements OnInit {

  constructor(public store: NgRedux<any>,
    public commonActions: CommonActions,
    componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public route: ActivatedRoute)  {

      super(store,  commonActions, componentFactoryResolver, router, route);

   }

  ngOnInit() {
  }




}
