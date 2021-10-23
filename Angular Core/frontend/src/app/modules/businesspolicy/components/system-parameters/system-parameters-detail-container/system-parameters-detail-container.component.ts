import {
  Component,
  OnInit,
  OnChanges,
  ComponentFactoryResolver
} from '@angular/core';
import { CoreContainerComponent } from 'app/modules/common/components/CoreScripts/core-container.component';
import { NgRedux } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { SystemParameters } from '../system-parameters';
import { TableEnums } from 'app/modules/common/enums-constants/table-enum.enum';

@Component({
  selector: 'corr-system-parameters-detail-container',
  templateUrl: './system-parameters-detail-container.component.html'
})
export class SystemParametersDetailContainerComponent
  extends CoreContainerComponent<SystemParameters>
  implements OnInit, OnChanges {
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
      this.setInputData('sysSeq', 1);
      this.setInputData('actionUrl', '/sysparams');
    });

    this.detailContainerDS = [
      {
        id: 'divDetail',
        label: 'detail',
        actionUrl: this.store.getState().menu.currentUrl
      },
      {
        id: 'divLog',
        label: '2. ' + this.corrLocalize('tabLog'),
        actionUrl: 'log'
      }
    ];
  }
}
