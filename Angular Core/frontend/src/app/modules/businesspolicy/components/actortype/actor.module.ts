import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { DevExtremeModule } from 'devextreme-angular';
import { CorrCommonModule } from '../../../common/common.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { ActortypeRoutingModule } from './actortype-routing.module';
import { ActortypeComponent } from './actortype/actortype.component';
import { ActortypeGridComponent } from './actortype-grid/actortype-grid.component';
import { ActortypeDetailContainerComponent } from './actortype-detail-container/actortype-detail-container.component';
import { ActortypeDetailComponent } from './actortype-detail/actortype-detail.component';
import { ActortypeLookupComponent } from './actortype-lookup/actortype-lookup.component';
import { MatControlsModule } from 'app/ngModules/mat-controls/mat-controls.module';

@NgModule({
  declarations: [
    ActortypeComponent,
    ActortypeGridComponent,
    ActortypeDetailContainerComponent,
    ActortypeDetailComponent,
    ActortypeLookupComponent
  ],
  entryComponents: [ActortypeLookupComponent],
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
    ActortypeRoutingModule
  ],
  exports: [
    ActortypeComponent,
    ActortypeGridComponent,
    ActortypeDetailContainerComponent,
    ActortypeDetailComponent
  ]
})
export class ActortypeModule {}
