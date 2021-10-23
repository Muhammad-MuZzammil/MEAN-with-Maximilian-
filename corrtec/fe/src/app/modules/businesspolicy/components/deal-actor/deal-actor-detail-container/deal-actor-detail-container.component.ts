import { Component, OnInit, OnChanges, ComponentFactoryResolver } from '@angular/core';
import { DealActor } from '../deal-actor';
import { CoreContainerComponent } from 'app/modules/common/components/CoreScripts/core-container.component';
import { NgRedux } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';

@Component({
  selector: 'corr-deal-actor-detail-container',
  templateUrl: './deal-actor-detail-container.component.html',
  styleUrls: []
})
export class DealActorDetailContainerComponent extends CoreContainerComponent<DealActor>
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
    }
  ];
}
}
