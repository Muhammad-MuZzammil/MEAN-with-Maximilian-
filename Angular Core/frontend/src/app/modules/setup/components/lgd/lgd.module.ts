import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { DevExtremeModule } from 'devextreme-angular';
import { CorrCommonModule } from '../../../common/common.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { LgdComponent } from './lgd/lgd.component';
import { LgdGridComponent } from './lgd-grid/lgd-grid.component';
import { LgdDetailComponent } from './lgd-detail/lgd-detail.component';
import { LgdDetailContainerComponent } from './lgd-detail-container/lgd-detail-container.component';
import { LgdRoutingModule } from './lgd-routing.module';
import { LgdLookupComponent } from './lgd-lookup/lgd-lookup.component';
import { MatControlsModule } from 'app/ngModules/mat-controls/mat-controls.module';

@NgModule({
  declarations: [
    LgdComponent,
    LgdGridComponent,
    LgdDetailComponent,
    LgdDetailContainerComponent,
    LgdLookupComponent
    // LgdListComponent,
    // LgdLookupComponent,
  ],

  entryComponents: [LgdLookupComponent],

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
    LgdRoutingModule
  ],

  exports: [
    LgdComponent,
    LgdGridComponent,
    LgdDetailComponent,
    LgdDetailContainerComponent,
    LgdLookupComponent
    // LgdListComponent,
    // LgdLookupComponent,
  ]
})
export class LgdModule {}
