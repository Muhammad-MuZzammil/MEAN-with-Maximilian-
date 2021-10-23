import {
  Component,
  OnInit,
  ComponentFactoryResolver,
  ViewChild
} from '@angular/core';
import { LookupComponent } from 'app/modules/common/components/CoreScripts/lookup.component';
import { Distribution } from '../distribution';
import { NgRedux } from '@angular-redux/store';
import { custom } from 'devextreme/ui/dialog';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import CustomStore from 'devextreme/data/custom_store';
import { DxDataGridComponent } from 'devextreme-angular';
import { TransactionActions } from 'app/appstore/transaction/transaction.actions';
import { CurrencyDirectiveFunctions } from 'app/modules/common/directives/currency-directive-functions';
import { AppLinks } from 'app/modules/common/enums-constants/app-links.const';
import { MenuActions } from 'app/appstore/menu/menu.actions';
import { OperationCommonEnums } from 'app/modules/common/enums-constants/operation-common.enums';

@Component({
  selector: 'corr-distribution-lookup',
  templateUrl: './distribution-lookup.component.html',
  styleUrls: ['./distribution-lookup.component.scss']
})
export class DistributionLookupComponent extends LookupComponent<Distribution> {
  @ViewChild(DxDataGridComponent) dataGrid: DxDataGridComponent;
  /** This contains only the ctryName that we are setting from sender object(where lookup is being called), so we need this */
  incomingSearchText: string = '';
  DealTypeList: any;
  dealType: number;
  lookuptoggle: any;
  filterValue: any;
  myDialog;
  i: number;
  DistSysSeq: any;
  prevData: any;
  directiveValues: {};
  AmountValues = {};
  message: any = '';
  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public route: ActivatedRoute,
    public transactionAction: TransactionActions,
    public currencyDirectiveFunctions: CurrencyDirectiveFunctions,
    public menuActions: MenuActions
  ) {
    super(
      store,
      commonActions,
      componentFactoryResolver,
      router,
      route,
      'Distribution'
    );

    // this.DealTypeList = this.getDealTypeList();
    this.dealType = 0;
    //this.setInputData('isDealType',true);
    this.store.dispatch<any>(this.transactionAction.isDealType('T'));
    this.filterValue = 0;
    this.i = 0;
    this.directiveValues = ['amount'];
    this.DistSysSeq = null;
    // This is for dual reference of different lookup component
    this.store.dispatch<any>(this.commonActions.setHostReference(false));
    // this.selectRecord(this.DistSysSeq);
    ////commentRemoved("Lookup Toogle: ",document.getElementById("lookuptoggle"))
  }

  /** Setting the value of incomingSearchText in country-lookup.component.html search-panel */
  setTextForSearchPanel = (incomingSearchText: string) => {
    this.incomingSearchText = incomingSearchText;
    if (
      this.store.getState().common.csLookupObject.lookupArgs.searchedText !=
      undefined
    ) {
      this.incomingSearchText = this.store.getState().common.csLookupObject.lookupArgs.searchedText;
    }
  };

  // getDealTypeList = (): any => {
  //   return [
  //     { id: 0, val: 'Transaction' },
  //     { id: 1, val: 'Participation Bought' }
  //   ];
  // };
  // lookupSelection(e) {
  //   //////commentRemoved
  //   this.filterValue = e.target.value;
  //   this.setInputData('bidValue', this.filterValue);
  // }
  // DealTypeSelection(e) {
  //   if (e.itemData.id == 0) {
  //     //this.setInputData('isDealType',true);
  //     this.store.dispatch<any>(this.transactionAction.isDealType(true));
  //     this.store.dispatch<any>(
  //       this.commonActions.setLookupParamData('lookupUrl', '/transaction')
  //     );
  //     // this.lookupGridData();
  //     this.dataGrid.instance.refresh();showGrid
  //       this.commonActions.setLookupParamData('lookupUrl', '/partbought')
  //     );
  //     // this.lookupGridData();
  //     this.dataGrid.instance.refresh();
  //   }
  // }

  ShowWarningDialog() {
    this.myDialog = custom({
      title: 'Warning',
      messageHtml: '<p>' + this.message + '</p>',
      buttons: [
        {
          text: 'OK',
          onClick: e => {
            return { buttonText: e.component.option('text') };
          }
        }
        // ...
      ]
    });
    this.myDialog.show();
  }

  closelookup(e) {
    if (this.i == 0) {
      this.i = 1;
      this.store.dispatch<any>(this.transactionAction.isBackLookup(true));
    }
  }

  localizeAmount = rowData => {
    if (this.AmountValues[rowData.amount] === undefined) {
      this.AmountValues[
        rowData.amount
      ] = this.currencyDirectiveFunctions.localizeAmount(rowData.amount, 2);
    }
    return this.AmountValues[rowData.amount] + ' [' + rowData.ccyCode + ']';
  };

  // ShowWarningDialog() {
  //   this.myDialog = custom({
  //     title: 'Warning',
  //     messageHtml:
  //       '<p>User cannot create a distribution on a bid deal having an inprocess credit deal.</p>',
  //     buttons: [
  //       {
  //         text: 'OK',
  //         onClick: e => {
  //           return { buttonText: e.component.option('text') };
  //         }
  //       }
  //       // ...
  //     ]
  //   });
  //   this.myDialog.show();
  // }
  showGrid = () => {
    //debugger
    const moduleUrl = this.store.getState().menu.currentModule;
    this.router.navigate(
      [AppLinks.BASE_APP_URL + moduleUrl + this.currentObjectUrl],
      { skipLocationChange: true }
    );
    //this.store.dispatch(this.commonActions.errormsg('NULL'));
  };

  onRowPrepared(e) {
    if (
      (e.rowType == 'data' &&
        // if any of these checks exist in the deal show it as highlighted
        e.data.isExistsUnApproveAmend === 1) ||
      e.data.isUnAppCreditExistsAgainstPrnt === 1
      // ||
      // e.data.isExistsActiveDist === 1 ||
      // e.data.isExistsActiveAmend === 1
    ) {
      e.rowElement.style.backgroundColor = '#87CEFA';
      e.rowElement.className = e.rowElement.className.replace('dx-row-alt', '');
    }
  }

  closePopup() {
    //debugger
    if (this.DistSysSeq === null) {
      this.store.dispatch<any>(this.commonActions.setIsNewFromMenu(false));
      this.store.dispatch<any>(this.commonActions.errormsg(null));
      this.store.dispatch<any>(this.commonActions.isNewRecord(false));
      this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
      this.showGrid();
      this.store.dispatch<any>(
        this.menuActions.setCurrentFldrKey('operationsEnteredDistributionAmend')
      );
    } else {
      const lookupResultSet = this.store.getState().common.csLookupObject
        .lookupResultSet;
      ////commentRemoved().common.csDetailData);
      this.store.dispatch<any>(
        this.commonActions.setLookupParamData(lookupResultSet, this.lookupDS)
      );

      ////commentRemoved().common.csDetailData);
      this.store.dispatch<any>(
        this.commonActions.setInputData('IsClosePopup', true)
      );
    }

    // this.store.dispatch<any>(this.commonActions.setHostReference(true));
    this.store.dispatch<any>(this.commonActions.hideLookup());

    // this.inputLookupData$();

    //this.showGrid();
  }
  selectRecord = e => {
    debugger;
    ////commentRemoved("In select Record..!Yahoo")
    ////commentRemoved(e.data.sysSeq);
    //this.setInputData('TransParentData', e.data.sysSeq);
    this.DistSysSeq = e.data.sysSeq;

    if (e.data.isExistsUnApproveAmend == 1) {
      if (this.prevData != e.text) {
        this.message =
          'The deal cannot be linked to the selected bid at this time as a Bid Amendment record ' +
          'is currently in process for that bid record.\nPlease try again later after the Bid Ammendment record has been booked.';
        this.ShowWarningDialog();
        this.prevData = e.text;
      } else {
        this.prevData = null;
      }
    } else {
      this.i = 1;
      this.store.dispatch<any>(this.transactionAction.isBackLookup(false));

      if (e.rowType === 'filter' || e.rowType === 'header') {
        return;
      }
      const targetControls = this.store
        .getState()
        .common.csLookupObject.targetControls.split(',');
      const targetFields = this.store
        .getState()
        .common.csLookupObject.targetFields.split(',');

      const that = this;

      let i = 0;

      //  ////commentRemoved

      targetControls.forEach(element => {
        that.lookupDS[element.trim()] = e.data[targetFields[i].trim()];
        i++;
      });
      //   //commentRemoved(this.lookupDS);
      // this.closePopup(this.lookupDS);
      this.closePopup();
    }
  };
  loadDetail = event => {
    debugger;
    this.DistSysSeq = event.data.sysSeq;
    if (event.rowType === 'data' && event.columnIndex === 0) {
      console.log(event.data, '-- ITEM CLICK --');
      if (
        event.data.isExistsUnApproveAmend == 1 ||
        event.data.isUnAppCreditExistsAgainstPrnt == 1
      ) {
        if (this.prevData != event.text) {
          this.message =
            'The deal cannot be linked to the selected bid at this time as a Bid Amendment record ' +
            'is currently in process for that bid record.\r\nPlease try again later after the Bid Ammendment record has been booked.';
        } else if (event.data.isUnAppCreditExistsAgainstPrnt == 1) {
          this.message =
            'A Distribution Amendment cannot be created for the selected Bid at this time as a deal record is currently in process for that Bid record.  Please try again later after the deal record has been approved.';
        } else {
          this.prevData = null;
          return;
        }
      } else {
        if (event.data.prntDlType === 'T') {
          this.store.dispatch<any>(this.transactionAction.isDealType('T'));
        } else if (event.data.prntDlType === 'PB') {
          this.store.dispatch<any>(this.transactionAction.isDealType('PB'));
        }
        debugger;
        this.store.dispatch<any>(
          this.commonActions.setInputData('sysSeq', event.data.sysSeq)
        );
        // this.store.dispatch<any>(
        //   this.commonActions.setInputData('actionUrl', '/distribution')
        // );
        this.i = 1;
        this.store.dispatch(this.transactionAction.isBackLookup(false));

        if (event.rowType === 'filter' || event.rowType === 'header') {
          return;
        }
        const targetControls = this.store
          .getState()
          .common.csLookupObject.targetControls.split(',');
        const targetFields = this.store
          .getState()
          .common.csLookupObject.targetFields.split(',');

        const that = this;

        let i = 0;
        this.lookupDS = {};

        // //  ////commentRemoved

        targetControls.forEach(element => {
          this.lookupDS[element.trim()] = event.data[targetFields[i].trim()];
          i++;
        });

        this.store.dispatch<any>(this.commonActions.getDetail('/distribution'));
        let dealFolderKey = this.store.getState().menu.currentFldrKey;
        this.closePopup();
        return;
      }

      this.ShowWarningDialog();
      this.prevData = event.text;
    }
  };
}
