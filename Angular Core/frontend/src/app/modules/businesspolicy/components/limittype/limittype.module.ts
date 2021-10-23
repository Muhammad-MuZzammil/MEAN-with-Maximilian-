import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { DevExtremeModule } from 'devextreme-angular';
import { CorrCommonModule } from '../../../common/common.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { LimittypeComponent } from './limittype/limittype.component';
import { LimittypeGridComponent } from './limittype-grid/limittype-grid.component';
import { LimittypeDetailContainerComponent } from './limittype-detail-container/limittype-detail-container.component';
import { LimittypeDetailComponent } from './limittype-detail/limittype-detail.component';
import { LimittypeRoutingModule } from './limittype-routing.module';
import { MatControlsModule } from 'app/ngModules/mat-controls/mat-controls.module';
import { LimittypeLookupComponent } from './limittype-lookup/limittype-lookup.component';

@NgModule({
  declarations: [
    LimittypeComponent,
    LimittypeGridComponent,
    LimittypeDetailComponent,
    LimittypeDetailContainerComponent,
    LimittypeLookupComponent
    // ApplicantListComponent
    // ApplicantLookupComponent
  ],
  entryComponents: [LimittypeLookupComponent],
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
    LimittypeRoutingModule
  ],
  exports: [
    LimittypeComponent,
    LimittypeGridComponent,
    LimittypeDetailComponent,
    LimittypeDetailContainerComponent
    // ApplicantListComponent,
    // ApplicantLookupComponent,
  ]
})
export class LimittypeModule {}
