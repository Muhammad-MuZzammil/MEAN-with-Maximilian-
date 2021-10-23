import {
  Component,
  OnInit,
  ComponentFactoryResolver,
  ViewChild
} from '@angular/core';
import { GridComponent } from 'app/modules/common/components/CoreScripts/grid.component';
import { NgRedux } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';

import { DxDataGridComponent } from 'devextreme-angular';
import { AgreementGrid } from '../agreementLimit-grid';
import { CurrencyDirectiveFunctions } from 'app/modules/common/directives/currency-directive-functions';
import { DecimalPipe } from '@angular/common';

@Component({
  selector: 'corr-agreement-limit-grid',
  templateUrl: './agreement-limit-grid.component.html',
  styleUrls: ['./agreement-limit-grid.component.scss']
})
export class AgreementLimitGridComponent extends GridComponent<AgreementGrid>
  implements OnInit {
  @ViewChild(DxDataGridComponent) dataGrid: DxDataGridComponent;

  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public route: ActivatedRoute,
    public currencyDirectiveFunctions: CurrencyDirectiveFunctions,
    public decimalPipe: DecimalPipe
  ) {
    super(store, commonActions, componentFactoryResolver, router, route);
    this.AmountValues = {
      allocationAmt: 2,
      blockAmt: 2,
      utilizeAmt: 2,
      availableAmt: 2,
      submitAmt: 2
    };
  }

  // ngOnInit() {
  //  // this.AmountValues = { amount: 2 };
  //  this.AmountValues = [
  //     'allocationAmt',
  //     'blockAmt',
  //     'utilizeAmt',
  //     'availableAmt',
  //     'submitAmt',

  //   ];
  //   // this.AmountValues = {
  //   //   allocationAmt: 2,
  //   //   blockAmt: 2,
  //   //   utilizeAmt: 2,
  //   //   availableAmt: 2,
  //   //   submitAmt: 2,
  //   // };
  //   super.ngOnInit();
  // }

  onToolbarPreparing(e) {
    e.toolbarOptions.items.unshift(
      {
        location: 'after',
        template: ' '
      },
      {
        location: 'after',
        widget: 'dxButton',
        options: {
          icon: 'plus',
          hint: this.corrLocalize('new'),
          visible: this.isDisplayAdd,
          onClick: this.create
        }
      },
      {
        location: 'after',
        widget: 'dxButton',
        options: {
          icon: 'refresh',
          hint: this.corrLocalize('refresh'),
          onClick: this.refreshDataGrid.bind(this)
        }
      }
    );
  }

  /**This method use to refresh the Product grid data
   */

  refreshDataGrid() {
    this.dataGrid.instance.refresh();
  }

  customizeTextFun(e) {
    console.log(e);
    if (e.value == 30) {
      return 'Verified';
    }
    if (e.value == 20) {
      return 'Modified';
    }
    if (e.value == 10) {
      return 'Entered';
    }
    if (e.value == 120) {
      return 'Deactivated';
    }
  }
}
