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
import { CblimitDetailComponent } from '../cblimit-detail/cblimit-detail.component';
import { DialogService } from 'app/modules/common/services/dialog.service';
import { LookupComponent } from 'app/modules/common/components/CoreScripts/lookup.component';
import { Cblimit } from '../cblimit';
import { ComponentItem } from 'app/modules/common/components/Host/component-host-item';
import { DynamicLookupComponent } from 'app/modules/common/components/Lookups/dynamic-lookup.component';
import { CbLimitparentComponent } from 'app/modules/common/components/CoreScripts/cb-limitparent.component';
import { SetuplimitFacilityType } from '../setuplimit';
import { DataService } from 'app/appstore/data.service';

import { ProductTypeLookupComponent } from 'app/modules/setup/components/product-type/product-type-lookup/product-type-lookup.component';
import { LimittypeLookupComponent } from 'app/modules/businesspolicy/components/limittype/limittype-lookup/limittype-lookup.component';
import { DatePipe } from '@angular/common';
import { CblimitInfoLookupComponent } from '../cblimit-info-lookup/cblimit-info-lookup.component';
import { HttpErrorResponse } from '@angular/common/http';
import value from '*.json';
import { CurrencyDirectiveFunctions } from '../../../../common/directives/currency-directive-functions';

import { SubtabActions } from 'app/appstore/subtab/subtab.actions';

