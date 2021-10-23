import { Component, OnInit, ComponentFactoryResolver } from '@angular/core';
import { LookupComponent } from 'app/modules/common/components/CoreScripts/lookup.component';
import { NgRedux } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { CtrylimitInfo } from '../ctrylimit-info';

@Component({
  selector: 'corr-ctrylimit-info-lookup',
  templateUrl: './ctrylimit-info-lookup.component.html',
  styleUrls: ['./ctrylimit-info-lookup.component.scss']
})
export class CtrylimitInfoLookupComponent extends LookupComponent<CtrylimitInfo>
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

  // setTextForSearchPanel(incomingSearchText: string) {
  //   this.incomingSearchText = incomingSearchText;
  // }
}
