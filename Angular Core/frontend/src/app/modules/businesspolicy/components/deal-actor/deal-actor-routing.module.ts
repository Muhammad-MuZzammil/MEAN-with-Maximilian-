import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { AuthGuard } from 'app/guards/auth.guard';
import { CanDeactivateGuard } from '../../../../guards/can-deactivate.guard';
import { SetupLogComponent } from '../../../setup/components/log/setup-log/setup-log.component';
import { formatMessage } from 'devextreme/localization';
import { DealActorComponent } from './deal-actor/deal-actor.component';
import { DealActorDetailContainerComponent } from './deal-actor-detail-container/deal-actor-detail-container.component';
import { DealActorDetailComponent } from './deal-actor-detail/deal-actor-detail.component';
import { DealActorGridComponent } from './deal-actor-grid/deal-actor-grid.component';

const Routes: Routes = [
  {
    path: 'dealactor',
   // data: { breadcrumb: 'dealactor' },
    component: DealActorComponent,
    canActivate: [AuthGuard],
    children: [
      {
        path: '',
        pathMatch: 'full',
        component: DealActorGridComponent
      },
      {
        path: ':id',
        component: DealActorDetailContainerComponent,
        canActivateChild: [AuthGuard],
        children: [
          {
            path: '',
            pathMatch: 'full',
           // data: { breadcrumb: corrLocalize('detail') },
            component: DealActorDetailComponent,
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
export class DealActorRoutingModule {}

function corrLocalize(key): any {
  return formatMessage(key, '');
}
