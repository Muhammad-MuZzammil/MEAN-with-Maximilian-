import {
  Component,
  OnInit,
  ViewChild,
  ComponentFactoryResolver
} from '@angular/core';
import { CoreComponent } from './core.component';
import { select, NgRedux } from '@angular-redux/store';
import { LookupHostDirective } from '../Host/lookup-host.directive';
import { ComponentItem } from '../Host/component-host-item';
import { DynamicLookupComponent } from '../Lookups/dynamic-lookup.component';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import CustomStore from 'devextreme/data/custom_store';
import { Cblimit } from 'app/modules/limits/component/cblimit/cblimit';
import { SetuplimitFacilityType } from 'app/modules/limits/component/cblimit/setuplimit';
import { Observable } from 'rxjs';
import { DetailComponent } from './detail.component';

@Component({
  template: ''
})
export class CbLimitparentComponent<T> extends DetailComponent<T>
  implements OnInit {
  allsetup = new Array();
  allsetupstring: any;

  @select(['common', 'csAutoLookupData']) autoLookupDS$;
  @select(['common', 'csLookupObject', 'lookupResultSet']) lookupResultSet$;
  @ViewChild(LookupHostDirective) lookupHost: LookupHostDirective;
  @select(['glimitDetailDS', 'lmtTypeSysSeq']) limitDS$;

  glimitDetailDS = new Object() as SetuplimitFacilityType;

  // lkup$: Observable<any>;

  obsAutoLookupDS: any;
  obsLookupResultSet: any;
  autoLookupDS: any;
  lookupComponents: ComponentItem[];

  params: any = {};
  dynamicLookupVisibleAlloc: boolean;
  collapsed = false;
  // lukupObject: LookupObject;
  inputLookupData$;
  lookupDS: any;
  lookupTitle: string;

  popupWidth = 800;
  popupHeight = 540;

  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    public componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public route: ActivatedRoute,
    public title: string = ''
  ) {
    super(store, commonActions, componentFactoryResolver, router, route);

    this.OnInit();

    this.obsAutoLookupDS = this.autoLookupDS$.subscribe(data => {
      this.autoLookupDS = data; // this.UpdateDataSet(this.gDetailDS, data);
    });

    // this.lkup$ = this.store.select(['common', 'csLookupObject', this.store.getState().common.input]) ;

    this.obsLookupResultSet = this.lookupResultSet$.subscribe(data => {
      if (data === 'lookupResultSet') {
        return;
      }
      // //commentRemoved(data);
      // //commentRemoved(this.glimitDetailDS);
      this.glimitDetailDS = this.UpdateDataSet(this.glimitDetailDS, data);
    });
  }

  OnInit = () => {
    setTimeout(() => {
      this.ngOnInit();
    }, 0);
  };

  ngOnInit() {
    this.lookupTitle = this.title + ' Lookup';
    this.lookupDS = new Object() as T;

    this.store.dispatch<any>(this.commonActions.showLookup());
    this.inputLookupData$ = this.store.subscribe(() => {
      this.dynamicLookupVisibleAlloc = this.store.getState().common.isShowLookup;
      //  ////commentRemoved
      this.gInputData.lookupUrl = this.store.getState().common.csLookupObject.lookupUrl;
    });

    this.gLookupDS.store = new CustomStore({
      // key: 'sysSeq',

      load: (loadOptions: any) => {
        this.params.page = loadOptions.skip / loadOptions.take || 0;
        this.params.size = loadOptions.take || 5;
        this.params.requireTotalCount = loadOptions.requireTotalCount || true;
        this.params.requireGroupCount = loadOptions.requireGroupCount || false;

        // this.params.searchExpr = loadOptions.searchExpr
        // this.params.searchOperation = loadOptions.searchOperation
        // this.params.searchValue = loadOptions.searchValue

        if (loadOptions.sort) {
          this.params.sort = loadOptions.sort;
        }
        if (loadOptions.filter) {
          this.params.filter = loadOptions.filter;
        }
        if (loadOptions.totalSummary) {
          this.params.totalSummary = loadOptions.totalSummary;
        }
        if (loadOptions.group) {
          this.params.group = loadOptions.group;
        }
        if (loadOptions.groupSummary) {
          this.params.groupSummary = loadOptions.groupSummary;
        }

        // if (loadOptions.groupSummary) {

        this.params.lookupArgs = this.store.getState().common.csLookupObject.lookupArgs;
        // }

        return Promise.all([
          this.store.dispatch<any>(this.commonActions.loadLookup(this.params))
        ]).then(() => {
          const gridData = this.store.getState().common.csLookupObject
            .lookupGridData;
          // //commentRemoved();
          return {
            data: gridData.content || {},

            totalCount: gridData.totalElements || 0,
            groupCount: gridData.groupCount || 0,
            summary: gridData.summary || 0
          };
        }); // .then((data) => {//commentRemoved(data); return data;});
      }
    });
  }

  ngOnDestroy() {
    this.lookupDS = null;
  }

  // UpdateDataSet = (dataSet, lookupData): any => {
  //   // //commentRemoved(dataSet);
  //   // //commentRemoved(lookupData);
  //   if (this.gDetailForm) {
  //     dataSet = this.gDetailForm.value;
  //   }
  //   const targetControls = this.store.getState().common.csLookupObject
  //     .targetControls;
  //   if (targetControls === undefined) {
  //     return dataSet;
  //   }
  //   // //commentRemoved(targetControls);
  //   // //commentRemoved(lookupData);
  //   targetControls.split(',').forEach(element => {
  //     dataSet[element.trim()] = lookupData[element.trim()];
  //   });

  //   this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  //   return dataSet;
  // };

  // ShowLookup = (lookupId, lookupArgs: any = {}) => {
  //   this.store.dispatch<any>(this.commonActions.showLookup());
  //   // this.gobjLookupName = objName;
  //   const lookupIndex = this.lookupComponents.findIndex(element => {
  //     return element.componentId === lookupId;
  //   });

  //   this.loadLookupComponent(lookupIndex, lookupArgs);
  // };

  // filterAutoLookup = (pFilter, pLookupUrl) => {
  //   this.store.dispatch<any>(
  //     this.commonActions.loadAutoLookup({
  //       filter: pFilter,
  //       lookupUrl: pLookupUrl
  //     })
  //   );
  // };

  // loadLookupComponent = (clickIndex, lookupArgs: any = {}) => {
  //   const componentItem = this.lookupComponents[clickIndex];
  //   const componentObject =
  //     componentItem.component === null
  //       ? DynamicLookupComponent
  //       : componentItem.component;
  //   const componentFactory = this.componentFactoryResolver.resolveComponentFactory(
  //     componentObject
  //   );

  //   const viewContainerRef = this.lookupHost.viewContainerRef;
  //   viewContainerRef.clear();

  //   const componentRef = viewContainerRef.createComponent(componentFactory);
  //   this.gDynamicComponents.push(viewContainerRef);

  //   // this.appState.setInputLookupData('actionUrl', componentItem.data.actionUrl);
  //   // this.SetCommonStoreObject('LookupParams', 'csLookupParamsObject', 'lookupUrl', componentItem.data.actionUrl);
  //   this.store.dispatch<any>(
  //     this.commonActions.setLookupParamData(
  //       'lookupResultSet',
  //       'lookupResultSet'
  //     )
  //   );
  //   this.store.dispatch<any>(
  //     this.commonActions.setLookupParamData(
  //       'lookupUrl',
  //       componentItem.data.lookupUrl
  //     )
  //   );
  //   this.store.dispatch<any>(
  //     this.commonActions.setLookupParamData(
  //       'targetControls',
  //       componentItem.data.targetControls
  //     )
  //   );
  //   this.store.dispatch<any>(
  //     this.commonActions.setLookupParamData(
  //       'targetFields',
  //       componentItem.data.targetFields
  //     )
  //   );
  //   this.store.dispatch<any>(
  //     this.commonActions.setLookupParamData('lookupArgs', lookupArgs)
  //   );

  //   //this.allsetupstring = this.allsetup.toString();
  // };

  // get f() {
  //   return this.gDetailForm.controls;
  // }

  // selectRecord = e => {
  //   // //commentRemoved(e)
  //   if (e.rowType === 'filter' || e.rowType === 'header') {
  //     return;
  //   }
  //   const targetControls = this.store
  //     .getState()
  //     .common.csLookupObject.targetControls.split(',');
  //   const targetFields = this.store
  //     .getState()
  //     .common.csLookupObject.targetFields.split(',');
  //   const that = this;
  //   let i = 0;
  //   ////commentRemoved
  //   targetControls.forEach(element => {
  //     that.lookupDS[element.trim()] = e.data[targetFields[i].trim()];
  //     i++;
  //   });
  //   // //commentRemoved(this.lookupDS);
  //   // this.closePopup(this.lookupDS);
  //   this.closePopup();
  // };

  closePopup = () => {
    //////commentRemoved
    const lookupResultSet = this.store.getState().common.csLookupObject
      .lookupResultSet;

    this.store.dispatch<any>(
      this.commonActions.setLookupParamData(lookupResultSet, this.lookupDS)
    );
    ////commentRemoved(lookupResultSet);
    this.store.dispatch<any>(this.commonActions.hideLookup());

    this.inputLookupData$();
  };

  noSelectionclosePopup = e => {
    // //commentRemoved(this.allsetup);
    this.allsetupstring = this.allsetup.toString();
    //  //commentRemoved(this.allsetupstring);

    this.store.dispatch<any>(this.commonActions.hideLookup());
  };
  // this.allsetupstring = this.allsetup.toString();
}
