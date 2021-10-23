import {
  Component,
  OnInit,
  OnChanges,
  ComponentFactoryResolver
} from '@angular/core';
import { CoreContainerComponent } from 'app/modules/common/components/CoreScripts/core-container.component';
import { DistributionAmendment } from '../distribution-amendment';
import { NgRedux } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { TransactionActions } from 'app/appstore/transaction/transaction.actions';

@Component({
  selector: 'corr-distribtion-amendment-detail-container',
  templateUrl: './distribtion-amendment-detail-container.component.html',
  styleUrls: ['./distribtion-amendment-detail-container.component.scss']
})
export class DistribtionAmendmentDetailContainerComponent
  extends CoreContainerComponent<DistributionAmendment>
  implements OnInit, OnChanges {
  DistTypeList: any;
  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public route: ActivatedRoute
  ) {
    super(store, commonActions, componentFactoryResolver, router, route);
  }

  ngOnInit() {
    this.gBasicInfoDS = new Object() as DistributionAmendment;
    this.route.params.subscribe(params => {
      this.setInputData('sysSeq', this.getParamId(params['id']));
    });
    ////commentRemoved

    this.DistTypeList = this.getDistTypeList();
    this.detailContainerDS = [
      {
        id: 'divDetail',
        label: '1. ' + this.corrLocalize('tabDetail'),
        actionUrl: this.store.getState().menu.currentUrl
      },
      {
        id: 'divDetail',
        label: '2. ' + this.corrLocalize('tabDocuments'),
        actionUrl: 'document'
      },
      {
        id: 'divLog',
        label: '3. ' + this.corrLocalize('tabLog'),
        actionUrl: 'translog'
      }
    ];
  }
  /**
   * getDistTypeList() contains all Distribution Type select box values
   */
  getDistTypeList = (): any => {
    return [
      { id: 0, val: 'INSURANCE' },
      { id: 1, val: 'PARTICIPATION' },
      { id: 2, val: 'INSTITUTIONAL GUARANTEE' },
      { id: 3, val: 'OTHER' }
    ];
  };
}
