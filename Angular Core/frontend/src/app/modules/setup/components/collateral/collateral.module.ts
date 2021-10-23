import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { DevExtremeModule } from 'devextreme-angular';
import { CorrCommonModule } from '../../../common/common.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { CollateralComponent } from './collateral/collateral.component';
import { CollateralGridComponent } from './collateral-grid/collateral-grid.component';
import { CollateralDetailContainerComponent } from './collateral-detail-container/collateral-detail-container.component';
import { CollateralDetailComponent } from './collateral-detail/collateral-detail.component';
import { CollateralRoutingModule } from './collateral-routing.module';
import { MatControlsModule } from 'app/ngModules/mat-controls/mat-controls.module';
import { CollateralLookupComponent } from './collateral-lookup/collateral-lookup.component';

@NgModule({
  declarations: [
    CollateralComponent,
    CollateralGridComponent,
    CollateralDetailComponent,
    CollateralDetailContainerComponent,
    CollateralLookupComponent
    // GoodsListComponent,
    // GoodsLookupComponent,
  ],

  entryComponents: [CollateralLookupComponent],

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
    CollateralRoutingModule
  ],
  exports: [
    CollateralComponent,
    CollateralGridComponent,
    CollateralDetailComponent,
    CollateralDetailContainerComponent,
    CollateralLookupComponent
    // GoodsListComponent,
    // GoodsLookupComponent,
  ]
})
export class CollateralModule {}
