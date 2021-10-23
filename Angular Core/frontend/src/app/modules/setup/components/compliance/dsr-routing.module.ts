import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Routes, RouterModule } from '@angular/router';
import { DsrComponent } from './dsr/dsr.component';
import { AuthGuard } from 'app/guards/auth.guard';
import { DsrGridComponent } from './dsr-grid/dsr-grid.component';
import { DsrDetailContainerComponent } from './dsr-detail-container/dsr-detail-container.component';
import { DsrDetailComponent } from './dsr-detail/dsr-detail.component';
import { CanDeactivateGuard } from 'app/guards/can-deactivate.guard';
import { SetupLogComponent } from '../log/setup-log/setup-log.component';
import { CountryListComponent } from '../country/country-list/country-list.component';
import { formatMessage } from 'devextreme/localization';

const Routes: Routes = [
  {
    path: 'dsr',
    // data: {breadcrumb: corrLocalize('dsrCap')},
    component: DsrComponent,
    canActivate: [AuthGuard],
    children: [
      {
        path: '',
        pathMatch: 'full',
        component: DsrGridComponent
      },
      {
        path: ':id',
        component: DsrDetailContainerComponent,
        canActivateChild: [AuthGuard],
        children: [
          {
            path: '',
            pathMatch: 'full',
            //  data: {breadcrumb: corrLocalize('detailCap')},
            component: DsrDetailComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          {
            path: 'dsr',
            pathMatch: 'full',
            //  data: {breadcrumb: corrLocalize('detailCap')},
            component: DsrDetailComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          {
            path: 'country',
            pathMatch: 'full',
            //  data: {breadcrumb: corrLocalize('countryCap')},
            component: CountryListComponent,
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

/**
 * DSR = Deal Shielding Restrictions
 */
export class DsrRoutingModule {}

function corrLocalize(key): any {
  return formatMessage(key, '');
}
