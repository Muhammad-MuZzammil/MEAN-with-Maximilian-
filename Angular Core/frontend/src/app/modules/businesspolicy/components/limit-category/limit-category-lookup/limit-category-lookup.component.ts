import { Component, OnInit, ComponentFactoryResolver } from '@angular/core';
import { LimitCategory } from '../limit-category';
import { LookupComponent } from 'app/modules/common/components/CoreScripts/lookup.component';
import { NgRedux } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';

@Component({
  selector: 'corr-limit-category-lookup',
  templateUrl: './limit-category-lookup.component.html'
})
export class LimitCategoryLookupComponent extends LookupComponent<
  LimitCategory
> {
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
      'LimitCategory'
    );
  }
}
