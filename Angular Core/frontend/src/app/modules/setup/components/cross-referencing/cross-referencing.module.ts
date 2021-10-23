import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { CrossReferencingComponent } from './cross-referencing/cross-referencing.component';
import { CrossReferencingListComponent } from './cross-referencing-list/cross-referencing-list.component';
import { FormsModule } from '@angular/forms';
import { DevExtremeModule } from 'devextreme-angular';
import { CorrCommonModule } from '../../../common/common.module';
import { ProductRoutingModule } from '../product/product-routing.module';
import { MatControlsModule } from 'app/ngModules/mat-controls/mat-controls.module';

@NgModule({
  declarations: [CrossReferencingComponent, CrossReferencingListComponent],

  entryComponents: [],

  imports: [
    /**** Angular ******/
    CommonModule,
    FormsModule,

    /**** Third Party Controls ******/
    DevExtremeModule,
    MatControlsModule,

    /**** CorrTec ******/
    CorrCommonModule,
    ProductRoutingModule
  ],

  exports: [CrossReferencingComponent, CrossReferencingListComponent]
})
export class CrossReferencingModule {}
