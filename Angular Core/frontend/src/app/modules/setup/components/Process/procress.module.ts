import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ProcessComponent } from './process/process.component';
import { ManualprocessGridComponent } from './manualprocess-grid/manualprocess-grid.component';
import { RunningprocessGridComponent } from './runningprocess-grid/runningprocess-grid.component';

import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { DevExtremeModule } from 'devextreme-angular';
import { MatControlsModule } from 'app/ngModules/mat-controls/mat-controls.module';
import { CorrCommonModule } from 'app/modules/common/common.module';
import { ProcressRoutingModule } from './procress-routing.module';

@NgModule({
  declarations: [
    ProcessComponent,
    RunningprocessGridComponent,
    ManualprocessGridComponent
  ],
  imports: [
    CommonModule,
    FormsModule,
    ReactiveFormsModule,

    /**** Third Party Controls ******/
    DevExtremeModule,
    MatControlsModule,
    /**** CorrTec ******/
    CorrCommonModule,
    ProcressRoutingModule
  ],
  exports: [
    ProcessComponent,
    RunningprocessGridComponent,
    ManualprocessGridComponent
  ]
})
export class ProcessModule {}
