import {
  Component,
  OnInit,
  ComponentFactoryResolver,
  OnDestroy,
  ViewChild
} from '@angular/core';
import { DynamicComponentLoadingComponent } from 'app/modules/common/components/CoreScripts/dynamicComponentLoading';
import { select, NgRedux } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { AgreementLimitsActions } from 'app/appstore/limit/agreementLimit/agreementlimits.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { FormBuilder, Validators } from '@angular/forms';
import {
  ConditionSetPriv,
  ConditionSet,
  ConditionGrid
} from '../conditions/condition-set';
import { CoreComponent } from 'app/modules/common/components/CoreScripts/core.component';
import { DxDataGridComponent } from 'devextreme-angular';
import { LookupHostDirective } from 'app/modules/common/components/Host/lookup-host.directive';
import { ComponentItem } from 'app/modules/common/components/Host/component-host-item';
import { ConditionActions } from 'app/appstore/condition/condition.actions';
import { CreateConditionsContainerComponent } from '../createConditions/create-conditions-container/create-conditions-container.component';
import notify from 'devextreme/ui/notify';
import { DynamicLookupComponent } from 'app/modules/common/components/Lookups/dynamic-lookup.component';
import {
  ConditionSetLookupPriv,
  ConditionLookupGrid,
  ConditionSetLookup
} from './conditionSetLookup';
import { CurrencyDirectiveFunctions } from 'app/modules/common/directives/currency-directive-functions';

