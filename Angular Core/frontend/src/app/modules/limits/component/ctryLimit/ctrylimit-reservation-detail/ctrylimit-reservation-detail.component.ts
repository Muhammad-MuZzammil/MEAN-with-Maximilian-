import {
  Component,
  OnInit,
  OnDestroy,
  ComponentFactoryResolver
} from '@angular/core';
import { DatePipe } from '@angular/common';

import { select, NgRedux } from '@angular-redux/store';

import { Router, ActivatedRoute } from '@angular/router';
import { FormBuilder, Validators } from '@angular/forms';

import { FormAndListComponent } from 'app/modules/common/components/CoreScripts/listAndForm';
import { TaskConstant } from 'app/modules/common/enums-constants/task-const.const';
import { CommonActions } from 'app/appstore/common/common.actions';
import { SubtabActions } from 'app/appstore/subtab/subtab.actions';
import { DialogService } from 'app/modules/common/services/dialog.service';
import { DataService } from 'app/appstore/data.service';

import notify from 'devextreme/ui/notify';

import { ComponentItem } from 'app/modules/common/components/Host/component-host-item';

import { formatMessage } from 'devextreme/localization';

import { CurrencyDirectiveFunctions } from 'app/modules/common/directives/currency-directive-functions';

import { CtrylimitDetailGridLookupComponent } from '../ctrylimit-detail-grid/ctrylimit-detail-grid-lookup/ctrylimit-detail-grid-lookup.component';
import { CustomDateFormatService } from '../../../../common/directives/custom-date-format.service';

