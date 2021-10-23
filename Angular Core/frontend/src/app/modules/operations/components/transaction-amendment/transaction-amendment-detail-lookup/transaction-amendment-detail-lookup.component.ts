import { Component, OnInit, ComponentFactoryResolver } from '@angular/core';
import { NgRedux, select } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { formatMessage } from 'devextreme/localization';
import { SubtabActions } from 'app/appstore/subtab/subtab.actions';
import { CustomDateFormatService } from 'app/modules/common/directives/custom-date-format.service';
import { CoreComponent } from 'app/modules/common/components/CoreScripts/core.component';

@Component({
  selector: 'corr-transaction-amendment-detail-lookup',
  templateUrl: './transaction-amendment-detail-lookup.component.html',
  styleUrls: ['./transaction-amendment-detail-lookup.component.scss']
})
export class TransactionAmendmentDetailLookupComponent implements OnInit {
  @select(['common', 'parentLookupGridData']) parentLookupGridData$;
  isGuaranter: boolean = false;
  isCollateral = false;
  transLookupHeight;
  transLookupWidth;
  transTitle: string;
  gridDataSource = [];
  parentLookupGridDataSubscriber: any;
  showGrid = false;
  showDetail = true;
  isMaturity = false;
  isDetail = true;
  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    public subTab: SubtabActions,
    componentFactoryResolver: ComponentFactoryResolver,
    public customDateFormatService: CustomDateFormatService,
    public coreComponent: CoreComponent
  ) {
    this.transTitle = 'Transaction Amendment';

    this.parentLookupGridDataSubscriber = this.parentLookupGridData$.subscribe(
      data => {
        if (data.length > 1) {
          this.gridDataSource = data;
          this.showGrid = true;
        }

        if (this.store.getState().common.inputData.hideDetail) {
          this.showDetail = false;
          this.showGrid = true;
        }
      }
    );
  }
  ngOnInit() {
    this.setInputData('TranslookupOpen', false);
    this.setInputData('TranslookupCollateralHide', false);
    this.setInputData('TranslookupGuaranterHide', false);
    this.transLookupHeight = window.innerHeight;
    this.transLookupWidth = window.innerWidth;
  }
  titleClick = e => {
    ////commentRemoved
    if (e.itemIndex == 1) {
      this.isCollateral = true;
    } else if (e.itemIndex == 2) {
      this.isGuaranter = true;
    } else if (e.itemIndex == 3) {
      this.isMaturity = true;
      let dataoriginal = this.store.getState().common.csDetailData;
      const data = dataoriginal[dataoriginal.length - 1];
      this.store.dispatch<any>(
        this.commonActions.setInputData('actionUrl', '/maturityschedule')
      );
      this.store.dispatch<any>(
        this.commonActions.setInputData(
          'sysSeq',
          this.store.getState().common.inputData.newWindowSysSeq
        )
      );
      this.store.dispatch<any>(
        this.commonActions.setInputData('dealAmounts', [
          data.balAmount,
          data.balAmountCv
        ])
      );
      this.store.dispatch<any>(this.subTab.getList());
      this.isDetail = false;
    } else if (e.itemIndex == 0) {
      this.isMaturity = false;
      this.isDetail = true;
    }
    //commentRemoved(this.isGuaranter);
  };

  loadDetail(e) {
    console.log(e);
    if (e.rowType === 'data' && e.columnIndex === 0) {
      let sysSeq = e.data.sysSeq;
      console.log(sysSeq, 'SYSSEQ');
      let prevSysSeq = this.store.getState().common.inputData.newWindowSysSeq;
      console.log(prevSysSeq, 'PREV-SYSSEQ');
      if (sysSeq == prevSysSeq) return;
      this.store.dispatch<any>(
        this.commonActions.setInputData('newWindowSysSeq', sysSeq)
      );
      this.store.dispatch<any>(this.commonActions.setLoadVisibleTemp(true));
      this.store.dispatch<any>(this.commonActions.removeLastloadedDetailfun());
      this.store.dispatch<any>(this.commonActions.getDetail());
    }
  }

  contructAction = action => {
    return (...args) => {
      this.store.dispatch(action.apply(null, args));
    };
  };
  setInputData: (key, value) => void = this.contructAction(
    this.commonActions.setInputData
  );
  corrLocalize = key => {
    // //commentRemoved(key);
    // //commentRemoved(formatMessage(key, ''));

    return formatMessage(key, '');
  };

  hidePopup = e => {
    this.store.dispatch<any>(
      this.commonActions.setInputData('newWindowGuaranterUrl', '')
    );
    this.store.dispatch<any>(
      this.commonActions.setInputData('newWindowSysSeq', '')
    );
    this.store.dispatch<any>(
      this.commonActions.setInputData('newWindowActionUrl', '')
    );

    this.store.dispatch<any>(
      this.commonActions.setInputData('trxDetailLookupSysSeq', '')
    );
  };

  tabClick(e) {
    console.log(e);
    if (e.itemIndex == 3) {
      this.isMaturity = true;
      let dataoriginal = this.store.getState().common.csDetailData;
      const data = dataoriginal[dataoriginal.length - 1];
      this.store.dispatch<any>(
        this.commonActions.setInputData('actionUrl', '/maturityschedule')
      );
      this.store.dispatch<any>(
        this.commonActions.setInputData(
          'sysSeq',
          this.store.getState().common.inputData.newWindowSysSeq
        )
      );
      this.store.dispatch<any>(
        this.commonActions.setInputData('dealAmounts', [
          data.balAmount,
          data.balAmountCv
        ])
      );
      this.store.dispatch<any>(this.subTab.getList());
      this.isDetail = false;
    } else if (e.itemIndex == 0) {
      this.isMaturity = false;
      this.isDetail = true;
    }
  }

  afterhidePopup(e) {
    if (this.showDetail)
      this.store.dispatch<any>(this.commonActions.removeLastloadedDetailfun());
    if (this.parentLookupGridDataSubscriber) {
      this.parentLookupGridDataSubscriber.unsubscribe();
      this.store.dispatch<any>(this.commonActions.loadedParentLookupGrid([]));
    }
    this.store.dispatch(
      this.commonActions.setInputData('hideDetail', undefined)
    );
    this.store.dispatch<any>(
      this.commonActions.setInputData('actionUrl', '/transactionamendment')
    );
    if (this.store.getState().common.inputData.prevSysSeq) {
      this.store.dispatch<any>(
        this.commonActions.setInputData(
          'sysSeq',
          this.store.getState().common.inputData.prevSysSeq
        )
      );
    }
    this.store.dispatch<any>(
      this.commonActions.setInputData('dealAmounts', undefined)
    );
  }
  decreamentAccordionLevel() {
    this.coreComponent.closePopupDecreamentAccordionLevel();
  }
}
