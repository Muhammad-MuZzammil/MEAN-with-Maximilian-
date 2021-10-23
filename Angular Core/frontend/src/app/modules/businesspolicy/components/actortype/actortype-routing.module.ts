import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { AuthGuard } from 'app/guards/auth.guard';
import { CanDeactivateGuard } from '../../../../guards/can-deactivate.guard';
import { SetupLogComponent } from '../../../setup/components/log/setup-log/setup-log.component';
import { formatMessage } from 'devextreme/localization';
import { ActortypeComponent } from './actortype/actortype.component';
import { ActortypeGridComponent } from './actortype-grid/actortype-grid.component';
import { ActortypeDetailContainerComponent } from './actortype-detail-container/actortype-detail-container.component';
import { ActortypeDetailComponent } from './actortype-detail/actortype-detail.component';

const Routes: Routes = [
  {
    path: 'actortype',
    //data: { breadcrumb: 'Actortype' },
    component: ActortypeComponent,
    canActivate: [AuthGuard],
    children: [
      {
        path: '',
        pathMatch: 'full',
        component: ActortypeGridComponent
      },
      {
        path: ':id',
        component: ActortypeDetailContainerComponent,
        canActivateChild: [AuthGuard],
        children: [
          {
            path: '',
            pathMatch: 'full',
         //   data: { breadcrumb: corrLocalize('detail') },
            component: ActortypeDetailComponent,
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
export class ActortypeRoutingModule {}

function corrLocalize(key): any {
  return formatMessage(key, '');
}
