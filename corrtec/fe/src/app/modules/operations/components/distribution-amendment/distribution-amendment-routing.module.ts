import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ApplicantComponent } from 'app/modules/setup/components/applicant/applicant/applicant.component';
import { AuthGuard } from 'app/guards/auth.guard';
import { Routes, RouterModule } from '@angular/router';
import { CanDeactivateGuard } from 'app/guards/can-deactivate.guard';
import { SetupLogComponent } from 'app/modules/setup/components/log/setup-log/setup-log.component';
// import { TransLogComponent } from '../log/trans-log/trans-log.component';
import { DistribtionAmendmentComponent } from './distribtion-amendment/distribtion-amendment.component';
import { DistribtionAmendmentGridComponent } from './distribtion-amendment-grid/distribtion-amendment-grid.component';
import { DistribtionAmendmentDetailComponent } from './distribtion-amendment-detail/distribtion-amendment-detail.component';
import { DistribtionAmendmentDetailContainerComponent } from './distribtion-amendment-detail-container/distribtion-amendment-detail-container.component';

import { FileUploadComponent } from 'app/modules/common/components/CustomControls/file-upload/file-upload.component';
import { TransLogComponent } from '../log/trans-log/trans-log.component';

const Routes: Routes = [
  {
    path: 'distributionamend',
    component: DistribtionAmendmentComponent,
    canActivate: [AuthGuard],
    children: [
      {
        path: '',
        pathMatch: 'full',
        component: DistribtionAmendmentGridComponent
      },
      {
        path: ':id',
        component: DistribtionAmendmentDetailContainerComponent,
        canActivateChild: [AuthGuard],
        children: [
          {
            path: '',
            pathMatch: 'full',
            component: DistribtionAmendmentDetailComponent,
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
export class DistributionAmendmentRoutingModule {}
