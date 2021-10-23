import {
  Component,
  OnInit,
  ComponentFactoryResolver,
  ViewChild
} from '@angular/core';

import { NgRedux, select } from '@angular-redux/store';

import { Router, ActivatedRoute } from '@angular/router';
import { FormBuilder } from '@angular/forms';
import { DatePipe } from '@angular/common';

import { CommonActions } from 'app/appstore/common/common.actions';
import { TransactionActions } from 'app/appstore/transaction/transaction.actions';
import { TransCollateralActions } from 'app/appstore/transaction/transCollateral/transCollateral.actions';
import { TransGuarantorActions } from 'app/appstore/transaction/transGuarantor/transGuarantor.actions';
import { DialogService } from 'app/modules/common/services/dialog.service';
import { DataService } from 'app/appstore/data.service';
import { CurrencyDirectiveFunctions } from 'app/modules/common/directives/currency-directive-functions';
import { MenuActions } from 'app/appstore/menu/menu.actions';
import { CoreComponent } from 'app/modules/common/components/CoreScripts/core.component';
import { DetailComponent } from 'app/modules/common/components/CoreScripts/detail.component';
import { ComponentItem } from 'app/modules/common/components/Host/component-host-item';

import notify from 'devextreme/ui/notify';

import { PaymentNotification } from '../payment-notification';
import { DealCommonComponent } from '../../deal-common.component';
import { PaymentsEffectLookupComponent } from '../../payments-effect-lookup/payments-effect-lookup.component';
import { CustomDateFormatService } from '../../../../../common/directives/custom-date-format.service';
import { DxDataGridComponent } from 'devextreme-angular';
import { TransactionDetailLookupComponent } from '../../../transaction/transaction-detail-lookup/transaction-detail-lookup.component';
import { ParticipationBoughtDetailLookupComponent } from '../../../participation-bought/participation-bought-detail-lookup/participation-bought-detail-lookup.component';
import { TaskConstant } from 'app/modules/common/enums-constants/task-const.const';

