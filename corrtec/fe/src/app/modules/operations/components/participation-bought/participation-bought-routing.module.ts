import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { formatMessage } from 'devextreme/localization';
import { ParticipationBoughtComponent } from './participation-bought/participation-bought.component';
import { AuthGuard } from 'app/guards/auth.guard';
import { ParticipationBoughtGridComponent } from './participation-bought-grid/participation-bought-grid.component';
import { ParticipationBoughtDetailContainerComponent } from './participation-bought-detail-container/participation-bought-detail-container.component';
import { ParticipationBoughtDetailComponent } from './participation-bought-detail/participation-bought-detail.component';
import { CanDeactivateGuard } from 'app/guards/can-deactivate.guard';
import { FileUploadComponent } from 'app/modules/common/components/CustomControls/file-upload/file-upload.component';
import { TransLogComponent } from '../log/trans-log/trans-log.component';
import { PaymentDetailComponent } from '../common/payment/payment-detail/payment-detail.component';
import { MaturityScheduleComponent } from '../common/maturity-schedule/maturity-schedule.component';
import { PaymentNotificationGridComponent } from '../common/payment-notification/payment-notification-grid/payment-notification-grid.component';

const Routes: Routes = [
  {
    path: 'partbought',
    component: ParticipationBoughtComponent,
    canActivate: [AuthGuard],
    children: [
      {
        path: '',
        pathMatch: 'full',
        component: ParticipationBoughtGridComponent
      },
      {
        path: 'paymentnotification',
        component: PaymentNotificationGridComponent,
        canDeactivate: [CanDeactivateGuard]
      },
      {
        path: 'payment',
        component: PaymentNotificationGridComponent,
        canDeactivate: [CanDeactivateGuard]
      },
      {
        path: 'paymentdue',
        component: PaymentNotificationGridComponent,
        canDeactivate: [CanDeactivateGuard]
      },
      {
        path: ':id',
        component: ParticipationBoughtDetailContainerComponent,
        canActivateChild: [AuthGuard],
        children: [
          {
            path: '',
            component: ParticipationBoughtDetailComponent,
            canDeactivate: [CanDeactivateGuard]
          },

          {
            path: 'maturityschedule',
            component: MaturityScheduleComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          {
            path: 'payment',
            component: PaymentDetailComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          {
            path: 'partbought',
            component: ParticipationBoughtDetailComponent,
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
export class ParticipationBoughtRoutingModule {}

function corrLocalize(key): any {
  return formatMessage(key, '');
}
