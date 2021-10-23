import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { AgreementLimitGridComponent } from './agreement-limit-grid/agreement-limit-grid.component';
import { AgreementLimitComponent } from './agreement-limit/agreement-limit.component';
import { AgreementLimitContainerComponent } from './agreement-limit-container/agreement-limit-container.component';
import { AgreementLimitDetailComponent } from './agreement-limit-detail/agreement-limit-detail.component';
import { AgreementLimitRoutingModule } from './agreement-limit-routing.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { DevExtremeModule } from 'devextreme-angular';
import { MatControlsModule } from 'app/ngModules/mat-controls/mat-controls.module';
import { CorrCommonModule } from 'app/modules/common/common.module';
import { ExternalLimitComponent } from './externalLimit/external-limit/external-limit.component';
import { ExternalInternalBaseComponent } from './external-internal-base.component';
import { LimitForLookupComponent } from './limit-for-lookup/limit-for-lookup.component';
import { ConditionsModule } from 'app/modules/businesspolicy/components/conditions/conditions.module';
import { InternalLimitComponent } from './internalLimit/internal-limit/internal-limit.component';
import { FacilityAgreementLookupComponent } from './facility-agreement-lookup/facility-agreement-lookup.component';

@NgModule({
  declarations: [
    AgreementLimitGridComponent,
    AgreementLimitComponent,
    AgreementLimitContainerComponent,
    AgreementLimitDetailComponent,
    ExternalLimitComponent,
    ExternalInternalBaseComponent,
    LimitForLookupComponent,
    InternalLimitComponent,
    FacilityAgreementLookupComponent
  ],
  imports: [
    CommonModule,
    FormsModule,
    ReactiveFormsModule,

    /**** Third Party Controls ******/
    DevExtremeModule,
    MatControlsModule,
    /**** CorrTec ******/
    CorrCommonModule,

    AgreementLimitRoutingModule,
    ConditionsModule
  ],
  entryComponents: [LimitForLookupComponent, FacilityAgreementLookupComponent]
})
export class AgreementLimitModule {}
