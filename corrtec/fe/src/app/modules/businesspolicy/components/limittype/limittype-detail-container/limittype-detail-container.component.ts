import {
  Component,
  OnInit,
  OnChanges,
  ComponentFactoryResolver
} from '@angular/core';
import { CoreContainerComponent } from 'app/modules/common/components/CoreScripts/core-container.component';
import { LimitType } from '../limittype';

import { NgRedux } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';

@Component({
  selector: 'corr-limittype-detail-container',
  templateUrl: './limittype-detail-container.component.html'
})
export class LimittypeDetailContainerComponent
  extends CoreContainerComponent<LimitType>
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
        label: 'detail',
        actionUrl: this.store.getState().menu.currentUrl
      },
      { id: 'divLog', label: 'log', actionUrl: 'log' }
    ];
  }
}
