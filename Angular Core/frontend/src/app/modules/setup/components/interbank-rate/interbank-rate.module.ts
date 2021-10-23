import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { DevExtremeModule } from 'devextreme-angular';
import { CorrCommonModule } from '../../../common/common.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { InterbankRateComponent } from './interbank-rate/interbank-rate.component';
import { InterbankRateGridComponent } from './interbank-rate-grid/interbank-rate-grid.component';
import { InterbankRateRoutingModule } from './interbank-rate-routing.module';
import { InterbankRateDetailComponent } from './interbank-rate-detail/interbank-rate-detail.component';
import { InterbankRateDetailContainerComponent } from './interbank-rate-detail-container/interbank-rate-detail-container.component';
import { MatControlsModule } from 'app/ngModules/mat-controls/mat-controls.module';

@NgModule({
  declarations: [
    InterbankRateComponent,
    InterbankRateGridComponent,
    InterbankRateDetailComponent,
    InterbankRateDetailContainerComponent,
    InterbankRateDetailComponent,
    InterbankRateDetailContainerComponent
    // LgdListComponent,
    // LgdLookupComponent,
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
    InterbankRateRoutingModule
  ],
  exports: [
    InterbankRateComponent,
    InterbankRateGridComponent,
    InterbankRateDetailComponent,
    InterbankRateDetailContainerComponent
    // LgdListComponent,
    // LgdLookupComponent,
  ]
})
export class InterbankRateModule {}
