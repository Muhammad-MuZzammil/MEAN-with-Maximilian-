import { Component, OnInit, ComponentFactoryResolver } from '@angular/core';
import { CoreContainerComponent } from 'app/modules/common/components/CoreScripts/core-container.component';
import { NgRedux, select } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { CurrencyDirectiveFunctions } from '../../../../common/directives/currency-directive-functions';
import { CustomDateFormatService } from '../../../../common/directives/custom-date-format.service';
import { ParticipationBoughtAmmendment } from '../participation-bought-ammendment';

@Component({
  selector: 'corr-participation-bought-ammendment-detail-container',
  templateUrl:
    './participation-bought-ammendment-detail-container.component.html',
  styleUrls: []
})
export class ParticipationBoughtAmmendmentDetailContainerComponent
  extends CoreContainerComponent<ParticipationBoughtAmmendment>
  implements OnInit {
  @select(['sysParams', 'sysParamsDetailData']) sysParams$;
  tempDetailContanerDs: any;
  private sysParamsCode: any;

  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public route: ActivatedRoute,
    public customDateFormatService: CustomDateFormatService,
    public currencyDirectiveFunctions: CurrencyDirectiveFunctions
  ) {
    super(store, commonActions, componentFactoryResolver, router, route);
  }

  getDetailContainerDS() {
    if (this.tempDetailContanerDs) {
    } else {
      let fldrKey = this.store.getState().menu.currentFldrKey;
      if (!fldrKey.includes('Booked') && !fldrKey.includes('Paid')) {
        ////commentRemoved().menu.currentFldrKey);

        this.store.dispatch<any>(
          this.commonActions.setInputData('ISPAYMENTHIDDEN', true)
        );

        this.store.dispatch<any>(
          this.commonActions.setInputData('ISPAID', false)
        );

        let temp = this.detailContainerDS;
        temp.splice(1, 1);
        temp.splice(1, 1);
        for (let i = 1; i < temp.length; i++) {
          const element = temp[i];
          let t: string = element.label;
          t = t.substr(1, t.length - 1);
          t = i + 1 + t;
          temp[i].label = t;
        }
        this.tempDetailContanerDs = temp;
        return temp;
      } else {
        this.store.dispatch<any>(
          this.commonActions.setInputData('ISPAYMENTHIDDEN', false)
        );

        if (fldrKey.includes('Paid')) {
          this.store.dispatch<any>(
            this.commonActions.setInputData('ISPAID', true)
          );
        } else {
          this.store.dispatch<any>(
            this.commonActions.setInputData('ISPAID', false)
          );
        }
      }
    }

    if (this.store.getState().common.inputData.ISPAYMENTHIDDEN) {
      return this.tempDetailContanerDs;
    }

    return this.detailContainerDS;
  }

  ngOnInit() {
    this.gBasicInfoDS = new Object() as ParticipationBoughtAmmendment;
    this.route.params.subscribe(params => {
      // debugger;
      this.setInputData('sysSeq', this.getParamId(params['id']));
    });

    this.sysParams$.subscribe((data: { sbcCode: any }) => {
      this.sysParamsCode = data.sbcCode;
    });

    this.detailContainerDS = [
      {
        id: 'divDetail',
        label: '1. ' + this.corrLocalize('tabDetail'),
        actionUrl: this.store.getState().menu.currentUrl
      },
      {
        id: 'divmaturity',
        label: '2. ' + 'Maturity / Risk Reduction',
        actionUrl: '/maturityschedule'
      },
      {
        id: 'divDetail',
        label: '3. ' + 'Payment',
        actionUrl: '/payment'
      },
      {
        id: 'divDetail',
        label: '4. ' + this.corrLocalize('tabDocuments'),
        actionUrl: 'document'
      },
      {
        id: 'divLog',
        label: '5. ' + this.corrLocalize('tabLog'),
        actionUrl: 'translog'
      }
    ];
  }
}
