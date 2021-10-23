import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { MatIconModule } from '@angular/material/icon';

import { DevExtremeModule } from 'devextreme-angular';

import { CurrencyDirectiveFunctions } from 'app/modules/common/directives/currency-directive-functions';

import { OperationCommonModule } from '../common/operation-common.module';
import { CorrCommonModule } from '../../../common/common.module';
import { CorrSetupModule } from './../../../setup/setup.module';

import { MatControlsModule } from './../../../../ngModules/mat-controls/mat-controls.module';

import { DealCommonComponent } from '../common/deal-common.component';
import { TransactionAmendmentComponent } from './transaction-amendment/transaction-amendment.component';
import { TransactionAmendmentGridComponent } from './transaction-amendment-grid/transaction-amendment-grid-component';
import { TransactionAmendmentDetailContainerComponent } from './transaction-amendment-detail-container/transaction-amendment-detail-container.component';
import { TransactionAmendmentRoutingModule } from './transaction-amendment-routing.module';
import { TransactionAmendmentDetailComponent } from './transaction-amendment-detail/transaction-amendment-detail-component';
import { TransactionLookupComponent } from '../transaction/transaction-lookup/transaction-lookup.component';
import { TransactionDetailLookupComponent } from '../transaction/transaction-detail-lookup/transaction-detail-lookup.component';
import { TransCollateralReadonlyComponent } from '../transaction/transaction-detail-lookup/trans-collateral-readonly/trans-collateral-readonly.component';
import { TransGuarantorReadonlyComponent } from '../transaction/transaction-detail-lookup/trans-guarantor-readonly/trans-guarantor-readonly.component';
import { TransactionAmendCollateralModule } from '../transaction-amend-collateral/transaction-amend-collateral.module';
import { TransactionAmendGuarantorModule } from '../transaction-amend-guarantor/transaction-amend-gurantor.module';
import { TransactionAmendmentLookupComponent } from './transaction-amendment-lookup/transaction-amendment-lookup.component';
import { TransactionAmendmentDetailLookupComponent } from './transaction-amendment-detail-lookup/transaction-amendment-detail-lookup.component';
import { AmendmentEffectsLookupComponent } from '../common/amendment-effects-lookup/amendment-effects-lookup.component';

@NgModule({
  declarations: [
    TransactionAmendmentComponent,
    TransactionAmendmentGridComponent,
    TransactionAmendmentDetailComponent,
    TransactionAmendmentDetailContainerComponent,
    TransactionAmendmentLookupComponent,
    TransactionAmendmentDetailLookupComponent,
    AmendmentEffectsLookupComponent
  ],
  entryComponents: [
    TransactionAmendmentLookupComponent,
    TransactionAmendmentDetailLookupComponent,
    AmendmentEffectsLookupComponent
  ],
  imports: [
    /**** Angular ******/
    CommonModule,
    FormsModule,
    ReactiveFormsModule,
    MatIconModule,
    /**** Third Party Controls ******/
    DevExtremeModule,
    MatControlsModule,
    /**** CorrTec ******/
    CorrCommonModule,
    TransactionAmendmentRoutingModule,
    CorrSetupModule,
    TransactionAmendCollateralModule,
    TransactionAmendGuarantorModule,
    OperationCommonModule
  ],
  exports: [
    TransactionAmendmentComponent,
    TransactionAmendmentGridComponent,
    TransactionAmendmentDetailComponent,
    TransactionAmendmentDetailContainerComponent,
    TransactionAmendmentLookupComponent,
    TransactionAmendmentDetailLookupComponent,
    AmendmentEffectsLookupComponent
  ],
  providers: [CurrencyDirectiveFunctions, DealCommonComponent]
})
export class TransactionAmendmentModule {}
