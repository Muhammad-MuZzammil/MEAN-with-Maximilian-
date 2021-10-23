import {
  Component,
  OnInit,
  ViewChild,
  ComponentFactoryResolver,
  OnDestroy,
  Inject
} from '@angular/core';
import notify from 'devextreme/ui/notify';
import { CoreComponent } from 'app/modules/common/components/CoreScripts/core.component';
import { NgRedux, select } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { LookupHostDirective } from 'app/modules/common/components/Host/lookup-host.directive';
import { Router, ActivatedRoute } from '@angular/router';
import {
  FormBuilder,
  FormGroup,
  FormControl,
  Validators
} from '@angular/forms';
import { ComponentItem } from 'app/modules/common/components/Host/component-host-item';
import { CbLimitparentComponent } from 'app/modules/common/components/CoreScripts/cb-limitparent.component';
import { CtryLimitSetupType } from '../ctryLimit-Setup';
import { DataService } from 'app/appstore/data.service';
import { DatePipe } from '@angular/common';
import { CtrylimitInfoLookupComponent } from '../ctrylimit-info-lookup/ctrylimit-info-lookup.component';
import { HttpErrorResponse } from '@angular/common/http';
import value from '*.json';
import { CurrencyDirectiveFunctions } from '../../../../common/directives/currency-directive-functions';

import { SubtabActions } from 'app/appstore/subtab/subtab.actions';
import { Ctrylimit } from '../ctrylimit';

