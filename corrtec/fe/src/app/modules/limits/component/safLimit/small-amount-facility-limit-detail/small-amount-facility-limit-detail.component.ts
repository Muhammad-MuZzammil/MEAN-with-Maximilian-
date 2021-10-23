import { Component, OnInit, ComponentFactoryResolver } from '@angular/core';

import { select, NgRedux } from '@angular-redux/store';

import { Router, ActivatedRoute } from '@angular/router';
import { FormBuilder, Validators, FormControl } from '@angular/forms';

import { DetailComponent } from 'app/modules/common/components/CoreScripts/detail.component';
import { CommonActions } from 'app/appstore/common/common.actions';
import { DialogService } from 'app/modules/common/services/dialog.service';
import { CurrencyDirectiveFunctions } from 'app/modules/common/directives/currency-directive-functions';
import { ComponentItem } from 'app/modules/common/components/Host/component-host-item';
import { CurrencyLookupComponent } from 'app/modules/setup/components/currency/currency-lookup/currency-lookup.component';
import { LegalentityLookupComponent } from 'app/modules/setup/components/legalentity/legalentity-lookup/legalentity-lookup.component';
import { TaskConstant } from 'app/modules/common/enums-constants/task-const.const';

import { SmallAmountFacilityLimit } from '../SmallAmountFacilityLimit';

