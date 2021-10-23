import { Component, OnInit, ComponentFactoryResolver } from '@angular/core';
import { LookupComponent } from 'app/modules/common/components/CoreScripts/lookup.component';
import { Actortype } from '../actortype';
import { NgRedux } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';

@Component({
  selector: 'corr-actortype-lookup',
  templateUrl: './actortype-lookup.component.html',
  styleUrls: []
})
export class ActortypeLookupComponent extends LookupComponent<Actortype>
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
    'Actortype'
  );
}
}