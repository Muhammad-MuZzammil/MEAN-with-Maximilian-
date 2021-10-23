import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { CountryGridComponent } from './country-grid/country-grid.component';
import { CountryDetailComponent } from './country-detail/country-detail.component';
import { CountryDetailContainerComponent } from './country-detail-container/country-detail-container.component';
import { RegionGridComponent } from '../region/region-grid/region-grid.component';
import { CountryRoutingModule } from './country-routing.module';
import { DevExtremeModule } from 'devextreme-angular';
import { CorrCommonModule } from '../../../common/common.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { CountryComponent } from './country/country.component';
import { CountryLookupComponent } from './country-lookup/country-lookup.component';
import { CountryListComponent } from './country-list/country-list.component';
import { MatControlsModule } from 'app/ngModules/mat-controls/mat-controls.module';

@NgModule({
  declarations: [
    CountryComponent,
    CountryGridComponent,
    CountryDetailComponent,
    CountryDetailContainerComponent,
    CountryLookupComponent,
    CountryListComponent
  ],
  entryComponents: [CountryLookupComponent],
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
    CountryRoutingModule
  ],
  exports: [
    CountryComponent,
    CountryGridComponent,
    CountryDetailComponent,
    CountryDetailContainerComponent
  ]
})
export class CountryModule {}
