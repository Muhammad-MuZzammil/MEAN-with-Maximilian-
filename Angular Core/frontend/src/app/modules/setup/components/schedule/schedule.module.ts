import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ScheduleComponent } from './schedule/schedule.component';
import { ScheduleDetailComponent } from './schedule-detail/schedule-detail.component';
import { ScheduleGridComponent } from './schedule-grid/schedule-grid.component';
import { ScheduleDetailContainerComponent } from './schedule-detail-container/schedule-detail-container.component';
import { ScheduleProcessLookupComponent } from './schedule-process-lookup/schedule-process-lookup.component';
import { ScheduleRoutingModule } from './schedule-routing.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { DevExtremeModule } from 'devextreme-angular';
import { MatControlsModule } from 'app/ngModules/mat-controls/mat-controls.module';
import { CorrCommonModule } from 'app/modules/common/common.module';

@NgModule({
  declarations: [
    ScheduleComponent,
    ScheduleDetailComponent,
    ScheduleGridComponent,
    ScheduleDetailContainerComponent,
    ScheduleProcessLookupComponent
  ],

  entryComponents: [ScheduleProcessLookupComponent],

  imports: [
    CommonModule,
    FormsModule,
    ReactiveFormsModule,

    /**** Third Party Controls ******/
    DevExtremeModule,
    MatControlsModule,
    /**** CorrTec ******/
    CorrCommonModule,
    ScheduleRoutingModule
  ],
  exports: [
    ScheduleComponent,
    ScheduleGridComponent,
    ScheduleDetailComponent,
    ScheduleDetailContainerComponent,
    ScheduleProcessLookupComponent
  ]
})
export class ScheduleModule {}
