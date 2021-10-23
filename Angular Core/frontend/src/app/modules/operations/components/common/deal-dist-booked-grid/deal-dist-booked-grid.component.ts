import { Component, OnInit, ComponentFactoryResolver } from '@angular/core';
import { LookupComponent } from 'app/modules/common/components/CoreScripts/lookup.component';
import { NgRedux } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { TransactionActions } from 'app/appstore/transaction/transaction.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { DataService } from 'app/appstore/data.service';
import { OperationCommonEnums } from 'app/modules/common/enums-constants/operation-common.enums';

@Component({
  selector: 'corr-deal-dist-booked-grid',
  templateUrl: './deal-dist-booked-grid.component.html',
  styleUrls: ['./deal-dist-booked-grid.component.scss']
})
export class DealDistBookedGridComponent extends LookupComponent<any> {
  incomingSearchText: string = this.store.getState().common.csLookupObject
    .lookupArgs.searchedText;

  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public route: ActivatedRoute,
    public transactionAction: TransactionActions
  ) {
    super(
      store,
      commonActions,
      componentFactoryResolver,
      router,
      route,
      'Distribution'
    );
  }

  setTextForSearchPanel(incomingSearchText: string) {
    this.incomingSearchText = incomingSearchText;
  }

  selectRecord = e => {
    if (e.rowType === 'filter' || e.rowType === 'header') {
      return;
    }

    const targetControls = this.store
      .getState()
      .common.csLookupObject.targetControls.split(',');
    const targetFields = this.store
      .getState()
      .common.csLookupObject.targetFields.split(',');

    const that = this;

    let i = 0;
    targetControls.forEach(element => {
      that.lookupDS[element.trim()] = e.data[targetFields[i].trim()];
      i++;
    });

    this.store.dispatch<any>(
      this.commonActions.setInputData('actionUrl', '/distribution')
    );

    this.store.dispatch<any>(
      this.commonActions.setInputData('sysSeq', e.key.sysSeq)
    );

    this.store.dispatch<any>(
      this.commonActions.setInputData('distSysSeq', e.key.sysSeq)
    );

    this.router.navigate(['/corrrisk/operations/distribution', 0]);

    this.closePopup();
  };
}
