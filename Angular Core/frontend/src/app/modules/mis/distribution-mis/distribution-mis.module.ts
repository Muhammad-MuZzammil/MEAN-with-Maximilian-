import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { DevExtremeModule } from 'devextreme-angular';
import { MatControlsModule } from 'app/ngModules/mat-controls/mat-controls.module';
import { CorrCommonModule } from 'app/modules/common/common.module';
import { DistributionMisComponent } from './distribution-mis/distribution-mis.component';
import { DistributionMisRoutingModule } from './distribution-mis-routin.module';
import { DistributionMisDetailComponent } from './distribution-mis-detail/distribution-mis-detail.component';

@NgModule({
  declarations: [DistributionMisComponent, DistributionMisDetailComponent],
  imports: [
    CommonModule,

    FormsModule,
    ReactiveFormsModule,
    DistributionMisRoutingModule,

    /**** Third Party Controls ******/
    DevExtremeModule,
    MatControlsModule,
    /**** CorrTec ******/
    CorrCommonModule
  ]
})
export class DistributionMisModule {}
