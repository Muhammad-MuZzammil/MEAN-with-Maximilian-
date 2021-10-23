import {
  Component,
  OnInit,
  OnDestroy,
  ComponentFactoryResolver,
  ViewChild
} from '@angular/core';
import { NgRedux, select } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { CoreComponent } from 'app/modules/common/components/CoreScripts/core.component';
import { Router, ActivatedRoute } from '@angular/router';
import { LookupComponent } from 'app/modules/common/components/CoreScripts/lookup.component';
//import { Condtions } from 'app/modules/businesspolicy/components/conditions/condtions';
import { core } from '@angular/compiler';
import { FormBuilder, Validators } from '@angular/forms';
import { DetailComponent } from 'app/modules/common/components/CoreScripts/detail.component';
import { ComponentItem } from 'app/modules/common/components/Host/component-host-item';
import { FieldNameLookupComponent } from '../../field-name-lookup/field-name-lookup.component';
import { CreateCondition } from '../create-condition';
import { DynamicLookupComponent } from 'app/modules/common/components/Lookups/dynamic-lookup.component';
import { LookupHostDirective } from 'app/modules/common/components/Host/lookup-host.directive';
import { CounterpartyLookupComponent } from 'app/modules/setup/components/counterparty/counterparty-lookup/counterparty-lookup.component';
import { element } from '@angular/core/src/render3';
import { ConditionActions } from 'app/appstore/condition/condition.actions';
import { SiteLookupComponent } from 'app/modules/security/components/site/site-lookup/site-lookup.component';
import { CountryLookupComponent } from 'app/modules/setup/components/country/country-lookup/country-lookup.component';
import { ProductLookupComponent } from 'app/modules/setup/components/product/product-lookup/product-lookup.component';
import { ProductTypeLookupComponent } from 'app/modules/setup/components/product-type/product-type-lookup/product-type-lookup.component';
import { CuLookupComponent } from 'app/modules/setup/components/cu/cu-lookup/cu-lookup.component';
import { GoodsLookupComponent } from 'app/modules/setup/components/goods/goods-lookup/goods-lookup.component';
import { ApplicantLookupComponent } from 'app/modules/setup/components/applicant/applicant-lookup/applicant-lookup.component';
import { BeneficiaryLookupComponent } from 'app/modules/setup/components/beneficiary/beneficiary-lookup/beneficiary-lookup.component';
import { CurrencyLookupComponent } from 'app/modules/setup/components/currency/currency-lookup/currency-lookup.component';
import { SectorLookupComponent } from 'app/modules/setup/components/sector/sector-lookup/sector-lookup.component';
import { IndustryLookupComponent } from 'app/modules/setup/components/industry/industry-lookup/industry-lookup.component';
import { RegionLookupComponent } from 'app/modules/setup/components/region/region-lookup/region-lookup.component';
import { UcrLookupComponent } from 'app/modules/setup/components/ucr/ucr-lookup/ucr-lookup.component';
import { CollateralLookupComponent } from 'app/modules/setup/components/collateral/collateral-lookup/collateral-lookup.component';
import { IncidentalDealIndicatorComponent } from '../../../IncidentalDealIndicator/incidental-deal-indicator/incidental-deal-indicator.component';

