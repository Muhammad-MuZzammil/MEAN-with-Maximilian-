import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { AuthGuard } from 'app/guards/auth.guard';
import { CanDeactivateGuard } from '../../../../guards/can-deactivate.guard';
import { SetupLogComponent } from '../log/setup-log/setup-log.component';
import { StandardRestrictionComponent } from './standard-restriction/standard-restriction.component';
import { StandardRestrictionGridComponent } from './standard-restriction-grid/standard-restriction-grid.component';
import { StandardRestrictionDetailContainerComponent } from './standard-restriction-detail-container/standard-restriction-detail-container.component';
import { StandardRestrictionDetailComponent } from './standard-restriction-detail/standard-restriction-detail.component';
import { formatMessage } from 'devextreme/localization';

const Routes: Routes = [
  {
    path: 'standardrestriction',
    //  data: {breadcrumb: corrLocalize('standardrestrictionCap')},
    component: StandardRestrictionComponent,
    canActivate: [AuthGuard],
    children: [
      {
        path: '',
        pathMatch: 'full',
        component: StandardRestrictionGridComponent
      },
      {
        path: ':id',
        component: StandardRestrictionDetailContainerComponent,
        canActivateChild: [AuthGuard],
        children: [
          {
            path: '',
            pathMatch: 'full',
            //     data: {breadcrumb: corrLocalize('detailCap')},
            component: StandardRestrictionDetailComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          {
            path: 'standardrestriction',
            pathMatch: 'full',
            //     data: {breadcrumb: corrLocalize('detailCap')},
            component: StandardRestrictionDetailComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          {
            path: 'log',
            //       data: {breadcrumb: corrLocalize('logCap')},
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
export class StandardRestrictionRoutingModule {}

function corrLocalize(key): any {
  return formatMessage(key, '');
}
