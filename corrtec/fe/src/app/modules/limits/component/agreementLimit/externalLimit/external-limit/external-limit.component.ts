import { Component, OnInit, ComponentFactoryResolver } from '@angular/core';

import { NgRedux, select } from '@angular-redux/store';

import { Router, ActivatedRoute } from '@angular/router';
import { FormBuilder, Validators } from '@angular/forms';
import { DecimalPipe } from '@angular/common';

import { CoreComponent } from 'app/modules/common/components/CoreScripts/core.component';
import { CommonActions } from 'app/appstore/common/common.actions';
import { DynamicLookupComponent } from 'app/modules/common/components/Lookups/dynamic-lookup.component';
import { ComponentItem } from 'app/modules/common/components/Host/component-host-item';
import { CounterpartyLookupComponent } from 'app/modules/setup/components/counterparty/counterparty-lookup/counterparty-lookup.component';
import { AgreementLimitsActions } from 'app/appstore/limit/agreementLimit/agreementlimits.actions';
import { ConditionsAsLookupComponent } from 'app/modules/businesspolicy/components/conditions/conditions-as-lookup/conditions-as-lookup.component';
import { ConditionActions } from 'app/appstore/condition/condition.actions';
import {
  CurrencyDirectiveFunctions,
  localizeData
} from 'app/modules/common/directives/currency-directive-functions';

import {
  ExternalLimitAllocationSetup,
  ExternallimitPriv
} from '../externalLimitAllocationSetup';
import { ExternalInternalBaseComponent } from '../../external-internal-base.component';
import { LimitForLookupComponent } from '../../limit-for-lookup/limit-for-lookup.component';

