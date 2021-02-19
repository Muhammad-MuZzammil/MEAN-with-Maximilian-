import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { DevExtremeModule } from 'devextreme-angular';
import { MatControlsModule } from 'app/ngModules/mat-controls/mat-controls.module';
import { CorrCommonModule } from 'app/modules/common/common.module';
import { ExposureRoutingModule } from './exposure-routing.module';
import { ExposureMisComponent } from './exposure-mis/exposure-mis.component';
import { RegionWiseBankExposureReportComponent } from './region-wise-bank-exposure-report/region-wise-bank-exposure-report.component';

@NgModule({
  declarations: [ExposureMisComponent, RegionWiseBankExposureReportComponent],
  imports: [
    CommonModule,
    ExposureRoutingModule,

    FormsModule,
    ReactiveFormsModule,

    /**** Third Party Controls ******/
    DevExtremeModule,
    MatControlsModule,
    /**** CorrTec ******/
    CorrCommonModule
  ]
})
export class ExposureMisModule {}
