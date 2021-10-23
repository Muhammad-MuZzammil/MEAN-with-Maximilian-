import { Component, OnInit, ComponentFactoryResolver } from '@angular/core';
import { DynamicComponentLoadingComponent } from 'app/modules/common/components/CoreScripts/dynamicComponentLoading';
import { NgRedux, select } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { AgreementLimitsActions } from 'app/appstore/limit/agreementLimit/agreementlimits.actions';
import { Router, ActivatedRoute } from '@angular/router';

@Component({
  selector: 'corr-limit-for-lookup',
  templateUrl: './limit-for-lookup.component.html',
  styleUrls: ['./limit-for-lookup.component.scss']
})
export class LimitForLookupComponent extends DynamicComponentLoadingComponent
  implements OnInit {
  @select(['agrmntLmt', 'extrnlLmtAlcDetailData']) extrnlLmtAlcDetail$;

  lookupTitle;
  inputLookupData$;
  lmtForLookupVisible;

  agreementName;

  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    public agreementLimitsActions: AgreementLimitsActions,

    public router: Router,
    public activatedRoute: ActivatedRoute,
    public componentFactoryResolver: ComponentFactoryResolver,
    public route: ActivatedRoute
  ) {
    super(store, componentFactoryResolver, commonActions);

    this.lookupTitle = 'Limit For Lookup';

    this.inputLookupData$ = this.store.subscribe(() => {
      this.lmtForLookupVisible = this.store.getState().agrmntLmt.ishowLimitForLookup;
    });

    this.extrnlLmtAlcDetail$.subscribe(data => {
      if (data !== null) {
        ////commentRemoved
        this.agreementName = data.cbCode;
      }
    });
  }

  ngOnInit() {
    this.store.dispatch<any>(this.agreementLimitsActions.showLimitForLookup());
    ////commentRemoved
  }

  closePopup() {
    this.store.dispatch<any>(this.agreementLimitsActions.hideLimitForLookup());
  }

  showConditionLookup() {}
}
