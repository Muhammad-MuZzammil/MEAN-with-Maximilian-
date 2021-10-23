import {
  Component,
  OnInit,
  OnChanges,
  ComponentFactoryResolver,
  OnDestroy,
  AfterViewInit
} from '@angular/core';
import { CoreContainerComponent } from 'app/modules/common/components/CoreScripts/core-container.component';
import { NgRedux, select } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { CustomDateFormatService } from '../../../../common/directives/custom-date-format.service';
import { CurrencyDirectiveFunctions } from '../../../../common/directives/currency-directive-functions';
import { AccordianComponent } from '../../../../common/components/accordian/accordian.component';
import { TransactionAmendment } from '../transaction.amendment';

@Component({
  selector: 'corr-transaction-amendment-detail-container',
  templateUrl: './transaction-amendment-detail-container.component.html',
  styleUrls: [],
  providers: [AccordianComponent]
})
export class TransactionAmendmentDetailContainerComponent
  extends CoreContainerComponent<TransactionAmendment>
  implements OnInit, OnChanges, OnDestroy, AfterViewInit {
  @select(['sysParams', 'sysParamsDetailData']) sysParams$;
  @select(['transaction', 'tabSelectedIndex']) tabSelectedIndex$;
  @select(['transaction', 'dealScreenCountsData']) dealScreenCountsData$: any;

  tabSelectedIndex: any;
  selectedIndex: number = 0;
  containerSelectedIndex = -1;
  tempDetailContanerDs: any;
  dealScreenCountsSubscriber: any;
  sysParamsCode: any;

  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public route: ActivatedRoute,
    public customDateFormatService: CustomDateFormatService,
    public currencyDirectiveFunctions: CurrencyDirectiveFunctions,
    public mainAccordian: AccordianComponent
  ) {
    super(store, commonActions, componentFactoryResolver, router, route);
    this.gBasicInfoDS$.subscribe(data => {
      if (data.sysSeq) {
        if (this.dealScreenCountsSubscriber) {
        } else {
          this.dealScreenCountsSubscriber = this.dealScreenCountsData$.subscribe(
            data => {
              if (data) {
                this.gBasicInfoDS.balAmount = data.balanceAmount;
                this.gBasicInfoDS.balAmountCv = data.balanceAmountCv;
              }
            }
          );
        }
      }

      let dt = this.store.getState().transaction.inputData.TransactionData;
      if (data && dt && dt.sysSeq && data.prntTransactionSysSeq) {
        this.gBasicInfoDS = dt;
      }
    });
    this.tabSelectedIndex$.subscribe(data => {
      this.selectedIndex = data;
    });
  }

  tabClicked() {
    this.mainAccordian.getAccordianItem$.unsubscribe();
    this.store.dispatch(
      this.commonActions.emitAccordianItem('accordianItem', {})
    );
  }

  ngAfterViewInit() {}

  toggleAccordion(e) {
    this.store.dispatch<any>(
      this.commonActions.setInputData(
        'isAccordionOpen',
        this.containerSelectedIndex
      )
    );
  }

  ngOnDestroy() {
    if (this.dealScreenCountsSubscriber) {
      this.dealScreenCountsSubscriber.unsubscribe();
    }
    super.ngOnDestroy();
  }

  getDetailContainerDS() {
    let trxData = this.store.getState().transaction.inputData.TransactionData
      ? this.store.getState().transaction.inputData.TransactionData
      : 0;
    if (this.tempDetailContanerDs) {
    } else {
      let fldrKey = this.store.getState().menu.currentFldrKey;
      if (!fldrKey.includes('Booked') && !fldrKey.includes('Paid')) {
        this.store.dispatch<any>(
          this.commonActions.setInputData('ISPAYMENTHIDDEN', true)
        );
        this.store.dispatch<any>(
          this.commonActions.setInputData('ISPAID', false)
        );

        let temp = this.detailContainerDS;
        temp.splice(3, 1);
        temp.splice(3, 1);
        for (let i = 3; i < temp.length; i++) {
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
      // if else check for bug 1699
      if (trxData.isBidDeal === 1) {
        // checking for bid
        this.tempDetailContanerDs[1].disabled = true;
        this.tempDetailContanerDs[2].disabled = true;
      } else if (
        trxData.isBidDeal === 0 &&
        this.store.getState().common.isNewRecord === true
      ) {
        this.tempDetailContanerDs[1].disabled = false;
        this.tempDetailContanerDs[2].disabled = false;
      }
      return this.tempDetailContanerDs;
    }

    // if else check for bug 1699
    if (trxData.isBidDeal === 1) {
      // checking for bid
      this.detailContainerDS[1].disabled = true;
      this.detailContainerDS[2].disabled = true;
    } else if (
      trxData.isBidDeal === 0 &&
      this.store.getState().common.isNewRecord === true
    ) {
      this.detailContainerDS[1].disabled = false;
      this.detailContainerDS[2].disabled = false;
    }

    return this.detailContainerDS;
  }

  ngOnInit() {
    this.gBasicInfoDS = new Object() as TransactionAmendment;
    this.route.params.subscribe(params => {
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
        id: 'divCollateral',
        label: '2. ' + this.corrLocalize('tabCollateral'),
        actionUrl: '/collateral'
      },
      {
        id: 'divGuarantor',
        label: '3. ' + this.corrLocalize('tabSilentGuarantee'),
        actionUrl: '/guarantor'
      },
      {
        id: 'divmaturity',
        label: '4. ' + 'Maturity / Risk Reduction',
        actionUrl: '/maturityschedule'
      },
      {
        id: 'divPayment',
        label: '5. ' + 'Payment',
        actionUrl: '/payment'
      },
      {
        id: 'divDetail',
        label: '6. ' + this.corrLocalize('tabDocuments'),
        actionUrl: 'document'
      },
      {
        id: 'divLog',
        label: '7. ' + this.corrLocalize('tabLog'),
        actionUrl: 'translog'
      }
    ];
  }
}
