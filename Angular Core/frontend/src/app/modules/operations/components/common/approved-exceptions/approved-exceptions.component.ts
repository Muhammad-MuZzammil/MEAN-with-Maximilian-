import {
  Component,
  OnInit,
  ComponentFactoryResolver,
  ViewChild
} from '@angular/core';
import { NgRedux } from '@angular-redux/store/lib/src/components/ng-redux';
import { CoreComponent } from 'app/modules/common/components/CoreScripts/core.component';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { CurrencyDirectiveFunctions } from 'app/modules/common/directives/currency-directive-functions';
import { DecimalPipe } from '@angular/common';
import { LookupHostDirective } from 'app/modules/common/components/Host/lookup-host.directive';
import { DynamicLookupComponent } from 'app/modules/common/components/Lookups/dynamic-lookup.component';
import { ComponentItem } from 'app/modules/common/components/Host/component-host-item';
import { select } from '@angular-redux/store';
import { ApprovedLimitExcessViolationComponent } from '../approved-limit-excess-violation/approved-limit-excess-violation.component';

@Component({
  selector: 'corr-approved-exceptions',
  templateUrl: './approved-exceptions.component.html',
  styleUrls: ['./approved-exceptions.component.scss']
})
export class ApprovedExceptionsComponent extends CoreComponent
  implements OnInit {
  @ViewChild(LookupHostDirective) lookupHost: LookupHostDirective;
  @select(['common', 'isShowLookupApprExcptns']) isShowLookupDS$;
  @select(['common', 'apprExcepListData']) apprExcepListDataDS$;
  lookupComponents: ComponentItem[];
  isShowLookupApprExcptnsVar;

  lookupTitle: string;

  apprExcepListData;

  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    public router: Router,
    public activatedRoute: ActivatedRoute,
    public componentFactoryResolver: ComponentFactoryResolver,
    public route: ActivatedRoute,
    private currencyDirectiveFunctions: CurrencyDirectiveFunctions,
    public decimalPipe: DecimalPipe
  ) {
    super(store, router, activatedRoute, commonActions);

    this.OnInitCond();

    this.isShowLookupDS$.subscribe(data => {
      this.isShowLookupApprExcptnsVar = data;
    });

    this.apprExcepListDataDS$.subscribe(data => {
      this.apprExcepListData = data;
    });
  }

  ngOnInit() {
    this.lookupTitle = 'Approved Exceptions';
    this.store.dispatch<any>(this.commonActions.showlookupApprovedExceptions());

    this.store.dispatch<any>(this.commonActions.getApprovedExceptionsLookup());

    this.lookupComponents = [
      new ComponentItem(
        'applmtExcsViol',
        ApprovedLimitExcessViolationComponent,
        {}
      )
    ];
  }

  OnInitCond = () => {
    setTimeout(() => {
      this.ngOnInit();
    }, 0);
  };

  closePopupApprExcp() {
    this.store.dispatch<any>(this.commonActions.hidelookupApprovedExceptions());
  }

  loadLookupComponent = (clickIndex, lookupArgs: any = {}) => {
    const componentItem = this.lookupComponents[clickIndex];
    const componentObject =
      componentItem.component === null
        ? DynamicLookupComponent
        : componentItem.component;
    const componentFactory = this.componentFactoryResolver.resolveComponentFactory(
      componentObject
    );
    console.log(this.lookupHost);
    const viewContainerRef = this.lookupHost.viewContainerRef;
    console.log(viewContainerRef);
    viewContainerRef.clear();

    const componentRef = viewContainerRef.createComponent(componentFactory);
    this.gDynamicComponents.push(viewContainerRef);

    this.store.dispatch<any>(
      this.commonActions.setLookupParamData('lookupArgs', lookupArgs)
    );
  };

  ShowLookup = (lookupId: string, lookupArgs: any = {}) => {
    const lookupIndex = this.lookupComponents.findIndex(element => {
      return element.componentId === lookupId;
    });

    this.loadLookupComponent(lookupIndex, lookupArgs);
  };

  filterAutoLookup = (pFilter, pLookupUrl) => {
    this.store.dispatch<any>(
      this.commonActions.loadAutoLookup({
        filter: pFilter,
        lookupUrl: pLookupUrl
      })
    );
  };

  isExtApproverfunc(data) {
    if (data === '0') {
      return 'No';
    } else if (data === '1') {
      return 'Yes';
    } else {
      return null;
    }
  }

  loadDetailApprExcp(e) {
    // debugger
    this.store.dispatch<any>(
      this.commonActions.setLookupParamData(
        'lookupUrl',
        this.store.getState().common.inputData.actionUrl +
          '/' +
          this.store.getState().common.inputData.sysSeq +
          '/appviolations/' +
          e.data.dealViolationSysSeq
      )
    );

    this.showAppLmtExcsViolLookup('applmtExcsViol');
  }

  showAppLmtExcsViolLookup = (lookupId: string) => {
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: ''
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(
      lookupId,
      this.store.getState().common.csLookupObject.lookupArgs
    );
  };
}
