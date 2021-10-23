import { Component, OnInit, ComponentFactoryResolver } from '@angular/core';
import notify from 'devextreme/ui/notify';
import { CbLimitparentComponent } from 'app/modules/common/components/CoreScripts/cb-limitparent.component';
import { SetuplimitPortFolioFacilityType } from '../portfoliocap-allocationSetup-Model';
import { select, NgRedux } from '@angular-redux/store';
import { FormBuilder, Validators } from '@angular/forms';
import { CommonActions } from 'app/appstore/common/common.actions';
import { DataService } from 'app/appstore/data.service';
import { Router, ActivatedRoute } from '@angular/router';
import { DatePipe } from '@angular/common';
import { SubtabActions } from 'app/appstore/subtab/subtab.actions';
import { Portfoliocaps } from '../portfoliocaps';
import { HttpErrorResponse } from '@angular/common/http';
import { CblimitInfoLookupComponent } from '../../cblimit/cblimit-info-lookup/cblimit-info-lookup.component';
import { ComponentItem } from 'app/modules/common/components/Host/component-host-item';
import { LimittypeLookupComponent } from 'app/modules/businesspolicy/components/limittype/limittype-lookup/limittype-lookup.component';
import { CurrencyDirectiveFunctions } from '../../../../common/directives/currency-directive-functions';
import { PortfoliocapsActions } from 'app/appstore/limit/portfoliocaps/portfolio.actions';
import { LimitCommonEnums } from '../../common/common-limit.enums';

