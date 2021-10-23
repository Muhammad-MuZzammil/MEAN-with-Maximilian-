import {
  Component,
  OnInit,
  OnDestroy,
  ComponentFactoryResolver,
  ViewChild
} from '@angular/core';
import { ComponentItem } from '../Host/component-host-item';
import { DynamicLookupComponent } from '../Lookups/dynamic-lookup.component';
import { LookupHostDirective } from '../Host/lookup-host.directive';
import { CommonActions } from 'app/appstore/common/common.actions';
import { NgRedux, select } from '@angular-redux/store';
import { formatMessage } from 'devextreme/localization';

@Component({
  template: ''
})
export class DynamicComponentLoadingComponent implements OnInit {
  @select(['common', 'isShowLookup']) isLookup$;
  DynamicComponents: ComponentItem[];
  dynamicComponentVisibleCond: boolean;
  inputLookupData$;
  gDynamicComponents = [];
  hideShowLookup = false;
  @ViewChild(LookupHostDirective) dynamicComponentHost: LookupHostDirective;

  constructor(
    public store: NgRedux<any>,
    public componentFactoryResolver: ComponentFactoryResolver,
    public commonActions: CommonActions
  ) {
    //  this.OnInitCond();
    this.isLookup$.subscribe(data => {
      if (data === false) {
        this.hideShowLookup = false;
      }
    });
  }

  ngOnInit() {
    // this.store.dispatch<any>(this.commonActions.showLookupCond());
    // this.inputLookupData$ = this.store.subscribe(() => {
    //   this.dynamicComponentVisibleCond = this.store.getState().common.isShowLookupCond;
    // });
  }

  // OnInitCond = () => {
  //   setTimeout(() => {
  //     this.ngOnInit();
  //   }, 0);
  // }
  // closePopupCond() {
  //   ////commentRemoved
  //   this.store.dispatch<any>(this.commonActions.hideLookupCond());
  // }
  loadLookupComponent = (clickIndex, lookupArgs: any = {}) => {
    const componentItem = this.DynamicComponents[clickIndex];
    const componentObject =
      componentItem.component === null
        ? DynamicLookupComponent
        : componentItem.component;
    const componentFactory = this.componentFactoryResolver.resolveComponentFactory(
      componentObject
    );

    const viewContainerRef = this.dynamicComponentHost.viewContainerRef;
    viewContainerRef.clear();

    const componentRef = viewContainerRef.createComponent(componentFactory);
    this.gDynamicComponents.push(viewContainerRef);

    // this.appState.setInputLookupData('actionUrl', componentItem.data.actionUrl);
    // this.SetCommonStoreObject('LookupParams', 'csLookupParamsObject', 'lookupUrl', componentItem.data.actionUrl);

    this.store.dispatch<any>(
      this.commonActions.setLookupParamData(
        'lookupUrl',
        componentItem.data.lookupUrl
      )
    );
    this.store.dispatch<any>(
      this.commonActions.setLookupParamData('lookupArgs', lookupArgs)
    );
  };

  ShowLookup = (lookupId: string, lookupArgs: any = {}) => {
    this.hideShowLookup = true;

    this.store.dispatch<any>(this.commonActions.showLookup());
    const lookupIndex = this.DynamicComponents.findIndex(element => {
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

  corrLocalize = key => {
    return formatMessage(key, '');
  };
}
