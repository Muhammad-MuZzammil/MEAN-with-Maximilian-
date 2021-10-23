import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { GeneratedReportsRoutingModule } from './generated-reports-routing.module';
import { DevExtremeModule } from 'devextreme-angular';
import { MatControlsModule } from 'app/ngModules/mat-controls/mat-controls.module';
import { CorrCommonModule } from 'app/modules/common/common.module';
import { UserGeneratedReportsComponent } from './user-generated-reports/user-generated-reports.component';
import { UserGeneratedReportsContainerComponent } from './user-generated-reports-container/user-generated-reports-container.component';

@NgModule({
  declarations: [
    UserGeneratedReportsComponent,
    UserGeneratedReportsContainerComponent
  ],
  imports: [
    CommonModule,
    GeneratedReportsRoutingModule,

    /**** Third Party Controls ******/
    DevExtremeModule,
    MatControlsModule,
    /**** CorrTec ******/
    CorrCommonModule
  ],
  exports: [
    UserGeneratedReportsComponent,
    UserGeneratedReportsContainerComponent
  ]
})
export class GeneratedReportsModule {}
