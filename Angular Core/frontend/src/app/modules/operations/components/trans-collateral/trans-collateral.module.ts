import { FormGroup, FormsModule, ReactiveFormsModule } from '@angular/forms';
import { DevExtremeModule } from 'devextreme-angular';
import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { TransCollateralDetailComponent } from './trans-collateral-detail/trans-collateral-detail.component';
import { MatControlsModule } from '../../../../ngModules/mat-controls/mat-controls.module';
import { CorrCommonModule } from 'app/modules/common/common.module';
import { CorrSetupModule } from 'app/modules/setup/setup.module';
import { CorrBusinessPolicyModule } from 'app/modules/businesspolicy/businesspolicy.module';

@NgModule({
  declarations: [TransCollateralDetailComponent],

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
  exports: [TransCollateralDetailComponent]
})
export class TransCollateralModule {}
