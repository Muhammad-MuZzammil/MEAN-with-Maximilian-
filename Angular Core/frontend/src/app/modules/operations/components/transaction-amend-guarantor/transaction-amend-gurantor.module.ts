import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';

import { CorrCommonModule } from 'app/modules/common/common.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { MatControlsModule } from 'app/ngModules/mat-controls/mat-controls.module';
import { CorrBusinessPolicyModule } from 'app/modules/businesspolicy/businesspolicy.module';
import { CorrSetupModule } from 'app/modules/setup/setup.module';
//import { DevExtremeModule } from 'app/ngModules/devextreme/devextreme.module';
import { DevExtremeModule } from 'devextreme-angular';
import { TransactionAmendmentGuarantorDetailComponent } from './transaction-amend-guarantor-detail/transaction-amend-guarantor-detail.component';

@NgModule({
  declarations: [TransactionAmendmentGuarantorDetailComponent],
  imports: [
    CommonModule,

    DevExtremeModule,
    FormsModule,
    ReactiveFormsModule,
    MatControlsModule,
    CommonModule,

    /**** CorrTec ******/
    CorrCommonModule,
    CorrSetupModule,
    CorrBusinessPolicyModule
  ],
  exports: [TransactionAmendmentGuarantorDetailComponent]
})
export class TransactionAmendGuarantorModule {}
