import { SetupLogComponent } from 'app/modules/setup/components/log/setup-log/setup-log.component';
import { CanDeactivateGuard } from 'app/guards/can-deactivate.guard';
import { SmallAmountFacilityLimitDetailComponent } from './small-amount-facility-limit-detail/small-amount-facility-limit-detail.component';
import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { formatMessage } from 'devextreme/localization';
import { AuthGuard } from 'app/guards/auth.guard';
import { SmallAmountFacilityLimitDetailContainerComponent } from './small-amount-facility-limit-detail-container/small-amount-facility-limit-detail-container.component';
import { SmallAmountFacilityLimitGridComponent } from './small-amount-facility-limit-grid/small-amount-facility-limit-grid.component';
import { SmallAmountFacilityLimitComponent } from './small-amount-facility-limit/small-amount-facility-limit.component';

const Routes: Routes = [
  {
    path: 'smallamountfacility',
    // data: {breadcrumb: corrLocalize('SmallAmountFacilityLimitCap')},
    component: SmallAmountFacilityLimitComponent,
    canActivate: [AuthGuard],
    children: [
      {
        path: '',
        pathMatch: 'full',
        component: SmallAmountFacilityLimitGridComponent
      },
      {
        path: ':id',
        component: SmallAmountFacilityLimitDetailContainerComponent,
        canActivateChild: [AuthGuard],
        children: [
          {
            path: '',
            pathMatch: 'full',
            //  data: {breadcrumb: corrLocalize('detailCap')},
            component: SmallAmountFacilityLimitDetailComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          {
            path: 'smallAmountFacilityLimit',
            pathMatch: 'full',
            //  data: {breadcrumb: corrLocalize('detailCap')},
            component: SmallAmountFacilityLimitDetailComponent,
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
  exports: [RouterModule]
})
export class SmallAmountFacilityLimitRoutingModule {}
function corrLocalize(key): any {
  return formatMessage(key, '');
}
