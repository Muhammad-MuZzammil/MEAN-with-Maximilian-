import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { DevExtremeModule } from 'devextreme-angular';
import { MatControlsModule } from 'app/ngModules/mat-controls/mat-controls.module';
import { CorrCommonModule } from 'app/modules/common/common.module';
import { LimitAvailabilityCheckRountingModule } from './limit-availability-check-rounting.module';
import { LacCheckComponent } from '../limitAvailabilityCheck/lac-check/lac-check.component';
import { from } from 'rxjs';
import { SlacComponent } from '../limitAvailabilityCheck/slac/slac.component';
import { SlacFormComponent } from './slac-form/slac-form.component';
import { PortfoliocapsModule } from '../portfoliocaps/portfoliocaps.module';
import { PortfoliocapsLookupComponent } from '../portfoliocaps/portfoliocaps-lookup/portfoliocaps-lookup.component';
import { CorrLimitModule } from '../../limits.module';
import { DrillDownLACComponent } from '../drill-down-lac/drill-down-lac.component';
import { CorrOperationsModule } from 'app/modules/operations/operations.module';
import { MaturityScheduleModule } from 'app/modules/operations/components/common/maturity-schedule/maturity-schedule.module';
import { TransactionModule } from 'app/modules/operations/components/transaction/transaction.module';
import { ParticipationBoughtModule } from 'app/modules/operations/components/participation-bought/participation-bought.module';
import { TransCollateralModule } from 'app/modules/operations/components/trans-collateral/trans-collateral.module';
import { TransGuarantorModule } from 'app/modules/operations/components/trans-guarantor/trans-guarantor.module';
import { MessageInboxModule } from 'app/modules/operations/components/message-inbox/message-inbox.module';
import { PaymentModule } from 'app/modules/operations/components/common/payment/payment/payment.module';
import { ViewDetailModule } from 'app/modules/operations/components/common/view-more-detail/view-more-detail.module';
import { ViewMoreBeneficiaryModule } from 'app/modules/operations/components/common/view-more-beneficiary/view-more-beneficiary.module';
import { DistributionModule } from 'app/modules/operations/components/distribution/distribution.module';
import { ViewMoreApplicantModule } from 'app/modules/operations/components/common/view-more-applicant/view-more-applicant.module';
import { OperationCommonModule } from 'app/modules/operations/components/common/operation-common.module';
import { TransLogComponent } from 'app/modules/operations/components/log/trans-log/trans-log.component';
import { TranslogModule } from 'app/modules/operations/components/log/translog.module';
import { AgreementLimitModule } from '../agreementLimit/agreement-limit.module';
@NgModule({
  declarations: [
    LacCheckComponent,
    SlacComponent,
    SlacFormComponent,
    DrillDownLACComponent
  ],
  imports: [
    CommonModule,
    FormsModule,
    ReactiveFormsModule,

    /**** Third Party Controls ******/
    DevExtremeModule,
    MatControlsModule,
    /**** CorrTec ******/
    CorrCommonModule,
    LimitAvailabilityCheckRountingModule,
    PortfoliocapsModule,

    MaturityScheduleModule,
    TransactionModule,
    ParticipationBoughtModule,
    TransCollateralModule,
    TransGuarantorModule,
    MessageInboxModule,
    PaymentModule,
    ViewDetailModule,
    ViewMoreBeneficiaryModule,
    DistributionModule,
    ViewMoreApplicantModule,
    OperationCommonModule,

    TranslogModule,

    AgreementLimitModule
  ],
  entryComponents: [
    LacCheckComponent,
    PortfoliocapsLookupComponent,
    DrillDownLACComponent
  ]
})
export class LimitAvailabilityCheckModule {}
