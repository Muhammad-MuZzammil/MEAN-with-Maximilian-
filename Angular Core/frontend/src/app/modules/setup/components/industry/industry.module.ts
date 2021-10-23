import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { DevExtremeModule } from 'devextreme-angular';
import { CorrCommonModule } from '../../../common/common.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { IndustryComponent } from './industry/industry.component';
import { IndustryGridComponent } from './industry-grid/industry-grid.component';
//import { IndustryDetailComponent } from './industry-detail/industry-detail.component';
//import { IndustryDetailContainerComponent } from './industry-detail-container/industry-detail-container.component';
import { IndustryRoutingModule } from './industry-routing.module';
import { IndustryDetailContainerComponent } from './industry-detail-container/industry-detail-container.component';
import { IndustryDetailComponent } from './industry-detail/industry-detail.component';
import { MatControlsModule } from 'app/ngModules/mat-controls/mat-controls.module';
import { IndustryLookupComponent } from './industry-lookup/industry-lookup.component';

@NgModule({
  declarations: [
    IndustryComponent,
    IndustryGridComponent,
    IndustryDetailContainerComponent,
    IndustryDetailComponent,
    IndustryLookupComponent
  ],

  entryComponents: [IndustryLookupComponent],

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
    IndustryRoutingModule
  ],
  exports: [
    IndustryComponent,
    IndustryGridComponent,
    IndustryDetailContainerComponent,
    IndustryDetailComponent,
    IndustryLookupComponent
  ]
})
export class IndustryModule {}
