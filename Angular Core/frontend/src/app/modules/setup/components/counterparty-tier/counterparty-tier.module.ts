import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { DevExtremeModule } from 'devextreme-angular';
import { CorrCommonModule } from '../../../common/common.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { CounterpartyTierComponent } from './counterparty-tier/counterparty-tier.component';
import { CounterpartyTierDetailContainerComponent } from './counterparty-tier-detail-container/counterparty-tier-detail-container.component';
import { CounterpartyTierDetailComponent } from './counterparty-tier-detail/counterparty-tier-detail.component';
import { CounterpartyTierGridComponent } from './counterparty-tier-grid/counterparty-tier-grid.component';
import { CounterPartyTierRoutingModule } from './counterparty-tier-routing.module';
import { CounterpartyTierLookupComponent } from './counterparty-tier-lookup/counterparty-tier-lookup.component';
import { MatControlsModule } from 'app/ngModules/mat-controls/mat-controls.module';

@NgModule({
  declarations: [
    CounterpartyTierComponent,
    CounterpartyTierGridComponent,
    CounterpartyTierDetailComponent,
    CounterpartyTierDetailContainerComponent,
    CounterpartyTierLookupComponent
  ],
  entryComponents: [CounterpartyTierLookupComponent],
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
    CounterPartyTierRoutingModule
  ],
  exports: [
    CounterpartyTierComponent,
    CounterpartyTierGridComponent,
    CounterpartyTierDetailComponent,
    CounterpartyTierDetailContainerComponent
  ]
})
export class CounterPartyTierModule {}
