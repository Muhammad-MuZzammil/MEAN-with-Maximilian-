import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { AuthGuard } from 'app/guards/auth.guard';
import { CanDeactivateGuard } from '../../../../guards/can-deactivate.guard';
// import { SetupLogComponent } from '../log/setup-log/setup-log.component';
import { UserComponent } from './user/user.component';
import { UserGridComponent } from './user-grid/user-grid.component';
import { UserDetailContainerComponent } from './user-detail-container/user-detail-container.component';
import { UserDetailComponent } from './user-detail/user-detail.component';
import { SetupLogComponent } from 'app/modules/setup/components/log/setup-log/setup-log.component';
import { UserGroupListComponent } from '../user-group/user-group-list/user-group-list.component';
import { UserGroupModule } from '../user-group/user-group.module';
import { formatMessage } from 'devextreme/localization';
import { CoreComponent } from '../../../common/components/CoreScripts/core.component';

const Routes: Routes = [
  {
    path: 'user',
    //data: {breadcrumb: corrLocalize("userCap")},
    component: UserComponent,
    canActivate: [AuthGuard],
    children: [
      {
        path: '',
        pathMatch: 'full',
        component: UserGridComponent
      },
      {
        path: ':id',
        component: UserDetailContainerComponent,
        canActivateChild: [AuthGuard],
        children: [
          {
            path: '',
            pathMatch: 'full',
            //  data: {breadcrumb: corrLocalize("detailCap")},
            component: UserDetailComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          {
            path: 'user',
            pathMatch: 'full',
            //  data: {breadcrumb: corrLocalize("detailCap")},
            component: UserDetailComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          {
            path: 'usergroup',
            //  data: {breadcrumb: corrLocalize("usergroupCap")},
            component: UserGroupListComponent
          },
          {
            path: 'log',
            // data: {breadcrumb: corrLocalize("logCap")},
            component: SetupLogComponent
          }
        ]
      }
    ]
  }
];

@NgModule({
  imports: [UserGroupModule, RouterModule.forChild(Routes)],
  exports: [RouterModule]
})
export class UserRoutingModule {}

function corrLocalize(key): any {
  return formatMessage(key, '');
}
