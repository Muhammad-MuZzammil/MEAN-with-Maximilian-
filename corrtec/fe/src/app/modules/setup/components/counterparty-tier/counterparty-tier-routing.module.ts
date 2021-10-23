import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { AuthGuard } from 'app/guards/auth.guard';
import { CanDeactivateGuard } from '../../../../guards/can-deactivate.guard';
import { SetupLogComponent } from '../log/setup-log/setup-log.component';
import { CounterpartyTierComponent } from './counterparty-tier/counterparty-tier.component';
import { CounterpartyTierDetailContainerComponent } from './counterparty-tier-detail-container/counterparty-tier-detail-container.component';
import { CounterpartyTierDetailComponent } from './counterparty-tier-detail/counterparty-tier-detail.component';
import { CounterpartyTierGridComponent } from './counterparty-tier-grid/counterparty-tier-grid.component';
import { formatMessage } from 'devextreme/localization';
import { CounterPartyListComponent } from '../counterparty/counter-party-list/counter-party-list.component';

const Routes: Routes = [
  {
    path: 'counterpartytier',
    // data: {breadcrumb: corrLocalize('counterpartytierCap')},
    component: CounterpartyTierComponent,
    canActivate: [AuthGuard],
    children: [
      {
        path: '',
        pathMatch: 'full',
        component: CounterpartyTierGridComponent
      },
      {
        path: ':id',
        component: CounterpartyTierDetailContainerComponent,
        canActivateChild: [AuthGuard],
        children: [
          {
            path: '',
            pathMatch: 'full',
            //     data: {breadcrumb: corrLocalize('detailCap')},
            component: CounterpartyTierDetailComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          {
            path: 'counterpartytier',
            pathMatch: 'full',
            //     data: {breadcrumb: corrLocalize('detailCap')},
            component: CounterpartyTierDetailComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          {
            path: 'cblist',
            component: CounterPartyListComponent
          },
          {
            path: 'log',
            //    data: {breadcrumb: corrLocalize('logCap')},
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
export class CounterPartyTierRoutingModule {}

function corrLocalize(key): any {
  return formatMessage(key, '');
}
