import { TransCollateralModule } from './components/trans-collateral/trans-collateral.module';
import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { DevExtremeModule as Dev } from 'devextreme-angular';
import { DevExtremeModule } from '../../ngModules/devextreme/devextreme.module';
import { CorrCommonModule } from '../common/common.module';
import { TransactionModule } from './components/transaction/transaction.module';
import { SetupLogComponent } from '../setup/components/log/setup-log/setup-log.component';
import { MatControlsModule } from '../../ngModules/mat-controls/mat-controls.module';
import { TransGuarantorModule } from './components/trans-guarantor/trans-guarantor.module';
import { ViewDetailModule } from './components/common/view-more-detail/view-more-detail.module';
import { ViewMoreBeneficiaryModule } from './components/common/view-more-beneficiary/view-more-beneficiary.module';
import { ViewMoreApplicantModule } from './components/common/view-more-applicant/view-more-applicant.module';

import { ParticipationBoughtModule } from './components/participation-bought/participation-bought.module';

import { TransLogComponent } from './components/log/trans-log/trans-log.component';
import { DistributionModule } from './components/distribution/distribution.module';
import { DealInfoComponent } from './components/common/deal-info/deal-info.component';
import { DealCommonComponent } from './components/common/deal-common.component';
import { OperationCommonModule } from './components/common/operation-common.module';
import { PaymentModule } from './components/common/payment/payment/payment.module';
import { MaturityScheduleModule } from './components/common/maturity-schedule/maturity-schedule.module';
import { MessageInboxModule } from './components/message-inbox/message-inbox.module';
import { LimitAvailabilityCheckModule } from '../limits/component/limitAvailabilityCheck/limit-availability-check.module';
import { CorrLimitModule } from '../limits/limits.module';
import { TranslogModule } from './components/log/translog.module';
import { DistributionAmendmentModule } from './components/distribution-amendment/distribution-amendment.module';
import { TransactionAmendmentModule } from './components/transaction-amendment/transaction-amendment.module';
import { TransactionAmendCollateralModule } from './components/transaction-amend-collateral/transaction-amend-collateral.module';
import { TransactionAmendGuarantorModule } from './components/transaction-amend-guarantor/transaction-amend-gurantor.module';
import { ParticipationBoughtAmmendmentModule } from './components/participation-bought-ammendment/participation-bought-ammendment.module';
import { CoreComponent } from '../common/components/CoreScripts/core.component';
@NgModule({
  declarations: [],

  imports: [
    /**** Angular ******/
    CommonModule,
    FormsModule,
    ReactiveFormsModule,

    /**** Third Party Controls ******/
    DevExtremeModule,
    Dev,
    MatControlsModule,

    /**** CorrTec ******/
    CorrCommonModule,
    MaturityScheduleModule,
    TransactionModule,
    // TransactionAmendmentModule,
    ParticipationBoughtModule,
    // ParticipationBoughtAmmendmentModule,
    TransCollateralModule,
    TransGuarantorModule,
    TransactionAmendCollateralModule,
    TransactionAmendGuarantorModule,
    MessageInboxModule,
    PaymentModule,
    ViewDetailModule,
    ViewMoreBeneficiaryModule,
    DistributionModule,
    // DistributionAmendmentModule,
    ViewMoreApplicantModule,
    OperationCommonModule,
    LimitAvailabilityCheckModule,

    TranslogModule
  ],

  providers: [DealCommonComponent, CoreComponent]
})
export class CorrOperationsModule {}
