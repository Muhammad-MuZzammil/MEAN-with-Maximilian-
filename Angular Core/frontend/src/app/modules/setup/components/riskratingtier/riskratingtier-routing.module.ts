import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { AuthGuard } from 'app/guards/auth.guard';
import { CanDeactivateGuard } from '../../../../guards/can-deactivate.guard';
import { SetupLogComponent } from '../log/setup-log/setup-log.component';
import { RiskRatingTierComponent } from './riskratingtier/riskratingtier.component';
import { RiskRatingTierGridComponent } from './riskratingtier-grid/riskratingtier-grid.component';
import { RiskRatingTierDetailContainerComponent } from './riskratingtier-detail-container/riskratingtier-detail-container.component';
import { RiskRatingTierDetailComponent } from './riskratingtier-detail/riskratingtier-detail.component';
import { formatMessage } from 'devextreme/localization';
import { UcrListComponent } from '../ucr/ucr-list/ucr-list.component';

const Routes: Routes = [
  {
    path: 'riskratingtier',
    // data: {breadcrumb: corrLocalize('riskratingtierCap')},
    component: RiskRatingTierComponent,
    canActivate: [AuthGuard],
    children: [
      {
        path: '',
        pathMatch: 'full',
        component: RiskRatingTierGridComponent
      },
      {
        path: ':id',
        component: RiskRatingTierDetailContainerComponent,
        canActivateChild: [AuthGuard],
        children: [
          {
            path: '',
            pathMatch: 'full',
            //    data: {breadcrumb: corrLocalize('detailCap')},
            component: RiskRatingTierDetailComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          {
            path: 'riskratingtier',
            component: RiskRatingTierDetailComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          {
            path: 'ucr',
            pathMatch: 'full',
            component: UcrListComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          {
            path: 'log',
            //  data: {breadcrumb: corrLocalize('logCap')},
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
export class RiskRatingTierRoutingModule {}
function corrLocalize(key): any {
  return formatMessage(key, '');
}
