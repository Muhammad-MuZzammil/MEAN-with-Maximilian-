import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { AuthGuard } from 'app/guards/auth.guard';
import { CanDeactivateGuard } from '../../../../guards/can-deactivate.guard';
import { SetupLogComponent } from '../log/setup-log/setup-log.component';
import { LegalentityComponent } from './legalentity/legalentity.component';
import { LegalentityGridComponent } from './legalentity-grid/legalentity-grid.component';
import { LegalentityDetailContainerComponent } from './legalentity-detail-container/legalentity-detail-container.component';
import { LegalentityDetailComponent } from './legalentity-detail/legalentity-detail.component';
import { LegalentityListComponent } from './legalentity-list/legalentity-list.component';
import { formatMessage } from 'devextreme/localization';

const Routes: Routes = [
  {
    path: 'legalentity',
    // data: {breadcrumb: corrLocalize('legalentityCap')},
    component: LegalentityComponent,
    canActivate: [AuthGuard],
    children: [
      {
        path: '',
        pathMatch: 'full',
        component: LegalentityGridComponent
      },
      {
        path: ':id',
        component: LegalentityDetailContainerComponent,
        canActivateChild: [AuthGuard],
        children: [
          {
            path: '',
            pathMatch: 'full',
            //    data: {breadcrumb: corrLocalize('detailCap')},
            component: LegalentityDetailComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          {
            path: 'legalentity',
            pathMatch: 'full',
            //    data: {breadcrumb: corrLocalize('detailCap')},
            component: LegalentityDetailComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          {
            path: 'log',
            //     data: {breadcrumb: corrLocalize('logCap')},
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
export class LegalentityRoutingModule {}
function corrLocalize(key): any {
  return formatMessage(key, '');
}
