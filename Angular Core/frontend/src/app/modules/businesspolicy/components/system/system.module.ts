import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { DevExtremeModule } from 'devextreme-angular';
import { CorrCommonModule } from '../../../common/common.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { SystemGridComponent } from './system-grid/system-grid.component';
import { SystemComponent } from './system/system.component';
import { SystemDetailContainerComponent } from './system-detail-container/system-detail-container.component';
import { SystemDetailComponent } from './system-detail/system-detail.component';
import { SystemRoutingModule } from './system-routing.module';
import { MatControlsModule } from 'app/ngModules/mat-controls/mat-controls.module';
import { SystemLookupComponent } from './system-lookup/system-lookup.component';
@NgModule({
  declarations: [
    SystemComponent,
    SystemGridComponent,
    SystemDetailContainerComponent,
    SystemDetailComponent,
    SystemLookupComponent
  ],
  entryComponents: [SystemLookupComponent],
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
    SystemRoutingModule
  ],
  exports: [
    SystemComponent,
    SystemGridComponent,
    SystemDetailContainerComponent,
    SystemDetailComponent
  ]
})
export class SystemModule {}