@Component({
  selector: 'corr-payment-notification-grid',
  templateUrl: './payment-notification-grid.component.html'
})
export class PaymentNotificationGridComponent
  extends DetailComponent<PaymentNotification>
  implements OnInit {
  @ViewChild(DxDataGridComponent) dataGrid: DxDataGridComponent;
  @select(['common', 'errormsg']) $errorMsg: any;
  errorMsgSubscriber: any;
  gridDataSource: any;
  directiveValues: any;
  parentDetailControls: any;
  parentDetailFields: any;
  dealType: any;
  gridType: any;
  trxTypeSysSeq: any;
  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public route: ActivatedRoute,
    public transactionAction: TransactionActions,
    public transCollateralAction: TransCollateralActions,
    public transGuarantorAction: TransGuarantorActions,
    public dialogService: DialogService,
    private formBuilder: FormBuilder,
    private datePipe: DatePipe,
    public dataService: DataService,
    public dealCommon: DealCommonComponent,
    public currencyDirectiveFunctions: CurrencyDirectiveFunctions,
    public menuActions: MenuActions,
    public customDateFormatService: CustomDateFormatService
  ) {
    super(store, commonActions, componentFactoryResolver, router, route);

    this.errorMsgSubscriber = this.$errorMsg.subscribe(data => {
      if (data) {
        console.log(data, 'DATA');
        if (data == 'Payment is Approved and Posted.') {
          this.ngOnInit();
        }
      }
    });
  }

  loadDataChild = e => {
    //commentRemoved(e, 'EVENT');
    //  debugger;
    if (e.column && e.column.index == 0 && this.gridType == 'payment') {
      let pymntSysSeq = e.row.data.paymenySysSeq;
      let status = e.row.data.status;
      // //commentRemoved("STATUS OF PAYMENT",status);
      this.store.dispatch<any>(
        this.commonActions.setInputData('paymentStatus', status)
      );
      this.store.dispatch<any>(this.commonActions.setLoadVisibleTemp(true));
      this.store.dispatch<any>(
        this.transactionAction.setPaymentEffectLookup(
          '/paymenteffect',
          pymntSysSeq
        )
      );
      this.ShowLookup('paymentEffectsLookup');
    } else if (
      e.column &&
      e.column.index == 0 &&
      this.gridType == 'maturityschedule'
    ) {
      let pymntSysSeq = e.row.data.paymenySysSeq;
      this.paymentRecieved(pymntSysSeq);
    }
  };

  loadData(e) {
    if (e.column && e.column.index == 1) {
      let parentDealSysSeq = e.row.data.parentDealSysSeq;

      if (this.trxTypeSysSeq == 1) {
        this.TransDetailShowLookup('parentLookup', parentDealSysSeq);
      } else if (this.trxTypeSysSeq == 3) {
        this.store.dispatch<any>(
          this.commonActions.setInputData('hideInsertComment', true)
        );
        this.store.dispatch<any>(
          this.commonActions.setInputData('gActionDsPb', [
            {
              prvValue: 1780,
              action: this.corrLocalize(TaskConstant.INSERT_VIEW_COMMENTS)
            },
            {
              prvValue: 1510,
              action: this.corrLocalize(TaskConstant.VIEW_LIMIT_AVAILABILITY)
            }
          ])
        );

        this.store.dispatch<any>(
          this.commonActions.setInputData(
            'pbDetailLookupSysSeq',
            parentDealSysSeq
          )
        );
        this.ShowLookup('pbLookup');
      }
    }
  }

  paymentRecieved(sysSeq) {
    this.dataService
      .addData('/maturityschedule/paymentrecieved', { sysSeq: sysSeq })
      .subscribe(
        data => {
          //commentRemoved(data, 'MSG');
          notify(data.msg);
          this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
          this.ngOnInit();
        },
        err => {
          this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
          notify('Something went wrong...');
        }
      );
  }

  TransDetailShowLookup = (lookupId: string, prntSysSeq) => {
    /** calling the lookup with the given lookupArgs */

    this.store.dispatch<any>(
      this.commonActions.setInputData('CurrentRoute', '')
    );

    this.store.dispatch<any>(
      this.commonActions.setInputData('newWindowSysSeq', prntSysSeq)
    );
    this.store.dispatch<any>(
      this.commonActions.setInputData('newWindowActionUrl', '/transaction')
    );
    this.store.dispatch<any>(
      this.commonActions.setInputData(
        'newWindowGuaranterUrl',
        '/transaction/' + prntSysSeq + '/guarantor'
      )
    );

    this.store.dispatch<any>(
      this.transactionAction.getTransDetailLookup('/transaction', prntSysSeq)
    );

    this.ShowLookup(
      lookupId,
      this.store.getState().common.csLookupObject.lookupArgs
    );
  };

  onToolbarPreparing(e) {
    e.toolbarOptions.items.unshift(
      {
        location: 'after',
        template: ' '
      },
      {
        location: 'after',
        widget: 'dxButton',
        options: {
          icon: 'refresh',
          hint: this.corrLocalize('refresh'),
          onClick: this.refreshDataGrid.bind(this)
        }
      }
    );
  }

  refreshDataGrid() {
    this.dataGrid.instance.refresh();
  }

  ngOnInit() {
    this.lookupComponents = [
      new ComponentItem('paymentEffectsLookup', PaymentsEffectLookupComponent, {
        lookupUrl: '',
        targetControls: '',
        targetFields: ''
      }),
      new ComponentItem('parentLookup', TransactionDetailLookupComponent, {
        lookupUrl: '/transaction',
        targetControls: this.parentDetailControls,
        targetFields: this.parentDetailFields
      }),
      new ComponentItem('pbLookup', ParticipationBoughtDetailLookupComponent, {
        lookupUrl: '/partbought',
        targetControls: this.parentDetailControls,
        targetFields: this.parentDetailFields
      })
    ];
    this.directiveValues = ['paymentAmount'];
    let menu = this.store.getState().menu;
    this.trxTypeSysSeq = menu.currentfFldrCod == 160 ? 1 : 3;
    this.dealType = this.trxTypeSysSeq;
    let controller = '/payment/';
    this.gridType = 'payment';
    let url = '';
    let extraUrl = '';
    switch (menu.currentUrl.split('/')[2]) {
      case 'payment':
        url = 'getpaymentnotificationsfrompendingnotifications/';
        break;
      case 'paymentdue':
        // //commentRemoved(
        //   this.getFieldFromSysParam('dueOverDuePrPymnt'),
        //   "('dueOverDuePrPymnt')"
        // );
        url = 'getpaymentdueoverdue/';
        controller = '/maturityschedule/';
        this.gridType = 'maturityschedule';
        extraUrl =
          '?dueOverDuePrPymnt=' +
          this.getFieldFromSysParam('dueOverDuePrPymnt');
        break;
      default:
        url = 'getpaymentnotifications/';
        break;
    }
    // url =
    //   menu.currentUrl.split('/')[2] == 'payment'
    //     ? 'getpaymentnotificationsfrompendingnotifications/'
    //     : 'getpaymentnotifications/';
    //commentRemoved(this.store.getState().menu.currentfFldrCod, 'FOLDER CODE');
    //commentRemoved(controller + url + trxTypeSysSeq + extraUrl, 'URL');
    this.dataService
      .getList(controller + url + this.trxTypeSysSeq + extraUrl)
      .subscribe(data => {
        //commentRemoved(data, 'DATA');
        this.gridDataSource = data.corrdata;
        // this.gridDataSource = this.customDateFormatService.dateTransformation(data.corrdata)
        // console.log("this.gridDataSource ",this.gridDataSource)
      });
  }
}
