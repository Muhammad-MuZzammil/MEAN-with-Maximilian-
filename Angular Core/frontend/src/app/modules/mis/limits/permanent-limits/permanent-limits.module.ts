import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { DevExtremeModule } from 'devextreme-angular';
import { MatControlsModule } from 'app/ngModules/mat-controls/mat-controls.module';
import { CorrCommonModule } from 'app/modules/common/common.module';
import { PermanentMisComponent } from './permanent-mis/permanent-mis.component';
import { CustomerLimitsComponent } from './customer-limits/customer-limits.component';
import { PermanentLimitsRoutingModule } from './permanent-limits-routing.module';

@NgModule({
  declarations: [PermanentMisComponent],
  imports: [
    CommonModule,
    PermanentLimitsRoutingModule,
    FormsModule,
    ReactiveFormsModule,

    /**** Third Party Controls ******/
    DevExtremeModule,
    MatControlsModule,
    /**** CorrTec ******/
    CorrCommonModule
  ]
})
export class PermanentLimitsMisModule {}
