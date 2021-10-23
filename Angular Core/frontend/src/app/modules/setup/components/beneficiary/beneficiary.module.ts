import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { DevExtremeModule } from 'devextreme-angular';
import { CorrCommonModule } from '../../../common/common.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { BeneficiaryComponent } from './beneficiary/beneficiary.component';
import { BeneficiaryGridComponent } from './beneficiary-grid/beneficiary-grid.component';
import { BeneficiaryDetailComponent } from './beneficiary-detail/beneficiary-detail.component';
import { BeneficiaryDetailContainerComponent } from './beneficiary-detail-container/beneficiary-detail-container.component';
import { BeneficiaryRoutingModule } from './beneficiary-routing.module';
import { MatControlsModule } from 'app/ngModules/mat-controls/mat-controls.module';
import { BeneficiaryLookupComponent } from './beneficiary-lookup/beneficiary-lookup.component';

@NgModule({
  declarations: [
    BeneficiaryComponent,
    BeneficiaryGridComponent,
    BeneficiaryDetailComponent,
    BeneficiaryDetailContainerComponent,
    BeneficiaryLookupComponent
  ],

  entryComponents: [BeneficiaryLookupComponent],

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
    BeneficiaryRoutingModule
  ],

  exports: [
    BeneficiaryComponent,
    BeneficiaryGridComponent,
    BeneficiaryDetailComponent,
    BeneficiaryDetailContainerComponent,
    BeneficiaryLookupComponent
  ]
})
export class BeneficiaryModule {}
