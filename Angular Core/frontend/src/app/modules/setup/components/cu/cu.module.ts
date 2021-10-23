import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { DevExtremeModule } from 'devextreme-angular';
import { CorrCommonModule } from '../../../common/common.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { CuComponent } from './cu/cu.component';
import { CuGridComponent } from './cu-grid/cu-grid.component';
import { CuDetailComponent } from './cu-detail/cu-detail.component';
import { CuDetailContainerComponent } from './cu-detail-container/cu-detail-container.component';
import { CuRoutingModule } from './cu-routing.module';
import { CuLookupComponent } from './cu-lookup/cu-lookup.component';
import { MatControlsModule } from 'app/ngModules/mat-controls/mat-controls.module';

@NgModule({
  declarations: [
    CuComponent,
    CuGridComponent,
    CuDetailComponent,
    CuDetailContainerComponent,
    CuLookupComponent
    // CuListComponent,
    // CuLookupComponent,
  ],

  entryComponents: [CuLookupComponent],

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
    CuRoutingModule
  ],

  exports: [
    CuComponent,
    CuGridComponent,
    CuDetailComponent,
    CuDetailContainerComponent,
    CuLookupComponent
    // CuListComponent,
    // CuLookupComponent,
  ]
})
export class CuModule {}