@Component({
  selector: 'corr-portfoliocaps-detail-allocationsetup',
  templateUrl: './portfoliocaps-detail-allocationsetup.component.html',
  styleUrls: ['./portfoliocaps-detail-allocationsetup.component.scss']
})
export class PortfoliocapsDetailAllocationsetupComponent
  extends CbLimitparentComponent<SetuplimitPortFolioFacilityType>
  implements OnInit {
  // constructor() {
  //   super();
  // }

  @select(['common', 'csDetailData']) parentdetailDS$;

  setInputData: (key, value) => void = this.contructAction(
    this.commonActions.setInputData
  );

  currentDate = new Date();

  i: number;
  // lookupId = 'lmttypeLookup';
  isAddEnabled = 'disabled';
  isUpdateEnabled = 'disabled';
  transValuesChangeFromDirective: any = {};
  parentCcySysSeq = '';
  parentCcyCode = '';
  parentCcyrate = 1;

  // gDetailAllocationSetupForm: FormGroup;

  lookupTitle = 'Tenor / Expiry Date Limit Portfolio Allocations Setup';
  // allocationsetuppopup = true;
  tenorList: any;

  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    public componentFactoryResolver: ComponentFactoryResolver,
    private dataService: DataService,
    public router: Router,
    private formBuilder: FormBuilder,
    public route: ActivatedRoute,
    public portfoliocapActions: PortfoliocapsActions,
    private currencyDirectiveFunctions: CurrencyDirectiveFunctions
  ) {
    super(
      store,
      commonActions,
      componentFactoryResolver,
      router,
      route,
      'Tenor / Expiry Date Limit Portfolio Allocations Setup'
    );
  }
  initializeDataSet = () => {
    this.gDetailForm = this.formBuilder.group({
      sysSeq: [this.gDetailDS.sysSeq || ''],
      masterLmtSysSeq: [this.gDetailDS.masterLmtSysSeq || ''],
      cbSysSeq: [this.gDetailDS.cbSysSeq || ''],
      lmtTypeSysSeq: [this.gDetailDS.lmtTypeSysSeq || ''],
      // cbLmtTypeInfoSysSeq: [this.gDetailDS.cbLmtTypeInfoSysSeq || ''],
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
      // //commentRemoved(data);
      const data = dataoriginal[dataoriginal.length - 1];
      this.parentCcySysSeq = data.ccySysSeq;
      this.parentCcyCode = data.ccyCode;
      this.parentCcyrate = data.ccyRate;
      this.gDetailForm.controls['masterLmtSysSeq'].setValue(data.sysSeq);
      this.gDetailForm.controls['cbSysSeq'].setValue(data.cbSysSeq);
      this.gDetailForm.controls['masterLmtVersionNo'].setValue(data.versionNo);
    });
  };

  ngOnInit() {
    const pfLimitDetailGridData = this.store.getState().common.csLookupObject
      .lookupArgs;
    //  ;

    this.lookupComponents = [
      new ComponentItem('lmttypeLookup', LimittypeLookupComponent, {
        lookupUrl: '/limittype',
        targetControls: 'lTSysSeq,lTName',
        targetFields: 'sysSeq, lmtTypeName'
        // targetControls:
        //   'cbLmtTypeInfoSysSeq,lmtName,code,codeValue,codeValueDesc,codeValueSysSeq,hierarchy,hierarchyList,lmtEntitySysSeq,lmtKey,lmtTypeCode',
        // targetFields:
        //   'sysSeq,lmtTypeCode,code,codeValue,codeValueDesc,codeValueSysSeq,hierarchy,hierarchyList,lmtEntitySysSeq,lmtKey,lmtTypeCode'
      })
    ];

    this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
    if (
      pfLimitDetailGridData.portfoliolimitAllocSysSeq !== '' &&
      pfLimitDetailGridData.portfoliolimitAllocSysSeq !== undefined
    ) {
      //  ;
      this.isUpdateEnabled = '';
      this.isAddEnabled = 'disabled';
      this.getSpecificDetail(pfLimitDetailGridData.portfoliolimitAllocSysSeq);
    } else {
      //  ;
      // ////commentRemoved!');
      this.isUpdateEnabled = 'disabled';
      this.isAddEnabled = '';

      this.ClearLimitDetail();
    }

    this.getSpecificDetail(pfLimitDetailGridData.portfoliolimitAllocSysSeq);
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
    if (limitTypeDetailsysSeq === null || limitTypeDetailsysSeq === undefined) {
      return;
    }
    this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
    // return (dispatch) => {
    return this.dataService
      .getDetail('/portfoliolimitdetail', limitTypeDetailsysSeq)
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
        ) === true
      ) {
        this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        return;
      }
      this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
      this.dataService
        .addData('/portfoliolimitdetail', this.gDetailDS)
        .subscribe(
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
      if (this.gDetailForm.controls['isTenorSelected'].value === '0') {
        this.gDetailForm.controls['isTenor'].setValue(0);
        this.calculateTenorFromDefinedValue();
      } else {
        this.gDetailForm.controls['isTenor'].setValue(1);
        this.calculateTenorFromDate();
      }

      this.gDetailDS = this.gDetailForm.value;
      this.gDetailDS.code = this.gDetailDS.code + ',TN';
      this.dataService
        .updateData('/portfoliolimitdetail', this.gDetailDS)
        .subscribe(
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

      // this.save();
      this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
      this.submitted = false;
      // this.refreshParentGridnCloseWindow();
      return;
    } else if (e !== undefined && e === 'delete') {
      this.deleteLimitAllocation();
    }
  }

  deleteLimitAllocation() {
    this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
    return this.dataService
      .deleteData('/portfoliolimitdetail', {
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
    // for Refreshing Allocation Setup Grid
    this.store.dispatch<any>(
      this.portfoliocapActions.getPortfolioDetailGrid(
        LimitCommonEnums.PORTFOLIO_DETAIL_GRID_URL
      )
    );
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
    this.refreshParentDetail();
    this.close();
  }
  refreshParentDetail() {
    this.store.dispatch<any>(this.commonActions.getDetail());
    // this.close();
  }

  calculateTenorFromDefinedValue = () => {
    let multiplicationConstant;
    const value = this.gDetailForm.controls['tenorCalender'].value;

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

    const res =
      Math.abs(
        <any>new Date(this.gDetailForm.controls['tenorDate'].value) -
          <any>new Date(this.gDetailForm.controls['currentDate'].value)
      ) / 1000;

    this.gDetailForm.controls['tenorValue'].setValue(Math.floor(res / 86400));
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
      { id: 'D', val: 'Day' },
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
      this.commonActions.unloadedChildDetail(new Object() as Portfoliocaps)
    );
  };

  ClearLimitDetail = () => {
    this.isUpdateEnabled = 'disabled';
    this.isAddEnabled = '';

    this.gDetailDS = new Object() as SetuplimitPortFolioFacilityType;
    this.initializeDataSet();

    this.isTenorEnabled(this.gDetailForm.controls['isTenorSelected'].value);
  };

  ShowLookupForLimitType = lookupId => {
    //  ;
    this.i = 0;
    this.store.getState().common.csLookupObject.lookupArgs = {
      lmtCatSysSeq: 1040
    };
    this.ShowLookup(
      lookupId,
      this.store.getState().common.csLookupObject.lookupArgs
    );

    return this.lookupResultSet$.subscribe(data => {
      //  ;
      if (data !== 'lookupResultSet' && this.i === 0) {
        this.i = 1;
        //  this.isLookupLinkEnabled = true;

        //commentRemoved(data);
        if (this.gDetailForm.controls['codeValueDesc'].value === '') {
          this.gDetailForm.controls['codeValueDesc'].setValue(data.lTName);
          this.gDetailForm.controls['codeValueSysSeq'].setValue(data.lTSysSeq);

          this.gDetailForm.controls['lmtTypeSysSeq'].setValue(data.lTSysSeq);

          this.gDetailForm.controls['hierarchy'].setValue(data.lTSysSeq);
        } else {
          this.gDetailForm.controls['codeValueDesc'].setValue(
            this.gDetailForm.controls['codeValueDesc'].value +
              ' , ' +
              data.lTName
          );

          this.gDetailForm.controls['codeValueSysSeq'].setValue(
            this.gDetailForm.controls['codeValueSysSeq'].value +
              ',' +
              data.lTSysSeq
          );

          //  ;
        }
        // //commentRemoved(data.lTSysSeq);
        //  ;
        return this.dataService
          .getNextLimitHirarchy(data.lTSysSeq)
          .subscribe((data1: any) => {
            //  ;
            if (data1.corrdata.length > 2) {
              //     ////commentRemoved1');
              //  this.lookupenableValidation = false;
            }
            if (data1.corrdata.length !== 0 && data1.corrdata.length <= 2) {
              //    ////commentRemoved2');
              //    this.lookupenableValidation = true;
            }
            if (data1.corrdata.length === 0) {
              //  ////commentRemoved3');
              //    this.lookupenableValidation = true;
            }

            if (data1.corrdata.length > 2) {
              // this.isLookupLinkEnabled = false;
              // this.lookupIdmultipleloojkup = data1.corrdata[1].lmtEntityCode;
              // //commentRemoved(this.lookupIdmultipleloojkup);

              this.gDetailForm.controls['lmtEntitySysSeq'].setValue(
                data1.corrdata[1].lmtEntitySysSeq
              );

              this.gDetailForm.controls['lmtKey'].setValue(
                data1.corrdata[1].lmtEntitySysSeq
              );

              this.gDetailForm.controls['code'].setValue(
                data1.corrdata[0].lmtEntityCode +
                  ',' +
                  data1.corrdata[1].lmtEntityCode +
                  ',TN'
              );

              this.gDetailForm.controls['hierarchyList'].setValue(
                data1.corrdata[0].sysSeq +
                  ',' +
                  data1.corrdata[1].sysSeq +
                  ',' +
                  data1.corrdata[2].sysSeq
              );

              this.gDetailForm.controls['codeValue'].setValue(
                data1.corrdata[1].lmtTypeCode +
                  ',' +
                  data1.corrdata[1].lmtEntityName
              );

              // this.gDetailForm.controls['lmtTypeSysSeq'].setValue(
              //   data1.corrdata[1].lmtEntitySysSeq
              // );
            } else {
              if (data1.corrdata.length !== 0) {
                this.gDetailForm.controls['lmtEntitySysSeq'].setValue(
                  data1.corrdata[0].lmtEntitySysSeq
                );

                this.gDetailForm.controls['lmtKey'].setValue(
                  data1.corrdata[0].lmtEntitySysSeq
                );

                this.gDetailForm.controls['code'].setValue(
                  data1.corrdata[0].lmtEntityCode + ',TN'
                );

                this.gDetailForm.controls['codeValue'].setValue(
                  data1.corrdata[0].lmtTypeCode
                );

                this.gDetailForm.controls['hierarchyList'].setValue(
                  data1.corrdata[0].sysSeq + ',' + data1.corrdata[1].sysSeq
                );
              }

              // this.lookupIdmultipleloojkup = '';
              // this.isLookupLinkEnabled = true;
            }
          });
      }
    });
  };
}
