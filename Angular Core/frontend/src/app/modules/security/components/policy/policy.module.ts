import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { DevExtremeModule } from 'devextreme-angular';
import { CorrCommonModule } from '../../../common/common.module';
import { FormsModule } from '@angular/forms';
import { PolicyLookupComponent } from './policy-lookup/policy-lookup.component';
import { PolicyRoutingModule } from './policy-routing.module';
import { MatControlsModule } from 'app/ngModules/mat-controls/mat-controls.module';

@NgModule({
  declarations: [PolicyLookupComponent],
  entryComponents: [PolicyLookupComponent],
  imports: [
    /**** Angular ******/
    CommonModule,
    FormsModule,

    /**** Third Party Controls ******/
    DevExtremeModule,
    MatControlsModule,

    /**** CorrTec ******/
    CorrCommonModule,
    PolicyRoutingModule
  ],
  exports: []
})
export class PolicyModule {}
