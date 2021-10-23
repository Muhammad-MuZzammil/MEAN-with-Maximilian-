import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ApplicantComponent } from 'app/modules/setup/components/applicant/applicant/applicant.component';
import { AuthGuard } from 'app/guards/auth.guard';
import { Routes, RouterModule } from '@angular/router';
import { CblimitComponent } from './cblimit/cblimit.component';
import { CblimitGridComponent } from './cblimit-grid/cblimit-grid.component';
import { CblimitDetailContainerComponent } from './cblimit-detail-container/cblimit-detail-container.component';
import { CblimitDetailComponent } from './cblimit-detail/cblimit-detail.component';
import { CanDeactivateGuard } from 'app/guards/can-deactivate.guard';
import { SetupLogComponent } from 'app/modules/setup/components/log/setup-log/setup-log.component';
import { CblimitDetailGridComponent } from './cblimit-detail-grid/cblimit-detail-grid.component';
import { CblimitReservationDetailComponent } from './cblimit-reservation-detail/cblimit-reservation-detail.component';
import { CblimitInfoComponent } from './cblimit-info/cblimit-info.component';
import { CblimitSharingComponent } from './cblimit-sharing/cblimit-sharing.component';

const Routes: Routes = [
  {
    path: 'cblimit',
    component: CblimitComponent,
    canActivate: [AuthGuard],
    children: [
      {
        path: '',
        pathMatch: 'full',
        component: CblimitGridComponent
      },
      {
        path: ':id',
        component: CblimitDetailContainerComponent,
        canActivateChild: [AuthGuard],
        children: [
          {
            path: '',
            pathMatch: 'full',
            component: CblimitDetailComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          {
            path: 'cblimitreservation',
            component: CblimitReservationDetailComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          {
            path: 'cblimittypeinfo',
            component: CblimitInfoComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          {
            path: 'cblimitshare',
            component: CblimitSharingComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          {
            path: 'log',
            //  data: {breadcrumb: corrLocalize('logCap')},
            component: SetupLogComponent
          },
          {
            path: 'cblimit',
            pathMatch: 'full',
            component: CblimitDetailComponent,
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
export class CblimitRoutingModule {}
