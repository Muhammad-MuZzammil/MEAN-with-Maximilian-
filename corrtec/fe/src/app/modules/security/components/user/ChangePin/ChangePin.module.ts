import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { DevExtremeModule } from 'devextreme-angular';
import { CorrCommonModule } from '../../../../common/common.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { ChangePinComponent } from './change-pin/change-pin.component';
import { ChangePinDetailComponent } from './change-pin-detail/change-pin-detail.component';
import { ChangePinRoutingModule } from './ChangePin-routing.module';

@NgModule({
  declarations: [ChangePinComponent, ChangePinDetailComponent],
  imports: [
    /**** Angular ******/
    CommonModule,
    FormsModule,
    ReactiveFormsModule,

    /**** Third Party Controls ******/
    DevExtremeModule,

    /**** CorrTec ******/
    CorrCommonModule,
    ChangePinRoutingModule
  ],
  exports: [ChangePinComponent, ChangePinDetailComponent]
})
export class ChangePinModule {}
