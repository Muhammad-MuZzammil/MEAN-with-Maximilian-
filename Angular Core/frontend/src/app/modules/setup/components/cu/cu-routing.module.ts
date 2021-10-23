import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { AuthGuard } from 'app/guards/auth.guard';
import { CanDeactivateGuard } from '../../../../guards/can-deactivate.guard';
import { SetupLogComponent } from '../log/setup-log/setup-log.component';
import { CuComponent } from './cu/cu.component';
import { CuGridComponent } from './cu-grid/cu-grid.component';
import { CuDetailContainerComponent } from './cu-detail-container/cu-detail-container.component';
import { CuDetailComponent } from './cu-detail/cu-detail.component';
import { formatMessage } from 'devextreme/localization';

const Routes: Routes = [
  {
    path: 'cu',
    //  data: { breadcrumb: corrLocalize('cuCap') },
    component: CuComponent,
    canActivate: [AuthGuard],
    children: [
      {
        path: '',
        pathMatch: 'full',
        component: CuGridComponent
      },
      {
        path: ':id',
        component: CuDetailContainerComponent,
        canActivateChild: [AuthGuard],
        children: [
          {
            path: '',
            pathMatch: 'full',
            //   data: { breadcrumb: corrLocalize('detailCap') },
            component: CuDetailComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          {
            path: 'cu',
            pathMatch: 'full',
            // data: { breadcrumb: corrLocalize('detailCap') },
            component: CuDetailComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          {
            path: 'log',
            //  data: { breadcrumb: corrLocalize('logCap') },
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
export class CuRoutingModule {}

function corrLocalize(key): any {
  return formatMessage(key, '');
}
