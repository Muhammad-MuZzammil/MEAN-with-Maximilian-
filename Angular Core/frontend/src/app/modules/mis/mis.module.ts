// import {CustomerLimitComponent} from './../../Components/Limit/Customer/customers/customers.component';

import { NgModule } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { MISRoutingModule } from './mis-routing.module';
import { SecurityAdminModule } from '../mis/securityadmin/security-admin.module';
import { GeneratedReportsGridComponent } from './generated-reports-grid/generated-reports-grid.component';
import { DevExtremeModule } from 'devextreme-angular';
import { MatControlsModule } from 'app/ngModules/mat-controls/mat-controls.module';
import { CorrCommonModule } from '../common/common.module';
import { GeneratedReportsModule } from './generatedReports/generated-reports.module';
import { TrxPbModule } from './trx/trx.module';
import { LimitsMisModule } from './limits/limits.module';
import { ExposureMisModule } from './exposure/exposure.module';
import { DistributionMisModule } from './distribution-mis/distribution-mis.module';
import { DealCommonComponent } from '../operations/components/common/deal-common.component';
import { PartboughtModule } from './partbought/partbought.module';

@NgModule({
  declarations: [GeneratedReportsGridComponent],
  imports: [
    CommonModule,
    FormsModule,
    MISRoutingModule,

    SecurityAdminModule,
    TrxPbModule,
    ExposureMisModule,
    LimitsMisModule,
    DistributionMisModule,

    GeneratedReportsModule,

    DevExtremeModule,
    MatControlsModule,
    /**** CorrTec ******/
    CorrCommonModule,

    PartboughtModule
  ],
  providers: [DealCommonComponent],
  entryComponents: [GeneratedReportsGridComponent]
})
export class CorrMISModule {}
