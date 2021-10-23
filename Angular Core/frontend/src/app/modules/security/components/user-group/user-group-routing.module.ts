import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { AuthGuard } from 'app/guards/auth.guard';
import { CanDeactivateGuard } from '../../../../guards/can-deactivate.guard';
import { UserGroupComponent } from './user-group/user-group.component';
import { UserGroupGridComponent } from './user-group-grid/user-group-grid.component';
import { UserGroupDetailContainerComponent } from './user-group-detail-container/user-group-detail-container.component';
import { UserGroupDetailComponent } from './user-group-detail/user-group-detail.component';
import { SetupLogComponent } from 'app/modules/setup/components/log/setup-log/setup-log.component';
import { GroupPrivilegeListComponent } from '../group-privilege/group-privilege-list/group-privilege-list.component';
import { formatMessage } from 'devextreme/localization';

const Routes: Routes = [
  {
    path: 'usergroup',
    // data: {breadcrumb: corrLocalize('usergroupCap')},
    component: UserGroupComponent,
    canActivate: [AuthGuard],
    children: [
      {
        path: '',
        pathMatch: 'full',
        component: UserGroupGridComponent
      },
      {
        path: ':id',
        component: UserGroupDetailContainerComponent,
        canActivateChild: [AuthGuard],
        children: [
          {
            path: 'usergroup',
            pathMatch: 'full',
            //    data: {breadcrumb: corrLocalize('detailCap')},
            component: UserGroupDetailComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          {
            path: '',
            pathMatch: 'full',
            //    data: {breadcrumb: corrLocalize('detailCap')},
            component: UserGroupDetailComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          {
            path: 'moduleassignment',
            // data: {breadcrumb: corrLocalize('moduleassignmentCap')},
            component: GroupPrivilegeListComponent,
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
export class UserGroupRoutingModule {}

function corrLocalize(key): any {
  return formatMessage(key, '');
}
