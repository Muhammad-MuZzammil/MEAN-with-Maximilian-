import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { AuthGuard } from 'app/guards/auth.guard';
import { CanDeactivateGuard } from 'app/guards/can-deactivate.guard';
import { formatMessage } from 'devextreme/localization';
import { TransLogComponent } from '../log/trans-log/trans-log.component';
import { ParticipationBoughtAmmendmentGridComponent } from './participation-ammendment-grid/participation-ammendment-grid.component';
import { ParticipationBoughtAmmendmentDetailContainerComponent } from './participation-bought-ammendment-detail-container/participation-bought-ammendment-detail-container.component';
import { ParticipationBoughtAmmendmentDetailComponent } from './participation-bought-ammendment-detail/participation-bought-ammendment-detail.component';
import { ParticipationBoughtAmmendmentComponent } from './participation-bought-ammendment-detail/participation-bought-ammendment/participation-bought-ammendment.component';
import { FileUploadComponent } from 'app/modules/common/components/CustomControls/file-upload/file-upload.component';
// import { PaymentDetailComponent } from '../common/payment/payment-detail/payment-detail.component';
// import { MaturityScheduleComponent } from '../common/maturity-schedule/maturity-schedule.component';
// import { PaymentNotificationGridComponent } from '../common/payment-notification/payment-notification-grid/payment-notification-grid.component';

const Routes: Routes = [
  {
    path: 'partboughtammendment',
    component: ParticipationBoughtAmmendmentComponent,
    canActivate: [AuthGuard],
    children: [
      {
        path: '',
        pathMatch: 'full',
        component: ParticipationBoughtAmmendmentGridComponent
      },
      // {
      //   path: 'paymentnotification',
      //   component: PaymentNotificationGridComponent,
      //   canDeactivate: [CanDeactivateGuard]
      // },
      // {
      //   path: 'payment',
      //   component: PaymentNotificationGridComponent,
      //   canDeactivate: [CanDeactivateGuard]
      // },
      // {
      //   path: 'paymentdue',
      //   component: PaymentNotificationGridComponent,
      //   canDeactivate: [CanDeactivateGuard]
      // },
      {
        path: ':id',
        // component: ParticipationBoughtAmmendmentDetailContainerComponent,
        component: ParticipationBoughtAmmendmentDetailContainerComponent, //temporary
        canActivateChild: [AuthGuard],
        children: [
          {
            path: '',
            component: ParticipationBoughtAmmendmentDetailComponent,
            canDeactivate: [CanDeactivateGuard]
          },

          // {
          //   path: 'maturityschedule',
          //   component: MaturityScheduleComponent,
          //   canDeactivate: [CanDeactivateGuard]
          // },
          // {
          //   path: 'payment',
          //   component: PaymentDetailComponent,
          //   canDeactivate: [CanDeactivateGuard]
          // },
          // {
          //   path: 'partbought',
          //   component: ParticipationBoughtAmmendmentDetailComponent,
          //   canDeactivate: [CanDeactivateGuard]
          // },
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
export class ParticipationBoughtAmmendmentRoutingModule {}

function corrLocalize(key): any {
  return formatMessage(key, '');
}
