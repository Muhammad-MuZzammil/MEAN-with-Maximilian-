import { LookupComponent } from 'app/modules/common/components/CoreScripts/lookup.component';
import {
  Component,
  OnInit,
  ComponentFactoryResolver,
  ViewChild
} from '@angular/core';
import { NgRedux, select } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { TransactionActions } from 'app/appstore/transaction/transaction.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { DataService } from 'app/appstore/data.service';
import notify from 'devextreme/ui/notify';
import { OperationCommonEnums } from 'app/modules/common/enums-constants/operation-common.enums';
import { AppLinks } from 'app/modules/common/enums-constants/app-links.const';
import { MenuActions } from 'app/appstore/menu/menu.actions';
import { DxDataGridComponent } from 'devextreme-angular';
import { CurrencyDirectiveFunctions } from 'app/modules/common/directives/currency-directive-functions';
import { ParticipationBoughtAmmendment } from '../participation-bought-ammendment';
import CustomStore from 'devextreme/data/custom_store';
import { ActionEnums } from 'app/modules/common/enums-constants/detail-enums.enum';
import { custom } from 'devextreme/ui/dialog';

@Component({
  selector: 'corr-participation-bought-ammendment-lookup',
  templateUrl: './participation-bought-ammendment-lookup.component.html'
})
export class ParticipationBoughtAmmendmentLookupComponent
  extends LookupComponent<ParticipationBoughtAmmendment>
  implements OnInit {
  @ViewChild(DxDataGridComponent) dataGrid: DxDataGridComponent;
  @select(['common', 'csLookupObject']) csLookupObject$;
  gridData: any;
  directiveValues: string[];
  trxSysSeq: any;
  i: number;
  prevData: any;
  AmountValues = {};
  DealTypeList: any;
  dealType: any;
  filterValue: any;

  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    public transactionActions: TransactionActions,
    componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public transactionAction: TransactionActions,
    public activatedRoute: ActivatedRoute,
    public menuActions: MenuActions,
    public currencyDirectiveFunctions: CurrencyDirectiveFunctions,
    public dataService: DataService
  ) {
    super(
      store,
      commonActions,
      componentFactoryResolver,
      router,
      activatedRoute
    );

    // this.DealTypeList = this.getDealTypeList();
    this.dealType = 0;
    this.filterValue = 0;

    this.csLookupObject$.subscribe(data => {
      if (data.lookupGridData) {
        this.gLookupDS = data.lookupGridData;
      }
    });
  }

  ngOnInit() {
    this.lookupTitle = this.title + ' Lookup';
    this.lookupDS = new Object() as ParticipationBoughtAmmendment;

    this.multiselection = this.store.getState().common.csLookupObject.multiselection;

    this.store.dispatch<any>(this.commonActions.showLookup());
    this.inputLookupData$ = this.store.subscribe(() => {
      this.dynamicLookupVisible = this.store.getState().common.isShowLookup;
      this.gInputData.lookupUrl = this.store.getState().common.csLookupObject.lookupUrl;
    });

    this.params.page = 0;
    this.params.size = 5;
    this.params.lookupArgs = this.store.getState().common.csLookupObject.lookupArgs;
    this.store.dispatch<any>(
      this.commonActions.getLookupGridValidationChecks(
        ActionEnums.LOOKUPVALIDATIONCHECKS,
        this.params
      )
    );
  }

  closelookup(e) {
    if (this.i == 0) {
      this.i = 1;
      this.store.dispatch<any>(this.transactionAction.isBackLookup(true));
    }
  }

  showGrid = () => {
    const moduleUrl = this.store.getState().menu.currentModule;

    this.router.navigate(
      [AppLinks.BASE_APP_URL + moduleUrl + this.currentObjectUrl],
      { skipLocationChange: true }
    );
  };

  localizeAmount = rowData => {
    if (this.AmountValues[rowData.maxAmount] === undefined) {
      this.AmountValues[
        rowData.maxAmount
      ] = this.currencyDirectiveFunctions.localizeAmount(rowData.maxAmount, 2);
    }
    return this.AmountValues[rowData.maxAmount] + ' [' + rowData.ccyCode + ']';
  };

  closePopup() {
    if (!this.trxSysSeq) {
      this.store.dispatch<any>(this.commonActions.setIsNewFromMenu(false));
      this.store.dispatch<any>(this.commonActions.errormsg(null));
      this.store.dispatch<any>(this.commonActions.isNewRecord(false));
      this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
      this.showGrid();
      this.store.dispatch<any>(
        this.menuActions.setCurrentFldrKey(
          'operationsEnteredPartboughtAmmendment'
        )
      );
    } else {
      const lookupResultSet = this.store.getState().common.csLookupObject
        .lookupResultSet;

      this.store.dispatch<any>(
        this.commonActions.setLookupParamData(lookupResultSet, this.lookupDS)
      );
      this.store.dispatch<any>(
        this.commonActions.setInputData('IsClosePopup', true)
      );
    }
    this.store.dispatch<any>(this.commonActions.hideLookup());
  }

  selectRecord = e => {
    //debugger;
    this.trxSysSeq = e.data.sysSeq;

    if (
      e.data.isBidDeal == 1 &&
      e.data.bidInprocessAmount != null &&
      e.data.bidInprocessAmount != 0
    ) {
      if (this.prevData != e.text) {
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
      targetControls.forEach(element => {
        that.lookupDS[element.trim()] = e.data[targetFields[i].trim()];
        i++;
      });

      this.closePopup();
    }
  };

  onRowPrepared(e) {
    if (
      e.rowType == 'data' &&
      // if any of these checks exist in the deal show it as highlighted
      (e.data.isExistsUnApproveAmend === 1 ||
        e.data.isExistsUnAppCredit === 1 ||
        e.data.isExistsActiveDist === 1 ||
        e.data.isExistsActiveAmend === 1)
    ) {
      e.rowElement.style.backgroundColor = '#87CEFA';
      e.rowElement.className = e.rowElement.className.replace('dx-row-alt', '');
    }
  }

  loadDetail = event => {
    //debugger;
    this.trxSysSeq = event.data.sysSeq;
    if (event.rowType === 'data' && event.columnIndex === 0) {
      console.log('event data ', event);

      // Flag (1/0) to indicate whether UnApproved Amend against this Transaction (Row) Exists…
      if (event.data.isExistsUnApproveAmend === 1) {
        // change message after discussion what error to show
        // notify(this.corrLocalize('dealCannotBeAmendmented'), 'warning', 3000); // 3 seconds
        let myDialog = custom({
          title: this.corrLocalize('Warning'),
          messageHtml: this.corrLocalize('isExistsUnApproveAmendMessage'),
          buttons: [
            {
              text: 'OK',
              onClick: e => {
                return { buttonText: e.component.option('text') };
              }
            }
          ]
        });

        myDialog.show();

        return;
      }

      // Flag (1/0) to indicate whether Credit App (Deal) against this Transaction (Row) Exists…
      if (event.data.isExistsUnAppCredit === 1 && event.data.isBidDeal === 1) {
        // change message after discussion what error to show
        // notify(this.corrLocalize('dealCannotBeAmendmented'), 'warning', 3000); // 3 seconds
        let myDialog = custom({
          title: this.corrLocalize('Warning'),
          messageHtml: this.corrLocalize('isExistsCreditAppMessage'),
          buttons: [
            {
              text: 'OK',
              onClick: e => {
                return { buttonText: e.component.option('text') };
              }
            }
          ]
        });

        myDialog.show();

        return;
      }
      /*    Transaction main band hai ... contact asad ... 
      // Flag (1/0) to indicate whether Active Distribution against this Transaction (Row) Exists…
      if (event.data.IsExistsActiveDist === 1) {
        // change message after discussion what error to show
        notify(this.corrLocalize('dealCannotBeAmendmented'), 'warning', 3000); // 3 seconds
        return;
      }

      // Bug #1935 this check is related to the mentioned bug no.
      // Flag (1/0) to indicate whether Active Amendment against this Transaction (Row) Exists…
      if (event.data.IsExistsActiveAmend === 1) {
        notify(this.corrLocalize('dealCannotBeAmendmented'), 'warning', 3000); // 3 seconds
        return;
      }
*/
      this.store.dispatch<any>(
        this.commonActions.setInputData('sysSeq', event.data.sysSeq)
      );

      this.store.dispatch<any>(this.commonActions.getDetail('/partbought'));
      let dealFolderKey = this.store.getState().menu.currentFldrKey;
    }

    this.closePopup();
  };

  lookupSelection(e) {
    this.filterValue = e.target.value;
    this.setInputData('bidValue', this.filterValue);
  }

  // loadDetail = event => {
  //     if (event.rowType === 'data' && event.columnIndex === 0) {

  //         // if (event.data.isAllowedLinkedToBid === 0) {
  //         //     notify(
  //         //         this.corrLocalize('dealCannotBelinkedDistExists'),
  //         //         'warning',
  //         //         1000
  //         //     );
  //         //     return;
  //         // }

  //         this.store.dispatch<any>(
  //             this.commonActions.setInputData(
  //                 'sysSeq',
  //                 this.gridData[event.rowIndex].sysSeq
  //             )
  //         );
  //         this.store.dispatch<any>(this.commonActions.getDetail('/transaction'));
  //         let dealFolderKey = this.store.getState().menu.currentFldrKey;

  //         if (
  //             dealFolderKey === 'operationsEnteredTransactionAmendment' ||
  //             dealFolderKey === 'operationsEnterNewTransactionAmendment'
  //         ) {
  //             if (this.store.getState().common.isNewRecord === false) {
  //                 this.store.dispatch<any>(
  //                     this.transactionActions.getDealExposureGrid(
  //                         OperationCommonEnums.TRANSACTION,
  //                         null
  //                     )
  //                 );
  //             }
  //         }
  //         this.closePopup();
  //     }
  // };

  DealTypeSelection(e) {
    if (e.itemData.id == 0) {
      //this.setInputData('isDealType',true);
      this.store.dispatch<any>(this.transactionAction.isDealType(true));
      this.store.dispatch<any>(
        this.commonActions.setLookupParamData('lookupUrl', '/transaction')
      );
      // this.lookupGridData();
      this.dataGrid.instance.refresh();
    } else {
      this.store.dispatch<any>(this.transactionAction.isDealType(false));
      this.store.dispatch<any>(
        this.commonActions.setLookupParamData('lookupUrl', '/partbought')
      );
      // this.lookupGridData();
      this.dataGrid.instance.refresh();
    }
  }
}