import {
  CtryLimitReservation,
  CtrylimitReservationPriv
} from './ctrylimit-reservation';
@Component({
  selector: 'corr-ctrylimit-reservation-detail',
  templateUrl: './ctrylimit-reservation-detail.component.html',
  styleUrls: ['./ctrylimit-reservation-detail.component.scss'],
  providers: [DatePipe]
})
export class CtrylimitReservationDetailComponent
  extends FormAndListComponent<CtryLimitReservation>
  implements OnInit, OnDestroy {
  @select(['subtab', 'subtabListData']) gridData$;
  @select(['common', 'csDetailData']) parentdetailDS$;
  @select(['sysParams', 'sysParamsDetailData']) sysParams$;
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
  gridListDS: any = new Object() as CtryLimitReservation;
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
    public ctrylimitReservationPriv: CtrylimitReservationPriv,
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
      ctrylimitReservationPriv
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
    // this.route.params.subscribe(params => {
    //   this.setInputData(
    //     'sysSeq',
    //     this.store.getState().common.inputData.sysSeq
    //   );
    //   this.setInputData('actionUrl', '/ctrylimitreservation');
    // });

    this.store.dispatch<any>(
      this.commonActions.setInputData(
        'ctryResTypelookupTitle',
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
        'ctrylimitDetailLookup',
        CtrylimitDetailGridLookupComponent,
        {
          additionalUrl: '/lookupforreservation',
          lookupUrl: '/ctrylimitdetail',
          targetControls: 'ctryLmtDetailSysSeq,lmtName,allocated,allocatedCv',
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

    this.gListDetailForm.controls['rate'].setValue(this.tempRate);
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  }
  initializeForListDataSet = () => {
    this.gListDetailForm = this.formBuilder.group({
      sysSeq: [this.gformDS.sysSeq || null],
      isShare: [this.gformDS.isShare || 0],
      lmtShareSysSeq: [this.gformDS.lmtShareSysSeq || null],
      isForAllSite: [this.gformDS.isForAllSite || 1],
      siteSysSeq: [this.gformDS.siteSysSeq || null],
      isLimitCap: [this.gformDS.isLimitCap || 0],
      ctryLmtDetailSysSeq: [this.gformDS.ctryLmtDetailSysSeq || ''],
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
      allocatedCv: [this.gformDS.cummAllocCV || ''],
      allocated: [this.gformDS.cummAlloc || null],
      reservationType: [this.gformDS.reservationType || 1],
      manualRestr: [this.gformDS.manualRestr || ''],
      applicableLmt: [this.gformDS.applicableLmt || ''],
      reserveLmtFor: [this.gformDS.reserveLmtFor || ''],
      versionNo: [this.gformDS.versionNo || ''],
      cbLmtVersionNo: [this.gformDS.cbLmtVersionNo]
    });

    // tslint:disable-next-line: triple-equals
    if (
      this.gformDS.effectvDate != undefined ||
      this.gformDS.effectvDate != null
    ) {
      this.gListDetailForm.controls['effectvDate'].setValue(
        this.gformDS.effectvDate.substr(0, 10)
      );
    }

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
          this.store.getState().common.inputData.ctryParentsysSeq !=
            undefined ||
          this.store.getState().common.inputData.ctryParentsysSeq != null
        ) {
          this.dataService
            .getList(
              '/ctrylimitdetail/' +
                this.store.getState().common.inputData.ctryParentsysSeq +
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
        this.gListDetailForm.controls['ctryLmtDetailSysSeq'].setValue(
          this.tenors[i].sysSeq
        );
        this.gListDetailForm.controls['allocatedCv'].setValue(
          this.tenors[i].totalAllocCV
        );
        this.gListDetailForm.controls['allocated'].disable();
        this.gListDetailForm.controls['allocatedCv'].disable();
      }
    }
  }
  create = () => {
    //debugger
    this.gformDS = new Object() as CtryLimitReservation;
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
      case -9999: //Back to Grid
        //   this.gLocalListDS = this.gListDetailForm.value;

        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        this.showGrid();
        this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        break;

      case 440: //Update
        if (this.isUpdate === true) {
          // ////commentRemoved
          if (this.gListDetailForm.invalid) {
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
        break;

      case 480:
        if (this.isUpdate === false) {
          // ////commentRemoved
          // ////commentRemoved
          this.submitted = true;
          if (this.gListDetailForm.invalid) {
            return;
          }
          this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
          // this.gListDetailForm.controls['cbLmtSysSeq'].setValue(
          //   this.store.getState().common.inputData.sysSeq
          // );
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

      case 460:
        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        if (this.isUpdate === true) {
          ////commentRemoved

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
      case 450:
        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        if (this.isUpdate === true) {
          this.gformDS = this.gListDetailForm.value;
          this.delete();
          this.create();
        }
      case 470:
        if (this.isUpdate === true) {
          this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
          ////commentRemoved

          this.gformDS = this.gListDetailForm.value;

          this.revertchanges();
          this.initializeForListDataSet();
          this.currencyDirectiveFunctions.resetTheValues(
            this.reservationValues,
            this.gListDetailForm
          );
        } else {
          this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
          // notify(
          //   'New Record. Record is not present in the list',
          //   'success',
          //   3000
          // );
        }
        break;
      default:
        this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        this.gActionDS = this.getChileSelectActions(undefined);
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

  ngOnDestroy() {
    while (this.appLmtList.length !== 0) {
      this.appLmtList.pop();
    }
    this.tenors = null;
  }

  resvTypeSelection(e) {
    this.gListDetailForm.controls['reservationType'].setValue(e.value);
    if (e.value == 1) {
      this.toogleResType = true;
      this.isChecked = false;
      this.isCheckedtemp = true;
      this.gListDetailForm.get('resExpireOn').clearValidators();
      this.store.dispatch<any>(
        this.commonActions.setInputData(
          'ctryResTypelookupTitle',
          'Reserve Limit For Lookup'
        )
      );
    } else {
      this.toogleResType = false;
      this.isChecked = true;
      this.isCheckedtemp = false;
      this.gListDetailForm
        .get('resExpireOn')
        .setValidators([Validators.required]);
      this.store.dispatch<any>(
        this.commonActions.setInputData(
          'ctryResTypelookupTitle',
          'Allocate Limit For Lookup'
        )
      );
    }
    this.gListDetailForm.get('resExpireOn').updateValueAndValidity();
    if (this.gListDetailForm.invalid) {
      return true;
    }
  }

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
