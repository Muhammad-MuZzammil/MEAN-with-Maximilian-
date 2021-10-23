import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { TransLogComponent } from './trans-log/trans-log.component';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { DevExtremeModule } from 'devextreme-angular';
import { MatControlsModule } from 'app/ngModules/mat-controls/mat-controls.module';

@NgModule({
  declarations: [TransLogComponent],
  imports: [
    CommonModule,
    FormsModule,
    ReactiveFormsModule,

    /**** Third Party Controls ******/
    DevExtremeModule,

    MatControlsModule
  ],
  exports: [TransLogComponent]
})
export class TranslogModule {}
