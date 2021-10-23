import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { LimitsRoutingModule } from './limits-routing.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { DevExtremeModule } from 'devextreme-angular';
import { MatControlsModule } from 'app/ngModules/mat-controls/mat-controls.module';
import { CorrCommonModule } from 'app/modules/common/common.module';
import { LimitsMisComponent } from './limits-mis/limits-mis.component';
import { ReconciliationReportDetailComponent } from './reconciliation-report-detail/reconciliation-report-detail.component';
import { PermanentLimitsMisModule } from './permanent-limits/permanent-limits.module';
import { CustomerLimitsComponent } from './permanent-limits/customer-limits/customer-limits.component';

@NgModule({
  declarations: [
    LimitsMisComponent,
    ReconciliationReportDetailComponent,
    CustomerLimitsComponent
  ],
  imports: [
    CommonModule,
    LimitsRoutingModule,
    PermanentLimitsMisModule,

    FormsModule,
    ReactiveFormsModule,

    /**** Third Party Controls ******/
    DevExtremeModule,
    MatControlsModule,
    /**** CorrTec ******/
    CorrCommonModule
  ]
})
export class LimitsMisModule {}
