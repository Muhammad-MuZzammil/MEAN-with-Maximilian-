import { Component, OnInit, ComponentFactoryResolver } from '@angular/core';
import { LookupComponent } from 'app/modules/common/components/CoreScripts/lookup.component';
import { NgRedux } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { Cblimit } from '../cblimit';
import { Cblimitinfo } from '../cblimitinfo';

@Component({
  selector: 'corr-cblimit-info-lookup',
  templateUrl: './cblimit-info-lookup.component.html',
  styleUrls: ['./cblimit-info-lookup.component.scss']
})
export class CblimitInfoLookupComponent extends LookupComponent<Cblimitinfo>
  implements OnInit {
  incomingSearchText: string = this.store.getState().common.csLookupObject
    .lookupArgs.searchedText;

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

  setTextForSearchPanel(incomingSearchText: string) {
    this.incomingSearchText = incomingSearchText;
  }
}
