import { FormGroup, FormsModule, ReactiveFormsModule } from '@angular/forms';
import { DevExtremeModule } from 'devextreme-angular';
import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';

import { MatControlsModule } from '../../../../ngModules/mat-controls/mat-controls.module';
import { CorrCommonModule } from 'app/modules/common/common.module';
import { CorrSetupModule } from 'app/modules/setup/setup.module';
import { CorrBusinessPolicyModule } from 'app/modules/businesspolicy/businesspolicy.module';
import { TransactionAmendmentCollateralDetailComponent } from './transaction-amend-collateral-detail/transaction-amend-collateral-detail.component';

@NgModule({
  declarations: [TransactionAmendmentCollateralDetailComponent],

  imports: [
    CommonModule,
    FormsModule,
    ReactiveFormsModule,
    DevExtremeModule,
    MatControlsModule,

    /**** CorrTec ******/
    CorrCommonModule,
    CorrSetupModule,
    CorrBusinessPolicyModule
  ],
  exports: [TransactionAmendmentCollateralDetailComponent]
})
export class TransactionAmendCollateralModule {}
