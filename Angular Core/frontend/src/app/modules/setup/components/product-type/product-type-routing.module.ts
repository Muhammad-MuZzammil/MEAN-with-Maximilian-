import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { AuthGuard } from 'app/guards/auth.guard';
import { CanDeactivateGuard } from '../../../../guards/can-deactivate.guard';
import { SetupLogComponent } from '../log/setup-log/setup-log.component';
import { ProductTypeComponent } from './product-type/product-type.component';
import { ProductTypeGridComponent } from './product-type-grid/product-type-grid.component';
import { ProductTypeDetailContainerComponent } from './product-type-detail-container/product-type-detail-container.component';
import { ProductTypeDetailComponent } from './product-type-detail/product-type-detail.component';
import { formatMessage } from 'devextreme/localization';

const Routes: Routes = [
  {
    path: 'producttype',
    // data: {breadcrumb: corrLocalize('producttypeCap')},
    component: ProductTypeComponent,
    canActivate: [AuthGuard],
    children: [
      {
        path: '',
        pathMatch: 'full',
        component: ProductTypeGridComponent
      },
      {
        path: ':id',
        component: ProductTypeDetailContainerComponent,
        canActivateChild: [AuthGuard],
        children: [
          {
            path: '',
            pathMatch: 'full',
            //  data: {breadcrumb: corrLocalize('detailCap')},
            component: ProductTypeDetailComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          {
            path: 'producttype',
            pathMatch: 'full',
            //  data: {breadcrumb: corrLocalize('detailCap')},
            component: ProductTypeDetailComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          {
            path: 'log',
            // data: {breadcrumb: corrLocalize('logCap')},
            component: SetupLogComponent
          }
        ]
      }
    ]
  }
];

@NgModule({
  imports: [RouterModule.forChild(Routes)],
  exports: [RouterModule]
})
export class ProductTypeRoutingModule {}
function corrLocalize(key): any {
  return formatMessage(key, '');
}
