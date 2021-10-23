import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { formatMessage } from 'devextreme/localization';
import { AuthGuard } from 'app/guards/auth.guard';
import { ScheduleComponent } from './schedule/schedule.component';
import { ScheduleGridComponent } from './schedule-grid/schedule-grid.component';
import { ScheduleDetailContainerComponent } from './schedule-detail-container/schedule-detail-container.component';
import { ScheduleDetailComponent } from './schedule-detail/schedule-detail.component';
import { CanDeactivateGuard } from 'app/guards/can-deactivate.guard';
import { SetupLogComponent } from '../log/setup-log/setup-log.component';

const routes: Routes = [
  {
    path: 'processschedule',
    component: ScheduleComponent,
    canActivate: [AuthGuard],
    children: [
      {
        path: '',
        pathMatch: 'full',
        component: ScheduleGridComponent
      },
      {
        path: ':id',
        component: ScheduleDetailContainerComponent,
        canActivateChild: [AuthGuard],
        children: [
          {
            path: '',
            pathMatch: 'full',
            //    data: {breadcrumb: corrLocalize("detailCap")},
            component: ScheduleDetailComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          {
            path: 'processschedule',
            pathMatch: 'full',
            //    data: {breadcrumb: corrLocalize("detailCap")},
            component: ScheduleDetailComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          {
            path: 'log',
            //  data: {breadcrumb: corrLocalize("logCap")},
            component: SetupLogComponent
          }
        ]
      }
    ]
  }
];

@NgModule({
  imports: [RouterModule.forChild(routes)],
  exports: [RouterModule]
})
export class ScheduleRoutingModule {}

function corrLocalize(key): any {
  return formatMessage(key, '');
}
