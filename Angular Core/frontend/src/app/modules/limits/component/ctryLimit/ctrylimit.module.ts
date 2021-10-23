import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { CtrylimitGridComponent } from './ctrylimit-grid/ctrylimit-grid.component';
import { CtrylimitDetailContainerComponent } from './ctrylimit-detail-container/ctrylimit-detail-container.component';
import { CtrylimitDetailComponent } from './ctrylimit-detail/ctrylimit-detail.component';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { DevExtremeModule } from 'devextreme-angular';
import { MatControlsModule } from 'app/ngModules/mat-controls/mat-controls.module';
import { CorrCommonModule } from 'app/modules/common/common.module';
import { CtrylimitComponent } from './ctrylimit/ctrylimit.component';
import { CtrylimitRoutingModule } from './ctrylimit-routing.module';
import { CtrylimitInfoComponent } from './ctrylimit-info/ctrylimit-info.component';
import { CtrylimitSharingComponent } from './ctrylimit-sharing/ctrylimit-sharing.component';
import { CtrylimitDetailGridComponent } from './ctrylimit-detail-grid/ctrylimit-detail-grid.component';
import { CtrylimitReservationDetailComponent } from './ctrylimit-reservation-detail/ctrylimit-reservation-detail.component';
import { CtrylimitDetailGridLookupComponent } from './ctrylimit-detail-grid/ctrylimit-detail-grid-lookup/ctrylimit-detail-grid-lookup.component';
import { CtrylimitDetailAllocationsetupComponent } from './ctrylimit-detail-allocationsetup/ctrylimit-detail-allocationsetup.component';
import { CtrylimitInfoLookupComponent } from './ctrylimit-info-lookup/ctrylimit-info-lookup.component';

@NgModule({
  declarations: [
    CtrylimitGridComponent,
    CtrylimitDetailContainerComponent,
    CtrylimitDetailComponent,
    CtrylimitComponent,
    CtrylimitInfoComponent,
    CtrylimitSharingComponent,
    CtrylimitDetailGridComponent,
    CtrylimitReservationDetailComponent,
    CtrylimitDetailGridLookupComponent,
    CtrylimitDetailAllocationsetupComponent,
    CtrylimitInfoLookupComponent
  ],
  entryComponents: [
    CtrylimitDetailGridLookupComponent,
    CtrylimitInfoLookupComponent,
    CtrylimitDetailAllocationsetupComponent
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

    CtrylimitRoutingModule
  ]
})
export class CtrylimitModule {}
