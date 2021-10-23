import {
  Component,
  OnInit,
  ComponentFactoryResolver,
  ViewChild,
  OnDestroy
} from '@angular/core';
import { CoreComponent } from 'app/modules/common/components/CoreScripts/core.component';
import { NgRedux, select } from '@angular-redux/store';
import { Router, ActivatedRoute } from '@angular/router';
import { FormBuilder, FormGroup } from '@angular/forms';
import { CommonActions } from 'app/appstore/common/common.actions';
import { DynamicLookupComponent } from 'app/modules/common/components/Lookups/dynamic-lookup.component';
import { LookupHostDirective } from 'app/modules/common/components/Host/lookup-host.directive';
import { ComponentItem } from 'app/modules/common/components/Host/component-host-item';
import { DxAccordionComponent } from 'devextreme-angular';
import { ExternallimitPriv } from './externalLimit/externalLimitAllocationSetup';
import { AgreementLimitsActions } from 'app/appstore/limit/agreementLimit/agreementlimits.actions';
import notify from 'devextreme/ui/notify';
import { debug } from 'util';

@Component({
  selector: 'corr-external-internal-base',
  template: ``,
  styles: []
})
export class ExternalInternalBaseComponent<T> extends CoreComponent
  implements OnInit, OnDestroy {
  @ViewChild(DxAccordionComponent) dataAccordion: DxAccordionComponent;

  @ViewChild(LookupHostDirective) lookupHost: LookupHostDirective;
  @select(['common', 'isNewRecord']) isNewRecord$;
  @select(['common', 'csDetailData']) detailDS$;
  @select(['common', 'csAutoLookupData']) autoLookupDS$;
  @select(['common', 'isShowLookup']) isLookup$;
  @select(['common', 'csLookupObject', 'lookupResultSet']) lookupResultSet$;
  @select(['sysParams', 'sysParamsDetailData']) sysParams$;

  obsexternalLimitAllocationDS;

  lookupComponents: ComponentItem[];

  AllocationSetupForm: FormGroup;
  AllocationSetupFormDS: any;
  submitted = false;

  obsIsNewRecord: any;
  obsDetailDS: any;
  obsAutoLookupDS: any;
  obsLookupResultSet: any;

  sysCurrency: any;
  prevTargetControls;
  agreementLimitSysSeq;
  agreementLimitCurrency;
  agreementLimitCurrencyRate;

  gActionDS;

  childActionsList;
  childActionsListDefault;
  isLookupLinkEnabledCP;

  ruleCondButtonDisable;

  constructor(
    public store: NgRedux<any>,
    public router: Router,
    public activatedRoute: ActivatedRoute,
    public componentFactoryResolver: ComponentFactoryResolver,
    public commonActions: CommonActions,
    public agreementLimitsActions: AgreementLimitsActions,
    public childModuleId: number,
    public externalinternallimitPriv: ExternallimitPriv
  ) {
    super(store, router, activatedRoute, commonActions);
    this.childModuleId = childModuleId;
    this.childActionsList = externalinternallimitPriv.childActionsList;
    this.childActionsListDefault =
      externalinternallimitPriv.childActionsListDefault;

    this.AllocationSetupFormDS = new Object() as T;

    this.sysParams$.subscribe(data => {
      this.sysCurrency = data.sbcCode;
    });
    let yes = false;
    this.obsDetailDS = this.detailDS$.subscribe(dataoriginal => {
      const data = dataoriginal[dataoriginal.length - 1];
      if (data) {
        //commentRemoved(data, 'CREATE');
        if (this.AllocationSetupFormDS.sysSeq) {
          yes = true;
        }
        this.agreementLimitCurrency = data.agreementCcyCode;
        this.agreementLimitSysSeq = data.sysSeq;
        this.agreementLimitCurrencyRate = data.agreementCcyRate;
      }
    });

    this.obsAutoLookupDS = this.autoLookupDS$.subscribe(data => {
      //   this.autoLookupDS = data.content;
    });
    this.obsLookupResultSet = this.lookupResultSet$.subscribe(data => {
      //commentRemoved(data, 'TESTING', 'LOOKUP RESULT SET', data);

      if (data === 'lookupResultSet' || data === undefined) {
        return;
      }

      this.AllocationSetupFormDS = this.UpdateDataSet(
        this.AllocationSetupFormDS,
        data
      );

      this.initializeDataSet();
    });
  }

  ngOnInit() {
    this.create();
  }

  ngOnDestroy() {
    this.lookupHost = null;
    this.AllocationSetupFormDS = {};

    // this.obsIsNewRecord.unsubscribe();
    this.obsDetailDS.unsubscribe();
    this.obsAutoLookupDS.unsubscribe();
    // this.obsAutoLookupDS1.unsubscribe();
    this.obsLookupResultSet.unsubscribe();
    //  this.gActionDS = this.getChileSelectActions(undefined);
    this.obsexternalLimitAllocationDS.unsubscribe();
  }

  expandAllaccordianitem = e => {
    ////commentRemoved
    if (this.dataAccordion.items.length != 0) {
      for (var i = 0; i < this.dataAccordion.items.length; i++) {
        this.dataAccordion.instance.expandItem(i);
      }
    }
  };
  /*----------------------------------Lookup------------------------------------*/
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
      that.AllocationSetupFormDS[element.trim()] =
        e.itemData[targetFields[i].trim()];
      i++;
    });
  };

  UpdateDataSet = (dataSet, lookupData): any => {
    if (this.AllocationSetupForm) {
      dataSet = this.AllocationSetupForm.value;
    }
    const targetControls = this.store.getState().common.csLookupObject
      .targetControls;

    //commentRemoved(targetControls, 'TESTING');
    if (targetControls === undefined) {
      if (this.prevTargetControls)
        this.prevTargetControls.split(',').forEach(element => {
          if (dataSet[element.trim()]) {
            dataSet[element.trim()] = '';
          }
        });

      return dataSet;
    }
    this.prevTargetControls = targetControls;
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
        'additionalUrl',
        componentItem.data.additionalUrl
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
  initializeDataSet = () => {};

  get e() {
    return this.AllocationSetupForm.controls;
  }

  create = () => {
    // debugger
    this.AllocationSetupFormDS = new Object() as T;
    this.initializeDataSet();
    this.isLookupLinkEnabledCP = false;
    this.AllocationSetupForm.controls['agreementSysSeq'].setValue(
      this.store.getState().common.inputData.sysSeq
    );
    this.gActionDS = this.getChileSelectActions(undefined);

    this.ruleCondButtonDisable = true;
  };

  clear = () => {
    this.AllocationSetupFormDS = new Object() as T;
    this.initializeDataSet();
  };

  /*****************************submit******************************************** */
  // onSubmit = e => {
  //   //commentRemoved(e);
  //   switch (e.itemData.val) {
  //     case 'Save':
  //       this.submitted = true;
  //       // debugger;
  //       if (this.AllocationSetupForm.invalid) {
  //         return;
  //       }

  //       // this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
  //       this.AllocationSetupFormDS = this.AllocationSetupForm.value;
  //       //commentRemoved(this.AllocationSetupFormDS);
  //       this.save(this.AllocationSetupFormDS);
  //       this.submitted = false;
  //       //this.create();

  //       break;

  //     case 'Update':
  //       if (this.AllocationSetupForm.invalid) {
  //         return;
  //       }

  //       //  this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
  //       this.AllocationSetupFormDS = this.AllocationSetupForm.value;

  //       this.update(this.AllocationSetupFormDS);
  //       //this.create();
  //       break;

  //     case 'Delete':
  //       this.delete(
  //         this.AllocationSetupFormDS.sysSeq,
  //         this.AllocationSetupFormDS.versionNo
  //       );
  //       this.create();
  //       break;

  //     case 'Verify':
  //       if (this.AllocationSetupForm.invalid) {
  //         return;
  //       }

  //       //  this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
  //       this.AllocationSetupFormDS = this.AllocationSetupForm.value;

  //       this.verify(
  //         this.AllocationSetupFormDS.sysSeq,
  //         this.AllocationSetupFormDS.versionNo
  //       );
  //       //this.create();
  //       break;

  //     case 'Revertchanges':
  //       if (this.AllocationSetupForm.invalid) {
  //         return;
  //       }

  //       //  this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
  //       this.AllocationSetupFormDS = this.AllocationSetupForm.value;

  //       this.revertChanges(
  //         this.AllocationSetupFormDS.sysSeq,
  //         this.AllocationSetupFormDS.versionNo
  //       );
  //       //this.create();
  //       break;

  //     case 'Clear':
  //       this.create();
  //       break;

  //     case 'Back':
  //       this.store.dispatch<any>(this.commonActions.isNewRecord(true));
  //       this.showGrid();
  //       this.store.dispatch<any>(this.commonActions.isNewRecord(false));
  //       this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  //       break;

  //     default:
  //       this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  //       this.gActionDS = this.getChileSelectActions(undefined);
  //       break;
  //   }
  // };

  /*********************ACTION BUTTONS**********************/

  getChileSelectActions = (status): any => {
    // let stsFlag = false;
    // ;

    //commentRemoved(status);
    //debugger

    let actionList = [];
    if (status === undefined) {
      actionList = this.childActionsListDefault;
    } else {
      actionList = this.childActionsList;
    }

    //debugger;
    const stt = this.store.getState().login.sysTableTask;
    // if (this.store.getState().common.inputData.tableId === TableEnums.NONE) {
    //   return actionListForBP;
    // }
    const tbl = this.childModuleId;
    // ////commentRemoved>' + status);

    const objectActions = stt.filter(node => node.tblId2 === tbl);
    // ////commentRemoved>' + objectActions.length);

    const objectActionsPerStatus1 = objectActions.filter(
      node => node.appStatus != null
    );
    // ////commentRemoved1------>' + objectActionsPerStatus1.length);

    let objectActionsPerStatus: any;
    if (status === undefined) {
      objectActionsPerStatus = objectActionsPerStatus1;
    } else {
      objectActionsPerStatus = objectActionsPerStatus1.filter(
        node =>
          node.appStatus.split(',').includes(String(status)) ||
          node.appStatus.split(',').includes('0')
      );
    }

    // ////commentRemoved>' + activateTask);

    // ////commentRemoved>' + objectActionsPerStatus.length);
    let arr2 = [];

    const objectApplicableActions = actionList.forEach(node => {
      if (
        objectActionsPerStatus.find(n => n.tskId === node.prvValue) ||
        node.prvValue === -9999 ||
        node.prvValue === -1
      ) {
        arr2.push(node);
      }
    });

    return arr2;
  };

  /***************************ACTIONS******************************* */

  save(data) {
    // debugger;
    ////commentRemoved
    this.store.dispatch<any>(
      this.agreementLimitsActions.getexternalLimitAllocationAdd(data)
    );
  }

  update(data) {
    ////commentRemoved
    this.store.dispatch<any>(
      this.agreementLimitsActions.getexternalLimitAllocationUpdate(data)
    );
  }

  delete(datasyseq, dataversionno) {
    ////commentRemoved
    this.store.dispatch<any>(
      this.agreementLimitsActions.getexternalLimitAllocationDelete(
        datasyseq,
        dataversionno
      )
    );
  }

  verify(datasyseq, dataversionno) {
    ////commentRemoved
    this.store.dispatch<any>(
      this.agreementLimitsActions.getexternalLimitAllocationVerify(
        datasyseq,
        dataversionno
      )
    );
  }

  revertChanges(datasyseq, dataversionno) {
    ////commentRemoved
    this.store.dispatch<any>(
      this.agreementLimitsActions.getexternalLimitAllocationRevert(
        datasyseq,
        dataversionno
      )
    );
  }

  /****************Working For condition********************/

  showConditionLookup = (lookupId: string) => {
    // debugger;
    this.AllocationSetupForm.controls['sysSeq'].value;
    if (
      !this.AllocationSetupForm.controls['sysSeq'].value ||
      this.AllocationSetupForm.controls['sysSeq'].value == 0
    ) {
      notify('Select Limit Allocation First', 'info', 3000);
      return;
    }

    this.store.dispatch<any>(
      this.commonActions.setLookupParamData('conditionSetSysSeq', 0)
    );
    // this.store.getState().common.csLookupObject.lookupArgs = {
    //   conditionSetSysSeq: 0
    // };
    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(
      lookupId,
      this.store.getState().common.csLookupObject.lookupArgs
    );
  };

  loadConditionSetDetail = (e, lookupId: string) => {
    if (e.rowType === 'group') {
      return;
    }

    if (e.rowType === 'data') {
      if (e.data.sysSeq !== '') {
        this.store.dispatch<any>(
          this.commonActions.setLookupParamData(
            'conditionSetSysSeq',
            e.data.sysSeq
          )
        );
        // this.store.getState().common.csLookupObject.lookupArgs = {
        //   conditionSetSysSeq: 0
        // };
        /** calling the lookup with the given lookupArgs */
        this.ShowLookup(
          lookupId,
          this.store.getState().common.csLookupObject.lookupArgs
        );
      }
    }
  };
}
