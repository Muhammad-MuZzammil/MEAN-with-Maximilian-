import {
  Component,
  OnInit,
  ComponentFactoryResolver,
  ViewChild
} from '@angular/core';
import { LookupComponent } from 'app/modules/common/components/CoreScripts/lookup.component';
import { Transaction } from '../transaction';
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
import { confirm } from 'devextreme/ui/dialog';

@Component({
  selector: 'corr-transaction-lookup',
  templateUrl: './transaction-lookup.component.html',
  styleUrls: ['./transaction-lookup.component.scss']
})
export class TransactionLookupComponent extends LookupComponent<Transaction> {
  @ViewChild(DxDataGridComponent) dataGrid: DxDataGridComponent;
  /** This contains only the ctryName that we are setting from sender object(where lookup is being called), so we need this */
  incomingSearchText: string = '';
  DealTypeList: any;
  dealType: number;
  lookuptoggle: any;
  filterValue: any;
  myDialog;
  message: any;
  i: number;
  transSysSeq: any;
  pbSysSeq: any;
  prevData: any;
  directiveValues: {};
  isAmend: boolean = true;
  AmountValues = {};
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
      'Transaction'
    );

    this.DealTypeList = this.getDealTypeList();
    this.dealType = 0;
    //this.setInputData('isDealType',true);
    this.store.dispatch<any>(this.transactionAction.isDealType('T'));
    this.filterValue = 0;
    this.i = 0;
    this.directiveValues = ['amount'];
    this.transSysSeq = null;
    // This is for dual reference of different lookup component
    this.store.dispatch<any>(this.commonActions.setHostReference(false));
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

  getDealTypeList = (): any => {
    return [
      { id: 0, val: 'Transaction' },
      { id: 1, val: 'Participation Bought' }
    ];
  };
  lookupSelection(e) {
    //////commentRemoved
    this.filterValue = e.target.value;
    this.setInputData('bidValue', this.filterValue);
  }
  DealTypeSelection(e) {
    if (e.itemData.id == 0) {
      //this.setInputData('isDealType',true);
      this.store.dispatch<any>(this.transactionAction.isDealType('T'));
      this.store.dispatch<any>(
        this.commonActions.setLookupParamData(
          'lookupUrl',
          '/transaction/validation'
        )
      );
      // this.lookupGridData();
      this.dataGrid.instance.refresh();
    } else {
      this.store.dispatch<any>(this.transactionAction.isDealType('PB'));
      this.store.dispatch<any>(
        this.commonActions.setLookupParamData(
          'lookupUrl',
          '/partbought/validation'
        )
      );
      // this.lookupGridData();
      this.dataGrid.instance.refresh();
    }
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

  // confirmationPopup() {
  //   let result = confirm('Are you sure you want to perform this action?', '');
  //   result.then(dialogResult => {
  //     if (dialogResult) {
  //       console.log('Yesssss')

  //     }
  //     else{
  //       console.log('no')
  //     }
  //   });
  // }

  confirmationPopup(e) {
    let myDialog = custom({
      title: 'Warning',
      messageHtml:
        '<p>An unapproved deal amendment exists for the selected deal record. Please identify whether the distribution <br> should be created for the parent deal record or for the unapproved deal amendment record. </p>',
      buttons: [
        {
          text: 'Distribute Parent Deal',
          onClick: function(event) {
            // debugger;
            console.log('Distribute Parent Deal');
            if (e.data.isExistsUnAppCredit == 1) {
              if (this.prevData != e.text) {
                this.message =
                  'User cannot create a distribution on a bid deal having an inprocess credit deal.';
                this.ShowWarningDialog();
                this.prevData = e.text;
              } else {
                this.prevData = null;
              }
            } else if (e.data.isDue == 1) {
              this.message =
                'It is restricted to create a new distribution for a deal that is overdue.';
              this.ShowWarningDialog();
            } else {
              this.i = 1;
              this.store.dispatch(this.transactionAction.isBackLookup(false));

              if (e.rowType === 'filter' || e.rowType === 'header') {
                return;
              }
              const targetControls = this.store
                .getState()
                .common.csLookupObject.targetControls.split(',');
              const targetFields = this.store
                .getState()
                .common.csLookupObject.targetFields.split(',');

              // const that = this;

              let i = 0;
              this.lookupDS = {};

              // //  ////commentRemoved

              targetControls.forEach(element => {
                this.lookupDS[element.trim()] = e.data[targetFields[i].trim()];
                i++;
              });
              //   //commentRemoved(this.lookupDS);
              // this.closePopup(this.lookupDS);
              this.closePopup();
            }

            // myDialog.hide();
            return { buttonText: e.component.option('text') };
          }.bind(this)
        },
        {
          text: 'Distribute Deal Amendment',
          onClick: event => {
            debugger;
            console.log(event, 'Distribute Deal Amendment');
            if (e.data.transAmendSysSeq) {
              this.store.dispatch<any>(this.transactionAction.isDealType('TA'));
            } else {
              this.store.dispatch<any>(
                this.transactionAction.isDealType('PBA')
              );
            }

            this.i = 1;
            this.store.dispatch(this.transactionAction.isBackLookup(false));

            if (e.rowType === 'filter' || e.rowType === 'header') {
              return;
            }
            const targetControls = this.store
              .getState()
              .common.csLookupObject.targetControls.split(',');
            const targetFields = this.store
              .getState()
              .common.csLookupObject.targetFields.split(',');

            // const that = this;

            let i = 0;
            this.lookupDS = {};

            // //  ////commentRemoved

            targetControls.forEach(element => {
              this.lookupDS[element.trim()] = e.data[targetFields[i].trim()];
              i++;
            });
            //   //commentRemoved(this.lookupDS);
            // this.closePopup(this.lookupDS);
            this.closePopup();
            return { buttonText: e.component.option('text') };
          }
        }
      ]
    });
    myDialog.show();
  }

  showGrid = () => {
    //debugger
    const moduleUrl = this.store.getState().menu.currentModule;
    this.router.navigate(
      [AppLinks.BASE_APP_URL + moduleUrl + this.currentObjectUrl],
      { skipLocationChange: true }
    );
    //this.store.dispatch(this.commonActions.errormsg('NULL'));
  };

  closePopup() {
    //debugger
    if (this.transSysSeq === null) {
      this.store.dispatch<any>(this.commonActions.setIsNewFromMenu(false));
      this.store.dispatch<any>(this.commonActions.errormsg(null));
      this.store.dispatch<any>(this.commonActions.isNewRecord(false));
      this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
      this.showGrid();
      this.store.dispatch<any>(
        this.menuActions.setCurrentFldrKey('operationsEnteredDistribution')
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

    this.store.dispatch<any>(this.commonActions.setHostReference(true));
    this.store.dispatch<any>(this.commonActions.hideLookup());

    this.inputLookupData$();

    //this.showGrid();
  }
  selectRecord = e => {
    debugger;
    console.log('Transaction-lookup');
    this.transSysSeq = e.data.sysSeq;
    if (e.data.transAmendSysSeq) {
      this.confirmationPopup(e);
    } else if (e.data.pbamendSysSeq) {
      this.pbSysSeq = e.data.sysSeq;
      this.confirmationPopup(e);
    } else {
      if (e.data.isExistsUnAppCredit == 1) {
        if (this.prevData != e.text) {
          this.message =
            'User cannot create a distribution on a bid deal having an inprocess credit deal.';
          this.ShowWarningDialog();
          this.prevData = e.text;
        } else {
          this.prevData = null;
        }
      } else if (e.data.isDue == 1) {
        this.message =
          'It is restricted to create a new distribution for a deal that is overdue.';
        this.ShowWarningDialog();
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
        //commentRemoved(this.lookupDS);
        // this.closePopup(this.lookupDS);
        this.closePopup();
      }
    }
  };
}
