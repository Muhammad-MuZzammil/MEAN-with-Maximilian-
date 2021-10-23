import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { PartboughtComponent } from './partbought/partbought.component';
import { PartboughtAllDetailComponent } from './partbought-all-detail/partbought-all-detail.component';
import { PartboughtRoutingModule } from './partbought-routing.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { DevExtremeModule } from 'devextreme-angular';
import { MatControlsModule } from 'app/ngModules/mat-controls/mat-controls.module';
import { CorrCommonModule } from 'app/modules/common/common.module';

@NgModule({
  declarations: [PartboughtComponent, PartboughtAllDetailComponent],
  imports: [
    CommonModule,
    PartboughtRoutingModule,

    FormsModule,
    ReactiveFormsModule,

    /**** Third Party Controls ******/
    DevExtremeModule,
    MatControlsModule,
    /**** CorrTec ******/
    CorrCommonModule
  ]
})
export class PartboughtModule {}
