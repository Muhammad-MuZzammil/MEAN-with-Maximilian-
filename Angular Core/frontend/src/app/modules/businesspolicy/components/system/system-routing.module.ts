import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { AuthGuard } from 'app/guards/auth.guard';
import { CanDeactivateGuard } from '../../../../guards/can-deactivate.guard';
import { SetupLogComponent } from '../../../setup/components/log/setup-log/setup-log.component';
import { formatMessage } from 'devextreme/localization';
import { SystemComponent } from './system/system.component';
import { SystemGridComponent } from './system-grid/system-grid.component';
import { SystemDetailContainerComponent } from './system-detail-container/system-detail-container.component';
import { SystemDetailComponent } from './system-detail/system-detail.component';

const Routes: Routes = [
  {
    path: 'system',
   // data: { breadcrumb: 'System' },
    component: SystemComponent,
    canActivate: [AuthGuard],
    children: [
      {
        path: '',
        pathMatch: 'full',
        component: SystemGridComponent
      },
      {
        path: ':id',
        component: SystemDetailContainerComponent,
        canActivateChild: [AuthGuard],
        children: [
          {
            path: '',
            pathMatch: 'full',
          //  data: { breadcrumb: corrLocalize('detail') },
            component: SystemDetailComponent,
            canDeactivate: [CanDeactivateGuard]
          }
          // ,
          // {
          //   path: 'log',
          //   data: { breadcrumb: corrLocalize('log') },
          //   component: SetupLogComponent
          // }
        ]
      }
    ]
  }
];

@NgModule({
  imports: [RouterModule.forChild(Routes)],
  exports: [RouterModule]
})
export class SystemRoutingModule {}

function corrLocalize(key): any {
  return formatMessage(key, '');
}
