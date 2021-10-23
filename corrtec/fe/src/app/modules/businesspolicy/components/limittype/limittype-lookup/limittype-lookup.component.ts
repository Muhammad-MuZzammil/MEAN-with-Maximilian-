import { Component, OnInit, ComponentFactoryResolver } from '@angular/core';
import { LookupComponent } from 'app/modules/common/components/CoreScripts/lookup.component';
import { LimitType } from '../limittype';
import { NgRedux } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { CbLimitparentComponent } from 'app/modules/common/components/CoreScripts/cb-limitparent.component';
//import { LimittypelookupParentComponent } from 'app/modules/common/components/CoreScripts/limittypelookup-parent.component';

@Component({
  selector: 'corr-limittype-lookup',
  templateUrl: './limittype-lookup.component.html'
})
export class LimittypeLookupComponent extends LookupComponent<LimitType>
  implements OnInit {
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
      'Limit / Facility Type'
    );
  }
}
