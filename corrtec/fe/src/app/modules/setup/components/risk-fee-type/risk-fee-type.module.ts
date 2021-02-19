import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RiskFeeTypeComponent } from './risk-fee-type/risk-fee-type.component';
import { RiskFeeTypeGridComponent } from './risk-fee-type-grid/risk-fee-type-grid.component';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { DevExtremeModule } from 'devextreme-angular';
import { CorrCommonModule } from '../../../common/common.module';
import { RiskFeeTypeRoutingModule } from './risk-fee-type-routing.module';
import { RiskFeeTypeListComponent } from './risk-fee-type-list/risk-fee-type-list.component';
import { RiskFeeTypeLookupComponent } from './risk-fee-type-lookup/risk-fee-type-lookup.component';
import { RiskFeeTypeDetailContainerComponent } from './risk-fee-type-detail-container/risk-fee-type-detail-container.component';
import { RiskFeeTypeDetailComponent } from './risk-fee-type-detail/risk-fee-type-detail.component';
import { MatIconModule } from '@angular/material/icon';

@NgModule({
  declarations: [
    RiskFeeTypeComponent,
    RiskFeeTypeGridComponent,
    RiskFeeTypeListComponent,
    RiskFeeTypeLookupComponent,
    RiskFeeTypeDetailContainerComponent,
    RiskFeeTypeDetailComponent
  ],

  entryComponents: [RiskFeeTypeLookupComponent, RiskFeeTypeListComponent],

  imports: [
    /**** Angular ******/
    CommonModule,
    FormsModule,
    ReactiveFormsModule,
    MatIconModule,
    CorrCommonModule,
    /**** Third Party Controls ******/
    DevExtremeModule,

    /**** CorrTec ******/
    CorrCommonModule,
    RiskFeeTypeRoutingModule
  ],

  exports: [
    RiskFeeTypeComponent,
    RiskFeeTypeGridComponent,
    RiskFeeTypeLookupComponent,
    RiskFeeTypeListComponent
  ]
})
export class RiskFeeTypeModule {}
