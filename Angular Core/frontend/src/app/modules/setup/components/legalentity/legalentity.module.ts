import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { DevExtremeModule } from 'devextreme-angular';
import { CorrCommonModule } from '../../../common/common.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { LegalentityComponent } from './legalentity/legalentity.component';
import { LegalentityGridComponent } from './legalentity-grid/legalentity-grid.component';
import { LegalentityDetailComponent } from './legalentity-detail/legalentity-detail.component';
import { LegalentityDetailContainerComponent } from './legalentity-detail-container/legalentity-detail-container.component';
import { LegalentityRoutingModule } from './legalentity-routing.module';
import { LegalentityLookupComponent } from './legalentity-lookup/legalentity-lookup.component';
import { MatControlsModule } from 'app/ngModules/mat-controls/mat-controls.module';

@NgModule({
  declarations: [
    LegalentityComponent,
    LegalentityGridComponent,
    LegalentityDetailComponent,
    LegalentityDetailContainerComponent,
    // LgdListComponent,
    // LgdLookupComponent,
    LegalentityLookupComponent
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
    LegalentityRoutingModule
  ],
  entryComponents: [LegalentityLookupComponent],
  exports: [
    LegalentityComponent,
    LegalentityGridComponent,
    LegalentityDetailComponent,
    LegalentityDetailContainerComponent
    // LgdListComponent,
    // LgdLookupComponent,
  ]
})
export class LegalentityModule {}
