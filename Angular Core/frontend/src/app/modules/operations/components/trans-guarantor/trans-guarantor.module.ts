import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { TransGuarantorDetailComponent } from './trans-guarantor-detail/trans-guarantor-detail.component';
import { CorrCommonModule } from 'app/modules/common/common.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { MatControlsModule } from 'app/ngModules/mat-controls/mat-controls.module';
import { CorrBusinessPolicyModule } from 'app/modules/businesspolicy/businesspolicy.module';
import { CorrSetupModule } from 'app/modules/setup/setup.module';
//import { DevExtremeModule } from 'app/ngModules/devextreme/devextreme.module';
import { DevExtremeModule } from 'devextreme-angular';

@NgModule({
  declarations: [TransGuarantorDetailComponent],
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
  exports: [TransGuarantorDetailComponent]
})
export class TransGuarantorModule {}
