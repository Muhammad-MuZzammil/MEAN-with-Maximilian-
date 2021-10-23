import { Component, OnInit, OnChanges, ComponentFactoryResolver } from '@angular/core';
import { CoreContainerComponent } from 'app/modules/common/components/CoreScripts/core-container.component';
import { NgRedux } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { LimitParameters } from '../limit-parameters';

@Component({
  selector: 'corr-limit-parameters-detail-container',
  templateUrl: './limit-parameters-detail-container.component.html',
})
export class LimitParametersDetailContainerComponent extends CoreContainerComponent<LimitParameters>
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
    this.setInputData('sysSeq', 1);
    this.setInputData('actionUrl', '/limitparams');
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