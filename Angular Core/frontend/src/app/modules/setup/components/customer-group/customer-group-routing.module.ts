import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { AuthGuard } from 'app/guards/auth.guard';
import { CanDeactivateGuard } from '../../../../guards/can-deactivate.guard';
import { SetupLogComponent } from '../log/setup-log/setup-log.component';
import { CustomerGroupComponent } from './customer-group/customer-group.component';
import { CustomerGroupGridComponent } from './customer-group-grid/customer-group-grid.component';
import { CustomerGroupDetailContainerComponent } from './customer-group-detail-container/customer-group-detail-container.component';
import { CustomerGroupDetailComponent } from './customer-group-detail/customer-group-detail.component';
import { formatMessage } from 'devextreme/localization';

const Routes: Routes = [
  {
    path: 'customergroup',
    //data: {breadcrumb: corrLocalize('customergroupCap')},
    component: CustomerGroupComponent,
    canActivate: [AuthGuard],
    children: [
      {
        path: '',
        pathMatch: 'full',
        component: CustomerGroupGridComponent
      },
      {
        path: ':id',
        component: CustomerGroupDetailContainerComponent,
        canActivateChild: [AuthGuard],
        children: [
          {
            path: '',
            pathMatch: 'full',
            //   data: {breadcrumb: corrLocalize('detailCap')},
            component: CustomerGroupDetailComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          {
            path: 'customergroup',
            pathMatch: 'full',
            //   data: {breadcrumb: corrLocalize('detailCap')},
            component: CustomerGroupDetailComponent,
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
export class CustomerGroupRoutingModule {}

function corrLocalize(key): any {
  return formatMessage(key, '');
}
