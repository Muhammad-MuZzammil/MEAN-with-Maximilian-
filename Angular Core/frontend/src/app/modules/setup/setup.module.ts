import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { CorrCommonModule } from '../common/common.module';
// import { ProductService } from './services/product.service';
import { SetupRoutingModule } from './setup-routing.module';
import { DevExtremeModule } from '../../ngModules/devextreme/devextreme.module';
import { CountryModule } from './components/country/country.module';
// import { CountryMatModule } from './components/country-mat/country-mat.module';
// import { CountryMatComponent } from './components/country-mat/country-mat/country-mat.component';
import { RegionModule } from './components/region/region.module';

import { CurrencyModule } from './components/currency/currency.module';
import { SetupLogComponent } from './components/log/setup-log/setup-log.component';

import { LgdModule } from './components/lgd/lgd.module';
import { RiskRatingTierModule } from './components/riskratingtier/riskratingtier.module';
import { LegalentityModule } from './components/legalentity/legalentity.module';
import { SectorModule } from './components/sector/sector.module';
import { ClientTypeModule } from './components/client-type/client-type.module';
import { GoodsModule } from './components/goods/goods.module';
import { CounterPartyTypeModule } from './components/counterparty-type/counterparty-type.module';
import { IndustryModule } from './components/industry/industry.module';
import { ProductTypeModule } from './components/product-type/product-type.module';

import { CustomerGroupModule } from './components/customer-group/customer-group.module';
import { CollateralModule } from './components/collateral/collateral.module';
import { InterbankRateModule } from './components/interbank-rate/interbank-rate.module';
import { CounterPartyTierModule } from './components/counterparty-tier/counterparty-tier.module';
import { UCRModule } from './components/ucr/ucr.module';
import { CityPlaceListComponent } from './components/city-place/city-place-list/city-place-list.component';
import { CityPlaceSimpleFormComponent } from './components/city-place/city-place-simple-form/city-place-simple-form.component';
import { StandardCommentModule } from './components/standard-comment/standard-comment.module';
import { ApplicantModule } from './components/applicant/applicant.module';
import { StandardRestrictionModule } from './components/standard-restriction/standard-restriction.module';
import { RiskFeeTypeModule } from './components/risk-fee-type/risk-fee-type.module';
import { ProductModule } from './components/product/product.module';
import { CrossReferencingModule } from './components/cross-referencing/cross-referencing.module';
import { CityPlaceLookupComponent } from './components/city-place/city-place-lookup/city-place-lookup.component';
import { DsrModule } from './components/compliance/dsr.module';
import { SiteModule } from '../security/components/site/site.module';
import { CounterpartyModule } from './components/counterparty/counterparty.module';
import { BeneficiaryModule } from './components/beneficiary/beneficiary.module';
import { UserModule } from '../security/components/user/user.module';
import { CorrBusinessPolicyModule } from '../businesspolicy/businesspolicy.module';
import { LimittypeModule } from '../businesspolicy/components/limittype/limittype.module';
import { MatControlsModule } from 'app/ngModules/mat-controls/mat-controls.module';
import { CuModule } from './components/cu/cu.module';
import { ChangePasswordModule } from '../security/components/user/ChangePassword/ChangePassword.module';
import { ChangePinModule } from '../security/components/user/ChangePin/ChangePin.module';
import { AutoapprovalModule } from './components/autoapprovalrule/autoapproval.module';
import { MessageworkflowModule } from './components/message-workflow/message-workflow.module';
import { FailedEmailInboxModule } from './components/failed-email/failed-email-inbox.module';
import { ScheduleModule } from './components/schedule/schedule.module';
import { ProcessModule } from './components/Process/procress.module';

@NgModule({
  declarations: [
    SetupLogComponent,
    CityPlaceListComponent,
    CityPlaceSimpleFormComponent,
    CityPlaceLookupComponent
  ],
  exports: [SetupLogComponent],

  entryComponents: [CityPlaceLookupComponent, CityPlaceSimpleFormComponent],
  imports: [
    /**** Angular ******/
    CommonModule,
    FormsModule,
    ReactiveFormsModule,

    /**** Third Party Controls ******/
    DevExtremeModule,
    MatControlsModule,

    /**** CorrTec ******/
    CrossReferencingModule,
    RiskFeeTypeModule,
    ProductModule,
    CorrCommonModule,
    CountryModule,
    CurrencyModule,
    LgdModule,
    CuModule,

    SectorModule,
    ClientTypeModule,
    SetupRoutingModule,
    LegalentityModule,
    IndustryModule,
    RiskRatingTierModule,
    UCRModule,
    FailedEmailInboxModule,
    SetupRoutingModule,
    LegalentityModule,
    ClientTypeModule,
    RegionModule,
    GoodsModule,
    CounterPartyTypeModule,
    CustomerGroupModule,
    ProductTypeModule,
    CollateralModule,
    InterbankRateModule,
    CounterPartyTierModule,
    StandardCommentModule,
    ApplicantModule,
    ProcessModule,
    ScheduleModule,
    AutoapprovalModule,
    MessageworkflowModule,
    StandardRestrictionModule,
    DsrModule,
    CounterpartyModule,

    SiteModule,
    CounterpartyModule,
    BeneficiaryModule,
    UserModule,
    ChangePasswordModule,
    ChangePinModule
    // LimittypeModule,
    // CorrBusinessPolicyModule
  ],
  providers: []
})
export class CorrSetupModule {}
