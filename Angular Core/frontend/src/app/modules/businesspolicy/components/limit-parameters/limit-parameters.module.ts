import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { DevExtremeModule } from 'devextreme-angular';
import { CorrCommonModule } from '../../../common/common.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { LimitParametersComponent } from './limit-parameters/limit-parameters.component';
import { LimitParametersDetailComponent } from './limit-parameters-detail/limit-parameters-detail.component';
import { LimitParametersDetailContainerComponent } from './limit-parameters-detail-container/limit-parameters-detail-container.component';
import { LimitParametersRoutingModule } from './limit-parameters-routing.module';
import { MatControlsModule } from 'app/ngModules/mat-controls/mat-controls.module';

@NgModule({
  declarations: [
    LimitParametersComponent,
    LimitParametersDetailComponent,
    LimitParametersDetailContainerComponent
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
    LimitParametersRoutingModule
  ],
  exports: [
     LimitParametersDetailComponent,
     LimitParametersDetailContainerComponent
 
  ]
})
export class LimitParametersModule {}
