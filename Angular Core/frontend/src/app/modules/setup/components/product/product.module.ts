import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ProductGridComponent } from './product-grid/product-grid.component';
import { ProductComponent } from 'app/modules/setup/components/product/product/product.component';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { DevExtremeModule } from 'devextreme-angular';
import { CorrCommonModule } from '../../../common/common.module';
import { ProductRoutingModule } from './product-routing.module';
import { ProductDetailContainerComponent } from './product-detail-container/product-detail-container.component';
import { ProductDetailComponent } from './product-detail/product-detail.component';
import { FeePriorityComponent } from './fee-priority/fee-priority.component';
import { MatIconModule } from '@angular/material/icon';
import { ApplicableFeeComponent } from './applicable-fee/applicable-fee.component';
import { ProductLookupComponent } from './product-lookup/product-lookup.component';

@NgModule({
  declarations: [
    ProductComponent,
    ProductGridComponent,
    ProductDetailContainerComponent,
    ProductDetailComponent,
    ProductLookupComponent,
    FeePriorityComponent,
    ApplicableFeeComponent
  ],

  entryComponents: [FeePriorityComponent, ProductLookupComponent],
  imports: [
    /**** Angular ******/
    CommonModule,
    FormsModule,
    ReactiveFormsModule,
    MatIconModule,
    /**** Third Party Controls ******/
    DevExtremeModule,

    /**** CorrTec ******/
    CorrCommonModule,
    ProductRoutingModule
  ],

  exports: [
    ProductComponent,
    ProductGridComponent,
    ProductDetailContainerComponent,
    ProductDetailComponent,
    ProductLookupComponent,
    FeePriorityComponent
  ]
})
export class ProductModule {}
