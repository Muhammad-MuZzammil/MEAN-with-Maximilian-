import { Component, OnInit, ComponentFactoryResolver } from '@angular/core';
import { LookupComponent } from 'app/modules/common/components/CoreScripts/lookup.component';
import { NgRedux, select } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { DataService } from 'app/appstore/data.service';
import { TransactionActions } from 'app/appstore/transaction/transaction.actions';
import { OperationCommonEnums } from 'app/modules/common/enums-constants/operation-common.enums';
import { TableEnums } from 'app/modules/common/enums-constants/table-enum.enum';
import notify from 'devextreme/ui/notify';
import { custom } from 'devextreme/ui/dialog';

@Component({
  selector: 'corr-deal-lookup-grid',
  templateUrl: './deal-lookup-grid.component.html',
  styleUrls: ['./deal-lookup-grid.component.scss']
})
export class DealLookupGridComponent extends LookupComponent<any>
  implements OnInit {
  @select(['userData', 'userDetailData']) userData$;

  dynamicLookupVisible: boolean;
  bookedDealDataSource: any;
  directiveValues: {};
  loggedInUserLe: any;

  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    public transactionActions: TransactionActions,
    componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public activatedRoute: ActivatedRoute,
    public dataService: DataService
  ) {
    super(
      store,
      commonActions,
      componentFactoryResolver,
      router,
      activatedRoute
    );

    this.userData$.subscribe((userData: { leSysSeq: any }) => {
      this.loggedInUserLe = userData.leSysSeq;
    });
  }

  ngOnInit() {
    this.dynamicLookupVisible = true;
    this.directiveValues = ['amount', 'balAmount'];
    this.getBookedDealData();
    super.ngOnInit();
  }

  getBookedDealData = () => {
    let dealFolderKey = this.store.getState().menu.currentFldrKey;
    let tableId = this.store.getState().common.inputData.tableId;

    let bidLookupObject = {
      size: 5,
      page: 0,
      lookupArgs: {
        leSysSeq: this.loggedInUserLe
      }
    };

    // if business say to only do link to bid deal on enter new or entered
    // dealFolderKey === 'operationsEnteredTransaction' ||
    // dealFolderKey === 'operationsEnterNewTransaction'
    // dealFolderKey === 'operationsEnterNewPartBought' ||
    // dealFolderKey === 'operationsEnteredPartBought'

    if (tableId === TableEnums.TRANSACTION) {
      this.dataService
        .getBidLookupValidations('/transaction', bidLookupObject)
        .subscribe(data => {
          this.bookedDealDataSource = data.corrdata;
        });
    } else if (tableId === TableEnums.PARTICIPATION) {
      this.dataService
        .getBidLookupValidations('/partbought', bidLookupObject)
        .subscribe(data => {
          this.bookedDealDataSource = data.corrdata;
        });
    }
  };

  onRowPrepared(e) {
    if (
      e.rowType == 'data' &&
      // if any of these checks exist in the deal show it as highlighted
      (e.data.isExistsPreAppDealAmend === 1 ||
        (e.data.isExistsBookDist === 1 && e.data.isExistsPreAppDistAmend === 1))
    ) {
      e.rowElement.style.backgroundColor = '#87CEFA';
      e.rowElement.className = e.rowElement.className.replace('dx-row-alt', '');
    }
  }

  loadDetail = event => {
    if (event.rowType === 'data' && event.columnIndex === 0) {
      console.log(event.data, '-- ITEM CLICK --');

      if (event.data.isAllowedLinkedToBid === 0) {
        notify(
          this.corrLocalize('dealCannotBelinkedDistExists'),
          'warning',
          1000
        );
        return;
      }

      if (event.data.isExistsPreAppDealAmend === 1) {
        let myDialog = custom({
          title: this.corrLocalize('Warning'),
          messageHtml: this.corrLocalize('isExistsPreAppAmendMessage'),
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

      // this check is related to bug #2025
      if (event.data.isApprovalValidityExpired === 1) {
        let myDialog = custom({
          title: this.corrLocalize('Warning'),
          messageHtml: this.corrLocalize('isApprovalValidityExpiredMessage'),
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

      if (
        event.data.isExistsBookDist === 1 &&
        event.data.isExistsPreAppDistAmend === 1
      ) {
        let myDialog = custom({
          title: this.corrLocalize('Warning'),
          messageHtml: this.corrLocalize(
            'isExistsBookDistAndisExistsPreAppDistAmendMessage'
          ),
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
      debugger;
      this.store.dispatch<any>(
        this.commonActions.setInputData('sysSeq', event.data.sysSeq)
      );
      this.store.dispatch<any>(this.commonActions.getDetail());
      let dealFolderKey = this.store.getState().menu.currentFldrKey;

      if (
        dealFolderKey === 'operationsEnteredTransaction' ||
        dealFolderKey === 'operationsEnterNewTransaction'
      ) {
        if (this.store.getState().common.isNewRecord === false) {
          this.store.dispatch<any>(
            this.transactionActions.getDealExposureGrid(
              OperationCommonEnums.TRANSACTION,
              null
            )
          );
        }
      } else if (
        dealFolderKey === 'operationsEnterNewPartBought' ||
        dealFolderKey === 'operationsEnteredPartBought'
      ) {
        if (this.store.getState().common.isNewRecord === false) {
          this.store.dispatch<any>(
            this.transactionActions.getDealExposureGrid(
              OperationCommonEnums.PARTICIPATION,
              null
            )
          );
        }
      }
      this.closePopup();
    }
  };
}
