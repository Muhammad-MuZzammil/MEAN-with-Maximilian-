import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { DevExtremeModule } from 'devextreme-angular';
import { CorrCommonModule } from '../../../common/common.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { CounterPartyTypeComponent } from './counterparty-type/counterparty-type.component';
import { CounterPartyTypeGridComponent } from './counterparty-type-grid/counterparty-type-grid.component';
import { CounterPartyTypeDetailComponent } from './counterparty-type-detail/counterparty-type-detail.component';
import { CounterPartyTypeDetailContainerComponent } from './counterparty-type-detail-container/counterparty-type-detail-container.component';
import { CounterPartyTypeRoutingModule } from './counterparty-type-routing.module';
import { CounterpartyTypeLookupComponent } from './counterparty-type-lookup/counterparty-type-lookup.component';
import { MatControlsModule } from 'app/ngModules/mat-controls/mat-controls.module';

@NgModule({
  declarations: [
    CounterPartyTypeComponent,
    CounterPartyTypeGridComponent,
    CounterPartyTypeDetailComponent,
    CounterPartyTypeDetailContainerComponent,
    CounterpartyTypeLookupComponent
  ],
  entryComponents: [CounterpartyTypeLookupComponent],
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
    CounterPartyTypeRoutingModule
  ],
  exports: [
    CounterPartyTypeComponent,
    CounterPartyTypeGridComponent,
    CounterPartyTypeDetailComponent,
    CounterPartyTypeDetailContainerComponent
  ]
})
export class CounterPartyTypeModule {}
