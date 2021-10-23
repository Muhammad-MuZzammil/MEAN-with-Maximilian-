import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { DevExtremeModule } from 'devextreme-angular';
import { CorrCommonModule } from '../../../common/common.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { RiskRatingTierComponent } from './riskratingtier/riskratingtier.component';
import { RiskRatingTierGridComponent } from './riskratingtier-grid/riskratingtier-grid.component';
import { RiskRatingTierDetailComponent } from './riskratingtier-detail/riskratingtier-detail.component';
import { RiskRatingTierDetailContainerComponent } from './riskratingtier-detail-container/riskratingtier-detail-container.component';
import { RiskRatingTierRoutingModule } from './riskratingtier-routing.module';
import { MatControlsModule } from 'app/ngModules/mat-controls/mat-controls.module';

@NgModule({
  declarations: [
    RiskRatingTierComponent,
    RiskRatingTierGridComponent,
    RiskRatingTierDetailComponent,
    RiskRatingTierDetailContainerComponent
  ],

  imports: [
    /**** Angular ******/
    CommonModule,
    FormsModule,

    /**** Third Party Controls ******/
    DevExtremeModule,
    MatControlsModule,
    ReactiveFormsModule,

    /**** CorrTec ******/
    CorrCommonModule,
    RiskRatingTierRoutingModule
  ],
  exports: [
    RiskRatingTierComponent,
    RiskRatingTierGridComponent,
    RiskRatingTierDetailComponent,
    RiskRatingTierDetailContainerComponent
  ]
})
export class RiskRatingTierModule {}
