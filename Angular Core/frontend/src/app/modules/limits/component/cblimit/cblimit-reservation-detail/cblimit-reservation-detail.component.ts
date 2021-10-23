import {
  Component,
  OnInit,
  OnDestroy,
  ComponentFactoryResolver
} from '@angular/core';

import { NgRedux, select } from '@angular-redux/store';

import { Router, ActivatedRoute } from '@angular/router';
import {
  FormBuilder,
  FormControl,
  FormGroup,
  Validators
} from '@angular/forms';
import { DatePipe } from '@angular/common';

import { CommonActions } from 'app/appstore/common/common.actions';
import { TaskConstant } from 'app/modules/common/enums-constants/task-const.const';
import { DataService } from 'app/appstore/data.service';

import { formatMessage } from 'devextreme/localization';

import { FormAndListComponent } from 'app/modules/common/components/CoreScripts/listAndForm';
import { DialogService } from 'app/modules/common/services/dialog.service';
import { SubtabActions } from 'app/appstore/subtab/subtab.actions';

import notify from 'devextreme/ui/notify';

import { ComponentItem } from 'app/modules/common/components/Host/component-host-item';
import { CurrencyDirectiveFunctions } from 'app/modules/common/directives/currency-directive-functions';

import { CblimitReservationLookupComponent } from '../cblimit-detail-grid/cblimit-detail-grid-lookup/cblimit-detail-lookup.component';
import { CustomDateFormatService } from '../../../../common/directives/custom-date-format.service';

import {
  CBLimitReservation,
  CblimitReservationPriv
} from './cblimit-reservation';

