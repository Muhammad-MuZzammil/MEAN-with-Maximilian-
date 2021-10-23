import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { AuthGuard } from 'app/guards/auth.guard';
import { CanDeactivateGuard } from '../../../../guards/can-deactivate.guard';
import { SetupLogComponent } from '../log/setup-log/setup-log.component';
import { SectorComponent } from './sector/sector.component';
import { SectorGridComponent } from './sector-grid/sector-grid.component';
import { SectorDetailContainerComponent } from './sector-detail-container/sector-detail-container.component';
import { SectorDetailComponent } from './sector-detail/sector-detail.component';
import { formatMessage } from 'devextreme/localization';

const Routes: Routes = [
  {
    path: 'sector',
    //data: {breadcrumb: corrLocalize('sectorCap')},
    component: SectorComponent,
    canActivate: [AuthGuard],
    children: [
      {
        path: '',
        pathMatch: 'full',
        component: SectorGridComponent
      },
      {
        path: ':id',
        component: SectorDetailContainerComponent,
        canActivateChild: [AuthGuard],
        children: [
          {
            path: '',
            pathMatch: 'full',
            //  data: {breadcrumb: corrLocalize('detailCap')},
            component: SectorDetailComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          {
            path: 'sector',
            pathMatch: 'full',
            //  data: {breadcrumb: corrLocalize('detailCap')},
            component: SectorDetailComponent,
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
export class SectorRoutingModule {}

function corrLocalize(key): any {
  return formatMessage(key, '');
}
