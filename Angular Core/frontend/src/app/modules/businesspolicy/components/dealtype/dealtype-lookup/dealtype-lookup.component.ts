import { Component, OnInit, ComponentFactoryResolver } from '@angular/core';
import { Dealtype } from '../dealtype';
import { LookupComponent } from 'app/modules/common/components/CoreScripts/lookup.component';
import { NgRedux } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';

@Component({
  selector: 'corr-dealtype-lookup',
  templateUrl: './dealtype-lookup.component.html',
  styleUrls: []
})
export class DealtypeLookupComponent extends LookupComponent<Dealtype>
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
    'Dealtype'
  );
}
}