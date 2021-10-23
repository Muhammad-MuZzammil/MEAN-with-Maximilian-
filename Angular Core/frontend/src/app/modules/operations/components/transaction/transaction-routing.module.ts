import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { AuthGuard } from 'app/guards/auth.guard';
import { CanDeactivateGuard } from '../../../../guards/can-deactivate.guard';

import { formatMessage } from 'devextreme/localization';
import { TransactionComponent } from './transaction/transaction.component';
import { TransactionGridComponent } from './transaction-grid/transaction-grid.component';
import { TransactionDetailContainerComponent } from './transaction-detail-container/transaction-detail-container.component';
import { TransactionDetailComponent } from './transaction-detail/transaction-detail.component';
import { FileUploadComponent } from 'app/modules/common/components/CustomControls/file-upload/file-upload.component';
import { TransGuarantorDetailComponent } from '../trans-guarantor/trans-guarantor-detail/trans-guarantor-detail.component';
import { TransCollateralDetailComponent } from '../trans-collateral/trans-collateral-detail/trans-collateral-detail.component';
import { TransLogComponent } from '../log/trans-log/trans-log.component';
import { PaymentDetailComponent } from '../common/payment/payment-detail/payment-detail.component';
import { MaturityScheduleComponent } from '../common/maturity-schedule/maturity-schedule.component';
import { PaymentNotificationGridComponent } from '../common/payment-notification/payment-notification-grid/payment-notification-grid.component';

const Routes: Routes = [
  {
    path: 'transaction',
    component: TransactionComponent,
    canActivate: [AuthGuard],
    children: [
      {
        path: '',
        pathMatch: 'full',
        component: TransactionGridComponent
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
        component: TransactionDetailContainerComponent,
        canActivateChild: [AuthGuard],
        children: [
          {
            path: '',
            component: TransactionDetailComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          {
            path: 'transaction',
            component: TransactionDetailComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          {
            path: 'document',
            component: FileUploadComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          {
            path: 'collateral',
            component: TransCollateralDetailComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          {
            path: 'guarantor',
            component: TransGuarantorDetailComponent,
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
export class TransactionRoutingModule {}

function corrLocalize(key): any {
  return formatMessage(key, '');
}
