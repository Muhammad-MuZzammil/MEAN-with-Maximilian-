import { Component, ComponentFactoryResolver, ViewChild } from '@angular/core';
import { CoreComponent } from '../CoreScripts/core.component';
import { DynamicLookupComponent } from './dynamic-lookup.component';
import { getlookupData, clearLookupData } from './auto-lookup-functions';
import { ComponentItem } from '../Host/component-host-item';
import { FormGroup } from '@angular/forms';
import { NgRedux, select } from '@angular-redux/store';
import { Router, ActivatedRoute } from '@angular/router';
import { LookupHostDirective } from '../Host/lookup-host.directive';
import { CommonActions } from 'app/appstore/common/common.actions';

@Component({
  template: ''
})
export class Lookups<T> extends CoreComponent {
  lookupComponents: ComponentItem[];
  gDetailForm: FormGroup;
  gDetailDS: any;
  lookupData: string;
  @select(['common', 'csAutoLookupData']) autoLookupDS$;
  @select(['common', 'csLookupObject', 'lookupResultSet']) lookupResultSet$;
  @select(['userData', 'userDetailData']) userData$;
  @ViewChild(LookupHostDirective) lookupHost: LookupHostDirective;
  obsAutoLookupDS: any;
  autoLookupDS: any;
  obsLookupResultSet: any;
  clearLookupData;
  lookupControlsMAp = {};

  constructor(
    public store: NgRedux<any>,
    public componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public activatedRoute: ActivatedRoute,
    public commonActions: CommonActions
  ) {
    super(store, router, activatedRoute, commonActions);
    this.clearLookupData = clearLookupData;
    this.obsAutoLookupDS = this.autoLookupDS$.subscribe(data => {
      this.autoLookupDS = data.content;
    });
    this.obsLookupResultSet = this.lookupResultSet$.subscribe(data => {
      // ////commentRemoved
      if (data === 'lookupResultSet' || data === undefined) {
        return;
      }
      ////commentRemoved(data);
      this.gDetailDS = this.UpdateDataSet(this.gDetailDS, data);
      this.initializeDataSet();
    });
  }

  initializeDataSet = () => {
    ////commentRemoved
  };

  //***************************************Dynamic Component LOading Working**********************************************//

  ShowLookup = (lookupId: string, lookupArgs: any = {}) => {
    // this.store.dispatch<any>(this.commonActions.showLookup());
    const lookupIndex = this.lookupComponents.findIndex(element => {
      return element.componentId === lookupId;
    });

    this.loadLookupComponent(lookupIndex, lookupArgs);
  };

  /**Not in use
   * @param {pFilter,pLookupUrl}
   */

  updateTargetInfo = e => {
    // ////commentRemoved
    const targetControls = e.element.attributes['targetControls'].value.split(
      ','
    );
    const targetFields = e.element.attributes['targetFields'].value.split(',');
    const that = this;
    let i = 0;

    targetControls.forEach(element => {
      that.gDetailDS[element.trim()] = e.itemData[targetFields[i].trim()];
      i++;
    });
  };

  UpdateDataSet = (dataSet, lookupData): any => {
    if (this.gDetailForm) {
      dataSet = this.gDetailForm.value;
    }
    const targetControls = this.store.getState().common.csLookupObject
      .targetControls;
    if (targetControls === undefined) {
      return dataSet;
    }

    // //commentRemoved(targetControls);
    // //commentRemoved(lookupData);
    targetControls.split(',').forEach(element => {
      dataSet[element.trim()] = lookupData[element.trim()];
    });

    return dataSet;
  };

  loadLookupComponent = (clickIndex, lookupArgs: any = {}) => {
    const componentItem = this.lookupComponents[clickIndex];
    const componentObject =
      componentItem.component === null
        ? DynamicLookupComponent
        : componentItem.component;
    const componentFactory = this.componentFactoryResolver.resolveComponentFactory(
      componentObject
    );
    ////commentRemoved=>>', this.lookupHost);
    const viewContainerRef = this.lookupHost.viewContainerRef;
    viewContainerRef.clear();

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
        'lookupUrl',
        componentItem.data.lookupUrl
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
      this.commonActions.setLookupParamData('lookupArgs', lookupArgs)
    );
  };

  /*----------------------------------LookupEnd------------------------------------*/

  /**********************************Autolookup Working*********************************** */
  itemClick(event, name, map) {
    //commentRemoved(event.itemData + 'Item Click', name);
    let mapObject = map[name];

    let controls = mapObject[0].split(',');
    let fields = mapObject[1].split(',');
    //commentRemoved(event.itemData, fields, controls);

    for (let index = 0; index < fields.length; index++) {
      const element = fields[index].trim();
      // //commentRemoved(
      //   controls[index].trim(),
      //   element,
      //   event.itemData[element.trim()]
      // );
      if (this.gDetailForm.controls[controls[index].trim()]) {
        this.gDetailForm.controls[controls[index].trim()].setValue(
          event.itemData[element.trim()]
        );
        //   debugger;
        //   this.gDetailDS[controls[index].trim()] = event.itemData[element.trim()];
      }
    }
    this.gDetailDS = this.gDetailForm.value;
    //commentRemoved(this.gDetailDS, 'FORM DATA TO GDETAILDATA');
  }

  showAutolookup = (lookupId: string, e) => {
    this.store.getState().common.csAutoLookupParams.lookupArgs = {
      lookupUrl: lookupId
    };
    this.getlookupData(
      this.store.getState().common.csAutoLookupParams.lookupArgs,
      e
    );
  };

  getlookupData = (lookupUrlParam, event, additionalUrl?) => {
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
}
