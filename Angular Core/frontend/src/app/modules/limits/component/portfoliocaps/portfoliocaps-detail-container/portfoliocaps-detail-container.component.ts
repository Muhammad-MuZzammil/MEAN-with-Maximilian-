import {
  Component,
  OnInit,
  OnChanges,
  ComponentFactoryResolver
} from '@angular/core';
import { CoreContainerComponent } from 'app/modules/common/components/CoreScripts/core-container.component';
import { Portfoliocaps } from '../portfoliocaps';
import { NgRedux, select } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';

@Component({
  selector: 'corr-portfoliocaps-detail-container',
  templateUrl: './portfoliocaps-detail-container.component.html',
  styleUrls: ['./portfoliocaps-detail-container.component.scss']
})
export class PortfoliocapsDetailContainerComponent
  extends CoreContainerComponent<Portfoliocaps>
  implements OnInit, OnChanges {
  @select(['common', 'csDetailData']) detailDS$;
  obsDetail: any;
  portfolioCapTypeList: any;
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
        id: 'divconditions',
        label: '2. ' + this.corrLocalize('tabconditions'),
        //label: '2. tabcblimitinfo',
        actionUrl: '/portfoliocondition'
      },

      {
        id: 'divLog',
        label: '3. ' + this.corrLocalize('tabLog'),
        actionUrl: 'log'
      }
    ];

    //  //commentRemoved(this.detailContainerDS);
    this.portfolioCapTypeList = this.getportfolioCapTypeList();
  }

  ngAfterContentInit() {
    super.ngAfterContentInit();
    this.obsDetail = this.detailDS$.subscribe(dataoriginal => {
      // debugger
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

  getportfolioCapTypeList = (): any => {
    return [
      { id: 19, val: 'Transaction' },
      { id: 23, val: 'Part.Bought' }
    ];
  };
}