@Component({
  selector: 'corr-conditions-as-lookup',
  templateUrl: './conditions-as-lookup.component.html',
  styleUrls: ['./conditions-as-lookup.component.scss']
})
export class ConditionsAsLookupComponent extends CoreComponent
  implements OnInit, OnDestroy {
  @select(['agrmntLmt', 'extrnlLmtAlcDetailData']) extrnlLmtAlcDetail$;
  @select(['common', 'csDetailData']) detailDS$;

  lookupTitle;
  inputLookupData$;
  lmtForLookupVisible;

  @ViewChild(DxDataGridComponent) dataGrid: DxDataGridComponent;
  @ViewChild(LookupHostDirective) ConditionlookupHost: LookupHostDirective;

  //@select(['condition', 'conditionSetGrid']) conditionSetGrid$;
  @select(['condition', 'conditionSetDetail']) conditionSetDetail$;

  @select(['condition', 'ConditionGrid']) conditionGrid$;
  @select(['sysParams', 'sysParamsDetailData']) sysParams$;

  // ConditionSetGridData: any = new Object() as ConditionSetLookup;
  ConditionGridData: any = new Object() as ConditionLookupGrid;

  agreementLimitCurrency;
  agreementLimitSysSeq;
  agreementLimitCurrencyRate;

  childActionsList: any; //childAction
  childActionsListDefault: any;
  childModuleId: number;

  queryRelationList: any;
  gActionDS: any;
  dataset1: any;

  ConditionlookupComponents: ComponentItem[];

  gConditionSetAddForm: any;
  gConditionSetAddFormDS: any;
  submitted = false;

  extrnlLmtAlcSysSeq: any;

  directiveValues: any;
  formatvalues: any = {};

  sysBaseCurrencyCode;

  constructor(
    public store: NgRedux<any>,
    public router: Router,
    public activatedRoute: ActivatedRoute,
    public componentFactoryResolver: ComponentFactoryResolver,
    private formBuilder: FormBuilder,
    public conditionActions: ConditionActions,
    public commonActions: CommonActions,
    public conditionSetPriv: ConditionSetLookupPriv,
    public agreementLimitsActions: AgreementLimitsActions,
    private currencyDirectiveFunctions: CurrencyDirectiveFunctions
  ) {
    super(store, router, activatedRoute, commonActions);
    this.childModuleId = 1044;
    this.childActionsList = conditionSetPriv.childActionsList;
    this.childActionsListDefault = conditionSetPriv.childActionsListDefault;

    this.OnInit();
    // this.conditionSetGrid$.subscribe(data => {
    //   this.ConditionSetGridData = data;
    // });

    this.detailDS$.subscribe(dataoriginal => {
      const data = dataoriginal[dataoriginal.length - 1];
      if (data) {
        //commentRemoved(data);
        this.agreementLimitCurrency = data.agreementCcyCode;
        this.agreementLimitSysSeq = data.sysSeq;
        this.agreementLimitCurrencyRate = data.agreementCcyRate;
      }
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

    this.sysParams$.subscribe(data => {
      this.sysBaseCurrencyCode = data.sbcCode;
    });
  }
  ngOnInit() {
    this.directiveValues = ['cummAlloc', 'cummAllocCV'];

    this.store.dispatch<any>(this.agreementLimitsActions.showLimitForLookup());
    this.lookupTitle = 'Limit For Lookup';

    this.inputLookupData$ = this.store.subscribe(() => {
      this.lmtForLookupVisible = this.store.getState().agrmntLmt.ishowLimitForLookup;
    });

    if (this.store.getState().common.csLookupObject.conditionSetSysSeq === 0) {
      this.create();
    } else {
      this.gConditionSetAddFormDS = new Object() as ConditionSetLookup;
      this.store.dispatch<any>(
        this.conditionActions.getConditionSetDetail(
          this.store.getState().common.csLookupObject.conditionSetSysSeq
        )
      );
      this.initializeForCreateConditionsSet();
      //this.gActionDS = this.getChileSelectActions(0);
    }

    this.extrnlLmtAlcDetail$.subscribe(data => {
      if (data !== null) {
        ////commentRemoved
        this.extrnlLmtAlcSysSeq = data.sysSeq;
        // this.agreementName = data.cbCode;
      }
    });
    // this.gActionDS = this.actionButtons();

    // this.gActionDS = this.getChileSelectActions(undefined);
    this.queryRelationList = this.getqueryRelationList();
    this.ConditionlookupComponents = [
      new ComponentItem(
        'CreateCondition',
        CreateConditionsContainerComponent,
        {}
      )
    ];

    // this.initializeForCreateConditionsSet();
    // this.dataGrid.instance.columnOption("GroupingColumn", "visible", false);

    //this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
  }

  OnInit = () => {
    setTimeout(() => {
      this.ngOnInit();
    }, 0);
  };

  ngOnDestroy() {
    ////commentRemoved

    this.ConditionlookupHost = null;
  }

  closePopup() {
    this.store.dispatch<any>(this.agreementLimitsActions.hideLimitForLookup());
    this.store.dispatch<any>(this.conditionActions.getConditionSetGrid());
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
      ],
      cummAlloc: [
        this.currencyDirectiveFunctions.localizeAmount(
          this.gConditionSetAddFormDS.cummAlloc,
          2
        ) || '',
        Validators.required
      ],
      cummAllocCV: [
        this.currencyDirectiveFunctions.localizeAmount(
          this.gConditionSetAddFormDS.cummAllocCV,
          2
        ) || '',
        Validators.required
      ],

      utlzAmtCV: [this.gConditionSetAddFormDS.utlzAmtCV || 0],
      blkAmtCV: [this.gConditionSetAddFormDS.blkAmtCV || 0],

      submitAmtCV: [this.gConditionSetAddFormDS.submitAmtCV || 0],
      code: [this.gConditionSetAddFormDS.code || ''],
      codeValueSysSeq: [this.gConditionSetAddFormDS.codeValueSysSeq || ''],
      codeValue: [this.gConditionSetAddFormDS.codeValue || ''],
      codeValueDesc: [this.gConditionSetAddFormDS.codeValueDesc || ''],
      whereClause: [this.gConditionSetAddFormDS.whereClause]
    });
  };

  get cs() {
    return this.gConditionSetAddForm.controls;
  }

  cummAllocCVcalc() {
    this.gConditionSetAddForm.controls['cummAllocCV'].setValue(
      this.commonActions.convertToSimpleValue(
        this.gConditionSetAddForm.controls['cummAlloc'].value
      ) / this.agreementLimitCurrencyRate
    );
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
    let values = ['cummAlloc', 'cummAllocCV'];
    values.forEach(element => {
      this.currencyDirectiveFunctions.savePreviousValues(
        element,
        this.formatvalues,
        this.gConditionSetAddForm
      );
    });

    switch (e.itemData.prvValue) {
      case 820:
        this.submitted = true;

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
        this.currencyDirectiveFunctions.resetTheValues(
          this.formatvalues,
          this.gConditionSetAddForm
        );
        break;

      case 860:
        this.submitted = true;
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
        this.submitted = false;
        //this.create();
        this.currencyDirectiveFunctions.resetTheValues(
          this.formatvalues,
          this.gConditionSetAddForm
        );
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
        this.currencyDirectiveFunctions.resetTheValues(
          this.formatvalues,
          this.gConditionSetAddForm
        );
        break;

      case 840:
        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        this.revert(this.gConditionSetAddFormDS);
        this.currencyDirectiveFunctions.resetTheValues(
          this.formatvalues,
          this.gConditionSetAddForm
        );
        break;

      default:
        this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        this.gActionDS = this.getChileSelectActions(undefined);
        break;
    }
  };

  create = () => {
    this.gConditionSetAddFormDS = new Object() as ConditionSetLookup;
    this.gConditionSetAddFormDS.parentSysSeq = this.extrnlLmtAlcSysSeq;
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

  loadConditionSetDetail = e => {
    //commentRemoved(e);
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
