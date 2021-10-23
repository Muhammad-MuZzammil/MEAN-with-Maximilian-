import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { CblimitComponent } from './cblimit/cblimit.component';
import { CblimitGridComponent } from './cblimit-grid/cblimit-grid.component';
import { CblimitDetailComponent } from './cblimit-detail/cblimit-detail.component';
import { CblimitDetailContainerComponent } from './cblimit-detail-container/cblimit-detail-container.component';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { DevExtremeModule } from 'devextreme-angular';
import { MatControlsModule } from 'app/ngModules/mat-controls/mat-controls.module';
import { CorrCommonModule } from 'app/modules/common/common.module';
import { CblimitRoutingModule } from './cblimit-routing.module';
import { CblimitDetailAllocationsetupComponent } from './cblimit-detail-allocationsetup/cblimit-detail-allocationsetup.component';
import { ProductTypeLookupComponent } from 'app/modules/setup/components/product-type/product-type-lookup/product-type-lookup.component';
import { ProductTypeModule } from 'app/modules/setup/components/product-type/product-type.module';
import { CorrSetupModule } from 'app/modules/setup/setup.module';
import { LimittypeLookupComponent } from 'app/modules/businesspolicy/components/limittype/limittype-lookup/limittype-lookup.component';
import { CorrBusinessPolicyModule } from 'app/modules/businesspolicy/businesspolicy.module';

import { CblimitReservationDetailComponent } from './cblimit-reservation-detail/cblimit-reservation-detail.component';
import { CblimitInfoComponent } from './cblimit-info/cblimit-info.component';
import { CblimitDetailGridComponent } from './cblimit-detail-grid/cblimit-detail-grid.component';
import { CblimitInfoLookupComponent } from './cblimit-info-lookup/cblimit-info-lookup.component';

import { CblimitSharingComponent } from './cblimit-sharing/cblimit-sharing.component';
import { LtfacilityLookupFromcblimitshareComponent } from './ltfacility-lookup-fromcblimitshare/ltfacility-lookup-fromcblimitshare.component';
import { SiteLookupComponent } from 'app/modules/security/components/site/site-lookup/site-lookup.component';
import { CblimitReservationLookupComponent } from './cblimit-detail-grid/cblimit-detail-grid-lookup/cblimit-detail-lookup.component';
import { CorrOperationsModule } from 'app/modules/operations/operations.module';
@NgModule({
  declarations: [
    CblimitComponent,
    CblimitGridComponent,
    CblimitDetailComponent,
    CblimitDetailContainerComponent,
    CblimitDetailAllocationsetupComponent,

    CblimitReservationDetailComponent,
    CblimitInfoComponent,
    CblimitDetailGridComponent,
    CblimitInfoLookupComponent,

    CblimitReservationLookupComponent,
    CblimitSharingComponent,
    LtfacilityLookupFromcblimitshareComponent
  ],
  entryComponents: [
    CblimitDetailAllocationsetupComponent,

    ProductTypeLookupComponent,
    LimittypeLookupComponent,
    CblimitInfoLookupComponent,
    CblimitReservationLookupComponent,
    LtfacilityLookupFromcblimitshareComponent,
    SiteLookupComponent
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
    CblimitRoutingModule,
    CorrSetupModule,
    CorrBusinessPolicyModule
  ],

  exports: [
    CblimitComponent,
    CblimitGridComponent,
    CblimitDetailComponent,
    CblimitDetailGridComponent,
    CblimitDetailContainerComponent,
    // CblimitDetailContainerComponent,
    CblimitDetailGridComponent,
    CblimitInfoComponent
  ]
})
export class CblimitModule {}
