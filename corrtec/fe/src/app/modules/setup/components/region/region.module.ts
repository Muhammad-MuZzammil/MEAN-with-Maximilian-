import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { DevExtremeModule } from 'devextreme-angular';
import { CorrCommonModule } from '../../../common/common.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { RegionGridComponent } from './region-grid/region-grid.component';
import { RegionDetailComponent } from './region-detail/region-detail.component';
import { RegionDetailContainerComponent } from './region-detail-container/region-detail-container.component';
import { RegionRoutingModule } from './region-routing.module';
import { RegionListComponent } from './region-list/region-list.component';
import { CountryListForRegionComponent } from './country-list-for-region/country-list-for-region.component';
import { RegionComponent } from './region/region.component';
import { RegionLookupComponent } from './region-lookup/region-lookup.component';
import { MatControlsModule } from 'app/ngModules/mat-controls/mat-controls.module';
import { from } from 'rxjs';

@NgModule({
  declarations: [
    RegionComponent,
    RegionGridComponent,
    RegionDetailComponent,
    RegionDetailContainerComponent,
    RegionListComponent,
    RegionLookupComponent,
    CountryListForRegionComponent
  ],
  entryComponents: [RegionLookupComponent],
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
    RegionRoutingModule
  ],
  exports: [
    RegionComponent,
    RegionGridComponent,
    RegionDetailComponent,
    RegionDetailContainerComponent,
    RegionListComponent,
    RegionLookupComponent,
    CountryListForRegionComponent
  ]
})
export class RegionModule {}