@Component({
  selector: 'corr-small-amount-facility-limit-detail',
  templateUrl: './small-amount-facility-limit-detail.component.html',
  styleUrls: ['./small-amount-facility-limit-detail.component.scss']
})
export class SmallAmountFacilityLimitDetailComponent
  extends DetailComponent<SmallAmountFacilityLimit>
  implements OnInit {
  cgTargetControls: any;
  cgTargetFields: any;
  @select(['sysParams', 'sysParamsDetailData']) sysParams$;
  @select(['userData', 'userDetailData']) userData$: any;
  allocationSetupLookup: any;
  directiveValues: any;
  smallAmountLimitVlauesChange: any = {};
  actionList: any;

  sbcSysSeq: any;
  sbcCode: any;
  sbcRate: any;
  leCode: any;
  leName: any;
  leSysSeq: any;
  isGlobalAdmin: number;
  currencyTargetControls: any;
  currencyTargetFields: any;
  leTargetControls: any;
  leTargetFields: any;
  valuesChangeFromDirective = {};
  lookupControlsMAp = {};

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
    this.gObjName = 'saflimit';
    this.obsDetailDS = this.detailDS$.subscribe(dataoriginal => {
      ////commentRemoved
      const data = dataoriginal[dataoriginal.length - 1];
      if (data) {
        this.gDetailDS = data;
        this.store.dispatch<any>(
          this.commonActions.setInputData('versionNo', data.versionNo)
        );

        this.gActionSelected = TaskConstant.EMPTY;
        this.gActionDS = this.getSelectActions(data.status);
        // ////commentRemoved>' + data.status);
        this.initializeDataSet();

        this.actionList = this.getActionList();
      }
    });
  }

  ngOnInit() {
    this.leTargetControls = 'leSysSeq,leCode,leName';
    this.leTargetFields = 'sysSeq, leCode, leName';
    this.lookupControlsMAp['leLookup'] = [
      this.leTargetControls,
      this.leTargetFields
    ];
    this.currencyTargetControls = 'ccySysSeq, ccyCode, ccyRate';
    this.currencyTargetFields = 'sysSeq, ccyCode, avgRate';
    this.lookupControlsMAp['ccyLookup'] = [
      this.currencyTargetControls,
      this.currencyTargetFields
    ];
    this.lookupComponents = [
      new ComponentItem('ccyLookup', CurrencyLookupComponent, {
        lookupUrl: '/currency',
        targetControls: 'ccySysSeq, ccyCode, ccyRate',
        targetFields: 'sysSeq, ccyCode, avgRate'
      }),
      new ComponentItem('leLookup', LegalentityLookupComponent, {
        lookupUrl: '/legalentity',
        targetControls: 'leSysSeq, leCode, leName',
        targetFields: 'sysSeq, leCode, leName'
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
      this.sbcSysSeq = data.sbcSysSeq;
      this.sbcCode = data.sbcCode;
      this.sbcRate = this.currencyDirectiveFunctions.localizeAmount(
        data.avgRate,
        2
      );
      // this.gDetailForm.controls['ccySysSeq'].setValue(data.sbc);
      // this.gDetailForm.controls['ccyCode'].setValue(data.sbcCode);
      // this.gDetailForm.controls['ccyRate'].setValue(this.currencyDirectiveFunctions.localizeAmount(data.avgRate , 2));
    });
    this.userData$.subscribe(data => {
      ////commentRemoved
      this.isGlobalAdmin = data.isGlobalAdmin;
      this.leName = data.leName;
      this.leCode = data.leCode;
      this.leSysSeq = data.leSysSeq;
    });
    // this.actionList = this.getActionList();
    ////commentRemoved
    //commentRemoved(this.gDetailDS);
  }

  initializeDataSet = () => {
    this.gDetailForm = this.formBuilder.group({
      sysSeq: [this.gDetailDS.sysSeq || 0],
      status: [this.gDetailDS.status || ''],
      // statusDescr: [this.gDetailDS.statusDescr || ''],
      statusDescr: [this.gDetailDS.statusDescr || ''],
      versionNo: [this.gDetailDS.versionNo || 0],
      leSysSeq: [this.gDetailDS.leSysSeq || this.leSysSeq || ''],

      leCode: [this.gDetailDS.leCode || this.leCode || '', Validators.required],

      leName: [this.gDetailDS.leName || this.leName || ''],

      ccyRate: [this.gDetailDS.ccyRate || this.sbcRate || ''],

      ccySysSeq: [this.gDetailDS.ccySysSeq || this.sbcSysSeq || ''],

      ccyCode: [
        this.gDetailDS.ccyCode || this.sbcCode || '',
        Validators.required
      ],

      ccyName: [this.gDetailDS.ccyName || ''],

      allocAmount: [this.gDetailDS.allocAmount || ''],

      allocAmountCv: [this.gDetailDS.allocAmountCv || '', Validators.required],

      utlzAmount: [this.gDetailDS.utlzAmount || ''],

      utlzAmountCv: [this.gDetailDS.utlzAmountCv || ''],

      mtgdAmount: [this.gDetailDS.mtgdAmount || ''],

      mtgdAmountCv: [this.gDetailDS.mtgdAmountCv || ''],

      netMtgdAmount: [this.gDetailDS.netMtgdAmount || ''],

      netMtgdAmountCv: [this.gDetailDS.netMtgdAmountCv || ''],

      blkdAmount: [this.gDetailDS.blkdAmount || ''],

      blkdAmountCv: [this.gDetailDS.blkdAmountCv || ''],

      sbmtAmount: [this.gDetailDS.sbmtAmount || ''],

      sbmtAmountCv: [this.gDetailDS.sbmtAmountCv || ''],

      maxDlAmount: [this.gDetailDS.maxDlAmount || ''],

      maxDlAmountCv: [this.gDetailDS.maxDlAmountCv || ''],

      perCbCapAmount: [this.gDetailDS.perCbCapAmount || ''],

      perCbCapAmountCv: [this.gDetailDS.perCbCapAmountCv || '']
    });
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
      searchedText: this.gDetailForm.controls['ccyName'].value
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(
      lookupId,
      this.store.getState().common.csLookupObject.lookupArgs
    );
  };

  getActionList = (): any => {
    ////commentRemoved
    if (
      this.gDetailDS.status === 120 &&
      this.gDetailDS.status !== null &&
      this.gDetailDS.status !== undefined
    ) {
      return [
        { prvValue: 50, action: this.corrLocalize(TaskConstant.ACTIVATE) }
      ];
    } else {
      if (this.isGlobalAdmin === 1) {
        if (
          this.gDetailDS.status !== null &&
          this.gDetailDS.status !== undefined &&
          (this.gDetailDS.status === 10 || this.gDetailDS.status === 20)
        ) {
          return [
            { prvValue: -9999, action: this.corrLocalize(TaskConstant.BACK) },
            { prvValue: 10, action: this.corrLocalize(TaskConstant.CREATENEW) },
            { prvValue: 20, action: this.corrLocalize(TaskConstant.UPDATE) },
            { prvValue: 30, action: this.corrLocalize(TaskConstant.VERIFY) },
            { prvValue: 40, action: this.corrLocalize(TaskConstant.DELETE) },
            {
              prvValue: 210,
              action: this.corrLocalize(TaskConstant.REVERTCHANGES)
            }
          ];
        }
        if (
          this.gDetailDS.status === 30 &&
          this.gDetailDS.status !== null &&
          this.gDetailDS.status !== undefined
        ) {
          return [
            { prvValue: -9999, action: this.corrLocalize(TaskConstant.BACK) },
            { prvValue: 10, action: this.corrLocalize(TaskConstant.CREATENEW) },
            { prvValue: 20, action: this.corrLocalize(TaskConstant.UPDATE) },
            // { prvValue: 40, action: this.corrLocalize(TaskConstant.DELETE) },
            { prvValue: 50, action: this.corrLocalize(TaskConstant.DEACTIVATE) }
          ];
        }
      } else {
        if (
          this.gDetailDS.status !== null &&
          this.gDetailDS.status !== undefined &&
          (this.gDetailDS.status === 10 || this.gDetailDS.status === 20)
        ) {
          return [
            { prvValue: -9999, action: this.corrLocalize(TaskConstant.BACK) },
            { prvValue: 20, action: this.corrLocalize(TaskConstant.UPDATE) },
            { prvValue: 30, action: this.corrLocalize(TaskConstant.VERIFY) },
            {
              prvValue: 210,
              action: this.corrLocalize(TaskConstant.REVERTCHANGES)
            }
          ];
        }
        if (
          this.gDetailDS.status === 30 &&
          this.gDetailDS.status !== null &&
          this.gDetailDS.status !== undefined
        ) {
          return [
            { prvValue: -9999, action: this.corrLocalize(TaskConstant.BACK) },
            { prvValue: 20, action: this.corrLocalize(TaskConstant.UPDATE) },
            { prvValue: 50, action: this.corrLocalize(TaskConstant.DEACTIVATE) }
          ];
        }
      }
    }
  };
  onSubmit = e => {
    let values = [
      'ccyRate',
      'allocAmount',
      'allocAmountCv',
      'utlzAmount',
      'utlzAmountCv',
      'mtgdAmount',
      'mtgdAmountCv',
      'netMtgdAmount',
      'netMtgdAmountCv',
      'blkdAmount',
      'blkdAmountCv',
      'sbmtAmount',
      'sbmtAmountCv',
      'maxDlAmount',
      'maxDlAmountCv',
      'perCbCapAmount',
      'perCbCapAmountCv'
    ];

    values.forEach(element => {
      this.currencyDirectiveFunctions.savePreviousValues(
        element,
        this.valuesChangeFromDirective,
        this.gDetailForm
      );
    });

    if (e !== undefined && e === 'save') {
      this.submitted = true;
      if (this.gDetailForm.invalid) {
        this.resetValues();
        return;
      }
      ////commentRemoved
      this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
      this.gDetailDS = this.gDetailForm.value;
      this.save();
      this.resetValues();
      this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
      return;
    }

    switch (e.itemData.action) {
      case this.corrLocalize(TaskConstant.SAVE):
        this.submitted = true;
        if (this.gDetailForm.invalid) {
          this.resetValues();

          return;
        }
        ////commentRemoved
        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        this.gDetailDS = this.gDetailForm.value;
        this.save();

        this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        break;

      case this.corrLocalize(TaskConstant.BACK):
        this.store.dispatch<any>(this.commonActions.isNewRecord(true));
        this.showGrid();
        this.store.dispatch<any>(this.commonActions.isNewRecord(false));
        this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        break;

      case this.corrLocalize(TaskConstant.CREATENEW):
        this.create();
        this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        break;

      case this.corrLocalize(TaskConstant.UPDATE):
        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        this.gDetailDS = this.gDetailForm.value;
        this.update();

        this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        break;

      case this.corrLocalize(TaskConstant.VERIFY):
        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        this.verify();
        this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        break;
      case this.corrLocalize(TaskConstant.REVERTCHANGES):
        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        this.revertchanges();
        this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        break;
      case this.corrLocalize(TaskConstant.DEACTIVATE):
        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        this.deactivate();
        this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        break;
      case this.corrLocalize(TaskConstant.ACTIVATE):
        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        this.activate();
        this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        break;
      case this.corrLocalize(TaskConstant.DELETE):
        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        this.delete();
        this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        break;
      // if (
      //   e.itemData.action === this.corrLocalize(TaskConstant.ACTIVATE)
      // ) {
      //   this.activate();
      //   this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
      // }
      default:
        this.resetValues();

        this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        break;
    }
    this.resetValues();

    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  };

  counterValueCalc = (controlName: string) => {
    // if (controlName.includes('Tlrnce')) {
    //   controlName = 'amount';
    // }

    ////commentRemoved

    this.gDetailForm.controls[controlName + 'Cv'].setValue(
      this.currencyDirectiveFunctions.convertToSimpleValue(
        this.gDetailForm.controls[controlName].value
      ) /
        this.currencyDirectiveFunctions.convertToSimpleValue(
          this.gDetailDS.ccyRate
        )
    );

    // let amnt: number = parseFloat(
    //   this.currencyDirectiveFunctions.convertToSimpleValue(
    //     this.gDetailForm.controls[controlName].value
    //   )
    // );
    // const percentAmount = amnt / 100;

    // // if (
    // //   this.gDetailForm.controls['negtvTlrnce'].value === 0 ||
    // //   this.gDetailForm.controls['negtvTlrnce'].value === null
    // // ) {
    // amnt =
    //   amnt + percentAmount * this.gDetailForm.controls['postvTlrnce'].value;
    // // }

    // this.gDetailForm.controls['maxTrxAmount'].setValue(amnt ? amnt : 0); // To Avoid NaN
    // this.gDetailForm.controls['balAmount'].setValue(amnt ? amnt : 0); // To Avoid NaN

    // this.gDetailForm.controls['tolAmount'].setValue(
    //   this.currencyDirectiveFunctions.convertToSimpleValue(
    //     this.gDetailForm.controls['maxTrxAmount'].value
    //   ) -
    //     this.currencyDirectiveFunctions.convertToSimpleValue(
    //       this.gDetailForm.controls['amount'].value
    //     )
    // );
    // this.gDetailForm.controls['tolAmountCv'].setValue(
    //   this.currencyDirectiveFunctions.convertToSimpleValue(
    //     this.gDetailForm.controls['maxTrxAmount'].value
    //   ) -
    //     this.currencyDirectiveFunctions.convertToSimpleValue(
    //       this.gDetailForm.controls['amount'].value
    //     )
    // );

    // this.gDetailForm.controls['maxTrxAmountCv'].setValue(
    //   this.currencyDirectiveFunctions.convertToSimpleValue(
    //     this.gDetailForm.controls['maxTrxAmount'].value
    //   ) /
    //     this.currencyDirectiveFunctions.convertToSimpleValue(
    //       this.gDetailForm.controls['ccyRate'].value
    //     )
    // );
    // this.gDetailForm.controls['balAmountCv'].setValue(
    //   this.currencyDirectiveFunctions.convertToSimpleValue(
    //     this.gDetailForm.controls['balAmount'].value
    //   ) /
    //     this.currencyDirectiveFunctions.convertToSimpleValue(
    //       this.gDetailForm.controls['ccyRate'].value
    //     )
    // );
  };
  resetValues() {
    this.currencyDirectiveFunctions.resetTheValues(
      this.smallAmountLimitVlauesChange,
      this.gDetailForm
    );
  }
}
