import { Component, OnInit, OnChanges, ComponentFactoryResolver } from '@angular/core';
import { DcricrRule } from '../dcricr-rule';
import { CoreContainerComponent } from 'app/modules/common/components/CoreScripts/core-container.component';
import { NgRedux } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';

@Component({
  selector: 'corr-dcricr-rule-detail-container',
  templateUrl: './dcricr-rule-detail-container.component.html',
})
export class DcricrRuleDetailContainerComponent extends CoreContainerComponent<DcricrRule>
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
