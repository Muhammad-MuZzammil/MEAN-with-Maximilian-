import {
  Component,
  OnInit,
  ComponentFactoryResolver,
  ViewChild
} from '@angular/core';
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
import { AccordianItemComponent } from 'app/modules/common/components/accordian-item/accordian-item.component';
import { DxDataGridComponent } from 'devextreme-angular';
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
  @ViewChild(DxDataGridComponent) dataGrid: DxDataGridComponent;
  allocationSetupLookup: any;
  lookupControlsMap = {};

  portfolioCapTypeList: any;
  ConditionSetOperatorList: any;
  prodTypeList: any;

  directiveValues: any;
  formatvalues: any = {};

  sbcCode: any;
  sbcRate: any;
  selectindex = '0'; //accordian variable
  isShowAccordianItem: boolean = false;
  isHidden = true; // accordian variable
  isExpand = false; // accordian variable
  isMultiple = false; // accordian variable
  isCollapsible = true; // accordian variable
  boolOffice = false; // accordian variable
  showAccordian = false; // accordian variable
  @select(['common', 'isNewRecord']) isNewRecord$;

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
    this.isNewRecord$.subscribe(data => {
      if (data) {
        this.hideAccordians();
        this.createBubbleBar();
      } else {
        this.showAccordians();
      }
    });
  }
  cancel = () => {
    console.log('Cancel');

    this.store.dispatch<any>(this.commonActions.setIsNewFromMenu(false));
    this.submitted = false;
    this.store.dispatch<any>(this.commonActions.errormsg(null));

    if (this.gIsNew) {
      this.store.dispatch<any>(this.commonActions.isNewRecord(false));
      this.showGrid();
      // this.gIsNew = false;

      /// This code is comment ref. to this Bug #490 by NK
      /*const firstSysSeq = this.getFirstSysSeq();

      if (firstSysSeq === 0) {
        this.store.dispatch<any>(this.commonActions.isNewRecord(true));
        this.showGrid();
        this.store.dispatch<any>(this.commonActions.isNewRecord(false));
      } else {
        this.store.dispatch<any>(
          this.commonActions.setInputData('sysSeq', firstSysSeq)
        );
        this.getDetail();
      } */
    }
    //work for accordian
    this.showAccordians();
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  };
  //work for accordian
  hideAccordians() {
    if (this.dataGrid && this.dataGrid.instance) {
      this.dataGrid.instance.refresh();
    }
    // this.hideExposureAccordionBasedOnStatus = true;
    this.isShowAccordianItem = true;
  }
  //work for accordian
  showAccordians() {
    if (this.dataGrid && this.dataGrid.instance) {
      this.dataGrid.instance.refresh();
    }
    // this.hideExposureAccordionBasedOnStatus = false;
    this.isShowAccordianItem = false;

    this.selectindex = '0';
  }
  accordiansCreateNew() {
    setTimeout(() => {
      console.log(this.accordians, 'this.accordians');
      this.store.dispatch(
        this.commonActions.setInputData('accordianItemObj', this.accordians)
      );

      this.accordianCreateNew(
        new Object() as AccordianItemComponent,
        'createNew',
        '1'
      );
      // this.accordianClick(this.accordians.first,'createNew')
      // this.accordianCreateNew(new Object() as AccordianItemComponent,'resetAccordianCards',"1")
    }, 100);
  }
  ngAfterViewInit(): void {
    // debugger;
    //work for accordian

    this.createBubbleBar();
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
      this.showAccordians();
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

        this.showAccordians();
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

      case this.corrLocalize(TaskConstant.CREATENEW):
        console.log('Create me aya');
        this.selectindex = '0';
        this.hideAccordians();
        this.create();
        this.accordiansCreateNew();
        // this.store.dispatch<any>(this.commonActions.setInputData("hideAccordianHtml",false))
        this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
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
