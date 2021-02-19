import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { DevExtremeModule } from 'devextreme-angular';
import { CorrCommonModule } from '../../../common/common.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';

import { MatControlsModule } from 'app/ngModules/mat-controls/mat-controls.module';
import { LimitHierarchyComponent } from './limit-hierarchy/limit-hierarchy.component';
import { LimitHierarchyDetailComponent } from './limit-hierarchy-detail/limit-hierarchy-detail.component';
import { LimitHierarchyDetailContainerComponent } from './limit-hierarchy-detail-container/limit-hierarchy-detail-container.component';
import { LimitHierarchyGridComponent } from './limit-hierarchy-grid/limit-hierarchy-grid.component';
import { LimitHierarchyRoutingModule } from './limit-hierarchy-routing.module';

@NgModule({
  declarations: [
    LimitHierarchyComponent,
    LimitHierarchyDetailComponent,
    LimitHierarchyDetailContainerComponent,
    LimitHierarchyGridComponent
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
    LimitHierarchyRoutingModule
  ],
  exports: [
    LimitHierarchyDetailComponent,
    LimitHierarchyDetailContainerComponent,
    LimitHierarchyGridComponent
  ]
})
export class LimitHierarchyModule {}
