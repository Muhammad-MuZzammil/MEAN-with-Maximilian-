import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { AuthGuard } from 'app/guards/auth.guard';
import { CanDeactivateGuard } from '../../../../guards/can-deactivate.guard';
import { SetupLogComponent } from '../log/setup-log/setup-log.component';
import { UCRComponent } from './ucr/ucr.component';
import { UCRGridComponent } from './ucr-grid/ucr-grid.component';
import { UCRDetailContainerComponent } from './ucr-detail-container/ucr-detail-container.component';
import { UCRDetailComponent } from './ucr-detail/ucr-detail.component';
import { formatMessage } from 'devextreme/localization';
import { RatingActions } from 'app/appstore/setup/Rating/rating.actions';
import { UcrListComponent } from './ucr-list/ucr-list.component';

const Routes: Routes = [
  {
    path: 'ucr',
    //data: {breadcrumb: corrLocalize('ucrCap')},
    component: UCRComponent,
    canActivate: [AuthGuard],
    children: [
      {
        path: '',
        pathMatch: 'full',
        component: UCRGridComponent
      },
      {
        path: ':id',
        component: UCRDetailContainerComponent,
        canActivateChild: [AuthGuard],
        children: [
          {
            path: '',
            pathMatch: 'full',
            //     data: {breadcrumb: corrLocalize('detailCap')},
            component: UCRDetailComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          // {
          //   path: 'ucr',
          //   pathMatch: 'full',
          //   //     data: {breadcrumb: corrLocalize('detailCap')},
          //   component: UcrListComponent,
          //   canDeactivate: [CanDeactivateGuard]
          // },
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
export class UCRRoutingModule {}

function corrLocalize(key): any {
  return formatMessage(key, '');
}
