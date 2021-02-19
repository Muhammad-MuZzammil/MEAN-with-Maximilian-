import { Component, OnInit, ComponentFactoryResolver } from '@angular/core';
import { LookupComponent } from 'app/modules/common/components/CoreScripts/lookup.component';
//import { Condtions } from '../condtions';
import { NgRedux } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { CreateCondition } from '../createConditions/create-condition';

@Component({
  selector: 'corr-field-name-lookup',
  templateUrl: './field-name-lookup.component.html',
  styleUrls: ['./field-name-lookup.component.scss']
})
export class FieldNameLookupComponent extends LookupComponent<CreateCondition>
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
      'Field'
    );
  }

  // setTextForSearchPanel(incomingSearchText: string) {
  //   this.incomingSearchText = incomingSearchText;
  // }
}
