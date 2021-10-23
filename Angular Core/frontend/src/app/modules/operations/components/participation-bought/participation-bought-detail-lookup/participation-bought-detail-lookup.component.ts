import {
  Component,
  OnInit,
  ComponentFactoryResolver,
  ViewChild
} from '@angular/core';
import { NgRedux, select } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { DataService } from 'app/appstore/data.service';
import { Router } from '@angular/router';
import { formatMessage } from 'devextreme/localization';
import { CustomDateFormatService } from 'app/modules/common/directives/custom-date-format.service';
import { SubtabActions } from 'app/appstore/subtab/subtab.actions';
import { DxAccordionComponent } from 'devextreme-angular';
import { CoreComponent } from 'app/modules/common/components/CoreScripts/core.component';

@Component({
  selector: 'corr-participation-bought-detail-lookup',
  templateUrl: './participation-bought-detail-lookup.component.html',
  styleUrls: ['./participation-bought-detail-lookup.component.scss']
})
export class ParticipationBoughtDetailLookupComponent implements OnInit {
  @select(['common', 'parentLookupGridData']) parentLookupGridData$;
  @ViewChild(DxAccordionComponent) accordion: DxAccordionComponent;
  parentLookupGridDataSubscriber: any;
  pbLookupHeight;
  pbLookupWidth;
  isAmendment = false;
  pbTitle: string;
  dealSysSeq: any;
  showLookup: any;
  lookupTitle;
  gridDataSource = [];
  showDetail: boolean = true;
  showGrid: boolean = false;
  isDetail = true;
  isMaturity = false;

  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    public subTab: SubtabActions,
    public dataService: DataService,
    componentFactoryResolver: ComponentFactoryResolver,
    private router: Router,
    public customDateFormatService: CustomDateFormatService,
    public coreComponent: CoreComponent
  ) {
    this.isAmendment = this.store.getState().common.inputData.isAmendment;
    this.pbTitle =
      'Participation Bought' + this.isAmendment ? ' Amendment' : '';

    this.parentLookupGridDataSubscriber = this.parentLookupGridData$.subscribe(
      data => {
        if (data.length > 0) {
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
  decreamentAccordionLevel() {
    this.coreComponent.closePopupDecreamentAccordionLevel();
  }
  ngOnInit() {
    // this.lookupTitle = ' Participation Bought';
    this.dealSysSeq = this.store.getState().common.inputData.pbDetailLookupSysSeq;
    this.showLookup = true;

    //  console.log(this.router.url);
    console.log(window.location.href);
    if (window.location.href.includes('paymentdue')) {
      this.store.dispatch<any>(
        this.commonActions.setInputData('actionUrl', '/partbought')
      );
      this.store.dispatch<any>(
        this.commonActions.setInputData('sysSeq', this.dealSysSeq)
      );
    }

    // this.store.dispatch<any>(this.commonActions.getDetail());
    this.pbLookupHeight = window.innerHeight;
    this.pbLookupWidth = window.innerWidth;
  }

  hidePopup = e => {
    this.store.dispatch<any>(
      this.commonActions.setInputData('newWindowSysSeq', '')
    );
    this.store.dispatch<any>(
      this.commonActions.setInputData('newWindowActionUrl', '')
    );
    this.store.dispatch<any>(
      this.commonActions.setInputData('hideInsertComment', false)
    );
    this.store.dispatch<any>(
      this.commonActions.setInputData('pbDetailLookupSysSeq', '')
    );

    // this.store.dispatch<any>(this.commonActions.getDetail(this.constructor));
  };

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
      this.commonActions.setInputData('actionUrl', '/partbought')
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

  tabClick(e) {
    console.log(e);
    if (e.itemIndex == 1) {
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

  loadDetail(e) {
    console.log(e);
    if (e.rowType === 'data' && e.columnIndex === 0) {
      let sysSeq = e.data.sysSeq;
      if (e.data.parentSysSeq) {
        sysSeq = e.data.parentSysSeq;
        this.store.dispatch(
          this.commonActions.setInputData(
            'newWindowActionUrl',
            '/partboughtammendment'
          )
        );
      } else {
        this.store.dispatch(
          this.commonActions.setInputData('newWindowActionUrl', '/partbought')
        );
      }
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

  corrLocalize = key => {
    // //commentRemoved(key);
    // //commentRemoved(formatMessage(key, ''));

    return formatMessage(key, '');
  };
}
