import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { AuthGuard } from 'app/guards/auth.guard';
import { CanDeactivateGuard } from '../../../../guards/can-deactivate.guard';

import { SetupLogComponent } from '../log/setup-log/setup-log.component';
import { formatMessage } from 'devextreme/localization';
import { FailedEmailInboxComponent } from './failed-email-inbox/failed-email-inbox.component';
import { FailedEmailInboxGridComponent } from './failed-email-inbox-grid/failed-email-inbox-grid.component';

const Routes: Routes = [
  {
    path: 'failedEmailMsg',
    // data: {breadcrumb: corrLocalize('currencyCap')},
    component: FailedEmailInboxComponent,
    canActivate: [AuthGuard],
    children: [
      {
        path: '',
        pathMatch: 'full',
        component: FailedEmailInboxGridComponent
      }
    ]
  }
];

@NgModule({
  imports: [RouterModule.forChild(Routes)],
  exports: [RouterModule]
})
export class FailedEmailInboxRoutingModule {}

function corrLocalize(key): any {
  return formatMessage(key, '');
}
