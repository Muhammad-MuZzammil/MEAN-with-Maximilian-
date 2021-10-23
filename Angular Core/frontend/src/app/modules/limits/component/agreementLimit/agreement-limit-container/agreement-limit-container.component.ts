import {
  Component,
  OnInit,
  OnChanges,
  ComponentFactoryResolver
} from '@angular/core';

import { NgRedux, select } from '@angular-redux/store';

import { Router, ActivatedRoute } from '@angular/router';

import { CoreContainerComponent } from 'app/modules/common/components/CoreScripts/core-container.component';
import { CommonActions } from 'app/appstore/common/common.actions';

import { AgreementGrid } from '../agreementLimit-grid';
import { CustomDateFormatService } from '../../../../common/directives/custom-date-format.service';

@Component({
  selector: 'corr-agreement-limit-container',
  templateUrl: './agreement-limit-container.component.html',
  styleUrls: ['./agreement-limit-container.component.scss']
})
export class AgreementLimitContainerComponent
  extends CoreContainerComponent<AgreementGrid>
  implements OnInit, OnChanges {
  @select(['common', 'csDetailData']) detailDS$;
  obsDetail: any;
  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public route: ActivatedRoute,
    public customDateFormatService: CustomDateFormatService
  ) {
    super(store, commonActions, componentFactoryResolver, router, route);
  }

  ngOnInit() {
    this.route.params.subscribe(params => {
      this.setInputData('sysSeq', this.getParamId(params['id']));
    });

    this.detailContainerDS = [
      {
        id: 'divDetail',
        label: '1. ' + this.corrLocalize('tabDetail'),
        actionUrl: this.store.getState().menu.currentUrl
      },
      {
        id: 'divInternalLimit',
        label: '2. ' + this.corrLocalize('tabInternalLimit'),
        actionUrl: '/internallimit'
      },
      {
        id: 'divExternalLimit',
        label: '3. ' + this.corrLocalize('tabExternalLimit'),
        actionUrl: '/externallimit'
      },

      {
        id: 'divLog',
        label: '4. ' + this.corrLocalize('tabLog'),
        actionUrl: 'log'
      }
    ];
  }
  ngAfterContentInit() {
    super.ngAfterContentInit();
    this.obsDetail = this.detailDS$.subscribe(dataoriginal => {
      // debugger
      const detailData = dataoriginal[dataoriginal.length - 1];
      if (detailData) {
        if (detailData.status === 10) {
          for (
            let index = 1;
            index < this.detailContainerDS.length - 1;
            index++
          ) {
            this.detailContainerDS[index].disabled = true;
          }
        } else {
          for (let index = 1; index < this.detailContainerDS.length; index++) {
            this.detailContainerDS[index].disabled = false;
          }
        }
      }
    });
  }

  ngOnDestroy() {
    super.ngOnDestroy();
    this.obsDetail.unsubscribe();
  }
}
