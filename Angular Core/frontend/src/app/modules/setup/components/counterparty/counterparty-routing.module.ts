import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { AuthGuard } from 'app/guards/auth.guard';
import { CanDeactivateGuard } from 'app/guards/can-deactivate.guard';
import { SetupLogComponent } from '../log/setup-log/setup-log.component';
import { CounterpartyComponent } from './counterparty/counterparty.component';
import { CounterpartyDetailComponent } from './counterparty-detail/counterparty-detail.component';
import { CounterpartyDetailContainerComponent } from './counterparty-detail-container/counterparty-detail-container.component';
import { CounterpartyGridComponent } from './counterparty-grid/counterparty-grid.component';
import { formatMessage } from 'devextreme/localization';

const Routes: Routes = [
  {
    path: 'counterparty',
    // data: { breadcrumb: corrLocalize('counterpartyCap') },
    component: CounterpartyComponent,
    canActivate: [AuthGuard],
    children: [
      {
        path: '',
        pathMatch: 'full',
        component: CounterpartyGridComponent
      },
      {
        path: ':id',
        component: CounterpartyDetailContainerComponent,
        canActivateChild: [AuthGuard],
        children: [
          {
            path: '',
            pathMatch: 'full',
            // data: { breadcrumb: corrLocalize('detailCap') },
            component: CounterpartyDetailComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          {
            path: 'counterparty',
            pathMatch: 'full',
            // data: { breadcrumb: corrLocalize('detailCap') },
            component: CounterpartyDetailComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          {
            path: 'log',
            // data: { breadcrumb: corrLocalize('logCap') },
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
export class CounterPartyRoutingModule {}

function corrLocalize(key): any {
  return formatMessage(key, '');
}
