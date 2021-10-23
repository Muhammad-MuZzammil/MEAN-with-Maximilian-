import {
  Component,
  OnInit,
  OnChanges,
  ComponentFactoryResolver
} from '@angular/core';
import { CoreContainerComponent } from 'app/modules/common/components/CoreScripts/core-container.component';
import { User } from '../user';
import { NgRedux, select } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';

@Component({
  selector: 'corr-user-detail-container',
  templateUrl: './user-detail-container.component.html',
  styleUrls: []
})
export class UserDetailContainerComponent extends CoreContainerComponent<User>
  implements OnInit, OnChanges {
  @select(['common', 'csDetailData']) detailDS$;
  obsDetail: any;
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
        id: 'divUserGroup',
        label: '2. ' + this.corrLocalize('tabUserGroup'),
        actionUrl: 'usergroup'
      },
      {
        id: 'divLog',
        label: '3. ' + this.corrLocalize('tabLog'),
        actionUrl: 'log'
      }
    ];
  }

  ngAfterContentInit() {
    super.ngAfterContentInit();
    this.obsDetail = this.detailDS$.subscribe(dataoriginal => {
      const detailData = dataoriginal[dataoriginal.length - 1];
      if (detailData != null || detailData != undefined) {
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
