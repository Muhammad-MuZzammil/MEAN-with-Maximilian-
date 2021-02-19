import { Component, OnInit, ComponentFactoryResolver } from '@angular/core';
import { DetailComponent } from 'app/modules/common/components/CoreScripts/detail.component';

import { NgRedux, select } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { DialogService } from 'app/modules/common/services/dialog.service';
import { FormBuilder, Validators } from '@angular/forms';
import { ComponentItem } from 'app/modules/common/components/Host/component-host-item';
import { CurrencyLookupComponent } from 'app/modules/setup/components/currency/currency-lookup/currency-lookup.component';
import { LegalentityLookupComponent } from 'app/modules/setup/components/legalentity/legalentity-lookup/legalentity-lookup.component';

import { Portfoliocaps } from '../portfoliocaps';
//import { lac } from '../../lac/lac.component';
import { CurrencyDirectiveFunctions } from 'app/modules/common/directives/currency-directive-functions';
import { PortfoliocapsDetailAllocationsetupComponent } from '../portfoliocaps-detail-allocationsetup/portfoliocaps-detail-allocationsetup.component';
import { TaskConstant } from 'app/modules/common/enums-constants/task-const.const';
@Component({
  selector: 'corr-portfoliocaps-detail',
  templateUrl: './portfoliocaps-detail.component.html',
  styleUrls: []
})
export class PortfoliocapsDetailComponent extends DetailComponent<Portfoliocaps>
  implements OnInit {
  cgTargetControls: any;
  cgTargetFields: any;
  @select(['sysParams', 'sysParamsDetailData']) sysParams$;
  allocationSetupLookup: any;
  lookupControlsMap = {};

  portfolioCapTypeList: any;
  ConditionSetOperatorList: any;
  prodTypeList: any;

  directiveValues: any;
  formatvalues: any = {};

  sbcCode: any;
  sbcRate: any;

  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public route: ActivatedRoute,
    public dialogService: DialogService,
    private formBuilder: FormBuilder,
    private currencyDirectiveFunctions: CurrencyDirectiveFunctions
  ) {
    super(store, commonActions, componentFactoryResolver, router, route);
    this.gObjName = 'portfoliocaps';
  }

  ngOnInit() {
    this.directiveValues = ['ccyRate'];

    this.portfolioCapTypeList = this.getportfolioCapTypeList();
    this.ConditionSetOperatorList = this.getConditionSetOperatorList();
    this.prodTypeList = this.getprodTypeList();

    this.cgTargetControls = 'uCRReviewDate, noDyzToExtTenor';
    this.cgTargetFields = 'sysSeq, cpCode, cpName';
    this.lookupControlsMap['allocationSetupLookup'] = [
      this.cgTargetControls,
      this.cgTargetFields
    ];
    this.lookupComponents = [
      new ComponentItem(
        'allocationSetupLookup',
        PortfoliocapsDetailAllocationsetupComponent,
        {
          lookupUrl: '/producttype',
          targetControls: this.cgTargetControls,
          targetFields: this.cgTargetFields
        }
      ),
      new ComponentItem('ccyLookup', CurrencyLookupComponent, {
        lookupUrl: '/currency',
        targetControls: 'ccySysSeq, ccyCode, ccyRate',
        targetFields: 'sysSeq, ccyCode, avgRate'
      }),
      new ComponentItem('LELookup', LegalentityLookupComponent, {
        lookupUrl: '/legalentity',
        targetControls: 'leSysSeq, leName',
        targetFields: 'sysSeq, leName'
      })
      // new ComponentItem('Lookup', lac, {
      //   lookupUrl: '/legalentity',
      //   targetControls: 'leSysSeq, leName',
      //   targetFields: 'sysSeq, leName'
      // })
    ];

    this.initializeDataSet();
    this.getDetail();

    this.sysParams$.subscribe(data => {
      this.sbcCode = data.sbcCode;
      this.sbcRate = this.currencyDirectiveFunctions.localizeAmount(
        data.avgRate,
        2
      );
      // this.gDetailForm.controls['ccySysSeq'].setValue(data.sbc);
      // this.gDetailForm.controls['ccyCode'].setValue(data.sbcCode);
      // this.gDetailForm.controls['ccyRate'].setValue(this.currencyDirectiveFunctions.localizeAmount(data.avgRate , 2));
    });
  }

  getDetail = () => {
    if (this.store.getState().common.inputData.sysSeq !== 0) {
      // this.cbLimitInfo = true;
      this.allocationSetupLookup = false;
      this.store.dispatch<any>(this.commonActions.getDetail(this.constructor));
    } else {
      this.allocationSetupLookup = true;
      this.create();
    }
  };

  initializeDataSet = () => {
    this.gDetailForm = this.formBuilder.group({
      sysSeq: [this.gDetailDS.sysSeq || 0],
      ccyRate: [
        // this.currencyDirectiveFunctions.localizeAmount(
        //   this.gDetailDS.ccyRate,
        //   2
        // ) || ''

        this.gDetailDS.ccyRate || ''
      ],
      ccySysSeq: [this.gDetailDS.ccySysSeq || ''],
      ccyCode: [this.gDetailDS.ccyCode || '', Validators.required],
      cuSysSeq: [this.gDetailDS.cuSysSeq || ''],
      cuName: [this.gDetailDS.cuName || ''],
      isProcessRequired: [this.gDetailDS.isProcessRequired || 0],
      leSysSeq: [this.gDetailDS.leSysSeq || ''],
      leName: [this.gDetailDS.leName || '', Validators.required],
      portfolioCode: [this.gDetailDS.portfolioCode || '', Validators.required],
      portfolioName: [this.gDetailDS.portfolioName || ''],
      rulModAppSysSeq: [
        this.gDetailDS.rulModAppSysSeq || 19,
        Validators.required
      ],
      ruleModeAppName: [this.gDetailDS.ruleModeAppName || ''],
      status: [this.gDetailDS.status || ''],
      statusDescr: [this.gDetailDS.statusDescr || ''],
      useExposureOf: [this.gDetailDS.useExposureOf || 0],
      versionNo: [this.gDetailDS.versionNo || ''],
      whereClause: [this.gDetailDS.whereClause || ''],
      whereClauseDescr: [this.gDetailDS.whereClauseDescr || ''],
      conditionSetOperator: [
        this.gDetailDS.conditionSetOperator || '',
        Validators.required
      ],

      prodType: [this.gDetailDS.prodType || 1]
    });
  };

  getportfolioCapTypeList = (): any => {
    return [
      { id: 19, val: 'Transaction' },
      { id: 23, val: 'Part.Bought' }
    ];
  };

  getConditionSetOperatorList = (): any => {
    return [
      { id: 'AND', val: 'AND' },
      { id: 'OR', val: 'OR' }
    ];
  };

  getprodTypeList = (): any => {
    return [{ id: 1, val: 'Trade Risk' }];
  };

  ShowLookupLegalEntity = (lookupId: string) => {
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.gDetailForm.controls['leName'].value
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(
      lookupId,
      this.store.getState().common.csLookupObject.lookupArgs
    );
  };

  ShowLookupccy = (lookupId: string) => {
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.gDetailForm.controls['ccyCode'].value
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(
      lookupId,
      this.store.getState().common.csLookupObject.lookupArgs
    );
  };

  create = () => {
    this.store.dispatch<any>(this.commonActions.isNewRecord(true));

    this.gDetailDS = new Object() as Portfoliocaps;
    this.allocationSetupLookup = true;
    this.initializeDataSet();

    this.sysParams$.subscribe(data => {
      this.sbcCode = data.sbcCode;
      this.sbcRate = this.currencyDirectiveFunctions.localizeAmount(
        data.avgRate,
        2
      );
      this.gDetailForm.controls['ccySysSeq'].setValue(data.sbc);
      this.gDetailForm.controls['ccyCode'].setValue(data.sbcCode);
      this.gDetailForm.controls['ccyRate'].setValue(
        //data.avgRate
        this.currencyDirectiveFunctions.localizeAmount(data.avgRate, 2)
      );
    });
  };

  onSubmit(e) {
    if (e !== undefined && e === 'save') {
      this.submitted = true;
      if (this.gDetailForm.invalid) {
        return;
      }

      this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
      this.gDetailDS = this.gDetailForm.value;
      this.save();
      this.allocationSetupLookup = false;
      this.submitted = false;

      return;
    }
    switch (this.gActionSelected) {
      case this.corrLocalize(TaskConstant.SAVE):
        this.submitted = true;
        if (this.gDetailForm.invalid) {
          return;
        }
        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        this.gDetailDS = this.gDetailForm.value;

        this.save();
        this.allocationSetupLookup = false;
        this.submitted = false;
        break;

      case this.corrLocalize(TaskConstant.UPDATE):
        this.submitted = true;
        if (this.gDetailForm.invalid) {
          return;
        }
        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        this.gDetailDS = this.gDetailForm.value;

        this.update();
        this.allocationSetupLookup = false;
        this.submitted = false;
        break;

      default:
        this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        this.goSelectedAction();
        break;
    }
  }

  //   onSubmit(e) {
  //     let values = ['ccyRate'];
  //     values.forEach(element => {
  //       this.currencyDirectiveFunctions.savePreviousValues(
  //         element,
  //         this.formatvalues,
  //         this.gDetailForm
  //       );
  //     });
  //     //commentRemoved(this.gDetailForm);
  // // ;
  //     super.onSubmit(e);
  //     this.commonActions.resetTheValues(this.formatvalues, this.gDetailForm);
  //   }
}
