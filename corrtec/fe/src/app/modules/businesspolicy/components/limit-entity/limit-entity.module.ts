import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { DevExtremeModule } from 'devextreme-angular';
import { CorrCommonModule } from '../../../common/common.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';

import { MatControlsModule } from 'app/ngModules/mat-controls/mat-controls.module';
import { LimitEntityComponent } from './limit-entity/limit-entity.component';
import { LimitEntityDetailComponent } from './limit-entity-detail/limit-entity-detail.component';
import { LimitEntityDetailContainerComponent } from './limit-entity-detail-container/limit-entity-detail-container.component';
import { LimitEntityGridComponent } from './limit-entity-grid/limit-entity-grid.component';
import { LimitEntityRoutingModule } from './limit-entity-routing.module';
import { LimitEntityLookupComponent } from './limit-entity-lookup/limit-entity-lookup.component';

@NgModule({
  declarations: [
    LimitEntityComponent,
    LimitEntityDetailComponent,
    LimitEntityDetailContainerComponent,
    LimitEntityGridComponent,
    LimitEntityLookupComponent
  ],
  entryComponents: [LimitEntityLookupComponent],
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
    LimitEntityRoutingModule
  ],
  exports: [
    LimitEntityComponent,
    LimitEntityDetailComponent,
    LimitEntityDetailContainerComponent,
    LimitEntityGridComponent
  ]
})
export class LimitEntityModule {}
