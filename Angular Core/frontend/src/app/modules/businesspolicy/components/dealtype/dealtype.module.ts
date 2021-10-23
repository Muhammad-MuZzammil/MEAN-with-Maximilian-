import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { DevExtremeModule } from 'devextreme-angular';
import { CorrCommonModule } from '../../../common/common.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';

import { MatControlsModule } from 'app/ngModules/mat-controls/mat-controls.module';
import { DealtypeComponent } from './dealtype/dealtype.component';
import { DealtypeDetailComponent } from './dealtype-detail/dealtype-detail.component';
import { DealtypeDetailContainerComponent } from './dealtype-detail-container/dealtype-detail-container.component';
import { DealtypeGridComponent } from './dealtype-grid/dealtype-grid.component';
import { DealtypeRoutingModule } from './dealtype-routing.module';
import { DealtypeLookupComponent } from './dealtype-lookup/dealtype-lookup.component';

@NgModule({
  declarations: [
    DealtypeComponent,
    DealtypeDetailComponent,
    DealtypeDetailContainerComponent,
    DealtypeGridComponent,
    DealtypeLookupComponent
  ],
  entryComponents: [DealtypeLookupComponent],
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
    DealtypeRoutingModule
  ],
  exports: [
    DealtypeDetailComponent,
    DealtypeDetailContainerComponent,
    DealtypeGridComponent
  ]
})
export class DealtypeModule {}
