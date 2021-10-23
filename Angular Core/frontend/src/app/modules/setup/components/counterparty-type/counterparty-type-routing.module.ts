import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { AuthGuard } from 'app/guards/auth.guard';
import { CanDeactivateGuard } from '../../../../guards/can-deactivate.guard';
import { SetupLogComponent } from '../log/setup-log/setup-log.component';
import { CounterPartyTypeComponent } from './counterparty-type/counterparty-type.component';
import { CounterPartyTypeDetailContainerComponent } from './counterparty-type-detail-container/counterparty-type-detail-container.component';
import { CounterPartyTypeDetailComponent } from './counterparty-type-detail/counterparty-type-detail.component';
import { CounterPartyTypeGridComponent } from './counterparty-type-grid/counterparty-type-grid.component';
import { formatMessage } from 'devextreme/localization';

const Routes: Routes = [
  {
    path: 'counterpartytype',
    // data: {breadcrumb: corrLocalize('counterpartytypeCap')},
    component: CounterPartyTypeComponent,
    canActivate: [AuthGuard],
    children: [
      {
        path: '',
        pathMatch: 'full',
        component: CounterPartyTypeGridComponent
      },
      {
        path: ':id',
        component: CounterPartyTypeDetailContainerComponent,
        canActivateChild: [AuthGuard],
        children: [
          {
            path: '',
            pathMatch: 'full',
            //  data: {breadcrumb: corrLocalize('detailCap')},
            component: CounterPartyTypeDetailComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          {
            path: 'counterpartytype',
            pathMatch: 'full',
            //  data: {breadcrumb: corrLocalize('detailCap')},
            component: CounterPartyTypeDetailComponent,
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
export class CounterPartyTypeRoutingModule {}

function corrLocalize(key): any {
  return formatMessage(key, '');
}
