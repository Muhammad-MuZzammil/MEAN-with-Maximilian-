import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { PortfoliocapsComponent } from './portfoliocaps/portfoliocaps.component';
import { PortfoliocapsGridComponent } from './portfoliocaps-grid/portfoliocaps-grid.component';
import { PortfoliocapsDetailContainerComponent } from './portfoliocaps-detail-container/portfoliocaps-detail-container.component';
import { PortfoliocapsRountingModule } from './portfoliocaps-rounting.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { DevExtremeModule } from 'devextreme-angular';
import { MatControlsModule } from 'app/ngModules/mat-controls/mat-controls.module';
import { CorrCommonModule } from 'app/modules/common/common.module';
import { CorrSetupModule } from 'app/modules/setup/setup.module';
import { CorrBusinessPolicyModule } from 'app/modules/businesspolicy/businesspolicy.module';
import { PortfoliocapsDetailGridComponent } from './portfoliocaps-detail-grid/portfoliocaps-detail-grid.component';
import { PortfoliocapsDetailComponent } from './portfolio-detail/portfoliocaps-detail.component';
//import { lac } from '../lac/lac.component';
import { PortfoliocapsDetailAllocationsetupComponent } from './portfoliocaps-detail-allocationsetup/portfoliocaps-detail-allocationsetup.component';
import { LimittypeLookupComponent } from 'app/modules/businesspolicy/components/limittype/limittype-lookup/limittype-lookup.component';
import { PortfoliocapsLookupComponent } from './portfoliocaps-lookup/portfoliocaps-lookup.component';
@NgModule({
  declarations: [
    PortfoliocapsComponent,
    PortfoliocapsGridComponent,
    PortfoliocapsDetailContainerComponent,
    PortfoliocapsDetailGridComponent,
    PortfoliocapsDetailComponent,
    // lac,
    PortfoliocapsDetailAllocationsetupComponent,
    PortfoliocapsLookupComponent
  ],
  imports: [
    PortfoliocapsRountingModule,

    CommonModule,
    FormsModule,
    ReactiveFormsModule,

    /**** Third Party Controls ******/
    DevExtremeModule,
    MatControlsModule,
    /**** CorrTec ******/
    CorrCommonModule,

    CorrBusinessPolicyModule
  ],

  exports: [
    PortfoliocapsComponent,
    PortfoliocapsGridComponent,
    PortfoliocapsDetailContainerComponent,
    PortfoliocapsDetailGridComponent,
    PortfoliocapsDetailComponent,
    PortfoliocapsLookupComponent
  ],

  entryComponents: [
    LimittypeLookupComponent,
    PortfoliocapsDetailAllocationsetupComponent
  ]
})
export class PortfoliocapsModule {}
