import {
  Component,
  OnInit,
  ComponentFactoryResolver,
  OnDestroy
} from '@angular/core';
import { NgRedux, select } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { LookupComponent } from 'app/modules/common/components/CoreScripts/lookup.component';
import { ViewMoreDetail } from 'app/modules/operations/components/common/view-more-detail/view-more-detail';
import { DataService } from 'app/appstore/data.service';
import { TransactionActions } from 'app/appstore/transaction/transaction.actions';

@Component({
  selector: 'corr-view-more-detail',
  templateUrl: './view-more-detail.component.html'
})
export class ViewMoreDetailComponent extends LookupComponent<ViewMoreDetail>
  implements OnInit, OnDestroy {
  @select(['transaction', 'CpViewMoreData']) cpViewMoreData$;

  private cpViewMoreDetails: string = 'Counter Party Details';
  private detailData = new Object() as ViewMoreDetail;
  private dealMap = { PB: 'partbought', T: 'transaction' };
  private showNA: string = 'N/A';
  private isSeller: boolean = false;
  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public transactionAction: TransactionActions,
    public route: ActivatedRoute,
    public dataService: DataService
  ) {
    super(
      store,
      commonActions,
      componentFactoryResolver,
      router,
      route,
      'View More Details'
    );
    this.dynamicLookupVisible = true;

    this.isSeller =
      this.store.getState().common.inputData.IsSeller === true ? false : true;

    this.store.dispatch(this.commonActions.setInputData('IsSeller', false));
    let dealName = this.dealMap[
      this.store.getState().common.inputData.dealType
    ];
    this.store.dispatch<any>(
      this.transactionAction.setCpViewMoreData(
        `/${dealName ? dealName : 'transaction'}/cpviewmore`,
        '',
        ''
      )
    );

    this.cpViewMoreData$.subscribe(data => {
      ////commentRemoved
      this.detailData = data.corrdata;
    });
  }

  ngOnInit(): void {}

  ngOnDestroy(): void {}
}
