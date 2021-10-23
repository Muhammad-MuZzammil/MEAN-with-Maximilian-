import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { DevExtremeModule } from 'devextreme-angular';
import { CorrCommonModule } from '../../../common/common.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { SectorComponent } from './sector/sector.component';
import { SectorGridComponent } from './sector-grid/sector-grid.component';
import { SectorDetailComponent } from './sector-detail/sector-detail.component';
import { SectorDetailContainerComponent } from './sector-detail-container/sector-detail-container.component';
import { SectorRoutingModule } from './sector-routing.module';
import { MatControlsModule } from 'app/ngModules/mat-controls/mat-controls.module';
import { SectorLookupComponent } from './sector-lookup/sector-lookup.component';

@NgModule({
  declarations: [
    SectorComponent,
    SectorGridComponent,
    SectorDetailComponent,
    SectorDetailContainerComponent,
    SectorLookupComponent
    // LgdListComponent,
    // LgdLookupComponent,
  ],

  entryComponents: [SectorLookupComponent],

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
    SectorRoutingModule
  ],
  exports: [
    SectorComponent,
    SectorGridComponent,
    SectorDetailComponent,
    SectorDetailContainerComponent,
    SectorLookupComponent
    // LgdListComponent,
    // LgdLookupComponent,
  ]
})
export class SectorModule {}
