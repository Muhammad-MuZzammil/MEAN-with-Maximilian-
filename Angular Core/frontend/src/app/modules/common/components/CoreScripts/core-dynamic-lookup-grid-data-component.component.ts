import {
  Component,
  OnInit,
  ViewChild,
  ComponentFactoryResolver,
  OnDestroy
} from '@angular/core';
import { select, NgRedux } from '@angular-redux/store';
import { ComponentItem } from '../Host/component-host-item';
import { LookupHostDirective } from '../Host/lookup-host.directive';
import { CommonActions } from 'app/appstore/common/common.actions';
import { DynamicLookupComponent } from '../Lookups/dynamic-lookup.component';
import {
  clearLookupData,
  getlookupData,
  itemClick
} from '../../../../modules/common/components/Lookups/auto-lookup-functions';
import notify from 'devextreme/ui/notify';
import { CoreComponent } from './core.component';
import { Router, ActivatedRoute } from '@angular/router';

@Component({
  template: ''
})
export class CoreDynamicLookupGridDataComponentComponent extends CoreComponent
  implements OnInit, OnDestroy {
  @select(['common', 'isShowLookup']) isLookup$;
  @select(['common', 'csAutoLookupData']) autoLookupDS$;
  DynamicComponents: ComponentItem[];
  dynamicComponentVisibleCond: boolean;
  inputLookupData$;
  gDynamicComponents = [];
  hideShowLookup = false;

  lookupData: any;
  autoLookupStatus: any;
  autoLookupDS: any;
  obsAutoLookupDS: any;

  clearLookupData;

  @ViewChild(LookupHostDirective) dynamicComponentHost: LookupHostDirective;

  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    public componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public activatedRoute: ActivatedRoute
  ) {
    super(store, router, activatedRoute, commonActions);
    this.clearLookupData = clearLookupData;

    this.obsAutoLookupDS = this.autoLookupDS$.subscribe(data => {
      this.autoLookupDS = data.content;
    });
  }

  ngOnInit() {}

  ngOnDestroy() {
    this.dynamicComponentHost = null;

    this.obsAutoLookupDS.unsubscribe();
  }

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

    this.store.dispatch<any>(
      this.commonActions.setLookupParamData(
        'multiselection',
        componentItem.data.multiselection
      )
    );
    const componentRef = viewContainerRef.createComponent(componentFactory);
    this.gDynamicComponents.push(viewContainerRef);

    this.store.dispatch<any>(
      this.commonActions.setLookupParamData(
        'lookupResultSet',
        'lookupResultSet'
      )
    );
    this.store.dispatch<any>(
      this.commonActions.setLookupParamData(
        'additionalUrl',
        componentItem.data.additionalUrl
      )
    );
    this.store.dispatch<any>(
      this.commonActions.setLookupParamData(
        'ConditionObjUrl',
        componentItem.data.ConditionObjUrl
      )
    );
    this.store.dispatch<any>(
      this.commonActions.setLookupParamData(
        'lookupUrl',
        componentItem.data.lookupUrl
      )
    );
    this.store.dispatch<any>(
      this.commonActions.setLookupParamData(
        'commentUrl',
        componentItem.data.commentUrl
      )
    );

    this.store.dispatch<any>(
      this.commonActions.setLookupParamData(
        'targetControls',
        componentItem.data.targetControls
      )
    );
    this.store.dispatch<any>(
      this.commonActions.setLookupParamData(
        'targetFields',
        componentItem.data.targetFields
      )
    );
    this.store.dispatch<any>(
      this.commonActions.setLookupParamData(
        'onValueChange',
        componentItem.data.onValueChange
      )
    );

    this.store.dispatch<any>(
      this.commonActions.setLookupParamData(
        'fromComponent',
        componentItem.data.fromComponent
      )
    );

    this.store.dispatch<any>(
      this.commonActions.setLookupParamData('case', componentItem.data.case)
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

  ShowLookupMultiSelection = (lookupId: string, form) => {
    this.hideShowLookup = true;

    this.store.dispatch<any>(this.commonActions.showLookup());

    const lookupIndex = this.DynamicComponents.findIndex(element => {
      return element.componentId === lookupId;
    });
    const componentItem = this.DynamicComponents[lookupIndex];

    const targetControls = componentItem.data.targetControls.split(',');

    const forSendingDataToLookupDS = form.controls[targetControls[0]].value;

    const lookupArgs = (this.store.getState().common.csLookupObject.lookupArgs = {
      forSendingDataToLookupDS: forSendingDataToLookupDS
    });

    this.loadLookupComponent(lookupIndex, lookupArgs);
  };

  UpdateDataSet = (dataSet, lookupData, FormFields): any => {
    if (FormFields) {
      dataSet = FormFields.value;
    }
    const targetControls = this.store.getState().common.csLookupObject
      .targetControls;
    if (targetControls === undefined) {
      return dataSet;
    }

    targetControls.split(',').forEach(element => {
      dataSet[element.trim()] = lookupData[element.trim()];
    });

    return dataSet;
  };

  // ***************************************** //

  showAutolookup = (lookupId: string, e, additionalUrl?) => {
    this.store.getState().common.csAutoLookupParams.lookupArgs = {
      lookupUrl: lookupId
    };
    this.getlookupData(
      this.store.getState().common.csAutoLookupParams.lookupArgs,
      e,
      additionalUrl
    );
  };

  getlookupData = (lookupUrlParam: any = {}, event, additionalUrl?) => {
    if (
      lookupUrlParam.lookupUrl !== this.lookupData &&
      event.value.length > 0
    ) {
      getlookupData(
        lookupUrlParam,
        event,
        this.store,
        this.commonActions,
        additionalUrl
      );

      this.lookupData = lookupUrlParam.lookupUrl;
    }
  };

  itemClick(event, name, map, FormFields, dataSet) {
    let mapObject = map[name];

    let controls = mapObject[0].split(',');
    let fields = mapObject[1].split(',');

    for (let index = 0; index < fields.length; index++) {
      const element = fields[index].trim();

      if (FormFields.controls[controls[index].trim()]) {
        FormFields.controls[controls[index].trim()].setValue(
          event.itemData[element.trim()]
        );
        FormFields[controls[index].trim()] = event.itemData[element.trim()];
      }
    }

    dataSet = FormFields.value;
  }
}
