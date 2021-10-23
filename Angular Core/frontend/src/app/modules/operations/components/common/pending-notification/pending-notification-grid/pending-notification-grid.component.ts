import { Component, OnInit, ComponentFactoryResolver } from '@angular/core';
import { NgRedux } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { TransactionActions } from 'app/appstore/transaction/transaction.actions';
import { TransCollateralActions } from 'app/appstore/transaction/transCollateral/transCollateral.actions';
import { TransGuarantorActions } from 'app/appstore/transaction/transGuarantor/transGuarantor.actions';
import { DialogService } from 'app/modules/common/services/dialog.service';
import { FormBuilder } from '@angular/forms';
import { DatePipe } from '@angular/common';
import { DataService } from 'app/appstore/data.service';
import { DealCommonComponent } from '../../deal-common.component';
import { CurrencyDirectiveFunctions } from 'app/modules/common/directives/currency-directive-functions';
import { MenuActions } from 'app/appstore/menu/menu.actions';
import { CoreComponent } from 'app/modules/common/components/CoreScripts/core.component';
import { DetailComponent } from 'app/modules/common/components/CoreScripts/detail.component';
import { PendingNotification } from '../pending-notification';
import { ComponentItem } from 'app/modules/common/components/Host/component-host-item';
import { PaymentsEffectLookupComponent } from '../../payments-effect-lookup/payments-effect-lookup.component';

@Component({
  selector: 'corr-pending-notification-grid',
  templateUrl: './pending-notification-grid.component.html',
  styleUrls: ['./pending-notification-grid.component.scss']
})
export class PendingNotificationGridComponent
  extends DetailComponent<PendingNotification>
  implements OnInit {
  gridDataSource: any;
  directiveValues: any;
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
    public menuActions: MenuActions
  ) {
    super(store, commonActions, componentFactoryResolver, router, route);
  }

  loadDataChild = e => {
    //commentRemoved(e, 'EVENT');

    if (e.column && e.column.index == 0) {
      let pymntSysSeq = e.row.data.paymenySysSeq;
      this.store.dispatch<any>(this.commonActions.setLoadVisibleTemp(true));
      this.store.dispatch<any>(
        this.transactionAction.setPaymentEffectLookup(
          '/paymenteffect',
          pymntSysSeq
        )
      );
      this.ShowLookup('paymentEffectsLookup');
    }
  };

  ngOnInit() {
    this.lookupComponents = [
      new ComponentItem('paymentEffectsLookup', PaymentsEffectLookupComponent, {
        lookupUrl: '',
        targetControls: '',
        targetFields: ''
      })
    ];
    this.directiveValues = ['paymentAmount'];
    let trxTypeSysSeq =
      this.store.getState().menu.currentfFldrCod == 160 ? 1 : 3;
    //commentRemoved(this.store.getState().menu.currentfFldrCod, 'FOLDER CODE');
    this.dataService
      .getList('/payment/getpendingnotifications/' + trxTypeSysSeq)
      .subscribe(data => {
        //commentRemoved(data, 'DATA');
        this.gridDataSource = data.corrdata;
      });
  }
}