@Component({
  selector: 'corr-external-limit',
  templateUrl: './external-limit.component.html',
  styleUrls: ['./external-limit.component.scss']
})
export class ExternalLimitComponent
  extends ExternalInternalBaseComponent<ExternalLimitAllocationSetup>
  implements OnInit {
  @select(['agrmntLmt', 'extrnlLmtAlcGridData']) extrnlLmtAlcGrid$;
  @select(['agrmntLmt', 'extrnlLmtAlcDetailData']) extrnlLmtAlcDetail$;

  @select(['condition', 'conditionSetGrid']) conditionSetGrid$;

  dataset1: any;

  gexternalLimitAllocationListDS: any;
  obsexternalLimitAllocationListDS;

  //obsexternalLimitAllocationDS;

  cpTargetControls;
  cpTargetFields;

  UWGridDS;
  obsUWGridDS;

  ConditionSetGridData;

  directiveValues: any;
  externalLimitVlauesChange: any = {};
  localizeData: any;
  amountValues: any;
  amountValuescondset: any;

  constructor(
    public store: NgRedux<any>,
    public router: Router,
    public activatedRoute: ActivatedRoute,
    public componentFactoryResolver: ComponentFactoryResolver,
    private formBuilder: FormBuilder,
    public commonActions: CommonActions,
    public agreementLimitsActions: AgreementLimitsActions,
    public externallimitPriv: ExternallimitPriv,
    public conditionActions: ConditionActions,
    private currencyDirectiveFunctions: CurrencyDirectiveFunctions,
    public decimalPipe: DecimalPipe
  ) {
    super(
      store,
      router,
      activatedRoute,
      componentFactoryResolver,
      commonActions,
      agreementLimitsActions,
      1031,
      externallimitPriv
    );
    // this.amountValues = {
    //   allocationAmt: 2,
    //   allocationAmtCV: 2,
    //   blockAmtCV: 2,
    //   utilizeAmtCV: 2,
    //   availableAmt: 2,
    //   submitAmtCV: 2
    // };

    // this.amountValuescondset = {
    //   allocationAmt: 2,
    //   allocationAmtCV: 2,
    //   blkAmtCV: 2,
    //   utlzAmtCV: 2,
    //   availAmtCV: 2,
    //   submitAmtCV: 2
    // }

    this.localizeData = localizeData;

    this.dataset1 = [{ a: 1, b: 2 }];

    this.conditionSetGrid$.subscribe(data => {
      // this.ConditionSetGridData = data;
      this.ConditionSetGridData = this.localizeData(
        data,
        this.amountValuescondset
      );
      ////commentRemoved
    });

    this.obsexternalLimitAllocationListDS = this.extrnlLmtAlcGrid$.subscribe(
      data => {
        //  this.gexternalLimitAllocationListDS = data;
        this.gexternalLimitAllocationListDS = this.localizeData(
          data,
          this.amountValues
        );
        ////commentRemoved
      }
    );

    this.obsexternalLimitAllocationDS = this.extrnlLmtAlcDetail$.subscribe(
      data => {
        if (data !== null) {
          // debugger;
          ////commentRemoved
          this.AllocationSetupFormDS = data;
          this.initializeDataSet();
          this.gActionDS = this.getChileSelectActions(data.status);

          this.ruleCondButtonDisable = false;

          this.isLookupLinkEnabledCP = true;
          // if (
          //   this.store.getState().common.inputData.actionUrl ===
          //   '/externallimit'
          // ) {
          //   this.store.dispatch<any>(
          //     this.conditionActions.getConditionSetGrid()
          //   );
          // }
        }
      }
    );
  }

  ngOnInit() {
    this.store.dispatch<any>(
      this.commonActions.setLookupParamData(
        'lookupResultSet',
        'lookupResultSet'
      )
    );
    this.amountValues = [
      'allocationAmt',
      'allocationAmtCV',
      'blockAmtCV',
      'utilizeAmtCV',
      'availableAmt',
      'submitAmtCV'
    ];

    this.amountValuescondset = [
      'allocationAmt',
      'allocationAmtCV',
      'blkAmtCV',
      'utlzAmtCV',
      'availAmtCV',
      'submitAmtCV',
      'cummAlloc',
      'cummAllocCV'
    ];

    this.directiveValues = ['allocationAmt', 'allocationAmtCV'];
    this.store.dispatch<any>(
      this.agreementLimitsActions.getexternalLimitAllocationGrid()
    );
    this.store.dispatch<any>(this.conditionActions.getConditionSetGrid());
    ////commentRemoved
    this.create();

    this.cpTargetControls =
      'uwSysSeq, cbCode, codeValueSysSeq, codeValue, codeValueDesc';
    this.cpTargetFields = 'sysSeq, cbname, sysSeq, cbcode, cbname';
    this.lookupComponents = [
      new ComponentItem('counterparty', CounterpartyLookupComponent, {
        lookupUrl: '/internallimit/',
        additionalUrl:
          this.store.getState().common.inputData.sysSeq +
          '/cbUnderwriterlookupexternal',
        targetControls: this.cpTargetControls,
        targetFields: this.cpTargetFields
      }),
      new ComponentItem('Condition', ConditionsAsLookupComponent, {
        lookupUrl: '',
        targetControls: '',
        targetFields: ''
      })
    ];
  }

  initializeDataSet = () => {
    this.AllocationSetupForm = this.formBuilder.group({
      sysSeq: [this.AllocationSetupFormDS.sysSeq || 0],
      agreementSysSeq: [
        this.AllocationSetupFormDS.agreementSysSeq || '',
        Validators.required
      ],
      uwSysSeq: [this.AllocationSetupFormDS.uwSysSeq || ''],
      cbCode: [this.AllocationSetupFormDS.cbCode || '', Validators.required],
      allocationAmt: [
        this.currencyDirectiveFunctions.localizeAmount(
          this.AllocationSetupFormDS.allocationAmt,
          2
        ) || '',
        Validators.required
      ],

      allocationAmtCV: [
        this.currencyDirectiveFunctions.localizeAmount(
          this.AllocationSetupFormDS.allocationAmtCV,
          2
        ) || '',
        Validators.required
      ],

      // globalAllocAmt: [
      //   this.currencyDirectiveFunctions.localizeAmount(
      //     this.AllocationSetupFormDS.globalAllocAmt,
      //     2
      //   ) || '',
      //   Validators.required
      // ],

      // globalAllocAmtCV: [
      //   this.currencyDirectiveFunctions.localizeAmount(
      //     this.AllocationSetupFormDS.globalAllocAmtCV,
      //     2
      //   ) || '',
      //   Validators.required
      // ],

      lmtEntity: [this.AllocationSetupFormDS.lmtEntity || ''],
      limitKey: [this.AllocationSetupFormDS.limitKey || ''],
      limitName: [this.AllocationSetupFormDS.limitName || ''],
      utilizeAmtCV: [this.AllocationSetupFormDS.utilizeAmtCV || ''],
      blockAmtCV: [this.AllocationSetupFormDS.blockAmtCV || ''],
      hierarchy: [this.AllocationSetupFormDS.hierarchy || ''],
      submitAmtCV: [this.AllocationSetupFormDS.submitAmtCV || ''],
      isAutoCreated: [this.AllocationSetupFormDS.isAutoCreated || ''],

      limitState: [this.AllocationSetupFormDS.limitState || ''],

      parentSysSeq: [this.AllocationSetupFormDS.parentSysSeq || ''],
      availableAmt: [this.AllocationSetupFormDS.availableAmt || ''],
      status: [this.AllocationSetupFormDS.status || ''],
      versionNo: [this.AllocationSetupFormDS.versionNo || ''],

      code: [this.AllocationSetupFormDS.code || 'LT,UW'],
      codeValueSysSeq: [this.AllocationSetupFormDS.codeValueSysSeq || ''],
      codeValue: [this.AllocationSetupFormDS.codeValue || ''],
      codeValueDesc: [this.AllocationSetupFormDS.codeValueDesc || '']
    });
  };

  loadData(e) {
    //commentRemoved(e);
    if (e.data.cbCode === 'EXTERNALSB') {
      return;
    }
    this.store.dispatch<any>(
      this.agreementLimitsActions.getexternalLimitAllocationDetail(
        e.data.sysSeq
      )
    );

    this.ruleCondButtonDisable = false;
    this.isLookupLinkEnabledCP = true;
  }

  showlookupCp = (lookupId: string) => {
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.AllocationSetupForm.controls['cbCode'].value
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(
      lookupId,
      this.store.getState().common.csLookupObject.lookupArgs
    );
  };

  allocationAmtCVcalc() {
    this.AllocationSetupForm.controls['allocationAmtCV'].setValue(
      this.currencyDirectiveFunctions.convertToSimpleValue(
        this.AllocationSetupForm.controls['allocationAmt'].value
      ) /
        this.currencyDirectiveFunctions.convertToSimpleValue(
          this.agreementLimitCurrencyRate
        )
    );
  }

  // globalAllocationAmtCVcalc() {
  //   this.AllocationSetupForm.controls['globalAllocAmtCV'].setValue(
  //     this.currencyDirectiveFunctions.convertToSimpleValue(
  //       this.AllocationSetupForm.controls['globalAllocAmt'].value
  //     ) /
  //       this.currencyDirectiveFunctions.convertToSimpleValue(
  //         this.agreementLimitCurrencyRate
  //       )
  //   );
  // }

  /*****************************submit******************************************** */

  onSubmit = e => {
    let values = ['allocationAmt', 'allocationAmtCV'];

    values.forEach(element => {
      this.currencyDirectiveFunctions.savePreviousValues(
        element,
        this.externalLimitVlauesChange,
        this.AllocationSetupForm
      );
    });
    //commentRemoved(e);
    switch (e.itemData.prvValue) {
      case 1070:
        this.submitted = true;

        if (this.AllocationSetupForm.invalid) {
          this.resetValues();
          return;
        }
        // this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        this.AllocationSetupFormDS = this.AllocationSetupForm.value;

        this.AllocationSetupFormDS.codeValueSysSeq =
          '23,' + this.AllocationSetupFormDS.codeValueSysSeq;
        this.AllocationSetupFormDS.codeValue =
          'EXTERNALSB,' + this.AllocationSetupFormDS.codeValue;
        this.AllocationSetupFormDS.codeValueDesc =
          'FACILITY AGREEMENT LIMIT (EXTERNAL),' +
          this.AllocationSetupFormDS.codeValueDesc;

        //commentRemoved(this.AllocationSetupFormDS);
        this.save(this.AllocationSetupFormDS);
        this.submitted = false;

        break;

      case 1080:
        // debugger;
        console.log(this.AllocationSetupForm.value);
        if (this.AllocationSetupForm.invalid) {
          this.resetValues();
          return;
        }

        //  this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        this.AllocationSetupFormDS = this.AllocationSetupForm.value;

        // this.AllocationSetupFormDS.codeValueSysSeq =
        //   '23,' + this.AllocationSetupFormDS.codeValueSysSeq;
        // this.AllocationSetupFormDS.codeValue =
        //   'EXTERNALSB,' + this.AllocationSetupFormDS.codeValue;
        // this.AllocationSetupFormDS.codeValueDesc =
        //   'FACILITY AGREEMENT LIMIT (EXTERNAL),' +
        //   this.AllocationSetupFormDS.codeValueDesc;

        // debugger;

        this.update(this.AllocationSetupFormDS);

        this.submitted = false;

        break;

      case 1090:
        this.delete(
          this.AllocationSetupFormDS.sysSeq,
          this.AllocationSetupFormDS.versionNo
        );
        this.create();
        break;

      case 2010:
        if (this.AllocationSetupForm.invalid) {
          this.resetValues();
          return;
        }

        //  this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        this.AllocationSetupFormDS = this.AllocationSetupForm.value;

        this.verify(
          this.AllocationSetupFormDS.sysSeq,
          this.AllocationSetupFormDS.versionNo
        );
        //this.create();
        break;

      case 2030:
        if (this.AllocationSetupForm.invalid) {
          this.resetValues();
          return;
        }

        //  this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        this.AllocationSetupFormDS = this.AllocationSetupForm.value;

        this.revertChanges(
          this.AllocationSetupFormDS.sysSeq,
          this.AllocationSetupFormDS.versionNo
        );
        //this.create();
        break;

      case -1:
        this.create();
        break;

      case -9999:
        this.store.dispatch<any>(this.commonActions.isNewRecord(true));
        this.showGrid();
        this.store.dispatch<any>(this.commonActions.isNewRecord(false));
        this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        break;

      default:
        this.resetValues();
        this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        this.gActionDS = this.getChileSelectActions(undefined);
        break;
    }
    // this.resetValues();
  };
  resetValues() {
    this.currencyDirectiveFunctions.resetTheValues(
      this.externalLimitVlauesChange,
      this.AllocationSetupForm
    );
  }
}
