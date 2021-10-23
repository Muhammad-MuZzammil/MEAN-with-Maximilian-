import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { DevExtremeModule } from 'devextreme-angular';
import { CorrCommonModule } from '../../../common/common.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';

import { MatControlsModule } from 'app/ngModules/mat-controls/mat-controls.module';
import { LimitCategoryComponent } from './limit-category/limit-category.component';
import { LimitCategoryDetailComponent } from './limit-category-detail/limit-category-detail.component';
import { LimitCategoryDetailContainerComponent } from './limit-category-detail-container/limit-category-detail-container.component';
import { LimitCategoryGridComponent } from './limit-category-grid/limit-category-grid.component';
import { LimitCategoryRoutingModule } from './limit-category-routing.module';
import { LimitCategoryLookupComponent } from './limit-category-lookup/limit-category-lookup.component';

@NgModule({
  declarations: [
    LimitCategoryComponent,
    LimitCategoryDetailComponent,
    LimitCategoryDetailContainerComponent,
    LimitCategoryGridComponent,
    LimitCategoryLookupComponent
  ],
  entryComponents: [LimitCategoryLookupComponent],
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
    LimitCategoryRoutingModule
  ],
  exports: [
    LimitCategoryDetailComponent,
    LimitCategoryDetailContainerComponent,
    LimitCategoryGridComponent
  ]
})
export class LimitCategoryModule {}
