import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { DsrComponent } from './dsr/dsr.component';
import { DsrGridComponent } from './dsr-grid/dsr-grid.component';
import { DsrDetailComponent } from './dsr-detail/dsr-detail.component';
import { DsrDetailContainerComponent } from './dsr-detail-container/dsr-detail-container.component';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { DevExtremeModule } from 'devextreme-angular';
import { CorrCommonModule } from 'app/modules/common/common.module';
import { DsrRoutingModule } from './dsr-routing.module';
import { MatControlsModule } from 'app/ngModules/mat-controls/mat-controls.module';

@NgModule({
  declarations: [
    DsrComponent,
    DsrGridComponent,
    DsrDetailComponent,
    DsrDetailContainerComponent
  ],
  imports: [
    /**** Angular ******/
    CommonModule,
    FormsModule,
    ReactiveFormsModule,

    /**** Third Party Controls ******/
    DevExtremeModule,
    MatControlsModule,

    /**** CorrTec ******/
    CorrCommonModule,
    DsrRoutingModule
  ],
  exports: [
    /**Dsr = Deal Shielding Restrictions */
    DsrComponent,
    DsrGridComponent,
    DsrDetailComponent,
    DsrDetailContainerComponent
  ]
})
export class DsrModule {}
