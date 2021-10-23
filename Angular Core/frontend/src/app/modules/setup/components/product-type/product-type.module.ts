import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { DevExtremeModule } from 'devextreme-angular';
import { CorrCommonModule } from '../../../common/common.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { ProductTypeDetailContainerComponent } from './product-type-detail-container/product-type-detail-container.component';
import { ProductTypeGridComponent } from './product-type-grid/product-type-grid.component';
import { ProductTypeComponent } from './product-type/product-type.component';
import { ProductTypeDetailComponent } from './product-type-detail/product-type-detail.component';
import { ProductTypeRoutingModule } from './product-type-routing.module';
import { ProductTypeLookupComponent } from './product-type-lookup/product-type-lookup.component';
import { MatControlsModule } from 'app/ngModules/mat-controls/mat-controls.module';

@NgModule({
  declarations: [
    ProductTypeComponent,
    ProductTypeGridComponent,
    ProductTypeDetailComponent,
    ProductTypeDetailContainerComponent,
    ProductTypeLookupComponent
    // LgdListComponent,
    // LgdLookupComponent,
  ],

  entryComponents: [ProductTypeLookupComponent],

  imports: [
    /**** Angular ******/
    CommonModule,
    FormsModule,

    /**** Third Party Controls ******/
    DevExtremeModule,
    MatControlsModule,

    /**** CorrTec ******/
    CorrCommonModule,
    ProductTypeRoutingModule,
    ReactiveFormsModule
  ],
  exports: [
    ProductTypeComponent,
    ProductTypeGridComponent,
    ProductTypeDetailComponent,
    ProductTypeDetailContainerComponent,
    ProductTypeLookupComponent
    // LgdListComponent,
    // LgdLookupComponent,
  ]
})
export class ProductTypeModule {}
