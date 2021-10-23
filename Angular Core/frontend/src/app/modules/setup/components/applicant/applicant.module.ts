import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { DevExtremeModule } from 'devextreme-angular';
import { CorrCommonModule } from '../../../common/common.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { ApplicantComponent } from './applicant/applicant.component';
import { ApplicantGridComponent } from './applicant-grid/applicant-grid.component';
import { ApplicantDetailContainerComponent } from './applicant-detail-container/applicant-detail-container.component';
import { ApplicantDetailComponent } from './applicant-detail/applicant-detail.component';
import { ApplicantRoutingModule } from './applicant-routing.module';
import { MatControlsModule } from 'app/ngModules/mat-controls/mat-controls.module';
import { ApplicantLookupComponent } from './applicant-lookup/applicant-lookup.component';

@NgModule({
  declarations: [
    ApplicantComponent,
    ApplicantGridComponent,
    ApplicantDetailComponent,
    ApplicantDetailContainerComponent,
    ApplicantLookupComponent
    // ApplicantListComponent
  ],

  entryComponents: [ApplicantLookupComponent],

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
    ApplicantRoutingModule
  ],
  exports: [
    ApplicantComponent,
    ApplicantGridComponent,
    ApplicantDetailComponent,
    ApplicantDetailContainerComponent,
    ApplicantLookupComponent
    // ApplicantListComponent,
  ]
})
export class ApplicantModule {}
