import { FormGroup, FormsModule, ReactiveFormsModule } from '@angular/forms';
import { DevExtremeModule } from 'devextreme-angular';
import { NgModule } from '@angular/core';
import { CommonModule, DatePipe } from '@angular/common';
import { MatControlsModule } from 'app/ngModules/mat-controls/mat-controls.module';
import { CorrCommonModule } from 'app/modules/common/common.module';
import { CorrSetupModule } from 'app/modules/setup/setup.module';
import { CorrBusinessPolicyModule } from 'app/modules/businesspolicy/businesspolicy.module';

@NgModule({
  declarations: [],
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
  exports: [],
  providers: [DatePipe]
})
export class MaturityScheduleModule {}
