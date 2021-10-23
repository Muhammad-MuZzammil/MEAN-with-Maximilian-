import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { DevExtremeModule } from 'devextreme-angular';
import { CorrCommonModule } from '../../../common/common.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { GoodsComponent } from './goods/goods.component';
import { GoodsGridComponent } from './goods-grid/goods-grid.component';
import { GoodsDetailComponent } from './goods-detail/goods-detail.component';
import { GoodsDetailContainerComponent } from './goods-detail-container/goods-detail-container.component';
import { GoodsRoutingModule } from './goods-routing.module';
import { MatControlsModule } from 'app/ngModules/mat-controls/mat-controls.module';
import { GoodsLookupComponent } from './goods-lookup/goods-lookup.component';

@NgModule({
  declarations: [
    GoodsComponent,
    GoodsGridComponent,
    GoodsDetailComponent,
    GoodsDetailContainerComponent,
    GoodsLookupComponent
    //GoodsListComponent,
  ],

  entryComponents: [GoodsLookupComponent],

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
    GoodsRoutingModule
  ],
  exports: [
    GoodsComponent,
    GoodsGridComponent,
    GoodsDetailComponent,
    GoodsDetailContainerComponent,
    GoodsLookupComponent
    //GoodsListComponent,
  ]
})
export class GoodsModule {}
