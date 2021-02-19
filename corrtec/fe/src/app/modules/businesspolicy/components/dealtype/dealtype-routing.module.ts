import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { AuthGuard } from 'app/guards/auth.guard';
import { CanDeactivateGuard } from '../../../../guards/can-deactivate.guard';
import { SetupLogComponent } from '../../../setup/components/log/setup-log/setup-log.component';
import { formatMessage } from 'devextreme/localization';
import { DealtypeComponent } from './dealtype/dealtype.component';
import { DealtypeGridComponent } from './dealtype-grid/dealtype-grid.component';
import { DealtypeDetailContainerComponent } from './dealtype-detail-container/dealtype-detail-container.component';
import { DealtypeDetailComponent } from './dealtype-detail/dealtype-detail.component';

const Routes: Routes = [
  {
    path: 'dealtype',
   // data: { breadcrumb: 'Dealtype' },
    component: DealtypeComponent,
    canActivate: [AuthGuard],
    children: [
      {
        path: '',
        pathMatch: 'full',
        component: DealtypeGridComponent
      },
      {
        path: ':id',
        component: DealtypeDetailContainerComponent,
        canActivateChild: [AuthGuard],
        children: [
          {
            path: '',
            pathMatch: 'full',
        //    data: { breadcrumb: corrLocalize('detail') },
            component: DealtypeDetailComponent,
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
export class DealtypeRoutingModule {}

function corrLocalize(key): any {
  return formatMessage(key, '');
}
