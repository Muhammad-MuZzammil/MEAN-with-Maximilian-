import {
  Component,
  OnInit,
  ViewChild,
  ɵConsole,
  ComponentFactoryResolver,
  OnDestroy
} from '@angular/core';
import { CoreComponent } from 'app/modules/common/components/CoreScripts/core.component';
import { NgRedux, select } from '@angular-redux/store';
import { Router, ActivatedRoute } from '@angular/router';
import { DxDataGridComponent } from 'devextreme-angular';
import { ComponentItem } from 'app/modules/common/components/Host/component-host-item';
import { DynamicLookupComponent } from 'app/modules/common/components/Lookups/dynamic-lookup.component';
import { LookupHostDirective } from 'app/modules/common/components/Host/lookup-host.directive';
import { CreateConditionsContainerComponent } from '../createConditions/create-conditions-container/create-conditions-container.component';
import { FormBuilder, Validators } from '@angular/forms';
import { ConditionSet, ConditionGrid, ConditionSetPriv } from './condition-set';
import { ConditionActions } from 'app/appstore/condition/condition.actions';
import notify from 'devextreme/ui/notify';
import { CommonActions } from 'app/appstore/common/common.actions';

@Component({
  selector: 'corr-conditions',
  templateUrl: './conditions-cms.component.html',
  styleUrls: ['./conditions.component.scss']
})
export class ConditionsComponent extends CoreComponent
  implements OnInit, OnDestroy {
  @ViewChild(DxDataGridComponent) dataGrid: DxDataGridComponent;
  @ViewChild(LookupHostDirective) ConditionlookupHost: LookupHostDirective;

  @select(['condition', 'conditionSetGrid']) conditionSetGrid$;
  @select(['condition', 'conditionSetDetail']) conditionSetDetail$;

  @select(['condition', 'ConditionGrid']) conditionGrid$;

  ConditionSetGridData: any = new Object() as ConditionSet;
  ConditionGridData: any = new Object() as ConditionGrid;

  childActionsList: any; //childAction
  childActionsListDefault: any;
  childModuleId: number;

  checkboxVAL: any;
  // hellOisExlusive: Boolean;
  queryRelationList: any;
  gActionDS: any;
  dataset1: any;

  ConditionlookupComponents: ComponentItem[];

  gConditionSetAddForm: any;
  gConditionSetAddFormDS: any;
  submitted = false;

  constructor(
    public store: NgRedux<any>,
    public router: Router,
    public activatedRoute: ActivatedRoute,
    public componentFactoryResolver: ComponentFactoryResolver,
    private formBuilder: FormBuilder,
    public conditionActions: ConditionActions,
    public commonActions: CommonActions,
    public conditionSetPriv: ConditionSetPriv
  ) {
    super(store, router, activatedRoute, commonActions);
    this.childModuleId = 1044;
    this.childActionsList = conditionSetPriv.childActionsList;
    this.childActionsListDefault = conditionSetPriv.childActionsListDefault;

    this.conditionSetGrid$.subscribe(data => {
      this.ConditionSetGridData = data;
    });

    this.conditionSetDetail$.subscribe(data => {
      if (data !== '') {
        this.gConditionSetAddFormDS = data;
        this.initializeForCreateConditionsSet();

        //commentRemoved(this.gConditionSetAddForm.value);

        this.gActionDS = this.getChileSelectActions(0);
      }
    });

    this.conditionGrid$.subscribe(data => {
      this.ConditionGridData = data;
      ////commentRemoved
    });

    this.dataset1 = [{ a: 1, b: 2 }];
  }
  ngOnInit() {
    // this.gActionDS = this.actionButtons();

    this.gActionDS = this.getChileSelectActions(undefined);
    this.queryRelationList = this.getqueryRelationList();
    this.ConditionlookupComponents = [
      new ComponentItem(
        'CreateCondition',
        CreateConditionsContainerComponent,
        {}
      )
    ];
    this.create();
    // this.initializeForCreateConditionsSet();
    // this.dataGrid.instance.columnOption("GroupingColumn", "visible", false);

    this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
    this.store.dispatch<any>(this.conditionActions.getConditionSetGrid());
  }

  ngOnDestroy() {
    ////commentRemoved

    this.ConditionlookupHost = null;
  }

  initializeForCreateConditionsSet = () => {
    this.gConditionSetAddForm = this.formBuilder.group({
      sysSeq: [this.gConditionSetAddFormDS.sysSeq || ''],
      parentSysSeq: [this.gConditionSetAddFormDS.parentSysSeq || ''],
      condOperator: [
        this.gConditionSetAddFormDS.condOperator || '',
        Validators.required
      ],
      isExclusive: [
        this.gConditionSetAddFormDS.isExclusive || 0,
        Validators.required
      ],
      condDescr: [this.gConditionSetAddFormDS.condDescr || ''],
      condSetName: [
        this.gConditionSetAddFormDS.condSetName || '',
        Validators.required
      ]
    });
  };

  get cs() {
    return this.gConditionSetAddForm.controls;
  }

  actionButtons = () => {
    return [
      { id: 1, val: 'Save' },
      { id: 2, val: 'Update' },
      { id: 3, val: 'Delete' },
      { id: 4, val: 'Clear' },
      { id: 5, val: 'Verify' },
      { id: 6, val: 'Revert' },
      { id: 7, val: 'Limit Availability Check' }
    ];
  };

  isExclusive = e => {
    this.gConditionSetAddFormDS.isExclusive = e.value ? 1 : 0;
  };
  getqueryRelationList = () => {
    return [
      { id: 'AND', val: 'AND' },
      { id: 'OR', val: 'OR' }
    ];
  };

  onSubmit = e => {
    //commentRemoved(e);
    switch (e.itemData.prvValue) {
      case -9999:
        //   this.gLocalListDS = this.gListDetailForm.value;

        this.store.dispatch<any>(this.commonActions.isNewRecord(true));
        this.showGrid();
        this.store.dispatch<any>(this.commonActions.isNewRecord(false));
        this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        break;

      case 820:
        this.submitted = true;
        // debugger;
        if (this.gConditionSetAddForm.invalid) {
          return;
        }

        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        this.gConditionSetAddFormDS = this.gConditionSetAddForm.value;
        //commentRemoved(this.gConditionSetAddFormDS);
        this.gConditionSetAddFormDS.isExclusive = this.gConditionSetAddFormDS
          .isExclusive
          ? 1
          : 0;

        //commentRemoved(this.gConditionSetAddFormDS);
        this.save(this.gConditionSetAddFormDS);
        this.submitted = false;
        //this.create();
        break;

      case 860:
        if (this.gConditionSetAddForm.invalid) {
          return;
        }

        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        this.gConditionSetAddFormDS = this.gConditionSetAddForm.value;

        this.gConditionSetAddFormDS.isExclusive = this.gConditionSetAddFormDS
          .isExclusive
          ? 1
          : 0;
        this.update(this.gConditionSetAddFormDS);
        //this.create();
        break;

      case 830:
        this.delete(this.gConditionSetAddFormDS);
        this.create();
        break;

      case -1:
        this.create();
        break;

      case 850:
        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        this.verify(this.gConditionSetAddFormDS);
        break;

      case 840:
        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        this.revert(this.gConditionSetAddFormDS);
        break;

      default:
        this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        this.gActionDS = this.getChileSelectActions(undefined);
        break;
    }
  };

  create = () => {
    this.gConditionSetAddFormDS = new Object() as ConditionSet;
    this.gConditionSetAddFormDS.parentSysSeq = this.store.getState().common.inputData.sysSeq;
    //this.gConditionSetAddFormDS.parentSysSeq = this.store.common.;
    this.initializeForCreateConditionsSet();
    this.ConditionGridData = null;

    this.gActionDS = this.getChileSelectActions(undefined);
  };

  save = data => {
    //commentRemoved(data);

    this.store.dispatch<any>(this.conditionActions.conditionSetAdd(data));
  };

  update = data => {
    //commentRemoved(data);

    this.store.dispatch<any>(this.conditionActions.conditionSetUpdate(data));
  };

  delete = data => {
    //commentRemoved(data);

    this.store.dispatch<any>(
      this.conditionActions.conditionSetDelete(data.sysSeq)
    );
  };

  verify = data => {
    //commentRemoved(data);

    this.store.dispatch<any>(
      this.conditionActions.consitionSetVerify(data.sysSeq)
    );
  };

  revert = data => {
    //commentRemoved(data);

    this.store.dispatch<any>(
      this.conditionActions.conditionSetRevert(data.sysSeq)
    );
  };

  deletecond = e => {
    //commentRemoved(e.data);
    this.store.dispatch<any>(
      this.conditionActions.conditionDelete(e.data.sysSeq, e.data.condSetSysSeq)
    );
  };

  ConditionalObjectonToolbarPreparing(e) {
    e.toolbarOptions.items.unshift(
      {
        location: 'after',
        template: ' '
      },

      {
        location: 'after',
        widget: 'dxButton',
        options: {
          icon: 'plus',
          hint: this.corrLocalize('new'),
          onClick: this.conditionCreatefunc
        }
      },
      {
        location: 'after',
        widget: 'dxButton',
        options: {
          icon: 'refresh',
          hint: this.corrLocalize('refresh'),
          onClick: this.refreshDataGrid.bind(this)
        }
      }
    );
  }

  refreshDataGrid() {
    ////commentRemoved
    this.dataGrid.instance.refresh();
  }

  //  ---------------------------------CreateNewConditionLookup-------------------------------//
  conditionCreatefunc = () => {
    //commentRemoved(this.gConditionSetAddFormDS.sysSeq);
    if (
      this.gConditionSetAddFormDS.sysSeq === '' ||
      this.gConditionSetAddFormDS.sysSeq === null ||
      this.gConditionSetAddFormDS.sysSeq === undefined
    ) {
      notify('Select Condition Set First', 'info', 3000);
      return;
    }
    this.store.getState().common.csLookupObject.lookupArgs = {
      //searchedText: this.gDetailDS.committedLimitCcyCode,
      ConditionSetSysSeq: this.gConditionSetAddFormDS.sysSeq
    };
    this.conditionCreate(
      'CreateCondition',
      this.store.getState().common.csLookupObject.lookupArgs
    );
  };

  conditionCreate = (lookupId: string, lookupArgs: any = {}) => {
    //commentRemoved(lookupId);
    //lookupArgs = this.gConditionSetAddFormDS.sysSeq;
    // this.store.dispatch<any>(this.commonActions.showLookup());
    const lookupIndex = this.ConditionlookupComponents.findIndex(element => {
      return element.componentId === lookupId;
    });

    this.loadLookupConditionComponent(lookupIndex, lookupArgs);
  };

  loadLookupConditionComponent = (clickIndex, lookupArgs: any = {}) => {
    const componentItem = this.ConditionlookupComponents[clickIndex];
    const componentObject =
      componentItem.component === null
        ? DynamicLookupComponent
        : componentItem.component;
    const componentFactory = this.componentFactoryResolver.resolveComponentFactory(
      componentObject
    );
    ////commentRemoved=>>', this.ConditionlookupHost);
    const viewContainerRef = this.ConditionlookupHost.viewContainerRef;
    viewContainerRef.clear();

    const componentRef = viewContainerRef.createComponent(componentFactory);
    this.gDynamicComponents.push(viewContainerRef);
  };

  //  ---------------------------------CreateNewConditionLookupEnd-------------------------------//
  //PC KO BND KR K JATAY HAIN -->>>>
  loadConditionSetDetail = e => {
    //commentRemoved(e);
    if (e.key.sysSeq === undefined) {
      return;
    }
    this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
    this.store.dispatch<any>(
      this.conditionActions.getConditionSetDetail(e.key.sysSeq)
    );
    // this.store.dispatch<any>(
    //   this.conditionActions.getConditionGrid(e.key.sysSeq)
    // );
  };

  getChileSelectActions = (status): any => {
    // let stsFlag = false;
    // ;

    //commentRemoved(status);

    let actionList = [];
    if (status === undefined) {
      actionList = this.childActionsListDefault;
    } else {
      actionList = this.childActionsList;
    }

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
      objectActionsPerStatus = objectActionsPerStatus1.filter(node =>
        node.appStatus.split(',').includes(String(status))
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

    // let arr3 = [];
    // arr3 =
    // arr2.forEach(element => {
    //   element.val = this.corrLocalize(element.val);
    // });

    return arr2;
  };

  // customizeTextFun(e) {
  //   //commentRemoved(e);
  //   if (e.value > 0) {
  //     return 'true';
  //   }
  //   if (e.value == 0) {
  //     return 'false';
  //   }
  // }

  isExclusiveTemplate = val => {
    if (val === '0') {
      return 'False';
    }

    if (val === '1') {
      return 'True';
    }
  };
}
