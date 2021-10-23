import {
  Component,
  OnInit,
  OnChanges,
  ComponentFactoryResolver
} from '@angular/core';
import { CoreContainerComponent } from 'app/modules/common/components/CoreScripts/core-container.component';

import { NgRedux } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { UserGroup } from '../user-group';

@Component({
  selector: 'corr-user-group-detail-container',
  templateUrl: './user-group-detail-container.component.html',
  styleUrls: []
})
export class UserGroupDetailContainerComponent
  extends CoreContainerComponent<UserGroup>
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
        id: 'divModuleAssignment',
        label: '2. ' + this.corrLocalize('tabModuleAssignment'),
        actionUrl: 'moduleassignment'
      },
      {
        id: 'divLog',
        label: '3. ' + this.corrLocalize('tabLog'),
        actionUrl: 'log'
      }
    ];

    //commentRemoved(this.detailContainerDS);
  }
}