@Component({
  selector: 'corr-cblimit-detail-allocationsetup',
  templateUrl: './cblimit-detail-allocationsetup-lookup.component.html',
  styleUrls: [] // ,
  // providers: [CblimitDetailGridComponent]
})
export class CblimitDetailAllocationsetupComponent
  extends CbLimitparentComponent<SetuplimitFacilityType>
  implements OnInit {
  // constructor(
  //   public store: NgRedux<any>,
  //   public commonActions: CommonActions,
  //   componentFactoryResolver: ComponentFactoryResolver,
  //   public router: Router,
  //   public route: ActivatedRoute,
  //   public dialogService: DialogService,
  //   private formBuilder: FormBuilder
  // ) {
  //   super(store, commonActions, componentFactoryResolver, router, route);
  //   this.gObjName = 'Limit Allocation Setup';
  // }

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
  isLookupLinkEnabled = true;
  isAddEnabled = 'disabled';
  isUpdateEnabled = 'disabled';
  transValuesChangeFromDirective: any = {};
  parentCcySysSeq = '';
  parentCcyCode = '';
  parentCcyrate = 1;

  gDetailAllocationSetupForm: FormGroup;

  lookupTitle = 'Tenor / Expiry Date Limit Allocations Setup';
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
    private datePipe: DatePipe,
    private currencyDirectiveFunctions: CurrencyDirectiveFunctions,
    public subtabActions: SubtabActions
  ) {
    super(
      store,
      commonActions,
      componentFactoryResolver,
      router,
      route,
      'Tenor / Expiry Date Limit Allocations Setup'
    );
  }

  initializeDataSet = () => {
    this.gDetailForm = this.formBuilder.group({
      sysSeq: [this.gDetailDS.sysSeq || ''],
      masterLmtSysSeq: [this.gDetailDS.masterLmtSysSeq || ''],
      cbSysSeq: [this.gDetailDS.cbSysSeq || ''],
      cbLmtTypeInfoSysSeq: [this.gDetailDS.cbLmtTypeInfoSysSeq || ''],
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

    this.detailDS$.subscribe(dataoriginal => {
      const data = dataoriginal[dataoriginal.length - 1];
      //commentRemoved(data);
      this.parentCcySysSeq = data.ccySysSeq;
      this.parentCcyCode = data.ccyCode;
      this.parentCcyrate = data.ccyRate;
      this.gDetailForm.controls['masterLmtSysSeq'].setValue(data.sysSeq);
      this.gDetailForm.controls['cbSysSeq'].setValue(data.cbSysSeq);
      this.gDetailForm.controls['masterLmtVersionNo'].setValue(data.versionNo);
    });
  };

  ngOnInit() {
    const limitDetailGridData = this.store.getState().common.csLookupObject
      .lookupArgs;

    this.lookupComponents = [
      new ComponentItem('lmttypeLookup', CblimitInfoLookupComponent, {
        lookupUrl: '/cblimittypeinfo',
        targetControls:
          'cbLmtTypeInfoSysSeq,lmtName,code,codeValue,codeValueDesc,codeValueSysSeq,hierarchy,hierarchyList,lmtEntitySysSeq,lmtKey,lmtTypeCode',
        targetFields:
          'sysSeq,lmtTypeCode,code,codeValue,codeValueDesc,codeValueSysSeq,hierarchy,hierarchyList,lmtEntitySysSeq,lmtKey,lmtTypeCode'
      })
    ];

    this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
    if (limitDetailGridData.cblimitAllocSysSeq !== '') {
      //  debugger
      this.isUpdateEnabled = '';
      this.isAddEnabled = 'disabled';
      this.getSpecificDetail(limitDetailGridData.cblimitAllocSysSeq);
    } else {
      //   debugger
      ////commentRemoved!');
      this.isUpdateEnabled = 'disabled';
      this.isAddEnabled = '';

      this.ClearLimitDetail();
    }

    //this.getSpecificDetail(limitDetailGridData.cblimitAllocSysSeq);
    this.initializeDataSet();

    this.dynamicLookupVisibleAlloc = true;

    this.tenorList = this.getTenorList();
    //
    // this.gDetailForm.controls['isTenorSelected'].value = this.gDetailForm.controls['isTenor'].value = 0 ? '0' : '1';
    this.gDetailForm.controls['isTenorSelected'].setValue(
      this.gDetailForm.controls['isTenor'].value === 0 ? '0' : '1'
    );
    this.isTenorEnabled(this.gDetailForm.controls['isTenorSelected'].value);

    this.detailDS$.subscribe(dataoriginal => {
      const data = dataoriginal[dataoriginal.length - 1];
      this.parentCcySysSeq = data.ccySysSeq;
      this.parentCcyCode = data.ccyCode;
      this.parentCcyrate = data.ccyRate;
      this.gDetailForm.controls['masterLmtSysSeq'].setValue(data.sysSeq);
      this.gDetailForm.controls['cbSysSeq'].setValue(data.cbSysSeq);
      this.gDetailForm.controls['masterLmtVersionNo'].setValue(data.versionNo);
    });
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  }
  getSpecificDetail(limitTypeDetailsysSeq: number) {
    this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
    if (limitTypeDetailsysSeq === null || limitTypeDetailsysSeq === undefined) {
      return;
    }
    // return (dispatch) => {
    return this.dataService
      .getDetail('/cblimitdetail', limitTypeDetailsysSeq)
      .subscribe((data: any) => {
        this.gDetailDS = data.corrdata;
        this.initializeDataSet();

        this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        // dispatch(this.loadedDetail(data.corrdata));
      });
    // };
  }

  // getSpecificDetail = (limitTypeDetailsysSeq: number) => {
  //   return (dispatch) => {
  //     return this.dataService.getDetail('/cblimitdetail', limitTypeDetailsysSeq).subscribe(
  //       (data: any) => {
  //         dispatch(this.loadedDetail(data.corrdata));
  //          ;
  //         ////commentRemoved
  //       },
  //       (err: HttpErrorResponse) => {
  //         if (err.error instanceof Error) {
  //           ////commentRemoved
  //         } else {
  //           if (err.status === 401) {
  //             // dispatch(this.unauthorizedAccess());
  //           }
  //           notify(
  //
  //               (err.error.apierror !== undefined
  //                 ? err.error.apierror.message
  //                 : err.error.message)
  //           );
  //         }
  //       }
  //     );
  //   };
  // }

  // loadedDetail(record) {
  //   return { type: 'LOADED_DETAIL', payload: record };
  // }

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

      if (
        this.isTenorEnabled(
          this.gDetailForm.controls['isTenorSelected'].value
        ) == true
      ) {
        this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        return;
      }
      this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
      this.dataService.addData('/cblimitdetail', this.gDetailDS).subscribe(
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
      // this.save();
      this.submitted = false;
      this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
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
      if (this.gDetailForm.controls['isTenorSelected'].value === '0') {
        this.gDetailForm.controls['isTenor'].setValue(0);
        this.calculateTenorFromDefinedValue();
      } else {
        this.gDetailForm.controls['isTenor'].setValue(1);
        this.calculateTenorFromDate();
      }

      this.gDetailDS = this.gDetailForm.value;
      this.gDetailDS.code = this.gDetailDS.code + ',TN';
      this.dataService.updateData('/cblimitdetail', this.gDetailDS).subscribe(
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
      // this.save();
      this.submitted = false;
      // this.refreshParentGridnCloseWindow();
      return;
    } else if (e !== undefined && e === 'delete') {
      this.deleteLimitAllocation();

      this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
    }
  }

  deleteLimitAllocation() {
    this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
    return this.dataService
      .deleteData('/cblimitdetail', {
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
          //   ////commentRemoved
          this.refreshParentGridnCloseWindow();
          this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        },
        (err: HttpErrorResponse) => {
          this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
          if (err.error instanceof Error) {
            //    ////commentRemoved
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
    const cblimitDetailGridUrl = '/cblimitdetail';
    this.store.dispatch<any>(
      this.subtabActions.getDetailGrid(cblimitDetailGridUrl)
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
    this.gDetailForm.controls['tenorCalender'].setValue('D');

    var res =
      Math.abs(
        <any>new Date(this.gDetailForm.controls['tenorDate'].value) -
          <any>new Date(this.gDetailForm.controls['currentDate'].value)
      ) / 1000;

    this.gDetailForm.controls['tenorValue'].setValue(Math.floor(res / 86400));
    // this.gDetailForm.controls['tenorValue'].setValue(this.gDetailForm.controls['tenorValue'].value);
    // //commentRemoved(this.gDetailForm.controls['tenorValue'].value);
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
    //commentRemoved(e);
    this.isTenorEnabled(e.target.value);
  };
  isTenorEnabled = isEnabled => {
    //  ;
    if (isEnabled === '0') {
      //  //commentRemoved(isEnabled);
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
      //  //commentRemoved(isEnabled);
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

  close = () => {
    //  ;
    this.dynamicLookupVisibleAlloc = false;
    this.store.dispatch<any>(this.commonActions.hideLookup());
    this.store.dispatch<any>(
      this.commonActions.unloadedChildDetail(new Object() as Cblimit)
    );
  };

  ClearLimitDetail = () => {
    this.isUpdateEnabled = 'disabled';
    this.isAddEnabled = '';

    this.gDetailDS = new Object() as SetuplimitFacilityType;
    this.initializeDataSet();

    this.isTenorEnabled(this.gDetailForm.controls['isTenorSelected'].value);
  };

  ShowLookupLimitType(lookupId) {
    //  ;
    this.store.getState().common.csLookupObject.lookupArgs = {
      cbLmtSysSeq: this.gDetailForm.controls['masterLmtSysSeq'].value,
      searchedText: this.gDetailForm.controls['codeValueDesc'].value
    };
    this.ShowLookup(
      lookupId,
      this.store.getState().common.csLookupObject.lookupArgs
    );
    this.isTenorEnabled(this.gDetailForm.controls['isTenorSelected'].value);
  }

  // ShowLookupForLimitType = () => {
  //   this.i = 0;

  //   this.ShowLookup(this.lookupId);

  //   return this.lookupResultSet$.subscribe(data => {
  //     //  ;
  //     if (data !== 'lookupResultSet' && this.i === 0) {
  //       this.i = 1;
  //       this.isLookupLinkEnabled = true;

  //       if (this.lookupDisplayValue === '') {
  //         this.lookupDisplayValue = data.lmtTypeName;
  //         this.lookuplimittypeSysSeq = data.lmtTypeSysSeq;
  //         this.gDetailForm.controls['codeValueDesc'].setValue(data.lmtTypeName);
  //         // this.gDetailForm.controls['hierarchy'].setValue(data.lmtTypeSysSeq);
  //         // //commentRemoved(this.gDetailForm.controls['codeValueDesc'].value);
  //         // //commentRemoved( 'aa', this.gDetailForm.controls['lmtState'].value);
  //       } else {
  //         this.lookupDisplayValue =
  //           this.lookupDisplayValue + ' , ' + data.lmtTypeName;
  //         this.lookuplimittypeSysSeq =
  //           this.lookuplimittypeSysSeq + ',' + data.lmtTypeSysSeq;

  //         this.gDetailForm.controls['codeValueDesc'].setValue(
  //           this.gDetailForm.controls['codeValueDesc'].value +
  //             ' , ' +
  //             data.lmtTypeName
  //         );
  //       }

  //       return this.dataService
  //         .getNextLimitHirarchy(data.lmtTypeSysSeq)
  //         .subscribe((data1: any) => {
  //           if (data1.corrdata.length > 1) {
  //             this.isLookupLinkEnabled = false;
  //             this.lookupId = data1.corrdata[1].lmtEntityCode;
  //             //  ;
  //             for (let j = 0; j < data1.corrdata.length; j++) {
  //               let slash = '';
  //               if (j < data1.corrdata.length - 1) {
  //                 slash = ',';
  //               }
  //               // this.lk_lmtEntityCode = this.lk_lmtEntityCode + data1.corrdata[j].lmtEntityCode + slash;
  //               // code
  //               //    this.gDetailForm.controls['code'].setValue(this.gDetailForm.controls['code'].value + data1.corrdata[j].lmtEntityCode + slash);
  //             }
  //             this.gDetailForm.controls['lmtEntitySysSeq'].setValue(
  //               data1.corrdata[1].lmtEntitySysSeq
  //             );
  //             this.gDetailForm.controls['lmtEntityCode'].setValue(
  //               data1.corrdata[1].lmtEntityCode
  //             );
  //             this.gDetailForm.controls['lmtEntityName'].setValue(
  //               data1.corrdata[1].lmtEntityName
  //             );
  //             this.gDetailForm.controls['lmtKey'].setValue(
  //               data1.corrdata[1].lmtEntitySysSeq
  //             ); // ??
  //             this.gDetailForm.controls['lmtName'].setValue(
  //               data1.corrdata[1].lmtTypeCode
  //             );

  //             this.gDetailForm.controls['code'].setValue(
  //               data1.corrdata[0].lmtEntityCode +
  //                 ',' +
  //                 data1.corrdata[1].lmtEntityCode +
  //                 ',TN'
  //             );

  //             this.gDetailForm.controls['codeValue'].setValue(
  //               data1.corrdata[1].lmtTypeCode +
  //                 ',' +
  //                 data1.corrdata[1].lmtEntityName
  //             );
  //           } else {
  //             //  ;
  //             if (data1.corrdata.length !== 0) {
  //               this.gDetailForm.controls['lmtEntitySysSeq'].setValue(
  //                 data1.corrdata[0].lmtEntitySysSeq
  //               );
  //               this.gDetailForm.controls['lmtEntityCode'].setValue(
  //                 data1.corrdata[0].lmtEntityCode
  //               );
  //               this.gDetailForm.controls['lmtEntityName'].setValue(
  //                 data1.corrdata[0].lmtEntityName
  //               );
  //               this.gDetailForm.controls['lmtKey'].setValue(
  //                 data1.corrdata[0].lmtEntitySysSeq
  //               ); // ??
  //               this.gDetailForm.controls['lmtName'].setValue(
  //                 data1.corrdata[0].lmtTypeCode
  //               );

  //               this.gDetailForm.controls['code'].setValue(
  //                 data1.corrdata[0].lmtEntityCode + ',TN'
  //               );

  //               this.gDetailForm.controls['codeValue'].setValue(
  //                 data1.corrdata[0].lmtTypeCode +
  //                   ',' +
  //                   data1.corrdata[0].lmtEntityName
  //               );
  //             }
  //             this.lookupId = '';
  //             this.isLookupLinkEnabled = true;
  //           }
  //         });
  //     }
  //   });
  // };
}
