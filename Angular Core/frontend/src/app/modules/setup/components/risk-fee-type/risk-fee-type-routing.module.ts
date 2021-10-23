import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { RiskFeeTypeComponent } from './risk-fee-type/risk-fee-type.component';
import { AuthGuard } from '../../../../guards/auth.guard';
import { RiskFeeTypeGridComponent } from './risk-fee-type-grid/risk-fee-type-grid.component';
import { RiskFeeTypeDetailContainerComponent } from './risk-fee-type-detail-container/risk-fee-type-detail-container.component';
import { RiskFeeTypeDetailComponent } from './risk-fee-type-detail/risk-fee-type-detail.component';
import { CanDeactivateGuard } from '../../../../guards/can-deactivate.guard';
import { SetupLogComponent } from '../log/setup-log/setup-log.component';
import { formatMessage } from 'devextreme/localization';

const Routes: Routes = [
  {
    path: 'riskfeetype',
    // data: {breadcrumb: corrLocalize('riskfeetypeCap')},
    component: RiskFeeTypeComponent,
    canActivate: [AuthGuard],
    children: [
      {
        path: '',
        pathMatch: 'full',
        component: RiskFeeTypeGridComponent
      },

      {
        path: ':id',
        component: RiskFeeTypeDetailContainerComponent,
        canActivateChild: [AuthGuard],
        children: [
          {
            path: '',
            pathMatch: 'full',
            //       data: {breadcrumb: corrLocalize('detailCap')},
            component: RiskFeeTypeDetailComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          {
            path: 'riskfeetype',
            pathMatch: 'full',
            //       data: {breadcrumb: corrLocalize('detailCap')},
            component: RiskFeeTypeDetailComponent,
            canDeactivate: [CanDeactivateGuard]
          },

          {
            path: 'log',
            //   data: {breadcrumb: corrLocalize('logCap')},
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
export class RiskFeeTypeRoutingModule {}
function corrLocalize(key): any {
  return formatMessage(key, '');
}
