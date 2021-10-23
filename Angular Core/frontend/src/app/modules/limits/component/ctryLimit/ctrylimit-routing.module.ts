import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { CtrylimitComponent } from './ctrylimit/ctrylimit.component';
import { AuthGuard } from 'app/guards/auth.guard';
import { CtrylimitGridComponent } from './ctrylimit-grid/ctrylimit-grid.component';
import { CtrylimitDetailContainerComponent } from './ctrylimit-detail-container/ctrylimit-detail-container.component';
import { CtrylimitDetailComponent } from './ctrylimit-detail/ctrylimit-detail.component';
import { CanDeactivateGuard } from 'app/guards/can-deactivate.guard';
import { SetupLogComponent } from 'app/modules/setup/components/log/setup-log/setup-log.component';
import { Routes, RouterModule } from '@angular/router';
import { CtrylimitInfoComponent } from './ctrylimit-info/ctrylimit-info.component';
import { CtrylimitSharingComponent } from './ctrylimit-sharing/ctrylimit-sharing.component';
import { CtrylimitReservationDetailComponent } from './ctrylimit-reservation-detail/ctrylimit-reservation-detail.component';

const Routes: Routes = [
  {
    path: 'ctrylimit',
    component: CtrylimitComponent,
    canActivate: [AuthGuard],
    children: [
      {
        path: '',
        pathMatch: 'full',
        component: CtrylimitGridComponent
      },
      {
        path: ':id',
        component: CtrylimitDetailContainerComponent,
        canActivateChild: [AuthGuard],
        children: [
          {
            path: '',
            pathMatch: 'full',
            component: CtrylimitDetailComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          {
            path: 'ctrylimittypeinfo',
            component: CtrylimitInfoComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          {
            path: 'ctrylimitshare',
            component: CtrylimitSharingComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          {
            path: 'ctrylimitreservation',
            component: CtrylimitReservationDetailComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          {
            path: 'log',
            //  data: {breadcrumb: corrLocalize('logCap')},
            component: SetupLogComponent
          },
          {
            path: 'ctrylimit',
            pathMatch: 'full',
            component: CtrylimitDetailComponent,
            canDeactivate: [CanDeactivateGuard]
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
export class CtrylimitRoutingModule {}
