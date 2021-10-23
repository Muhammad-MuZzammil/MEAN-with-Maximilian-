import { ParticipationBoughtComponent } from './participation-bought/participation-bought.component';
import { NgModule } from '@angular/core';
import { ParticipationBoughtDetailComponent } from '../participation-bought/participation-bought-detail/participation-bought-detail.component';
import { ParticipationBoughtDetailContainerComponent } from '../participation-bought/participation-bought-detail-container/participation-bought-detail-container.component';
import { ParticipationBoughtGridComponent } from '../participation-bought/participation-bought-grid/participation-bought-grid.component';
import { CommonModule } from '@angular/common';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { MatIconModule } from '@angular/material/icon';
import { DevExtremeModule } from 'devextreme-angular';
import { MatControlsModule } from 'app/ngModules/mat-controls/mat-controls.module';
import { CorrCommonModule } from 'app/modules/common/common.module';
import { CorrSetupModule } from 'app/modules/setup/setup.module';
import { ParticipationBoughtRoutingModule } from '../participation-bought/participation-bought-routing.module';
import { OperationCommonModule } from '../common/operation-common.module';
import { ParticipationBoughtDetailLookupComponent } from './participation-bought-detail-lookup/participation-bought-detail-lookup.component';
import { DealCommonComponent } from '../common/deal-common.component';
import { ParticipationBoughtAmmendmentDetailLookupComponent } from '../participation-bought-ammendment/participation-bought-ammendment-detail-lookup/participation-bought-ammendment-detail-lookup.component';
import { ParticipationBoughtAmmendmentModule } from '../participation-bought-ammendment/participation-bought-ammendment.module';

@NgModule({
  declarations: [
    ParticipationBoughtComponent,
    ParticipationBoughtDetailComponent,
    ParticipationBoughtDetailContainerComponent,
    ParticipationBoughtGridComponent,
    ParticipationBoughtDetailLookupComponent
  ],
  entryComponents: [ParticipationBoughtDetailLookupComponent],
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
    ParticipationBoughtAmmendmentModule,
    ParticipationBoughtRoutingModule
  ],
  exports: [
    ParticipationBoughtComponent,
    ParticipationBoughtDetailComponent,
    ParticipationBoughtDetailContainerComponent,
    ParticipationBoughtGridComponent,
    ParticipationBoughtDetailLookupComponent
  ],
  providers: [DealCommonComponent]
})
export class ParticipationBoughtModule {}
