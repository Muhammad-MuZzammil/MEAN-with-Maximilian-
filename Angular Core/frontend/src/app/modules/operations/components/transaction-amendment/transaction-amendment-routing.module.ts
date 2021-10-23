import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { AuthGuard } from 'app/guards/auth.guard';
import { CanDeactivateGuard } from '../../../../guards/can-deactivate.guard';

import { formatMessage } from 'devextreme/localization';
import { FileUploadComponent } from 'app/modules/common/components/CustomControls/file-upload/file-upload.component';
import { TransLogComponent } from '../log/trans-log/trans-log.component';
import { PaymentDetailComponent } from '../common/payment/payment-detail/payment-detail.component';
import { MaturityScheduleComponent } from '../common/maturity-schedule/maturity-schedule.component';
import { PaymentNotificationGridComponent } from '../common/payment-notification/payment-notification-grid/payment-notification-grid.component';
import { TransactionAmendmentComponent } from './transaction-amendment/transaction-amendment.component';
import { TransactionAmendmentGridComponent } from './transaction-amendment-grid/transaction-amendment-grid-component';
import { TransactionAmendmentDetailContainerComponent } from './transaction-amendment-detail-container/transaction-amendment-detail-container.component';
import { TransactionAmendmentDetailComponent } from './transaction-amendment-detail/transaction-amendment-detail-component';
import { TransactionAmendmentCollateralDetailComponent } from '../transaction-amend-collateral/transaction-amend-collateral-detail/transaction-amend-collateral-detail.component';
import { TransactionAmendmentGuarantorDetailComponent } from '../transaction-amend-guarantor/transaction-amend-guarantor-detail/transaction-amend-guarantor-detail.component';

const Routes: Routes = [
  {
    path: 'transactionamendment',
    component: TransactionAmendmentComponent,
    canActivate: [AuthGuard],
    children: [
      {
        path: '',
        pathMatch: 'full',
        component: TransactionAmendmentGridComponent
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
        component: TransactionAmendmentDetailContainerComponent,
        canActivateChild: [AuthGuard],
        children: [
          {
            path: '',
            component: TransactionAmendmentDetailComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          {
            path: 'transactionamendment',
            component: TransactionAmendmentDetailComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          {
            path: 'document',
            component: FileUploadComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          {
            path: 'collateral',
            component: TransactionAmendmentCollateralDetailComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          {
            path: 'guarantor',
            component: TransactionAmendmentGuarantorDetailComponent,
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
export class TransactionAmendmentRoutingModule {}

function corrLocalize(key): any {
  return formatMessage(key, '');
}