@Component({
  selector: 'corr-cblimit-reservation-detail',
  templateUrl: './cblimit-reservation-tab.component.html',
  styleUrls: ['./cblimit-reservation-detail.component.scss'],
  providers: [DatePipe]
})
export class CblimitReservationDetailComponent
  extends FormAndListComponent<CBLimitReservation>
  implements OnInit, OnDestroy {
  @select(['sysParams', 'sysParamsDetailData']) sysParams$;
  @select(['subtab', 'subtabListData']) gridData$;
  @select(['common', 'csDetailData']) parentdetailDS$;
  gActionDS: any;

  resTypeList: any;
  gActionSelected: TaskConstant;
  appLmtList = [];
  tenors: any;
  toggleList = false;
  isSave: boolean;
  isUpdate: boolean;
  toogleResType = true;
  hideGrid = false;
  isChecked = false;
  isCheckedtemp = true;
  j: number;
  tempRate: string;
  counterCcyCode: string;
  AmtCcyCode: string;
  parentValue: number;
  systemDate = new Date();
  gridListDS: any = new Object() as CBLimitReservation;
  reservationValues: any = {};
  directiveValues: any;

  private gCommentDS: {};

  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    public subtabActions: SubtabActions,
    componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public route: ActivatedRoute,
    public dialogService: DialogService,
    public cblimitReservationPriv: CblimitReservationPriv,
    private dataService: DataService,
    private formBuilder: FormBuilder,
    private datePipe: DatePipe,
    private currencyDirectiveFunctions: CurrencyDirectiveFunctions,
    public customDateFormatService: CustomDateFormatService
  ) {
    super(
      store,
      commonActions,
      subtabActions,
      componentFactoryResolver,
      router,
      route,
      1021,
      cblimitReservationPriv
    );

    this.sysParams$.subscribe(data => {
      this.tempRate = data.avgRate + ' ' + data.sbcCode;
      this.counterCcyCode = data.sbcCode;
    });

    this.parentdetailDS$.subscribe(dataoriginal => {
      const data = dataoriginal[dataoriginal.length - 1];
      this.tempRate += ' = ' + data.ccyRate + ' ' + data.ccyCode;
      this.AmtCcyCode = data.ccyCode;
      this.parentValue = data.ccyRate;
    });
  }
  ngAfterViewInit() {
    this.store.dispatch<any>(this.subtabActions.getList());
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  }
  ngOnInit() {
    this.directiveValues = ['resAmtCV', 'blkAmtCV', 'utlzAmtCV'];
    this.route.params.subscribe(params => {
      this.setInputData(
        'sysSeq',
        this.store.getState().common.inputData.sysSeq
      );
      this.setInputData('actionUrl', '/cblimitreservation');
    });

    this.store.dispatch<any>(
      this.commonActions.setInputData(
        'resTypelookupTitle',
        'Reserve Limit For Lookup'
      )
    );
    // this.gListDetailForm.controls['cbLmtVersionNo'].setValue(
    //   this.store.getState().common.inputData.parentVersionNo
    // );

    // this.gActionDS = this.getSelectActions();

    this.resTypeList = this.getresType();
    this.isUpdate = false;
    this.isSave = true;

    this.lookupComponents = [
      new ComponentItem(
        'cblimitDetailLookup',
        CblimitReservationLookupComponent,
        {
          additionalUrl: '/lookupforreservation',
          lookupUrl: '/cblimitdetail',
          targetControls: 'cbLmtDetailSysSeq,lmtName,allocated,allocatedCv',
          targetFields: 'sysSeq,codeValueDesc,totalAlloc,totalAllocCV'
        }
      )
    ];

    this.create();

    this.dataService.getCommentDetail('/standardcomment').subscribe(data => {
      this.gCommentDS = data.corrdata;
    });

    this.initializeForListDataSet();
    this.gridData$.subscribe(data => {
      if (data.length != 0) {
        this.hideGrid = true;
      }
      this.gridListDS = data;

      for (let i = 0; i < this.gridListDS.length; i++) {
        if (this.gridListDS[i].resExpireOn != null)
          this.gridListDS[i].resExpireOn = this.gridListDS[
            i
          ].resExpireOn.substr(0, 10);
        if (this.gridListDS[i].effectvDate != null)
          this.gridListDS[i].effectvDate = this.gridListDS[
            i
          ].effectvDate.substr(0, 10);

        if (this.gridListDS[i].reservationType == 1) {
          this.gridListDS[i].gpReservation = 'GP Reservation';
        } else if (this.gridListDS[i].reservationType == 2) {
          this.gridListDS[i].gpReservation = 'Temporary Allocation';
        }
      }
    });
    // this.appLmtList= this.gListDetailForm.controls['applicableLmt'].value;
    //this.gListDetailForm.controls['rate'].disable();

    this.gListDetailForm.controls['rate'].setValue(this.tempRate);
  }
  initializeForListDataSet = () => {
    this.gListDetailForm = this.formBuilder.group({
      sysSeq: [this.gformDS.sysSeq || null],
      isShare: [this.gformDS.isShare || 0],
      lmtShareSysSeq: [this.gformDS.lmtShareSysSeq || null],
      isForAllSite: [this.gformDS.isForAllSite || 1],
      siteSysSeq: [this.gformDS.siteSysSeq || null],
      isLimitCap: [this.gformDS.isLimitCap || 0],
      cbLmtDetailSysSeq: [this.gformDS.cbLmtDetailSysSeq || ''],
      resAmt: [this.gformDS.resAmt || '', Validators.required],
      resAmtCV: [this.gformDS.resAmtCV || ''],
      resExpireOn: [
        (this.gformDS.resExpireOn =
          this.datePipe.transform(this.gformDS.resExpireOn, 'yyyy-MM-dd') ||
          null)
      ],
      shortPurpose: [this.gformDS.shortPurpose || '', Validators.required],
      longPurpose: [this.gformDS.longPurpose || ''],
      restrictionSysSeq: [this.gformDS.restrictionSysSeq],
      status: [this.gformDS.status || 0],
      statusDescr: [this.gformDS.statusDescr || ''],
      utlzAmtCV: [this.gformDS.utlzAmtCV || 0],
      blkAmtCV: [this.gformDS.blkAmtCV || 0],
      mtgAmtCU: [this.gformDS.mtgAmtCU || 0],
      effectvDate: [
        (this.gformDS.effectvDate =
          this.datePipe.transform(this.gformDS.effectvDate, 'yyyy-MM-dd') ||
          this.datePipe.transform(
            this.systemDate.getFullYear() +
              '-' +
              (this.systemDate.getMonth() + 1) +
              '-' +
              this.systemDate.getDate(),
            'yyyy-MM-dd'
          )),
        Validators.required
      ],

      rate: [this.gformDS.rate || ''],
      lmtName: [this.gformDS.lmtName || '', Validators.required],
      allocatedCv: [this.gformDS.cummAllocCV || 0],
      allocated: [this.gformDS.cummAlloc || 0],
      reservationType: [this.gformDS.reservationType || 1],
      manualRestr: [this.gformDS.manualRestr || ''],
      applicableLmt: [this.gformDS.applicableLmt || ''],
      reserveLmtFor: [this.gformDS.reserveLmtFor || ''],
      versionNo: [this.gformDS.versionNo || ''],
      cbLmtVersionNo: [this.gformDS.cbLmtVersionNo]
    });
    if (
      this.gformDS.effectvDate != undefined ||
      this.gformDS.effectvDate != null
    )
      this.gListDetailForm.controls['effectvDate'].setValue(
        this.gformDS.effectvDate.substr(0, 10)
      );
    if (
      this.gformDS.resExpireOn != undefined ||
      this.gformDS.resExpireOn != null
    )
      this.gListDetailForm.controls['resExpireOn'].setValue(
        this.gformDS.resExpireOn.substr(0, 10)
      );
    // this.gListDetailForm.controls['cbLmtVersionNo'].setValue(
    //   this.store.getState().common.inputData.parentVersionNo
    // );
  };

  /*----------------List Component Actions------------------*/
  getSelectActions = (): any => {
    return [
      { id: 1, val: this.corrLocalize(TaskConstant.BACK) },
      { id: 2, val: this.corrLocalize(TaskConstant.UPDATE) },
      { id: 3, val: this.corrLocalize(TaskConstant.SAVE) },
      { id: 4, val: this.corrLocalize(TaskConstant.CLEAR) },
      { id: 5, val: this.corrLocalize(TaskConstant.VERIFY) },
      { id: 6, val: this.corrLocalize(TaskConstant.REVERTCHANGES) }
    ];
  };

  corrLocalize = key => {
    return formatMessage(key, '');
  };

  /** CP stands for cityPlace */
  ShowLookupReserveLmt = (lookupId: string) => {
    this.toggleList = false;
    this.appLmtList = [];
    this.j = 0;

    ////commentRemoved

    /** cityplace has relation with country, checking ctrySysSeq exist or not */
    if (this.store.getState().common.inputData.sysSeq === null) {
      return;
    }
    /** setting lookup args with ParentSysSeq */
    this.store.getState().common.csLookupObject.lookupArgs = {
      masterLmtSysSeq: this.store.getState().common.inputData.sysSeq
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(
      lookupId,
      this.store.getState().common.csLookupObject.lookupArgs
    );

    return this.lookupResultSet$.subscribe(data => {
      if (data !== 'lookupResultSet' && this.j === 0) {
        this.j = 1;

        while (this.appLmtList.length !== 0) {
          this.appLmtList.pop();
        }
        if (
          this.store.getState().common.inputData.cbParentsysSeq != undefined ||
          this.store.getState().common.inputData.cbParentsysSeq != null
        ) {
          this.dataService
            .getList(
              '/cblimitdetail/' +
                this.store.getState().common.inputData.cbParentsysSeq +
                '/reservationtenors'
            )
            .subscribe(mydata => {
              this.tenors = mydata.corrdata;
              // //commentRemoved("tenor data",mydata.corrdata);
              while (this.appLmtList.length !== 0) {
                this.appLmtList.pop();
              }
              for (let i = 0; i < mydata.corrdata.length; i++) {
                this.appLmtList.push(mydata.corrdata[i].lmtName);
              }
            });
        }
      }
    });
  };

  /*Reservation Type List */
  getresType = (): any => {
    return [
      { id: 1, val: 'General Purpose Reservation' },
      { id: 2, val: 'Temporary Allocation' }
    ];
  };
  appLmtSelection(e) {
    for (let i = 0; i < this.tenors.length; i++) {
      if (this.tenors[i].lmtName === e.itemData) {
        this.gListDetailForm.controls['allocated'].setValue(
          this.tenors[i].totalAlloc
        );
        this.gListDetailForm.controls['cbLmtDetailSysSeq'].setValue(
          this.tenors[i].sysSeq
        );
        this.gListDetailForm.controls['allocatedCv'].setValue(
          this.tenors[i].totalAllocCV
        );
      }
    }
  }

  create = () => {
    this.gformDS = new Object() as CBLimitReservation;
    this.initializeForListDataSet();
    this.isUpdate = false;
    this.isSave = true;
    this.gActionDS = this.getChileSelectActions(undefined);
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
    while (this.appLmtList.length !== 0) {
      this.appLmtList.pop();
    }
  };

  onSubmit(e) {
    let values = ['resAmt', 'resAmtCV', 'allocatedCv', 'allocated'];
    values.forEach(element => {
      this.currencyDirectiveFunctions.savePreviousValues(
        element,
        this.reservationValues,
        this.gListDetailForm
      );
    });

    switch (e.itemData.prvValue) {
      case -9999:
        //   this.gLocalListDS = this.gListDetailForm.value;

        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        this.showGrid();
        this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        break;

      case 440:
        if (this.isUpdate === true) {
          // ////commentRemoved
          if (this.gListDetailForm.invalid) {
            this.resetValues();
            return;
          }
          this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
          this.gformDS = this.gListDetailForm.value;
          this.update();
          this.initializeForListDataSet();
          this.currencyDirectiveFunctions.resetTheValues(
            this.reservationValues,
            this.gListDetailForm
          );
        } else {
          notify('select record first', 'warning', 500);
        }
        this.resetValues();

        break;

      case 480:
        if (this.isUpdate === false) {
          // ////commentRemoved
          // ////commentRemoved
          this.submitted = true;
          if (this.gListDetailForm.invalid) {
            this.resetValues();

            return;
          }

          this.store.dispatch<any>(this.commonActions.setLoadVisible(true));

          this.gformDS = this.gListDetailForm.value;
          this.save();
          this.initializeForListDataSet();
          this.create();
          this.submitted = false;
          // this.currencyDirectiveFunctions.resetTheValues(
          //   this.reservationValues,
          //   this.gListDetailForm
          // );
        } else {
          notify('Existing record', 'success', 3000);
        }
        this.resetValues();

        break;

      case -1:
        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        this.gformDS = this.gListDetailForm.value;
        while (
          this.appLmtList.length !== 0 &&
          this.appLmtList != undefined &&
          this.appLmtList != null
        ) {
          this.appLmtList.pop();
        }
        this.toggleList = false;
        this.create();
        break;
      case 450:
        if (this.isUpdate === true) {
          this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
          this.gformDS = this.gListDetailForm.value;
          this.delete();
          this.create();
        }
      case 460:
        if (this.isUpdate === true) {
          ////commentRemoved

          this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
          this.gformDS = this.gListDetailForm.value;

          this.verify();
          this.initializeForListDataSet();
        } else {
          // notify(
          //   'New Record. Record is not present in the list',
          //   'success',
          //   3000
          // );
        }
        this.resetValues();
        break;

      case 470:
        if (this.isUpdate === true) {
          // ////commentRemoved
          this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
          this.gformDS = this.gListDetailForm.value;
          this.revertchanges();
          this.initializeForListDataSet();
          this.currencyDirectiveFunctions.resetTheValues(
            this.reservationValues,
            this.gListDetailForm
          );
        } else {
          // notify(
          //   'New Record. Record is not present in the list',
          //   'success',
          //   3000
          // );
        }
        this.resetValues();

        break;
      default:
        this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        this.gActionDS = this.getChileSelectActions(undefined);
        this.resetValues();

        break;
    }
  }

  loadData = (e): void => {
    if (e.columnIndex === 1) {
      this.isUpdate = true;
      this.isSave = false;
      // this.gformDS = e.key;
      this.toggleList = true;
      this.store.dispatch<any>(this.subtabActions.getDetail(e.key.sysSeq));
      this.initializeForListDataSet();
    }
  };

  updateCounterValue() {
    let reserveAmt = this.currencyDirectiveFunctions.convertToSimpleValue(
      this.gListDetailForm.controls['resAmt'].value
    );
    this.gListDetailForm.controls['resAmtCV'].setValue(
      reserveAmt / this.parentValue
    );
  }

  ngOnDestroy() {
    while (this.appLmtList.length !== 0) {
      this.appLmtList.pop();
    }
    this.tenors = null;
  }

  dateChkBoxChange(e) {
    if (e.target.value === '0') {
      this.gListDetailForm
        .get('resExpireOn')
        .setValidators([Validators.required]);
    } else {
      this.gListDetailForm.get('resExpireOn').clearValidators();
    }
    this.gListDetailForm.get('resExpireOn').updateValueAndValidity();
  }
  resvTypeSelection(e) {
    this.gListDetailForm.controls['reservationType'].setValue(e.itemData.id);
    if (e.itemData.id == 1) {
      this.store.dispatch<any>(
        this.commonActions.setInputData(
          'resTypelookupTitle',
          'Reserve Limit For Lookup'
        )
      );
      this.toogleResType = true;
      this.isChecked = false;
      this.isCheckedtemp = true;
      this.gListDetailForm.get('resExpireOn').clearValidators();
    } else if (e.itemData.id == 2) {
      this.store.dispatch<any>(
        this.commonActions.setInputData(
          'resTypelookupTitle',
          'Allocate Limit For Lookup'
        )
      );
      this.toogleResType = false;
      this.isChecked = true;
      this.isCheckedtemp = false;
      this.gListDetailForm
        .get('resExpireOn')
        .setValidators([Validators.required]);
    }
    this.gListDetailForm.get('resExpireOn').updateValueAndValidity();
    if (this.gListDetailForm.invalid) {
      return true;
    }
  }
  // onSubmit(e) {
  //   if (e !== undefined && e === 'save') {
  //     this.submitted = true;
  //     if (this.gListDetailForm.invalid) {
  //       return;
  //     }
  //     this.gLocalListDS = this.gListDetailForm.value;

  //     this.save();
  //     this.submitted = false;
  //     return;
  //   }
  //   switch (this.gActionSelected) {
  //     case this.corrLocalize(TaskConstant.SAVE):
  //       this.submitted = true;
  //       if (this.gListDetailForm.invalid) {
  //         return;
  //       }
  //       this.gLocalListDS = this.gListDetailForm.value;

  //       this.save();
  //       this.submitted = false;
  //       break;

  //     case this.corrLocalize(TaskConstant.UPDATE):
  //       this.submitted = true;
  //       if (this.gListDetailForm.invalid) {
  //         return;
  //       }
  //       this.gLocalListDS = this.gListDetailForm.value;

  //       this.update();
  //       this.submitted = false;
  //       break;

  //     default:
  //       this.getSelectActions();
  //       break;
  //   }
  // }

  // update() {
  //   return this.service
  //     .updateData('', this.gLocalListDS)
  //     .subscribe((data: any) => {});
  // }

  // save() {
  //   return this.service
  //     .addData('', this.gLocalListDS)
  //     .subscribe((data: any) => {});
  // }

  // getGrid() {
  //   // return (dispatch, getState) => {
  //   this.recordID = this.store.getState().common.inputData.sysSeq;
  //   return this.service
  //     .getDetail('/cblimitreservation/grid', this.recordID)
  //     .toPromise()
  //     .then(
  //       (data: any) => {
  //         //  ;
  //         this.RsrvgridDataSource = data.corrdata;
  //       }

  //     );
  // }

  setStandardComment = (value: any) => {
    this.gListDetailForm.controls['restrictionSysSeq'].setValue(
      value.selectedItem.sysSeq
    );
    // this.gListDetailForm.controls['commentText'].setValue(this.gCommentSelected);
  };
  resetValues() {
    this.currencyDirectiveFunctions.resetTheValues(
      this.reservationValues,
      this.gListDetailForm
    );
  }
}
