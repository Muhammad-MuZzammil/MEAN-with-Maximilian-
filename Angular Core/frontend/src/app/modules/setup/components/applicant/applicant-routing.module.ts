import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { AuthGuard } from 'app/guards/auth.guard';
import { CanDeactivateGuard } from '../../../../guards/can-deactivate.guard';
import { SetupLogComponent } from '../log/setup-log/setup-log.component';
import { ApplicantComponent } from './applicant/applicant.component';
import { ApplicantGridComponent } from './applicant-grid/applicant-grid.component';
import { ApplicantDetailContainerComponent } from './applicant-detail-container/applicant-detail-container.component';
import { ApplicantDetailComponent } from './applicant-detail/applicant-detail.component';
import { formatMessage } from 'devextreme/localization';
import { FileUploadComponent } from 'app/modules/common/components/CustomControls/file-upload/file-upload.component';

const Routes: Routes = [
  {
    path: 'applicant',
    // data: {breadcrumb: corrLocalize("applicantCap")},
    component: ApplicantComponent,
    canActivate: [AuthGuard],
    children: [
      {
        path: '',
        pathMatch: 'full',
        component: ApplicantGridComponent
      },
      {
        path: ':id',
        component: ApplicantDetailContainerComponent,
        canActivateChild: [AuthGuard],
        children: [
          {
            path: '',
            pathMatch: 'full',
            //    data: {breadcrumb: corrLocalize("detailCap")},
            component: ApplicantDetailComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          {
            path: 'applicant',
            pathMatch: 'full',
            //    data: {breadcrumb: corrLocalize("detailCap")},
            component: ApplicantDetailComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          {
            path: 'log',
            //  data: {breadcrumb: corrLocalize("logCap")},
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
export class ApplicantRoutingModule {}

function corrLocalize(key): any {
  return formatMessage(key, '');
}