@Component({
  selector: 'corr-create-conditions-container',
  templateUrl: './create-conditions-container-cms.component.html',
  styleUrls: ['./create-conditions-container.component.scss']
})
export class CreateConditionsContainerComponent extends CoreComponent
  implements OnInit, OnDestroy {
  @select(['common', 'csAutoLookupData']) autoLookupDS$;
  @select(['common', 'csLookupObject', 'lookupResultSet']) lookupResultSet$;

  @ViewChild(LookupHostDirective) lookupHost: LookupHostDirective;

  valueForDelt: any;
  tabID: any;
  submitted: any;
  numberInputPopUp: boolean;
  booleanInputPopUp: boolean;

  numberAddPopUp: number;
  booleanAddPopUp: string;

  datePopup: Boolean;
  booleanPopup: Boolean;
  numberPopup: Boolean;
  lookup: Boolean;
  i: number;
  j: number;
  lookupValue: string;

  dynamicLookupVisibleCond: boolean;
  inputLookupData$;
  gConditionAddForm: any;
  obsLookupResultSet: any;
  SecondFieldNameArray1: any;
  SecondFieldNameArray2: any;
  affreen: any;

  lookupComponents: ComponentItem[];

  gConditionAddFormDS: any;

  conditionAddTabs = [
    { id: 1, tabName: this.corrLocalize('FieldsVsFields') },
    { id: 2, tabName: this.corrLocalize('FieldsVsValue') },
    { id: 3, tabName: this.corrLocalize('DifferenceBetween') }
  ];

  //dataset: Condtions;

  ruleTypeList: any;
  queryRelationList: any;
  conditionListTab1: any;
  conditionListTab2: any;
  conditionListTab3: any;
  EMconditionList: any;
  booleanSource: any;

  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    public router: Router,
    public activatedRoute: ActivatedRoute,
    private formBuilder: FormBuilder,
    public conditionActions: ConditionActions,

    public componentFactoryResolver: ComponentFactoryResolver,
    //  public router: Router,
    public route: ActivatedRoute
  ) {
    super(store, router, activatedRoute, commonActions);
    // super(store, commonActions, componentFactoryResolver, router, route);
    //  super( store,
    //   commonActions,
    //   componentFactoryResolver,
    //   router,
    //   route,
    //   'Applicant');
    this.OnInitCond();
    this.gConditionAddFormDS = new Object() as CreateCondition;

    // this.obsAutoLookupDS = this.autoLookupDS$.subscribe(data => {
    //   this.autoLookupDS = data; // this.UpdateDataSet(this.gDetailDS, data);
    // });

    this.obsLookupResultSet = this.lookupResultSet$.subscribe(data => {
      if (data === 'lookupResultSet' || data === undefined) {
        return;
      }

      ////commentRemoved(data).length);
      //  Object.keys(data).length;
      // let t = 0;
      // for (const key in data) {
      //   if (data.hasOwnProperty(key)) {
      //     t++;
      //     break;
      //   }
      // }

      if (
        data !== 'lookupResultSet' &&
        this.i === 0 &&
        Object.keys(data).length > 0
      ) {
        this.i = 1;
        this.j = 0;

        this.SecondFieldNameArray1.forEach(element1 => {
          if (element1 === data.SecondFieldSysSeqMeta) {
            this.j = 1;
          }
        });

        if (this.j === 0) {
          //commentRemoved(data);
          this.SecondFieldNameArray1.push(data.SecondFieldSysSeqMeta);
          this.SecondFieldNameArray2.push(data.SecondFieldNameMeta);
        }
      }

      this.gConditionAddFormDS = this.UpdateDataSet(
        this.gConditionAddFormDS,
        data
      );
      //commentRemoved(this.gConditionAddFormDS);

      this.initializeForCreateConditions();
      ////commentRemoved
      if (data.leftFieldDataType !== undefined) {
        //commentRemoved(this.tabID);
        if (this.tabID === 1) {
          this.conditionListTab1 = this.getconditionListTab1();
        }
        if (this.tabID === 2) {
          this.conditionListTab2 = this.getconditionListTab2();
        }
        if (this.tabID === 3) {
          this.conditionListTab3 = this.getconditionListTab3();
        }
        // this.conditionListTab2 = this.getconditionListTab2();
        // this.conditionListTab3 = this.getconditionListTab3();
        this.booleanSource = this.getbooleanSource();

        this.fieldVsFieldSecondPopupCond(
          data.leftFieldDataType,
          data.isNextFieldisLookup
        );
      }
    });

    ////commentRemoved().common.csDetailData);
  }

  ngOnInit() {
    this.valueForDelt = '';
    // //commentRemoved(
    //   this.store.getState().common.csLookupObject.lookupArgs.ConditionSetSysSeq
    // );
    this.submitted = false;
    this.tabID = 2;
    this.create(2);
    // this.numberAddPopUp = null;
    this.numberInputPopUp = false;
    this.booleanInputPopUp = false;

    this.SecondFieldNameArray1 = new Array();
    this.SecondFieldNameArray2 = new Array();
    this.datePopup = false;
    this.booleanPopup = false;
    this.numberPopup = false;
    this.lookup = true;
    this.lookupValue = '';

    ////commentRemoved
    this.store.dispatch<any>(this.commonActions.showLookupCond());
    this.inputLookupData$ = this.store.subscribe(() => {
      this.dynamicLookupVisibleCond = this.store.getState().common.isShowLookupCond;
    });

    this.ruleTypeList = this.getruleTypeList();
    this.queryRelationList = this.getqueryRelationList();
    this.conditionListTab1 = this.getconditionListTab1();
    this.conditionListTab2 = this.getconditionListTab2();
    this.conditionListTab3 = this.getconditionListTab3();

    this.EMconditionList = this.getEMconditionList();

    // this.initializeForCreateConditions();

    this.lookupComponents = [
      /*---------For First & Third TAb-------------*/
      new ComponentItem(
        'FirstTableftFieldLookupComponent',
        FieldNameLookupComponent,
        {
          ConditionObjUrl: '/sysfield',
          targetControls: 'leftFieldSysSeq,leftFieldCaption,leftFieldDataType',
          targetFields: 'sysSeq,fieldCaption,fieldDataType'
        }
      ),
      new ComponentItem(
        'FirstTabrightFieldLookupComponent',
        FieldNameLookupComponent,
        {
          ConditionObjUrl: '/sysfield',
          targetControls: 'rightFieldSysSeq,rightFieldCaption',
          targetFields: 'sysSeq,fieldCaption'
        }
      ),
      /*---------ForSecondTAb-------------*/
      new ComponentItem(
        'SecondTableftFieldLookupComponent',
        FieldNameLookupComponent,
        {
          ConditionObjUrl: '/sysfield',
          targetControls:
            'leftFieldSysSeq,leftFieldCaption,leftFieldDataType,isNextFieldisLookup',
          targetFields: 'sysSeq,fieldCaption,fieldDataType,parent'
        }
      ),
      new ComponentItem('CPLookup', CounterpartyLookupComponent, {
        lookupUrl: '/counterparty',
        targetControls: 'SecondFieldSysSeqMeta,SecondFieldNameMeta',
        targetFields: 'sysSeq,cbname'
      }),

      new ComponentItem('PRNTCBOfficeLookup', CounterpartyLookupComponent, {
        lookupUrl: '/counterparty',
        targetControls: 'SecondFieldSysSeqMeta,SecondFieldNameMeta',
        targetFields: 'sysSeq,cbname'
      }),

      new ComponentItem('CustLookup', CounterpartyLookupComponent, {
        lookupUrl: '/counterparty',
        targetControls: 'SecondFieldSysSeqMeta,SecondFieldNameMeta',
        targetFields: 'sysSeq,cbname'
      }),

      new ComponentItem('SITELookup', SiteLookupComponent, {
        lookupUrl: '/site',
        targetControls: 'SecondFieldSysSeqMeta,SecondFieldNameMeta',
        targetFields: 'sysSeq,siteName'
      }),
      new ComponentItem('DCRLookup', CountryLookupComponent, {
        lookupUrl: '/country',
        targetControls: 'SecondFieldSysSeqMeta,SecondFieldNameMeta',
        targetFields: 'sysSeq,ctryName'
      }),
      new ComponentItem('ICRLookup', CountryLookupComponent, {
        lookupUrl: '/country',
        targetControls: 'SecondFieldSysSeqMeta,SecondFieldNameMeta',
        targetFields: 'sysSeq,ctryName'
      }),
      new ComponentItem('PRODLookup', ProductLookupComponent, {
        lookupUrl: '/product',
        targetControls: 'SecondFieldSysSeqMeta,SecondFieldNameMeta',
        targetFields: 'sysSeq,productName'
      }),
      new ComponentItem('PRODCatLookup', ProductTypeLookupComponent, {
        lookupUrl: '/producttype',
        targetControls: 'SecondFieldSysSeqMeta,SecondFieldNameMeta',
        targetFields: 'sysSeq,productTypeName'
      }),
      new ComponentItem('CULookup', CuLookupComponent, {
        lookupUrl: '/cu',
        targetControls: 'SecondFieldSysSeqMeta,SecondFieldNameMeta',
        targetFields: 'sysSeq,cuName'
      }),
      new ComponentItem('GOODSLookup', GoodsLookupComponent, {
        lookupUrl: '/goods',
        targetControls: 'SecondFieldSysSeqMeta,SecondFieldNameMeta',
        targetFields: 'sysSeq,gdsName'
      }),
      new ComponentItem('APPLookup', ApplicantLookupComponent, {
        lookupUrl: '/applicant',
        targetControls: 'SecondFieldSysSeqMeta,SecondFieldNameMeta',
        targetFields: 'sysSeq,appName'
      }),
      new ComponentItem('BENELookup', BeneficiaryLookupComponent, {
        lookupUrl: '/beneficiary',
        targetControls: 'SecondFieldSysSeqMeta,SecondFieldNameMeta',
        targetFields: 'sysSeq,beneName'
      }),
      new ComponentItem('CCYLookup', CurrencyLookupComponent, {
        lookupUrl: '/currency',
        targetControls: 'SecondFieldSysSeqMeta,SecondFieldNameMeta',
        targetFields: 'sysSeq,ccyName'
      }),
      new ComponentItem('SECTORLookup', SectorLookupComponent, {
        lookupUrl: '/sector',
        targetControls: 'SecondFieldSysSeqMeta,SecondFieldNameMeta',
        targetFields: 'sysSeq,sectorName'
      }),
      new ComponentItem('INDUSTLookup', IndustryLookupComponent, {
        lookupUrl: '/industry',
        targetControls: 'SecondFieldSysSeqMeta,SecondFieldNameMeta',
        targetFields: 'sysSeq,indName'
      }),
      new ComponentItem('DCRRegnLookup', RegionLookupComponent, {
        lookupUrl: '/region',
        targetControls: 'SecondFieldSysSeqMeta,SecondFieldNameMeta',
        targetFields: 'sysSeq,regionName'
      }),
      new ComponentItem('ICRUcrLookup', UcrLookupComponent, {
        lookupUrl: '/ucr',
        targetControls: 'SecondFieldSysSeqMeta,SecondFieldNameMeta',
        targetFields: 'sysSeq,ucrDescr'
      }),
      new ComponentItem('COLLATLookup', CollateralLookupComponent, {
        lookupUrl: '/collateral',
        targetControls: 'SecondFieldSysSeqMeta,SecondFieldNameMeta',
        targetFields: 'sysSeq,colName'
      }),
      new ComponentItem('RISKRatingIGLookup', UcrLookupComponent, {
        lookupUrl: '/ucr',
        targetControls: 'SecondFieldSysSeqMeta,SecondFieldNameMeta',
        targetFields: 'sysSeq,ucrDescr'
      }),
      new ComponentItem('PRODTypeLookup', ProductTypeLookupComponent, {
        lookupUrl: '/producttype',
        targetControls: 'SecondFieldSysSeqMeta,SecondFieldNameMeta',
        targetFields: 'sysSeq,productTypeName'
      }),

      new ComponentItem('SYSCOMBO', IncidentalDealIndicatorComponent, {
        lookupUrl: '/IncidentalDealIndicator',
        targetControls: 'SecondFieldSysSeqMeta,SecondFieldNameMeta',
        targetFields: 'cmbId,cmbDesc'
      })
    ];
  }
  ngOnDestroy() {
    // this.obsLookupResultSet.unsubscribe();
    this.lookupResultSet$.unsubscribe();
    this.gConditionAddFormDS = null;
    this.gConditionAddForm.disable();

    ////commentRemoved
  }

  OnInitCond = () => {
    setTimeout(() => {
      this.ngOnInit();
    }, 0);
  };

  closePopupCond() {
    ////commentRemoved
    this.store.dispatch<any>(this.commonActions.hideLookupCond());

    // this.inputLookupData$();
  }

  create = (condType?) => {
    this.submitted = false;
    //this.gConditionAddFormDS.leftFieldDataType
    this.gConditionAddFormDS = new Object() as CreateCondition;

    this.initializeForCreateConditions();

    if (condType !== undefined) {
      ////commentRemoved
      this.gConditionAddFormDS.condType = condType;
      //this.gConditionAddForm.controls['condType'].setValue(condType);
    }
    this.gConditionAddFormDS.isExclusive = '0';
    this.gConditionAddFormDS.condSetSysSeq = this.store.getState().common.csLookupObject.lookupArgs.ConditionSetSysSeq;
    //this.gConditionAddForm.controls['isExclusive'].setValue(0);
    this.initializeForCreateConditions();
    this.conditionListTab1 = this.getconditionListTab1();
    this.conditionListTab2 = this.getconditionListTab2();
    this.conditionListTab3 = this.getconditionListTab3();
    //commentRemoved(this.gConditionAddForm.value);
  };

  initializeForCreateConditions = () => {
    this.gConditionAddForm = this.formBuilder.group({
      sysSeq: [this.gConditionAddFormDS.sysSeq || ''],
      condSetSysSeq: [this.gConditionAddFormDS.condSetSysSeq || ''],
      leftFieldSysSeq: [
        this.gConditionAddFormDS.leftFieldSysSeq || '',
        Validators.required
      ],
      leftFieldCaption: [
        this.gConditionAddFormDS.leftFieldCaption || '',
        Validators.required
      ],
      leftFieldDataType: [this.gConditionAddFormDS.leftFieldDataType || ''],
      rightFieldSysSeq: [this.gConditionAddFormDS.rightFieldSysSeq || ''],
      rightFieldCaption: [this.gConditionAddFormDS.rightFieldCaption || ''],
      compareOperator: [
        this.gConditionAddFormDS.compareOperator || '',
        Validators.required
      ],
      condType: [this.gConditionAddFormDS.condType || ''],
      compareValue: [this.gConditionAddFormDS.compareValue || ''],
      compareValueForDiff: [this.gConditionAddFormDS.compareValueForDiff || ''],
      condDescription: [this.gConditionAddFormDS.condDescription || ''],
      isExclusive: [
        this.gConditionAddFormDS.isExclusive || '',
        Validators.required
      ],
      compareValueDescription: [
        this.gConditionAddFormDS.compareValueDescription || ''
      ],

      SecondFieldSysSeqMeta: [
        this.gConditionAddFormDS.SecondFieldSysSeqMeta || ''
      ],
      SecondFieldNameMeta: [this.gConditionAddFormDS.SecondFieldNameMeta || '']

      // numberAddPopUp: [
      //   this.gConditionAddFormDS.numberAddPopUp || ''
      // ],
    });
  };

  get c() {
    return this.gConditionAddForm.controls;
  }

  getruleTypeList = (): any => {
    return [
      { id: 19, val: 'Portfolio Management-Transaction / Part.Bought' },
      { id: 53, val: ' Portfolio Management  / Distribution' }
    ];
  };

  getqueryRelationList = (): any => {
    return [
      { id: 1, val: 'AND' },
      { id: 2, val: 'OR' }
    ];
  };

  getconditionListTab1 = (): any => {
    //commentRemoved(this.gConditionAddFormDS.leftFieldDataType);
    if (this.gConditionAddFormDS.leftFieldDataType === 'VARCHAR2') {
      this.gConditionAddForm.controls['compareOperator'].setValue('=');
      return [{ id: '=', val: '=' }];
    }

    if (
      this.gConditionAddFormDS.leftFieldDataType === 'DATE' ||
      this.gConditionAddFormDS.leftFieldDataType === 'NUMBER' ||
      this.gConditionAddFormDS.leftFieldDataType === 'BOOLEAN'
    ) {
      this.gConditionAddForm.controls['compareOperator'].setValue('=');
      return [
        { id: '=', val: '=' },
        { id: '>', val: '>' },
        { id: '<', val: '<' },
        { id: '>=', val: '>=' },
        { id: '<=', val: '<=' },
        { id: '<>', val: '<>' }
      ];
    } else {
      return [];
    }
  };
  getconditionListTab2 = (): any => {
    if (
      this.gConditionAddFormDS.leftFieldDataType === 'VARCHAR2' ||
      this.gConditionAddFormDS.leftFieldDataType === 'BOOLEAN'
    ) {
      this.gConditionAddForm.controls['compareOperator'].setValue('IN');
      return [{ id: 'IN', val: 'IN' }];
    }
    if (
      this.gConditionAddFormDS.leftFieldDataType === 'DATE' ||
      this.gConditionAddFormDS.leftFieldDataType === 'NUMBER'
    ) {
      this.gConditionAddForm.controls['compareOperator'].setValue('=');
      return [
        { id: '=', val: '=' },
        { id: '>', val: '>' },
        { id: '<', val: '<' },
        { id: '>=', val: '>=' },
        { id: '<=', val: '<=' },
        { id: '<>', val: '<>' },
        { id: 'BETWEEN', val: 'BETWEEN' }
      ];
    } else {
      return [];
    }
  };
  getconditionListTab3 = (): any => {
    this.gConditionAddForm.controls['compareOperator'].setValue('=');
    return [
      { id: '=', val: '=' },
      { id: '>', val: '>' },
      { id: '<', val: '<' },
      { id: '>=', val: '>=' },
      { id: '<=', val: '<=' },
      { id: '<>', val: '<>' }
    ];
  };

  ShowLookupField(lookupId) {
    this.initializeForCreateConditions();
    //  ;

    this.store.getState().common.csLookupObject.lookupArgs = {
      ruleModeAFSysSeq: this.store.getState().common.csDetailData[0]
        .rulModAppSysSeq
      // ruleModeAFSysSeq: 19
    };
    if (this.store.getState().common.inputData.actionUrl === '/externallimit') {
      this.store.getState().common.csLookupObject.lookupArgs = {
        ruleModeAFSysSeq: 54
      };
    }
    if (this.store.getState().common.inputData.actionUrl === '/internallimit') {
      this.store.getState().common.csLookupObject.lookupArgs = {
        ruleModeAFSysSeq: 55
      };
    }

    this.ShowLookup(
      lookupId,
      this.store.getState().common.csLookupObject.lookupArgs
    );
    this.SecondFieldNameArray1 = new Array();
    this.SecondFieldNameArray2 = new Array();
    // this.isTenorEnabled(this.gDetailForm.controls['isTenorSelected'].value);
  }

  ShowLookupFieldRight(lookupId) {
    //  ;
    this.submitted = true;
    //commentRemoved(this.gConditionAddForm.RuleType);

    this.gConditionAddForm.get('compareValueDescription').clearValidators();
    this.gConditionAddForm
      .get('compareValueDescription')
      .updateValueAndValidity();

    this.gConditionAddForm.get('rightFieldCaption').clearValidators();
    this.gConditionAddForm.get('rightFieldCaption').updateValueAndValidity();

    this.gConditionAddForm.get('compareValueForDiff').clearValidators();
    this.gConditionAddForm.get('compareValueForDiff').updateValueAndValidity();

    if (this.gConditionAddForm.invalid) {
      return;
    }
    this.store.getState().common.csLookupObject.lookupArgs = {
      ruleModeAFSysSeq: this.store.getState().common.csDetailData[0]
        .rulModAppSysSeq
    };
    if (this.store.getState().common.inputData.actionUrl === '/externallimit') {
      this.store.getState().common.csLookupObject.lookupArgs = {
        ruleModeAFSysSeq: 54
      };
    }
    if (this.store.getState().common.inputData.actionUrl === '/internallimit') {
      this.store.getState().common.csLookupObject.lookupArgs = {
        ruleModeAFSysSeq: 55
      };
    }
    this.ShowLookup(
      lookupId,
      this.store.getState().common.csLookupObject.lookupArgs
    );

    // this.isTenorEnabled(this.gDetailForm.controls['isTenorSelected'].value);
  }

  conditionSubTabs = e => {
    //commentRemoved(e);
    this.tabID = e.itemData.id;
    // this.gConditionAddFormDS();
    // this.gConditionAddFormDS.condType = e.itemData.id;
    this.create(e.itemData.id);
    // this.initializeForCreateConditions();
  };

  // -----------------------Normallookup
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

    // this.appState.setInputLookupData('actionUrl', componentItem.data.actionUrl);
    // this.SetCommonStoreObject('LookupParams', 'csLookupParamsObject', 'lookupUrl', componentItem.data.actionUrl);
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

  ShowLookup = (lookupId: string, lookupArgs: any = {}) => {
    this.store.dispatch<any>(this.commonActions.showLookup());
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

  updateTargetInfo = e => {
    // ////commentRemoved
    const targetControls = e.element.attributes['targetControls'].value.split(
      ','
    );
    const targetFields = e.element.attributes['targetFields'].value.split(',');
    const that = this;
    let i = 0;

    targetControls.forEach(element => {
      that.gConditionAddFormDS[element.trim()] =
        e.itemData[targetFields[i].trim()];
      i++;
    });
  };

  UpdateDataSet = (dataSet, lookupData): any => {
    //////commentRemoved
    if (this.gConditionAddForm) {
      dataSet = this.gConditionAddForm.value;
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
  // ----------------end
  getEMconditionList = (): any => {
    return [
      { text: 'Match Condition', id: 0 },
      { text: 'Exclusive Condition', id: 1 }
    ];
  };

  isEMcondition = e => {
    ////commentRemoved
    this.gConditionAddForm.compareOperator = e.value;
  };

  showruleTypeList = e => {
    ////commentRemoved
    this.gConditionAddForm.RuleType = e.value;
  };

  fieldVsFieldSecondPopupCond = (dataType, NextLookupCompo) => {
    if (dataType === 'DATE') {
      this.datePopup = true;
      this.booleanPopup = false;
      this.numberPopup = false;
      this.lookup = false;
    }
    if (dataType === 'NUMBER') {
      this.datePopup = false;
      this.booleanPopup = false;
      this.numberPopup = true;
      this.lookup = false;
    }
    if (dataType === 'BOOLEAN') {
      this.datePopup = false;
      this.booleanPopup = true;
      this.numberPopup = false;
      this.lookup = false;
    }
    if (dataType === 'VARCHAR2') {
      this.datePopup = false;
      this.booleanPopup = false;
      this.numberPopup = false;
      this.lookup = true;
      this.lookupValue = NextLookupCompo;
    }
  };

  ShowLookupFieldCompo = () => {
    this.submitted = true;
    //commentRemoved(this.gConditionAddForm.RuleType);
    this.gConditionAddForm.get('compareValueDescription').clearValidators();
    this.gConditionAddForm
      .get('compareValueDescription')
      .updateValueAndValidity();
    if (this.gConditionAddForm.invalid) {
      return;
    }
    this.i = 0;
    if (this.lookupValue === 'SYSCOMBO') {
      this.store.getState().common.csLookupObject.lookupArgs = {
        tblId: 2010,
        feldId: 0,
        searchedText: ''
      };
    } else {
      this.store.getState().common.csLookupObject.lookupArgs = {
        searchedText: ''
      };
    }

    this.ShowLookup(
      this.lookupValue,
      this.store.getState().common.csLookupObject.lookupArgs
    );
  };

  removeCondition = () => {
    //commentRemoved(this.valueForDelt);
    if (this.valueForDelt === '' || undefined || null) {
      ////commentRemoved
      return;
    }
    this.SecondFieldNameArray1.splice(this.valueForDelt, 1);
    this.SecondFieldNameArray2.splice(this.valueForDelt, 1);
    this.valueForDelt = '';

    //this.SecondFieldNameArray1.pop();
    //this.SecondFieldNameArray2.pop();
  };

  numberPopupFun = () => {
    this.submitted = true;
    //commentRemoved(this.gConditionAddForm.RuleType);
    this.gConditionAddForm.get('compareValueDescription').clearValidators();
    this.gConditionAddForm
      .get('compareValueDescription')
      .updateValueAndValidity();
    if (this.gConditionAddForm.invalid) {
      return;
    }
    ////commentRemoved
    this.numberInputPopUp = true;
  };
  booleanPopupFun = () => {
    this.submitted = true;
    //commentRemoved(this.gConditionAddForm.RuleType);
    this.gConditionAddForm.get('compareValueDescription').clearValidators();
    this.gConditionAddForm
      .get('compareValueDescription')
      .updateValueAndValidity();
    if (this.gConditionAddForm.invalid) {
      return;
    }
    this.booleanInputPopUp = true;
  };
  closenumberPopupFun = () => {
    this.numberInputPopUp = false;
  };
  closebooleanPopupFun = () => {
    this.booleanInputPopUp = false;
  };

  getbooleanSource = (): any => {
    return [
      { id: '1', val: 'True' },
      { id: '0', val: 'False' }
    ];
  };
  saveCond = () => {
    this.submitted = true;
    //commentRemoved(this.SecondFieldNameArray1);
    //commentRemoved(this.SecondFieldNameArray2);

    this.SecondFieldNameArray1.forEach(element2 => {
      if (this.gConditionAddForm.controls['compareValue'].value === '') {
        this.gConditionAddForm.controls['compareValue'].setValue(element2);
      } else {
        this.gConditionAddForm.controls['compareValue'].setValue(
          this.gConditionAddForm.controls['compareValue'].value +
            ' , ' +
            element2
        );
      }
    });

    this.SecondFieldNameArray2.forEach(element3 => {
      if (
        this.gConditionAddForm.controls['compareValueDescription'].value === ''
      ) {
        this.gConditionAddForm.controls['compareValueDescription'].setValue(
          element3
        );
      } else {
        this.gConditionAddForm.controls['compareValueDescription'].setValue(
          this.gConditionAddForm.controls['compareValueDescription'].value +
            ' , ' +
            element3
        );
      }
    });

    ////commentRemoved['condType'].value);
    switch (this.gConditionAddForm.controls['condType'].value) {
      case 1:
        ////commentRemoved1');
        this.gConditionAddForm
          .get('rightFieldCaption')
          .setValidators([Validators.required]);
        this.gConditionAddForm
          .get('rightFieldCaption')
          .updateValueAndValidity();

        break;

      case 2:
        ////commentRemoved2');
        this.gConditionAddForm
          .get('compareValueDescription')
          .setValidators([Validators.required]);
        this.gConditionAddForm
          .get('compareValueDescription')
          .updateValueAndValidity();

        break;

      case 3:
        ////commentRemoved3');
        this.gConditionAddForm
          .get('rightFieldCaption')
          .setValidators([Validators.required]);
        this.gConditionAddForm
          .get('rightFieldCaption')
          .updateValueAndValidity();

        this.gConditionAddForm
          .get('compareValueForDiff')
          .setValidators([Validators.required]);
        this.gConditionAddForm
          .get('compareValueForDiff')
          .updateValueAndValidity();

        break;
    }
    //commentRemoved(this.gConditionAddForm.value);
    if (this.gConditionAddForm.invalid) {
      return;
    }

    this.gConditionAddFormDS = this.gConditionAddForm.value;
    this.store.dispatch<any>(
      this.conditionActions.conditionAdd(this.gConditionAddFormDS)
    );

    //commentRemoved(this.gConditionAddForm.value);
    this.submitted = false;

    this.closePopupCond();
  };

  numberAdd = () => {
    if (this.numberAddPopUp !== undefined || this.numberAddPopUp !== null) {
      this.SecondFieldNameArray1.push(this.numberAddPopUp);
      this.SecondFieldNameArray2.push(this.numberAddPopUp);
      this.numberInputPopUp = false;
    }
  };

  booleanAdd = () => {
    ////commentRemoved
    if (this.booleanAddPopUp !== undefined || this.booleanAddPopUp !== null) {
      this.SecondFieldNameArray1[0] = this.booleanAddPopUp === 'True' ? 1 : 0;
      this.SecondFieldNameArray2[0] = this.booleanAddPopUp;
      // this.SecondFieldNameArray1[0].push(this.booleanAddPopUp === 'True' ? 1 : 0);
      // this.SecondFieldNameArray2[0].push(this.booleanAddPopUp);
      this.booleanInputPopUp = false;
    }
  };

  onselectcompareValueDescriptionfield(e) {
    //commentRemoved(e);
    this.valueForDelt = e.target.selectedIndex;
  }
}
