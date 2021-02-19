import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ApplicantComponent } from 'app/modules/setup/components/applicant/applicant/applicant.component';
import { AuthGuard } from 'app/guards/auth.guard';
import { Routes, RouterModule } from '@angular/router';
import { CanDeactivateGuard } from 'app/guards/can-deactivate.guard';
import { SetupLogComponent } from 'app/modules/setup/components/log/setup-log/setup-log.component';
// import { TransLogComponent } from '../log/trans-log/trans-log.component';
import { DistributionComponent } from './distribution/distribution.component';
import { DistributionGridComponent } from './distribution-grid/distribution-grid.component';
import { DistributionDetailComponent } from './distribution-detail/distribution-detail.component';
import { DistributionDetailContainerComponent } from './distribution-detail-container/distribution-detail-container.component';
import { FileUploadComponent } from 'app/modules/common/components/CustomControls/file-upload/file-upload.component';
import { TransLogComponent } from '../log/trans-log/trans-log.component';

const Routes: Routes = [
  {
    path: 'distribution',
    component: DistributionComponent,
    canActivate: [AuthGuard],
    children: [
      {
        path: '',
        pathMatch: 'full',
        component: DistributionGridComponent
      },
      {
        path: ':id',
        component: DistributionDetailContainerComponent,
        canActivateChild: [AuthGuard],
        children: [
          {
            path: '',
            pathMatch: 'full',
            component: DistributionDetailComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          {
            path: 'document',
            component: FileUploadComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          {
            path: 'translog',
            component: TransLogComponent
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
export class DistributionRoutingModule {}
