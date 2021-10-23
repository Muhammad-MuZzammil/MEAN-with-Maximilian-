import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { AuthGuard } from 'app/guards/auth.guard';
import { CanDeactivateGuard } from '../../../../guards/can-deactivate.guard';
import { SetupLogComponent } from '../log/setup-log/setup-log.component';
import { LgdComponent } from './lgd/lgd.component';
import { LgdGridComponent } from './lgd-grid/lgd-grid.component';
import { LgdDetailContainerComponent } from './lgd-detail-container/lgd-detail-container.component';
import { LgdDetailComponent } from './lgd-detail/lgd-detail.component';
import { formatMessage } from 'devextreme/localization';

const Routes: Routes = [
  {
    path: 'lgd',
    //data: {breadcrumb: corrLocalize('lgdCap')},
    component: LgdComponent,
    canActivate: [AuthGuard],
    children: [
      {
        path: '',
        pathMatch: 'full',
        component: LgdGridComponent
      },
      {
        path: ':id',
        component: LgdDetailContainerComponent,
        canActivateChild: [AuthGuard],
        children: [
          {
            path: '',
            pathMatch: 'full',
            //   data: {breadcrumb: corrLocalize('detailCap')},
            component: LgdDetailComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          {
            path: 'lgd',
            pathMatch: 'full',
            //   data: {breadcrumb: corrLocalize('detailCap')},
            component: LgdDetailComponent,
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
export class LgdRoutingModule {}

function corrLocalize(key): any {
  return formatMessage(key, '');
}
