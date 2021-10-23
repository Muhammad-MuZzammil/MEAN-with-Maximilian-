import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { AuthGuard } from 'app/guards/auth.guard';
import { CanDeactivateGuard } from '../../../../guards/can-deactivate.guard';
import { SetupLogComponent } from '../../../setup/components/log/setup-log/setup-log.component';
import { formatMessage } from 'devextreme/localization';
import { LimitHierarchyComponent } from './limit-hierarchy/limit-hierarchy.component';
import { LimitHierarchyGridComponent } from './limit-hierarchy-grid/limit-hierarchy-grid.component';
import { LimitHierarchyDetailContainerComponent } from './limit-hierarchy-detail-container/limit-hierarchy-detail-container.component';
import { LimitHierarchyDetailComponent } from './limit-hierarchy-detail/limit-hierarchy-detail.component';

const Routes: Routes = [
  {
    path: 'limithierarchy',
    //data: { breadcrumb: 'limithierarchy' },
    component: LimitHierarchyComponent,
    canActivate: [AuthGuard],
    children: [
      {
        path: '',
        pathMatch: 'full',
        component: LimitHierarchyGridComponent
      },
      {
        path: ':id',
        component: LimitHierarchyDetailContainerComponent,
        canActivateChild: [AuthGuard],
        children: [
          {
            path: '',
            pathMatch: 'full',
           // data: { breadcrumb: corrLocalize('detail') },
            component: LimitHierarchyDetailComponent,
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
export class LimitHierarchyRoutingModule {}

function corrLocalize(key): any {
  return formatMessage(key, '');
}
