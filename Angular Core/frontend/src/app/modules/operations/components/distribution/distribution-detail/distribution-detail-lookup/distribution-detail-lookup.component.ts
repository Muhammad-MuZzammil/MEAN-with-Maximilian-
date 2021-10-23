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
import { CurrencyDirectiveFunctions } from 'app/modules/common/directives/currency-directive-functions';
import { CoreComponent } from 'app/modules/common/components/CoreScripts/core.component';
@Component({
  selector: 'corr-distribution-detail-lookup',
  templateUrl: './distribution-detail-lookup.component.html',
  styleUrls: ['./distribution-detail-lookup.component.scss']
})
export class DistributionDetailLookupComponent implements OnInit {
  @select(['common', 'parentLookupGridData']) parentLookupGridData$;
  @select(['transaction', 'DistributionDetailGrid']) detailGrid$;
  @ViewChild(DxAccordionComponent) accordion: DxAccordionComponent;
  parentLookupGridDataSubscriber: any;
  lookupHeight;
  lookupWidth;
  title: string;
  dealSysSeq: any;
  showLookup: any;
  lookupTitle;
  gridDataSource = [];
  showDetail: boolean = true;
  isAmendment: boolean = false;
  showGrid: boolean = false;
  isDetail = true;
  gridDetailList = [];
  ccyName: any;
  gridListSubscriber: any;
  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    public subTab: SubtabActions,
    public dataService: DataService,
    public currencyDirectiveFunctions: CurrencyDirectiveFunctions,
    componentFactoryResolver: ComponentFactoryResolver,
    private router: Router,
    public customDateFormatService: CustomDateFormatService,
    public coreComponent: CoreComponent
  ) {
    this.title = 'Distribution';
    this.parentLookupGridDataSubscriber = this.parentLookupGridData$.subscribe(
      data => {
        // debugger;
        if (
          data.length > 0 &&
          !this.store.getState().common.inputData.fromDistribution
        ) {
          this.isAmendment = this.store.getState().common.inputData.isAmendment;
          this.gridDataSource = data;
          this.showGrid = true;
        } else {
          this.gridDetailList = data;
          this.gridDataSource = data;
          if (data.length > 1) this.showGrid = true;
        }

        if (this.store.getState().common.inputData.hideDetail) {
          this.showDetail = false;
          this.showGrid = true;
        }
      }
    );
    this.gridListSubscriber = this.detailGrid$.subscribe(data => {
      if (!this.store.getState().common.inputData.fromDistribution) {
        this.gridDetailList = data;
        this.ccyName = this.store.getState().common.inputData.parentCcyCode;
        console.log(this.ccyName, 'TRANS DATA CCY NAME');
      }
    });
  }
  decreamentAccordionLevel() {
    this.coreComponent.closePopupDecreamentAccordionLevel();
  }
  DisplayNA = value => {
    // debugger;
    if (value === undefined || value === '') {
      return 'N/A'; // '<div style="color:black;"> N/A </div>';
    } else {
      return value; // '<div style="color:blue; cursor:pointer">' + value + '</div';
    }
  };

  getClass(value) {
    let color = 'ct-divWithHyperLink';
    if (value === undefined || value === '') {
      color = 'ct-divNormal';
    }
    return color;
  }

  ngOnInit() {
    this.lookupTitle = ' Distribution';
    this.showLookup = true;

    this.lookupHeight = window.innerHeight;
    this.lookupWidth = window.innerWidth;
  }

  hidePopup = e => {
    this.store.dispatch<any>(
      this.commonActions.setInputData('isAmendment', false)
    );
    this.store.dispatch<any>(
      this.commonActions.setInputData('newWindowSysSeq', '')
    );
    this.store.dispatch<any>(
      this.commonActions.setInputData('newWindowActionUrl', '')
    );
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
    this.detailGrid$.unsubscribe();
    this.store.dispatch<any>(
      this.commonActions.setInputData('hideActionList', undefined)
    );
    this.store.dispatch<any>(
      this.commonActions.setInputData('fromDistribution', undefined)
    );
  }

  tabClick(e) {
    console.log(e);
    if (e.itemIndex == 0) {
      this.isDetail = true;
    }
  }

  loadDetail(e) {
    console.log(e);
    if (e.rowType === 'data' && e.columnIndex === 0) {
      let sysSeq = e.data.sysSeq;
      console.log(sysSeq, 'SYSSEQ');
      let prevSysSeq = this.store.getState().common.inputData.newWindowSysSeq;
      console.log(prevSysSeq, 'PREV-SYSSEQ');
      if (sysSeq == prevSysSeq) return;

      this.store.dispatch(
        this.commonActions.setInputData(
          'newWindowActionUrl',
          e.data.amdMode == undefined
            ? '/distribution'
            : '/distributionamendment'
        )
      );
      this.store.dispatch(
        this.commonActions.setInputData(
          'isAmendment',
          e.data.amdMode == undefined ? false : true
        )
      );

      this.store.dispatch<any>(
        this.commonActions.setInputData('newWindowSysSeq', sysSeq)
      );
      this.store.dispatch<any>(this.commonActions.setLoadVisibleTemp(true));
      this.store.dispatch<any>(this.commonActions.removeLastloadedDetailfun());
      this.store.dispatch<any>(this.commonActions.getDetail());
    }
  }

  corrLocalize = key => {
    return formatMessage(key, '');
  };
}
