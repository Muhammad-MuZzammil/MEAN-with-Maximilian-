import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Routes, RouterModule } from '@angular/router';
import { ProductComponent } from './product/product.component';
import { AuthGuard } from '../../../../guards/auth.guard';
import { ProductGridComponent } from './product-grid/product-grid.component';
import { ProductDetailContainerComponent } from './product-detail-container/product-detail-container.component';
import { ProductDetailComponent } from './product-detail/product-detail.component';
import { CanDeactivateGuard } from '../../../../guards/can-deactivate.guard';
import { CityPlaceListComponent } from '../city-place/city-place-list/city-place-list.component';
import { SetupLogComponent } from '../log/setup-log/setup-log.component';
import { FeePriorityComponent } from './fee-priority/fee-priority.component';
import { RiskFeeTypeListComponent } from '../risk-fee-type/risk-fee-type-list/risk-fee-type-list.component';
import { CrossReferencingListComponent } from '../cross-referencing/cross-referencing-list/cross-referencing-list.component';
import { formatMessage } from 'devextreme/localization';
import { ApplicableFeeComponent } from './applicable-fee/applicable-fee.component';

const Routes: Routes = [
  {
    path: 'product',
    component: ProductComponent,
    data: {
      // breadcrumb:  corrLocalize("productCap")
    },
    canActivate: [AuthGuard],
    children: [
      {
        path: '',
        pathMatch: 'full',
        component: ProductGridComponent
      },
      {
        path: ':id',
        component: ProductDetailContainerComponent,
        canActivateChild: [AuthGuard],
        children: [
          {
            path: '',
            pathMatch: 'full',
            data: {
              //         breadcrumb:  corrLocalize("detailCap")
            },
            component: ProductDetailComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          {
            path: 'product',
            pathMatch: 'full',
            //    data: {breadcrumb: corrLocalize('detailCap')},
            component: ProductDetailComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          {
            path: 'applicablefee',
            data: {
              //       breadcrumb:  corrLocalize("applicablefeeCap")
            },
            component: ApplicableFeeComponent
          },
          {
            path: 'feepriority',
            data: {
              //       breadcrumb:  corrLocalize("feepriorityCap")
            },
            component: FeePriorityComponent
          },
          {
            path: 'crossreferencing',
            data: {
              //      breadcrumb:  corrLocalize("crossreferencingCap")
            },
            component: CrossReferencingListComponent
          },
          {
            path: 'log',
            data: {
              //      breadcrumb:  corrLocalize("logCap")
            },
            component: SetupLogComponent
          }
        ]
      }
    ]
  }
];
@NgModule({
  imports: [RouterModule.forChild(Routes)],
  exports: [RouterModule],
  declarations: []
})
export class ProductRoutingModule {}

function corrLocalize(key): any {
  return formatMessage(key, '');
}
