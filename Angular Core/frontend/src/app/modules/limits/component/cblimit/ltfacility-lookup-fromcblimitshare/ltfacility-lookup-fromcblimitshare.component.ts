import { Component, OnInit, ComponentFactoryResolver } from '@angular/core';
import { LookupComponent } from 'app/modules/common/components/CoreScripts/lookup.component';
import { Cblimitinfo } from '../cblimitinfo';
import { NgRedux } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';

@Component({
  selector: 'corr-ltfacility-lookup-fromcblimitshare',
  templateUrl: './ltfacility-lookup-fromcblimitshare.component.html',
  styleUrls: ['./ltfacility-lookup-fromcblimitshare.component.scss']
})
export class LtfacilityLookupFromcblimitshareComponent
  extends LookupComponent<Cblimitinfo>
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
    this.lookupTitle = 'Limit / Facility Type';
  }

  setTextForSearchPanel(incomingSearchText: string) {
    this.incomingSearchText = incomingSearchText;
  }
}
