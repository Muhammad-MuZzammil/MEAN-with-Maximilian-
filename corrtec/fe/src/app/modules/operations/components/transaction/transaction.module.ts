import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { MatIconModule } from '@angular/material/icon';

import { DevExtremeModule } from 'devextreme-angular';

import { CurrencyDirectiveFunctions } from 'app/modules/common/directives/currency-directive-functions';

import { CorrLimitModule } from 'app/modules/limits/limits.module';

import { OperationCommonModule } from '../common/operation-common.module';
import { TransCollateralModule } from '../trans-collateral/trans-collateral.module';
import { TransGuarantorModule } from '../trans-guarantor/trans-guarantor.module';
import { CorrCommonModule } from '../../../common/common.module';
import { CorrSetupModule } from './../../../setup/setup.module';
import { CustomDateFormatService } from '../../../common/directives/custom-date-format.service';
import { MatControlsModule } from './../../../../ngModules/mat-controls/mat-controls.module';

import { TransactionRoutingModule } from './transaction-routing.module';

import { TransactionDetailContainerComponent } from './transaction-detail-container/transaction-detail-container.component';
import { TransactionDetailLookupComponent } from './transaction-detail-lookup/transaction-detail-lookup.component';
import { TransactionDetailComponent } from './transaction-detail/transaction-detail.component';
import { TransactionGridComponent } from './transaction-grid/transaction-grid.component';
import { TransactionLookupComponent } from './transaction-lookup/transaction-lookup.component';
import { TransactionComponent } from './transaction/transaction.component';
import { TransCollateralReadonlyComponent } from './transaction-detail-lookup/trans-collateral-readonly/trans-collateral-readonly.component';
import { TransGuarantorReadonlyComponent } from './transaction-detail-lookup/trans-guarantor-readonly/trans-guarantor-readonly.component';
import { DealCommonComponent } from '../common/deal-common.component';
import { TransactionAmendmentModule } from '../transaction-amendment/transaction-amendment.module';

@NgModule({
  declarations: [
    TransactionComponent,
    TransactionGridComponent,
    TransactionDetailComponent,
    TransactionDetailContainerComponent,
    TransactionLookupComponent,
    TransactionDetailLookupComponent,
    TransCollateralReadonlyComponent,
    TransGuarantorReadonlyComponent
  ],
  entryComponents: [
    //    ViewMoreDetailComponent
    TransactionLookupComponent,
    TransactionDetailLookupComponent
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
    TransactionRoutingModule,
    CorrSetupModule,
    TransactionAmendmentModule,
    TransCollateralModule,
    TransGuarantorModule,
    OperationCommonModule
    //LimitExcessViolationModule
  ],
  exports: [
    TransactionComponent,
    TransactionGridComponent,
    TransactionDetailComponent,
    TransactionDetailContainerComponent,
    TransCollateralReadonlyComponent,
    TransGuarantorReadonlyComponent
  ],
  providers: [CurrencyDirectiveFunctions, DealCommonComponent]
})
export class TransactionModule {}
