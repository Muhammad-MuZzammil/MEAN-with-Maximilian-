import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { MatIconModule } from '@angular/material/icon';
import { DevExtremeModule } from 'devextreme-angular';
import { OperationCommonModule } from '../common/operation-common.module';
import { DealCommonComponent } from '../common/deal-common.component';
import { MatControlsModule } from '../../../../ngModules/mat-controls/mat-controls.module';
import { CorrCommonModule } from '../../../common/common.module';
import { CorrSetupModule } from '../../../setup/setup.module';
import { ParticipationBoughtAmmendmentComponent } from './participation-bought-ammendment-detail/participation-bought-ammendment/participation-bought-ammendment.component';
import { ParticipationBoughtAmmendmentDetailComponent } from './participation-bought-ammendment-detail/participation-bought-ammendment-detail.component';
import { ParticipationBoughtAmmendmentGridComponent } from '../participation-bought-ammendment/participation-ammendment-grid/participation-ammendment-grid.component';
import { ParticipationBoughtAmmendmentRoutingModule } from './participation-bought-ammendment-routing.module';
import { ParticipationBoughtAmmendmentDetailContainerComponent } from './participation-bought-ammendment-detail-container/participation-bought-ammendment-detail-container.component';
import { ParticipationBoughtAmmendmentDetailLookupComponent } from './participation-bought-ammendment-detail-lookup/participation-bought-ammendment-detail-lookup.component';
import { ParticipationBoughtAmmendmentLookupComponent } from './participation-bought-ammendment-lookup/participation-bought-ammendment-lookup.component';
import { ParticipationBoughtAmendmentEffectLookupComponent } from './participation-bought-amendment-effect-lookup/participation-bought-amendment-effect-lookup.component';
@NgModule({
  declarations: [
    ParticipationBoughtAmmendmentComponent,
    ParticipationBoughtAmmendmentDetailComponent,
    ParticipationBoughtAmmendmentDetailContainerComponent,
    ParticipationBoughtAmmendmentGridComponent,
    ParticipationBoughtAmmendmentDetailLookupComponent,
    ParticipationBoughtAmmendmentLookupComponent,
    ParticipationBoughtAmendmentEffectLookupComponent
    // ParticipationBoughtAmmendmentDetailLookupComponent
  ],
  entryComponents: [
    ParticipationBoughtAmmendmentLookupComponent,
    ParticipationBoughtAmmendmentDetailLookupComponent,
    ParticipationBoughtAmendmentEffectLookupComponent
  ],
  imports: [
    /**** Angular ******/
    CommonModule,
    FormsModule,
    ReactiveFormsModule,
    MatIconModule,

    /**** Third Party Controls ******/
    DevExtremeModule,
    MatControlsModule,

    /**** CorrTec ******/
    CorrCommonModule,
    CorrSetupModule,
    OperationCommonModule,
    ParticipationBoughtAmmendmentRoutingModule
  ],
  exports: [
    ParticipationBoughtAmmendmentComponent,
    ParticipationBoughtAmmendmentDetailComponent,
    ParticipationBoughtAmmendmentDetailContainerComponent,
    ParticipationBoughtAmmendmentGridComponent,
    ParticipationBoughtAmendmentEffectLookupComponent
  ],
  providers: [DealCommonComponent]
})
export class ParticipationBoughtAmmendmentModule {}
