import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { DevExtremeModule } from 'devextreme-angular';
import { CorrCommonModule } from '../../../common/common.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { ClientTypeComponent } from './client-type/client-type.component';
import { ClientTypeGridComponent } from './clienttype-grid/client-type-grid.component';
import { ClientTypeDetailComponent } from './client-type-detail/client-type-detail.component';
import { ClientTypeDetailContainerComponent } from './client-type-detail-container/client-type-detail-container.component';
import { ClientTypeRoutingModule } from './client-type-routing.module';
import { MatControlsModule } from 'app/ngModules/mat-controls/mat-controls.module';
import { ClientTypeLookupComponent } from './client-type-lookup/client-type-lookup.component';

@NgModule({
  declarations: [
    ClientTypeComponent,
    ClientTypeGridComponent,
    ClientTypeDetailComponent,
    ClientTypeDetailContainerComponent,
    ClientTypeLookupComponent
  ],

  entryComponents: [ClientTypeLookupComponent],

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
    ClientTypeRoutingModule
  ],
  exports: [
    ClientTypeComponent,
    ClientTypeGridComponent,
    ClientTypeDetailComponent,
    ClientTypeDetailContainerComponent,
    ClientTypeLookupComponent
  ]
})
export class ClientTypeModule {}
