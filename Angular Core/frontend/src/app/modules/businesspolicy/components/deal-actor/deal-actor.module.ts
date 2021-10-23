import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { DevExtremeModule } from 'devextreme-angular';
import { CorrCommonModule } from '../../../common/common.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';

import { DealActorDetailComponent } from './deal-actor-detail/deal-actor-detail.component';
import { DealActorDetailContainerComponent } from './deal-actor-detail-container/deal-actor-detail-container.component';
import { DealActorGridComponent } from './deal-actor-grid/deal-actor-grid.component';
import { DealActorRoutingModule } from './deal-actor-routing.module';
import { MatControlsModule } from 'app/ngModules/mat-controls/mat-controls.module';
import { DealActorComponent } from './deal-actor/deal-actor.component';

@NgModule({
  declarations: [
    DealActorComponent,
    DealActorDetailComponent,
    DealActorDetailContainerComponent,
    DealActorGridComponent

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
    DealActorRoutingModule
  ],
  exports: [
    DealActorDetailComponent,
    DealActorDetailContainerComponent,
    DealActorGridComponent
  ]
})
export class DealActorModule {}
