import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';

import { formatMessage } from 'devextreme/localization';

import { ConditionsComponent } from 'app/modules/businesspolicy/components/conditions/conditions/conditions.component';

import { SetupLogComponent } from '../log/setup-log/setup-log.component';
import { AuthGuard } from '../../../../guards/auth.guard';
import { CanDeactivateGuard } from '../../../../guards/can-deactivate.guard';

import { AutoapprovalDetailContainerComponent } from './autoapproval-detail-container/autoapproval-detail-container.component';
import { AutoapprovalDetailComponent } from './autoapproval-detail/autoapproval-detail.component';
import { AutoapprovalGridComponent } from './autoapproval-grid/autoapproval-grid.component';
import { AutoapprovalComponent } from './autoapproval/autoapproval.component';
import { RoutineListComponent } from './routine/routine-list/routine-list.component';

const Routes: Routes = [
  {
    path: 'autoapprovalrule',
    // data: {breadcrumb: corrLocalize("applicantCap")},
    component: AutoapprovalComponent,
    canActivate: [AuthGuard],
    children: [
      {
        path: '',
        pathMatch: 'full',
        component: AutoapprovalGridComponent
      },
      {
        path: ':id',
        component: AutoapprovalDetailContainerComponent,
        canActivateChild: [AuthGuard],
        children: [
          {
            path: '',
            pathMatch: 'full',
            //    data: {breadcrumb: corrLocalize("detailCap")},
            component: AutoapprovalDetailComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          {
            path: 'autoapprovalrule',
            pathMatch: 'full',
            //    data: {breadcrumb: corrLocalize("detailCap")},
            component: AutoapprovalDetailComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          {
            path: 'routine',
            pathMatch: 'full',
            component: RoutineListComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          {
            path: 'autoapprovalcondition',
            component: ConditionsComponent,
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
  imports: [RouterModule.forChild(Routes)],
  exports: [RouterModule]
})
export class AutoapprovalRoutingModule {}

function corrLocalize(key): any {
  return formatMessage(key, '');
}
