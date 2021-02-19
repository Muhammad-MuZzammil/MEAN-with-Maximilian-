import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RegionGridComponent } from '../region/region-grid/region-grid.component';
import { DevExtremeModule } from 'devextreme-angular';
import { CorrCommonModule } from '../../../common/common.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { CounterpartyComponent } from './counterparty/counterparty.component';
import { CounterpartyDetailComponent } from './counterparty-detail/counterparty-detail.component';
import { CounterpartyDetailContainerComponent } from './counterparty-detail-container/counterparty-detail-container.component';
import { CounterpartyGridComponent } from './counterparty-grid/counterparty-grid.component';
import { CounterPartyRoutingModule } from './counterparty-routing.module';
import { CounterpartyLookupComponent } from './counterparty-lookup/counterparty-lookup.component';
import { MatControlsModule } from 'app/ngModules/mat-controls/mat-controls.module';
import { CounterPartyListComponent } from './counter-party-list/counter-party-list.component';
import { FacilityAgreementLookupComponent } from 'app/modules/limits/component/agreementLimit/facility-agreement-lookup/facility-agreement-lookup.component';
import { AgreementLimitModule } from 'app/modules/limits/component/agreementLimit/agreement-limit.module';

@NgModule({
  declarations: [
    CounterpartyGridComponent,
    CounterpartyComponent,
    CounterpartyDetailContainerComponent,
    CounterpartyDetailComponent,
    CounterpartyLookupComponent,
    CounterPartyListComponent
  ],
  entryComponents: [CounterpartyLookupComponent],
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
    CounterPartyRoutingModule,
    AgreementLimitModule
  ],
  exports: [
    CounterpartyGridComponent,
    CounterpartyComponent,
    CounterpartyDetailContainerComponent,
    CounterpartyDetailComponent,
    CounterPartyListComponent,
    CounterpartyLookupComponent
  ]
})
export class CounterpartyModule {}
