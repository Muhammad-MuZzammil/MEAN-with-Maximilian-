import { CorrSetupModule } from '../../../setup/setup.module';
import { MatControlsModule } from '../../../../ngModules/mat-controls/mat-controls.module';
import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { DevExtremeModule } from 'devextreme-angular';
import { CorrCommonModule } from '../../../common/common.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';

import { MatIconModule } from '@angular/material/icon';
import { DealInfoComponent } from './deal-info/deal-info.component';
import { ViewCommentComponent } from './comment/view-comment/view-comment.component';
import { InsertCommentComponent } from './comment/insert-comment/insert-comment.component';
import { RestrictionLookupComponent } from './restriction-lookup/restriction-lookup.component';
import { CommitedLookupComponent } from './commited-lookup/commited-lookup.component';
import { DealDistributionRequestComponent } from './deal-distribution-request/deal-distribution-request.component';
import { LimitExcessViolationComponent } from './limit-excess-violation/limit-excess-violation.component';
import { DealDistributionRequestLookupComponent } from './deal-distribution-request/deal-distribution-request-lookup/deal-distribution-request-lookup.component';
import { InsertCommentPopupComponent } from './comment/insert-comment-popup/insert-comment-popup.component';
import { ReboundRequestPopupComponent } from './comment/rebound-request-popup/rebound-request-popup.component';
import { PaymentDetailComponent } from './payment/payment-detail/payment-detail.component';
import { DealLookupGridComponent } from './deal-lookup-grid/deal-lookup-grid.component';
import { PaymentsEffectLookupComponent } from './payments-effect-lookup/payments-effect-lookup.component';
import { ExcessApprovalRequestComponent } from './excess-approval-request/excess-approval-request.component';
import { MaturityScheduleComponent } from './maturity-schedule/maturity-schedule.component';
import { DealSummaryLookupComponent } from './deal-summary-lookup/deal-summary-lookup.component';
import { PaymentNotificationGridComponent } from './payment-notification/payment-notification-grid/payment-notification-grid.component';
import { ValidityOfApprovalComponent } from './validity-of-approval/validity-of-approval.component';
import { AutoApprovalAuditComponent } from './auto-approval-audit/auto-approval-audit.component';
import { DealDistBookedGridComponent } from './deal-dist-booked-grid/deal-dist-booked-grid.component';
import { ApprovedExceptionsComponent } from './approved-exceptions/approved-exceptions.component';
import { ApprovedLimitExcessViolationComponent } from './approved-limit-excess-violation/approved-limit-excess-violation.component';
import { ReservedLimitLookupComponent } from './reserved-limit-lookup/reserved-limit-lookup.component';
import { ValueDateLookupComponent } from './value-date-lookup/value-date-lookup.component';
import { ViewAppbeneCommentComponent } from './comment/view-appbene-comment/view-appbene-comment.component';
// import { PaymentModule } from '..components/common/payment/payment/payment.module'

@NgModule({
  declarations: [
    DealInfoComponent,
    ViewCommentComponent,
    InsertCommentComponent,
    RestrictionLookupComponent,
    CommitedLookupComponent,
    DealDistributionRequestComponent,
    LimitExcessViolationComponent,
    DealDistributionRequestLookupComponent,
    InsertCommentPopupComponent,
    ReboundRequestPopupComponent,
    PaymentDetailComponent,
    PaymentsEffectLookupComponent,
    DealLookupGridComponent,
    PaymentsEffectLookupComponent,
    DealLookupGridComponent,
    ExcessApprovalRequestComponent,
    MaturityScheduleComponent,
    DealSummaryLookupComponent,
    PaymentNotificationGridComponent,
    ValidityOfApprovalComponent,
    AutoApprovalAuditComponent,
    DealDistBookedGridComponent,
    ApprovedExceptionsComponent,
    ApprovedLimitExcessViolationComponent,
    ReservedLimitLookupComponent,
    ValueDateLookupComponent,
    ViewAppbeneCommentComponent
  ],
  entryComponents: [
    ViewCommentComponent,
    PaymentsEffectLookupComponent,
    InsertCommentPopupComponent,
    InsertCommentComponent,
    RestrictionLookupComponent,
    CommitedLookupComponent,
    LimitExcessViolationComponent,
    ReboundRequestPopupComponent,
    DealDistributionRequestLookupComponent,
    DealLookupGridComponent,
    ExcessApprovalRequestComponent,
    DealSummaryLookupComponent,
    ValidityOfApprovalComponent,
    AutoApprovalAuditComponent,
    DealDistBookedGridComponent,
    ApprovedExceptionsComponent,
    ApprovedLimitExcessViolationComponent,
    ReservedLimitLookupComponent,
    ValueDateLookupComponent,
    ViewAppbeneCommentComponent
  ],
  imports: [
    /**** Angular ******/
    CommonModule,
    FormsModule,
    ReactiveFormsModule,
    MatIconModule,
    /**** Third Party Controls ******/
    DevExtremeModule,
    MatControlsModule,
    /**** CorrTec ******/
    CorrCommonModule,

    CorrSetupModule
  ],
  exports: [
    DealInfoComponent,
    ViewCommentComponent,
    InsertCommentComponent,
    DealDistributionRequestComponent,
    LimitExcessViolationComponent,
    DealDistributionRequestLookupComponent,
    MaturityScheduleComponent
  ]
})
export class OperationCommonModule {}
