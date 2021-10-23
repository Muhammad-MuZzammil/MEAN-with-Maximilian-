import { SmallAmountFacilityLimitComponent } from './small-amount-facility-limit/small-amount-facility-limit.component';
import { SmallAmountFacilityLimitGridComponent } from './small-amount-facility-limit-grid/small-amount-facility-limit-grid.component';
import { SmallAmountFacilityLimitDetailComponent } from './small-amount-facility-limit-detail/small-amount-facility-limit-detail.component';
import { SmallAmountFacilityLimitDetailContainerComponent } from './small-amount-facility-limit-detail-container/small-amount-facility-limit-detail-container.component';
import { CommonModule } from '@angular/common';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { MatControlsModule } from 'app/ngModules/mat-controls/mat-controls.module';
import { CorrCommonModule } from 'app/modules/common/common.module';
import { DevExtremeModule } from 'devextreme-angular';
import { NgModule } from '@angular/core';
import { SmallAmountFacilityLimitRoutingModule } from './SmallAmountFacilityLimitRoutingModule';

@NgModule({
  declarations: [
    SmallAmountFacilityLimitComponent,
    SmallAmountFacilityLimitGridComponent,
    SmallAmountFacilityLimitDetailComponent,
    SmallAmountFacilityLimitDetailContainerComponent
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
    SmallAmountFacilityLimitRoutingModule
  ],
  exports: [
    SmallAmountFacilityLimitComponent,
    SmallAmountFacilityLimitGridComponent,
    SmallAmountFacilityLimitDetailComponent,
    SmallAmountFacilityLimitDetailContainerComponent
  ]
})
export class SmallAmountFacilityLimitModule {}
