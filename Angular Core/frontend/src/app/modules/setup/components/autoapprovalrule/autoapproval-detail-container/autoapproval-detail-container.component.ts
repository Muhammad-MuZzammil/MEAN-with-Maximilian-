import {
  Component,
  OnInit,
  ComponentFactoryResolver,
  OnChanges
} from '@angular/core';

import { NgRedux } from '@angular-redux/store';

import { Router, ActivatedRoute } from '@angular/router';

import { Autoapproval } from '../autoapproval';
import { CommonActions } from '../../../../../appstore/common/common.actions';
import { CoreContainerComponent } from '../../../../common/components/CoreScripts/core-container.component';

@Component({
  selector: 'corr-autoapproval-detail-container',
  templateUrl: './autoapproval-detail-container.component.html',
  styleUrls: []
})
export class AutoapprovalDetailContainerComponent
  extends CoreContainerComponent<Autoapproval>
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
        id: 'divroutine',
        label: '2. ' + this.corrLocalize('tabroutine'),
        actionUrl: '/routine'
      },
      {
        id: 'divconditions',
        label: '3. ' + this.corrLocalize('tabconditions'),
        actionUrl: '/autoapprovalcondition'
      },
      {
        id: 'divLog',
        label: '4. ' + this.corrLocalize('tabLog'),
        actionUrl: 'log'
      }
    ];
  }
}
