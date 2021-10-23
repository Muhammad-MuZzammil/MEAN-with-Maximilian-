import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { DevExtremeModule } from 'devextreme-angular';
import { CorrCommonModule } from '../../../common/common.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { CustomerGroupComponent } from './customer-group/customer-group.component';
import { CustomerGroupGridComponent } from './customer-group-grid/customer-group-grid.component';
import { CustomerGroupDetailComponent } from './customer-group-detail/customer-group-detail.component';
import { CustomerGroupDetailContainerComponent } from './customer-group-detail-container/customer-group-detail-container.component';
import { CustomerGroupRoutingModule } from './customer-group-routing.module';
import { CustomerGroupLookupComponent } from './customer-group-lookup/customer-group-lookup.component';
import { MatControlsModule } from 'app/ngModules/mat-controls/mat-controls.module';

@NgModule({
  declarations: [
    CustomerGroupComponent,
    CustomerGroupGridComponent,
    CustomerGroupDetailComponent,
    CustomerGroupDetailContainerComponent,
    CustomerGroupLookupComponent
    // LgdListComponent,
    // LgdLookupComponent,
  ],
  entryComponents: [CustomerGroupLookupComponent],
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
    CustomerGroupRoutingModule
  ],
  exports: [
    CustomerGroupComponent,
    CustomerGroupGridComponent,
    CustomerGroupDetailComponent,
    CustomerGroupDetailContainerComponent
    // LgdListComponent,
    // LgdLookupComponent,
  ]
})
export class CustomerGroupModule {}
