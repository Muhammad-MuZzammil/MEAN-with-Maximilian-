import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { AuthGuard } from 'app/guards/auth.guard';
import { CanDeactivateGuard } from '../../../../guards/can-deactivate.guard';
import { SetupLogComponent } from '../log/setup-log/setup-log.component';
import { CollateralComponent } from './collateral/collateral.component';
import { CollateralGridComponent } from './collateral-grid/collateral-grid.component';
import { CollateralDetailContainerComponent } from './collateral-detail-container/collateral-detail-container.component';
import { CollateralDetailComponent } from './collateral-detail/collateral-detail.component';
import { formatMessage } from 'devextreme/localization';

const Routes: Routes = [
  {
    path: 'collateral',
    // data: {breadcrumb: corrLocalize("collateralCap")},
    component: CollateralComponent,
    canActivate: [AuthGuard],
    children: [
      {
        path: '',
        pathMatch: 'full',
        component: CollateralGridComponent
      },
      {
        path: ':id',
        component: CollateralDetailContainerComponent,
        canActivateChild: [AuthGuard],
        children: [
          {
            path: '',
            pathMatch: 'full',
            //   data: {breadcrumb: corrLocalize("detailCap")},
            component: CollateralDetailComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          {
            path: 'collateral',
            pathMatch: 'full',
            //   data: {breadcrumb: corrLocalize("detailCap")},
            component: CollateralDetailComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          {
            path: 'log',
            //   data: {breadcrumb: corrLocalize("logCap")},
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
export class CollateralRoutingModule {}

function corrLocalize(key): any {
  return formatMessage(key, '');
}
