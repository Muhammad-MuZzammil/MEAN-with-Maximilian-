import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { IncidentalDealIndicatorComponent } from './incidental-deal-indicator/incidental-deal-indicator.component';
import { CorrCommonModule } from 'app/modules/common/common.module';
import { DevExtremeModule } from 'devextreme-angular';
import { MatControlsModule } from 'app/ngModules/mat-controls/mat-controls.module';
import { FormsModule } from '@angular/forms';

@NgModule({
  declarations: [IncidentalDealIndicatorComponent],
  imports: [
    CommonModule,
    CommonModule,

    FormsModule,

    DevExtremeModule,
    MatControlsModule,
    CorrCommonModule
  ],
  entryComponents: [IncidentalDealIndicatorComponent]
})
export class IncidentalDealIndicatorModule {}
