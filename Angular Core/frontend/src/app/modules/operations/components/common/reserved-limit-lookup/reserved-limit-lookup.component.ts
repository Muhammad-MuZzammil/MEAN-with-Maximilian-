import {
  Component,
  OnInit,
  OnDestroy,
  ComponentFactoryResolver,
  ViewChild
} from '@angular/core';
import { CoreComponent } from 'app/modules/common/components/CoreScripts/core.component';
import { NgRedux, select } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { DxDataGridComponent } from 'devextreme-angular';
import { localizeData } from 'app/modules/common/directives/currency-directive-functions';
import { DecimalPipe } from '@angular/common';
import { CurrencyDirectiveFunctions } from 'app/modules/common/directives/currency-directive-functions';

@Component({
  selector: 'corr-reserved-limit-lookup',
  templateUrl: './reserved-limit-lookup.component.html',
  styleUrls: ['./reserved-limit-lookup.component.scss']
})
export class ReservedLimitLookupComponent extends CoreComponent
  implements OnInit, OnDestroy {
  @select(['common', 'reservedLimitData']) reservedLimitDataList$;
  @select(['sysParams', 'sysParamsDetailData']) sysParams$;

  @ViewChild('dxResrlmt') dxResrlmt: DxDataGridComponent;

  ReservedLookupVisible;
  lookupTitle: string;
  systemBaseCurrency: any;
  reservedLimitDS: any;
  operationActionType;
  reservedLimitActualDS;
  reservedLimitSavingDto: any = [];

  localizeData;
  amountValues;

  valuesChange: any = {};

  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    public router: Router,
    public activatedRoute: ActivatedRoute,
    public decimalPipe: DecimalPipe,
    private currencyDirectiveFunctions: CurrencyDirectiveFunctions
  ) {
    super(store, router, activatedRoute, commonActions);

    this.localizeData = localizeData;

    this.amountValues = {
      allocAmtCv: 2,
      blockAmtCv: 2,
      utilizedAmtCV: 2,
      availableReservedAmt: 2
    };

    this.OnInit();

    this.store.subscribe(() => {
      this.ReservedLookupVisible = this.store.getState().common.isShowLookupReservedLimit;
    });

    this.reservedLimitDataList$.subscribe(data => {
      console.log(data);
      this.reservedLimitActualDS = data;
      this.reservedLimitDS = this.localizeData(
        data.data.appResrvDtos,
        this.amountValues
      );
    });
  }

  OnInit = () => {
    setTimeout(() => {
      this.ngOnInit();
    }, 0);
  };

  ngOnInit() {
    console.log('i am reservation');
    this.lookupTitle = 'Reserved / Temporary Allocated Limit Selection Lookup';
    this.store.dispatch<any>(
      this.commonActions.showlookupReservedLimitLookup()
    );
    this.operationActionType = this.store.getState().common.operationActionType;
    // this.store.dispatch<any>(
    //   this.commonActions.getReservedLimitList(
    //     '/transaction/195439/reservations/2'
    //   )
    // );

    this.sysParams$.subscribe(data => {
      this.systemBaseCurrency = '[' + data.sbcCode + ']';
    });
  }

  closePopupReservedLimit() {
    this.store.dispatch<any>(this.commonActions.setReservedLimitWindow(null));

    this.store.dispatch<any>(
      this.commonActions.hidelookupReservedLimitLookup()
    );

    this.store.dispatch<any>(this.commonActions.setReservedLimitWindow(null));
  }

  setRadioButtons(e) {
    console.log(e);
    console.log(this.reservedLimitDS);
    for (let i = 0; i < this.reservedLimitDS.length; i++) {
      if (e.rowType === 'group') {
        if (e.groupIndex === 0) {
          return;
        } else if (e.groupIndex === 1) {
          for (let j = 0; j < e.data.items.length; j++) {
            e.data.items[j].selected = 0;
          }
          // if (e.data.actorDescrGroup === this.reservedLimitDS[i].actorDescrGroup) {
          //   this.reservedLimitDS[i].selected = 0;
          // }
        }
      } else if (e.rowType === 'data') {
        if (
          e.data.actorDescrGroup === this.reservedLimitDS[i].actorDescrGroup
        ) {
          if (
            e.data.reservationSysSeq ===
            this.reservedLimitDS[i].reservationSysSeq
          ) {
            this.reservedLimitDS[i].selected = 1;
          } else {
            this.reservedLimitDS[i].selected = 0;
          }
        }
      }
    }
    console.log(this.reservedLimitDS);
    this.dxResrlmt.instance.refresh();
  }

  onRowPrepared(e) {
    if (e.rowType === 'group') {
      for (let k = 0; k < e.data.items.length; k++) {
        if (e.data.items[k].selected === 1) {
          return 0;
        }
      }
      return 1;
    }
  }

  proceedFromRsrvdLmt() {
    for (let i = 0; i < this.reservedLimitDS.length; i++) {
      debugger;
      this.reservedLimitDS[
        i
      ].allocAmtCv = this.currencyDirectiveFunctions.convertToSimpleValue(
        this.reservedLimitDS[i].allocAmtCv
      );
      this.reservedLimitDS[
        i
      ].blockAmtCv = this.currencyDirectiveFunctions.convertToSimpleValue(
        this.reservedLimitDS[i].blockAmtCv
      );
      this.reservedLimitDS[
        i
      ].utilizedAmtCV = this.currencyDirectiveFunctions.convertToSimpleValue(
        this.reservedLimitDS[i].utilizedAmtCV
      );
      this.reservedLimitDS[
        i
      ].availableReservedAmt = this.currencyDirectiveFunctions.convertToSimpleValue(
        this.reservedLimitDS[i].availableReservedAmt
      );
    }

    console.log(this.reservedLimitDS);
    console.log(this.reservedLimitActualDS);
    const data = {
      appResrvDtos: this.reservedLimitDS,

      intData: this.reservedLimitActualDS.data.intData,

      longData: this.reservedLimitActualDS.data.longData,

      resrvSelected: true,
      stringData: this.reservedLimitActualDS.data.stringData
    };

    if (this.operationActionType === 'Approve') {
      // open validity of approval window here, before approve
      this.store.dispatch<any>(
        this.commonActions.approveRecord(data, this.constructor)
      );
    } else if (this.operationActionType === 'Reserve') {
      this.store.dispatch<any>(
        this.commonActions.reserveLimitRecord(data, this.constructor)
      );
    }
    // else if (this.operationActionType === 'Decline') {
    //   this.store.dispatch<any>(
    //     this.commonActions.reserveLimitRecord(data, this.constructor)
    //   );
    //   this.showGrid();
    // }

    this.store.dispatch<any>(this.commonActions.setReservedLimitWindow(null));

    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  }
}
