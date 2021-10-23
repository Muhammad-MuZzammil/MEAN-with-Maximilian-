import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { AuthGuard } from 'app/guards/auth.guard';
import { CanDeactivateGuard } from '../../../../guards/can-deactivate.guard';
import { SetupLogComponent } from '../../../setup/components/log/setup-log/setup-log.component';
import { formatMessage } from 'devextreme/localization';
import { LimitEntityComponent } from './limit-entity/limit-entity.component';
import { LimitEntityGridComponent } from './limit-entity-grid/limit-entity-grid.component';
import { LimitEntityDetailContainerComponent } from './limit-entity-detail-container/limit-entity-detail-container.component';
import { LimitEntityDetailComponent } from './limit-entity-detail/limit-entity-detail.component';

const Routes: Routes = [
  {
    path: 'limitentity',
    //data: { breadcrumb: 'limitentity' },
    component: LimitEntityComponent,
    canActivate: [AuthGuard],
    children: [
      {
        path: '',
        pathMatch: 'full',
        component: LimitEntityGridComponent
      },
      {
        path: ':id',
        component: LimitEntityDetailContainerComponent,
        canActivateChild: [AuthGuard],
        children: [
          {
            path: '',
            pathMatch: 'full',
      //      data: { breadcrumb: corrLocalize('detail') },
            component: LimitEntityDetailComponent,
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
export class LimitEntityRoutingModule {}

function corrLocalize(key): any {
  return formatMessage(key, '');
}
