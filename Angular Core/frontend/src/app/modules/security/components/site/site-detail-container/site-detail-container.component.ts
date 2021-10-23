import {
  Component,
  OnInit,
  OnChanges,
  ComponentFactoryResolver
} from '@angular/core';
import { Site } from '../site';
import { CoreContainerComponent } from 'app/modules/common/components/CoreScripts/core-container.component';
import { NgRedux } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';

@Component({
  selector: 'corr-site-detail-container',
  templateUrl: './site-detail-container.component.html',
  styleUrls: []
})
export class SiteDetailContainerComponent extends CoreContainerComponent<Site>
  implements OnInit {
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
      // tslint:disable-next-line:radix
      this.setInputData('sysSeq', parseInt(params['id']));
    });

    this.detailContainerDS = [
      {
        id: 'divDetail',
        label: '1. ' + this.corrLocalize('tabDetail'),
        actionUrl: this.store.getState().menu.currentUrl
      },
      //                            {id: 'divRole', label: 'Role' , actionUrl: ''},
      //                            {id: 'divLogo', label: 'Logo' , actionUrl: ''},
      //                            {id: 'divCR', label: 'Cross Referencing' , actionUrl: 'crossref'},
      {
        id: 'divLog',
        label: '2. ' + this.corrLocalize('tabLog'),
        actionUrl: 'log'
      }
    ];
  }
}
