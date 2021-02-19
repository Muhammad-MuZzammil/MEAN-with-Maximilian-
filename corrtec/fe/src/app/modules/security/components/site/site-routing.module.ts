import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { AuthGuard } from 'app/guards/auth.guard';
import { SiteComponent } from './site/site.component';
import { SiteGridComponent } from './site-grid/site-grid.component';
import { SiteDetailContainerComponent } from './site-detail-container/site-detail-container.component';
import { CanDeactivateGuard } from 'app/guards/can-deactivate.guard';
import { SiteDetailComponent } from './site-detail/site-detail.component';
import { SetupLogComponent } from '../../../setup/components/log/setup-log/setup-log.component';
import { formatMessage } from 'devextreme/localization';

const Routes: Routes = [
  {
    path: 'site',
    // data: {breadcrumb: corrLocalize("siteCap")},
    component: SiteComponent,
    canActivate: [AuthGuard],
    children: [
      {
        path: '',
        pathMatch: 'full',
        component: SiteGridComponent
      },
      {
        path: ':id',
        component: SiteDetailContainerComponent,
        canActivateChild: [AuthGuard],
        children: [
          {
            path: '',
            pathMatch: 'full',
            // data: {breadcrumb: corrLocalize("detailCap")},
            component: SiteDetailComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          {
            path: 'site',
            pathMatch: 'full',
            // data: {breadcrumb: corrLocalize("detailCap")},
            component: SiteDetailComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          {
            path: 'log',
            //data: {breadcrumb: corrLocalize("logCap")},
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
export class SiteRoutingModule {}

function corrLocalize(key): any {
  return formatMessage(key, '');
}
    