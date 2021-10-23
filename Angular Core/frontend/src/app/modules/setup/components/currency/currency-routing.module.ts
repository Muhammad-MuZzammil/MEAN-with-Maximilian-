import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { AuthGuard } from 'app/guards/auth.guard';
import { CanDeactivateGuard } from '../../../../guards/can-deactivate.guard';
import { CurrencyComponent } from './currency/currency.component';
import { CurrencyListComponent } from './currency-list/currency-list.component';
import { CurrencyGridComponent } from './currency-grid/currency-grid.component';
import { CurrencyDetailContainerComponent } from './currency-detail-container/currency-detail-container.component';
import { CurrencyDetailComponent } from './currency-detail/currency-detail.component';
import { SetupLogComponent } from '../log/setup-log/setup-log.component';
import { formatMessage } from 'devextreme/localization';

const Routes: Routes = [
  {
    path: 'currency',
    // data: {breadcrumb: corrLocalize('currencyCap')},
    component: CurrencyComponent,
    canActivate: [AuthGuard],
    children: [
      {
        path: '',
        pathMatch: 'full',
        component: CurrencyGridComponent
      },
      {
        path: ':id',
        component: CurrencyDetailContainerComponent,
        canActivateChild: [AuthGuard],
        children: [
          {
            path: '',
            pathMatch: 'full',
            //  data: {breadcrumb: corrLocalize('detailCap')},
            component: CurrencyDetailComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          {
            path: 'site',
            pathMatch: 'full',
            //  data: {breadcrumb: corrLocalize('detailCap')},
            component: CurrencyDetailComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          {
            path: 'currency',
            pathMatch: 'full',
            //  data: {breadcrumb: corrLocalize('detailCap')},
            component: CurrencyDetailComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          {
            path: 'log',
            //   data: {breadcrumb: corrLocalize('logCap')},
            component: SetupLogComponent
          },
          {
            path: 'currency',
            //  data: {breadcrumb: corrLocalize('currencyCap')},
            component: CurrencyListComponent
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
export class CurrencyRoutingModule {}

function corrLocalize(key): any {
  return formatMessage(key, '');
}