@Component({
  selector: 'corr-ctrylimit-detail-allocationsetup',
  templateUrl: './ctrylimit-detail-allocationsetup-lookup.component.html',
  styleUrls: []
})
export class CtrylimitDetailAllocationsetupComponent
  extends CbLimitparentComponent<CtryLimitSetupType>
  implements OnInit {
  @select(['common', 'csDetailData']) parentdetailDS$;

  setInputData: (key, value) => void = this.contructAction(
    this.commonActions.setInputData
  );

  currentDate = new Date();

  i: number;
  lookupString = '';
  lookupDisplayValue = '';
  lookupId = 'lmttypeLookup';
  lookuplimittypeSysSeq = '';
  transValuesChangeFromDirective: any = {};
  isLookupLinkEnabled = true;
  isAddEnabled = 'disabled';
  isUpdateEnabled = 'disabled';

  parentCcySysSeq = '';
  parentCcyCode = '';
  parentCcyrate = 1;
  submitted = false;
  gDetailAllocationSetupForm: FormGroup;

  lookupTitle = 'Tenor / Expiry Date Country Limit Allocations Setup';
  allocationsetuppopup = true;
  tenorList: any;
  // datePipe: any;
  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    public componentFactoryResolver: ComponentFactoryResolver,
    private dataService: DataService,
    public router: Router,
    private formBuilder: FormBuilder,
    public route: ActivatedRoute,
    private currencyDirectiveFunctions: CurrencyDirectiveFunctions,
    private datePipe: DatePipe,
    public subtabActions: SubtabActions
  ) {
    super(
      store,
      commonActions,
      componentFactoryResolver,
      router,
      route,
      'Tenor / Expiry Date Country Limit Allocations Setup'
    );
  }

  initializeDataSet = () => {
    this.gDetailForm = this.formBuilder.group({
      sysSeq: [this.gDetailDS.sysSeq || ''],
      masterLmtSysSeq: [this.gDetailDS.masterLmtSysSeq || ''],
      ctrySysSeq: [this.gDetailDS.cbSysSeq || ''],
      ctryLmtTypeInfoSysSeq: [this.gDetailDS.ctryLmtTypeInfoSysSeq || ''],
      prntDETSysSeq: [this.gDetailDS.prntDETSysSeq || ''],
      lmtEntityCode: [this.gDetailDS.lmtEntityCode || ''],
      lmtEntityName: [this.gDetailDS.lmtEntityName || ''],
      lmtEntitySysSeq: [this.gDetailDS.lmtEntitySysSeq || ''],
      lmtKey: [this.gDetailDS.lmtKey || ''],
      lmtName: [this.gDetailDS.lmtName || ''],
      cummAlloc: [this.gDetailDS.cummAlloc || '', Validators.required],
      cummAllocCV: [this.gDetailDS.cummAllocCV || '', Validators.required],
      loanAmtCV: [this.gDetailDS.loanAmtCV || 0.0],
      nonCummAlloc: [this.gDetailDS.nonCummAlloc || 0.0],
      nonCummAllocCV: [this.gDetailDS.nonCummAllocCV || 0.0],

      borrowAmtCV: [this.gDetailDS.borrowAmtCV || 0.0],
      utlzAmtCV: [this.gDetailDS.utlzAmtCV || 0.0],
      blkAmtCV: [this.gDetailDS.blkAmtCV || 0.0],
      hierarchy: [this.gDetailDS.hierarchy || 1],
      hierarchyList: [this.gDetailDS.hierarchyList || ''],
      submitAmtCV: [this.gDetailDS.submitAmtCV || 0.0],
      totalAlloc: [this.gDetailDS.totalAlloc || 0.0],
      totalAllocCV: [this.gDetailDS.totalAllocCV || 0.0],
      tempAllocCV: [this.gDetailDS.tempAllocCV || 0.0],
      isAutoCreated: [this.gDetailDS.isAutoCreated || 0],
      isTemp: [this.gDetailDS.isTemp || 0],
      code: [this.gDetailDS.code || ''],
      codeValue: [this.gDetailDS.codeValue || ''],
      codeValueDesc: [this.gDetailDS.codeValueDesc || '', Validators.required],
      codeValueSysSeq: [this.gDetailDS.codeValueSysSeq || ''],
      lmtState: [this.gDetailDS.lmtState || 0],
      mtgAmtCv: [this.gDetailDS.mtgAmtCv || ''],

      isTwoHndrdPrcnt: [this.gDetailDS.isTwoHndrdPrcnt || 0.0],
      mdlAmtCV: [this.gDetailDS.mdlAmtCV || 0.0],
      lmtKeyFrmTenor: [this.gDetailDS.lmtKeyFrmTenor || 0.0],
      isTenor: [this.gDetailDS.isTenor || 0],
      isTenorSelected: [this.gDetailDS.isTenorSelected || '0'],
      tenorDigit: [this.gDetailDS.tenorDigit || ''],
      tenorCalender: [this.gDetailDS.tenorCalender || 'D'],
      tenorValue: [this.gDetailDS.tenorValue || ''],
      currentDate: [this.gDetailDS.currentDate || ''],
      daysRinExp: [this.gDetailDS.daysRinExp || ''],
      tenorDate: [this.gDetailDS.tenorDate || ''],
      masterLmtVersionNo: [this.gDetailDS.masterLmtVersionNo || '']
    });
    //  ;
    this.detailDS$.subscribe(dataoriginal => {
      //commentRemoved(data);
      const data = dataoriginal[dataoriginal.length - 1];
      this.parentCcySysSeq = data.ccySysSeq;
      this.parentCcyCode = data.ccyCode;
      this.parentCcyrate = data.ccyRate;
      this.gDetailForm.controls['masterLmtSysSeq'].setValue(data.sysSeq);
      this.gDetailForm.controls['ctrySysSeq'].setValue(data.ctrySysSeq);
      this.gDetailForm.controls['masterLmtVersionNo'].setValue(data.versionNo);
    });
  };

  ngOnInit() {
    const limitDetailGridData = this.store.getState().common.csLookupObject
      .lookupArgs;

    this.lookupComponents = [
      new ComponentItem('lmttypeLookup', CtrylimitInfoLookupComponent, {
        lookupUrl: '/ctrylimittypeinfo',
        targetControls:
          'ctryLmtTypeInfoSysSeq,lmtName,code,codeValue,codeValueDesc,codeValueSysSeq,hierarchy,hierarchyList,lmtEntitySysSeq,lmtKey,lmtTypeCode',
        targetFields:
          'sysSeq,lmtTypeCode,code,codeValue,codeValueDesc,codeValueSysSeq,hierarchy,hierarchyList,lmtEntitySysSeq,lmtKey,lmtTypeCode'
      })
    ];

    if (limitDetailGridData.ctrylimitAllocSysSeq !== '') {
      // debugger
      this.isUpdateEnabled = '';
      this.isAddEnabled = 'disabled';
      this.getSpecificDetail(limitDetailGridData.ctrylimitAllocSysSeq);
    } else {
      // debugger
      this.isUpdateEnabled = 'disabled';
      this.isAddEnabled = '';

      this.ClearLimitDetail();
    }

    // this.getSpecificDetail(limitDetailGridData.ctrylimitAllocSysSeq);
    this.initializeDataSet();

    this.dynamicLookupVisibleAlloc = true;

    this.tenorList = this.getTenorList();
    //
    // this.gDetailForm.controls['isTenorSelected'].value = this.gDetailForm.controls['isTenor'].value = 0 ? '0' : '1';
    this.gDetailForm.controls['isTenorSelected'].setValue(
      this.gDetailForm.controls['isTenor'].value === 0 ? '0' : '1'
    );

    this.detailDS$.subscribe(dataoriginal => {
      const data = dataoriginal[dataoriginal.length - 1];
      this.parentCcySysSeq = data.ccySysSeq;
      this.parentCcyCode = data.ccyCode;
      this.parentCcyrate = data.ccyRate;
      this.gDetailForm.controls['masterLmtSysSeq'].setValue(data.sysSeq);
      this.gDetailForm.controls['ctrySysSeq'].setValue(data.ctrySysSeq);
      this.gDetailForm.controls['masterLmtVersionNo'].setValue(data.versionNo);
    });
    this.isTenorEnabled(this.gDetailForm.controls['isTenorSelected'].value);
  }
  getSpecificDetail(limitTypeDetailsysSeq: number) {
    // debugger
    this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
    if (limitTypeDetailsysSeq === null || limitTypeDetailsysSeq === undefined) {
      this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
      return;
    }
    this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
    // return (dispatch) => {
    return this.dataService
      .getDetail('/ctrylimitdetail', limitTypeDetailsysSeq)
      .subscribe((data: any) => {
        this.gDetailDS = data.corrdata;
        this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        this.initializeDataSet();

        // dispatch(this.loadedDetail(data.corrdata));
      });
    // };
  }

  onSubmit(e) {
    let values = ['cummAllocCV', 'cummAlloc'];
    values.forEach(element => {
      this.currencyDirectiveFunctions.savePreviousValues(
        element,
        this.transValuesChangeFromDirective,
        this.gDetailForm
      );
    });
    if (e !== undefined && e === 'save') {
      // //commentRemoved("In save....")
      this.submitted = true;
      if (this.gDetailForm.invalid) {
        this.currencyDirectiveFunctions.resetTheValues(
          this.transValuesChangeFromDirective,
          this.gDetailForm
        );
        this.isTenorEnabled(this.gDetailForm.controls['isTenorSelected'].value);
        return;
      }
      this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
      //   ;
      if (this.gDetailForm.controls['isTenorSelected'].value === '0') {
        this.gDetailForm.controls['isTenor'].setValue(0);
        this.calculateTenorFromDefinedValue();
      } else {
        this.gDetailForm.controls['isTenor'].setValue(1);
        this.calculateTenorFromDate();
      }

      this.gDetailDS = this.gDetailForm.value;
      this.gDetailDS.lmtEntityCode = 'TN';
      this.gDetailDS.lmtEntityName = 'TENOR';
      //  //commentRemoved(this.gDetailDS);

      if (
        this.isTenorEnabled(
          this.gDetailForm.controls['isTenorSelected'].value
        ) == true
      ) {
        this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        return;
      }
      this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
      this.dataService.addData('/ctrylimitdetail', this.gDetailDS).subscribe(
        (data: any) => {
          notify(data.msg, 'success', 3000);
          this.refreshParentGridnCloseWindow();
          this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
          // this.setInputData('isLimitAllocationGrid', true);

          //  this.store.dispatch<any>(this.commonActions.LimitAllocationGrid());
          //  this.cblimitDetailGridComponent.getGridData();
        },
        // this.store.dispatch<any>(this.commonActions.LimitAllocationGrid());
        (err: HttpErrorResponse) => {
          this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
          if (err.error instanceof Error) {
            ////commentRemoved
          } else {
            notify(
              err.error.apierror !== undefined
                ? err.error.apierror.message
                : err.error.message
            );
          }
        }
      );
      this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
      this.submitted = false;
      // this.refreshParentGridnCloseWindow();
      return;
    } else if (e !== undefined && e === 'update') {
      this.submitted = true;
      if (this.gDetailForm.invalid) {
        this.currencyDirectiveFunctions.resetTheValues(
          this.transValuesChangeFromDirective,
          this.gDetailForm
        );
        this.isTenorEnabled(this.gDetailForm.controls['isTenorSelected'].value);
        return;
      }
      this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
      //  ;
      if (this.gDetailForm.controls['isTenorSelected'].value === '0') {
        this.gDetailForm.controls['isTenor'].setValue(0);
        this.calculateTenorFromDefinedValue();
      } else {
        this.gDetailForm.controls['isTenor'].setValue(1);
        this.calculateTenorFromDate();
      }

      //  ;

      this.gDetailDS = this.gDetailForm.value;
      this.gDetailDS.code = this.gDetailDS.code + ',TN';

      if (
        this.isTenorEnabled(
          this.gDetailForm.controls['isTenorSelected'].value
        ) == true
      ) {
        this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        return;
      }
      this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
      this.dataService.updateData('/ctrylimitdetail', this.gDetailDS).subscribe(
        (data: any) => {
          notify(data.msg, 'success', 3000);
          this.refreshParentGridnCloseWindow();
          this.store.dispatch<any>(this.commonActions.setLoadVisible(false));

          // const cblimitDetailGridUrl = '/cblimitdetail';
          // this.store.dispatch<any>(this.subtabActions.getDetailGrid(cblimitDetailGridUrl));
          // this.close();
        },
        // this.store.dispatch<any>(this.commonActions.LimitAllocationGrid());
        (err: HttpErrorResponse) => {
          this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
          if (err.error instanceof Error) {
            ////commentRemoved
          } else {
            notify(
              err.error.apierror !== undefined
                ? err.error.apierror.message
                : err.error.message
            );
          }
        }
      );
      this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
      this.submitted = false;
      // this.refreshParentGridnCloseWindow();
      return;
    } else if (e !== undefined && e === 'delete') {
      this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
      this.deleteLimitAllocation();
    }
  }

  deleteLimitAllocation() {
    this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
    //  ;
    return this.dataService
      .deleteData('/ctrylimitdetail', {
        sysSeq: this.gDetailDS.sysSeq,
        prntLmtSysSeq: this.gDetailForm.controls['masterLmtSysSeq'].value,
        prntLmtVersionNo: this.gDetailForm.controls['masterLmtVersionNo'].value
        // sysSeq: this.gDetailDS.sysSeq,
        // ' {  masterLmtSysSeq' : this.gDetailForm.controls['cbSysSeq'].value,
        // 'masterLmtVersionNo': this.gDetailForm.controls['masterLmtVersionNo'].value
        // + ' } '
      })
      .subscribe(
        (data: any) => {
          notify(data.msg, 'success', 3000);
          ////commentRemoved
          this.refreshParentGridnCloseWindow();
          this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        },
        (err: HttpErrorResponse) => {
          this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
          if (err.error instanceof Error) {
            ////commentRemoved
          } else {
            if (err.status === 401) {
              // dispatch(this.unauthorizedAccess());
            } else {
              // dispatch(this.isActionError(true));
            }
            notify(
              err.error.apierror !== undefined
                ? err.error.apierror.message
                : err.error.message
            );
          }
        }
      );
  }
  refreshParentGridnCloseWindow() {
    const ctrylimitDetailGridUrl = '/ctrylimitdetail';
    this.store.dispatch<any>(
      this.subtabActions.getDetailGrid(ctrylimitDetailGridUrl)
    );
    this.refreshParentDetail();
    this.close();
  }
  refreshParentDetail() {
    this.store.dispatch<any>(this.commonActions.getDetail());
    // this.close();
  }

  calculateTenorFromDefinedValue = () => {
    var multiplicationConstant;
    var value = this.gDetailForm.controls['tenorCalender'].value;

    switch (value) {
      case 'D':
        multiplicationConstant = 1;
        break;
      case 'M':
        multiplicationConstant = 30;
        break;
      case 'Y':
        multiplicationConstant = 365;
        break;
    }
    this.gDetailForm.controls['tenorValue'].setValue(
      this.gDetailForm.controls['tenorDigit'].value * multiplicationConstant
    );
  };

  calculateTenorFromDate = () => {
    this.gDetailForm.controls['currentDate'].setValue(this.currentDate);

    var res =
      Math.abs(
        <any>new Date(this.gDetailForm.controls['tenorDate'].value) -
          <any>new Date(this.gDetailForm.controls['currentDate'].value)
      ) / 1000;

    this.gDetailForm.controls['tenorValue'].setValue(Math.floor(res / 86400));
    //commentRemoved(this.gDetailForm.controls['tenorValue'].value);
  };
  CVclac = () => {
    this.gDetailForm.controls['cummAllocCV'].setValue(
      this.currencyDirectiveFunctions.convertToSimpleValue(
        this.gDetailForm.controls['cummAlloc'].value
      ) / this.parentCcyrate
    );
  };

  getTenorList = (): any => {
    return [
      { id: 'D', val: 'Days' },
      { id: 'M', val: 'Months' },
      { id: 'Y', val: 'Years' }
    ];
  };

  isTenorInput = e => {
    // //commentRemoved(e);
    this.isTenorEnabled(e.target.value);
  };
  isTenorEnabled = isEnabled => {
    //  ;
    if (isEnabled === '0') {
      // //commentRemoved(isEnabled);
      this.gDetailForm.controls['tenorDate'].disable();
      this.gDetailForm.controls['tenorDigit'].enable();
      this.gDetailForm.controls['tenorCalender'].enable();

      this.gDetailForm.get('tenorDate').clearValidators();
      this.gDetailForm.get('tenorDate').setValue('');
      this.gDetailForm.get('tenorDigit').setValidators([Validators.required]);
      this.gDetailForm
        .get('tenorCalender')
        .setValidators([Validators.required]);
    }
    if (isEnabled === '1') {
      // //commentRemoved(isEnabled);
      this.gDetailForm.controls['tenorCalender'].disable();
      this.gDetailForm.controls['tenorDigit'].disable();
      this.gDetailForm.controls['tenorDate'].enable();

      this.gDetailForm.get('tenorDigit').clearValidators();
      this.gDetailForm.get('tenorCalender').clearValidators();
      this.gDetailForm.get('tenorDigit').setValue('');
      this.gDetailForm.get('tenorCalender').setValue('');
      this.gDetailForm.get('tenorDate').setValidators([Validators.required]);
    }

    this.gDetailForm.get('tenorDate').updateValueAndValidity();
    this.gDetailForm.get('tenorDigit').updateValueAndValidity();
    this.gDetailForm.get('tenorCalender').updateValueAndValidity();
    if (this.gDetailForm.invalid) {
      return true;
    }
  };

  decideAction() {
    let yes = this.store.getState().common.isShowLookup;
    if (yes == false) {
      this.store.dispatch<any>(this.commonActions.addLookupCounter());
    } else {
      this.store.dispatch<any>(this.commonActions.hideLookup());
    }
  }

  close = () => {
    //  ;
    this.dynamicLookupVisibleAlloc = false;
    this.store.dispatch<any>(
      this.commonActions.setInputData('IsClosePopup', true)
    );
    this.decideAction();
    this.store.dispatch<any>(
      this.commonActions.unloadedChildDetail(new Object() as Ctrylimit)
    );
  };

  ClearLimitDetail = () => {
    this.isUpdateEnabled = 'disabled';
    this.isAddEnabled = '';

    this.gDetailDS = new Object() as CtryLimitSetupType;
    this.initializeDataSet();
    this.isTenorEnabled(this.gDetailForm.controls['isTenorSelected'].value);
  };

  ShowLookupLimitType(lookupId) {
    //  ;
    this.store.getState().common.csLookupObject.lookupArgs = {
      cbLmtSysSeq: this.gDetailForm.controls['masterLmtSysSeq'].value
    };
    this.ShowLookup(
      lookupId,
      this.store.getState().common.csLookupObject.lookupArgs
    );
    this.isTenorEnabled(this.gDetailForm.controls['isTenorSelected'].value);
  }
}
