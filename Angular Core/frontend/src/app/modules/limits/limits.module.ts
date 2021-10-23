import { NgModule } from '@angular/core';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { DevExtremeModule } from 'devextreme-angular';
import { MatControlsModule } from 'app/ngModules/mat-controls/mat-controls.module';
import { CblimitModule } from './component/cblimit/cblimit.module';
import { CorrCommonModule } from '../common/common.module';
import { LimitsRoutingModule } from './limits-routing.module';
import { CtrylimitModule } from './component/ctryLimit/ctrylimit.module';
import { PortfoliocapsModule } from './component/portfoliocaps/portfoliocaps.module';

import { SmallAmountFacilityLimitComponent } from './component/safLimit/small-amount-facility-limit/small-amount-facility-limit.component';
import { SmallAmountFacilityLimitDetailComponent } from './component/safLimit/small-amount-facility-limit-detail/small-amount-facility-limit-detail.component';
import { SmallAmountFacilityLimitGridComponent } from './component/safLimit/small-amount-facility-limit-grid/small-amount-facility-limit-grid.component';
import { SmallAmountFacilityLimitDetailContainerComponent } from './component/safLimit/small-amount-facility-limit-detail-container/small-amount-facility-limit-detail-container.component';
import { SmallAmountFacilityLimitModule } from './component/safLimit/SmallAmountFacilityLimitModule';
import { AgreementLimitModule } from './component/agreementLimit/agreement-limit.module';

import { DrillDownLACComponent } from './component/drill-down-lac/drill-down-lac.component';
import { LacCheckComponent } from './component/limitAvailabilityCheck/lac-check/lac-check.component';
import { LimitAvailabilityCheckModule } from './component/limitAvailabilityCheck/limit-availability-check.module';
import { PortfoliocapsLookupComponent } from './component/portfoliocaps/portfoliocaps-lookup/portfoliocaps-lookup.component';
//import { LimitAndPortfoliocapDetailComponent } from './component/lac/lac.component';

@NgModule({
  declarations: [],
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
    LimitsRoutingModule,
    CblimitModule,
    CtrylimitModule,
    PortfoliocapsModule,
    SmallAmountFacilityLimitModule,
    AgreementLimitModule,
    LimitAvailabilityCheckModule
  ],

  exports: [],

  entryComponents: [],

  providers: []
})
export class CorrLimitModule {}
