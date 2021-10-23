import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { AuthGuard } from 'app/guards/auth.guard';
import { CanDeactivateGuard } from '../../../../guards/can-deactivate.guard';
import { CurrencyListComponent } from '../currency/currency-list/currency-list.component';
import { SetupLogComponent } from '../log/setup-log/setup-log.component';
import { RegionListComponent } from '../region/region-list/region-list.component';
import { ClientTypeComponent } from './client-type/client-type.component';
import { ClientTypeGridComponent } from './clienttype-grid/client-type-grid.component';
import { ClientTypeDetailContainerComponent } from './client-type-detail-container/client-type-detail-container.component';
import { ClientTypeDetailComponent } from './client-type-detail/client-type-detail.component';
import { formatMessage } from 'devextreme/localization';

const Routes: Routes = [
  {
    path: 'clienttype',
    //data: {breadcrumb: corrLocalize('clienttypeCap')},
    component: ClientTypeComponent,
    canActivate: [AuthGuard],
    children: [
      {
        path: '',
        pathMatch: 'full',
        component: ClientTypeGridComponent
      },
      {
        path: ':id',
        component: ClientTypeDetailContainerComponent,
        canActivateChild: [AuthGuard],
        children: [
          {
            path: '',
            pathMatch: 'full',
            //      data: {breadcrumb: corrLocalize('detailCap')},
            component: ClientTypeDetailComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          {
            path: 'clienttype',
            pathMatch: 'full',
            //      data: {breadcrumb: corrLocalize('detailCap')},
            component: ClientTypeDetailComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          {
            path: 'log',
            //     data: {breadcrumb: corrLocalize('logCap')},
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
export class ClientTypeRoutingModule {}

function corrLocalize(key): any {
  return formatMessage(key, '');
}
