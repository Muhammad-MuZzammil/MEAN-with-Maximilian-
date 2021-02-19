import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { DevExtremeModule } from 'devextreme-angular';
import { CorrCommonModule } from '../../../common/common.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { SystemParametersComponent } from './system-parameters/system-parameters.component';
import { SystemParametersDetailComponent } from './system-parameters-detail/system-parameters-detail.component';
import { SystemParametersDetailContainerComponent } from './system-parameters-detail-container/system-parameters-detail-container.component';
import { SystemParametersRoutingModule } from './system-parameters-routing.module';

@NgModule({
  declarations: [
    SystemParametersComponent,
    SystemParametersDetailComponent,
    SystemParametersDetailContainerComponent
  ],
  imports: [
    /**** Angular ******/
    CommonModule,
    CorrCommonModule,
    FormsModule,
    ReactiveFormsModule,

    /**** Third Party Controls ******/
    DevExtremeModule,

    /**** CorrTec ******/

    SystemParametersRoutingModule
  ],
  exports: [
    //SystemParametersComponent,
    SystemParametersDetailComponent,
    SystemParametersDetailContainerComponent
  ]
})
export class SystemParametersModule {}
