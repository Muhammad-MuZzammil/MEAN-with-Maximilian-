import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { AuthGuard } from 'app/guards/auth.guard';
import { CanDeactivateGuard } from '../../../../guards/can-deactivate.guard';
import { SetupLogComponent } from '../log/setup-log/setup-log.component';
import { InterbankRateComponent } from './interbank-rate/interbank-rate.component';
import { InterbankRateGridComponent } from './interbank-rate-grid/interbank-rate-grid.component';
import { InterbankRateDetailContainerComponent } from './interbank-rate-detail-container/interbank-rate-detail-container.component';
import { InterbankRateDetailComponent } from './interbank-rate-detail/interbank-rate-detail.component';
import { formatMessage } from 'devextreme/localization';
import { CurrencyListComponent } from '../currency/currency-list/currency-list.component';

const Routes: Routes = [
  {
    path: 'interbankrate',
    //data: {breadcrumb: corrLocalize('interbankrateCap')},
    component: InterbankRateComponent,
    canActivate: [AuthGuard],
    children: [
      {
        path: '',
        pathMatch: 'full',
        component: InterbankRateGridComponent
      },
      {
        path: ':id',
        component: InterbankRateDetailContainerComponent,
        canActivateChild: [AuthGuard],
        children: [
          {
            path: '',
            pathMatch: 'full',
            //   data: {breadcrumb: corrLocalize('detailCap')},
            component: InterbankRateDetailComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          {
            path: 'interbankrate',
            pathMatch: 'full',
            //   data: {breadcrumb: corrLocalize('detailCap')},
            component: InterbankRateDetailComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          {
            path: 'currency',
            //  data: {breadcrumb: corrLocalize('currencyCap')},
            // loadChildren: '../currency/currency-list/currency-list.component#CurrencyListComponent' ,
            //data: { preload: false }
            component: CurrencyListComponent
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
export class InterbankRateRoutingModule {}

function corrLocalize(key): any {
  return formatMessage(key, '');
}
