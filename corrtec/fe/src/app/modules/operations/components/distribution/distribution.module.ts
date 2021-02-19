import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { MatIconModule } from '@angular/material/icon';

import { DevExtremeModule } from 'devextreme-angular';

import { AgreementLimitModule } from 'app/modules/limits/component/agreementLimit/agreement-limit.module';

import { OperationCommonModule } from '../common/operation-common.module';
import { DealInfoComponent } from '../common/deal-info/deal-info.component';
import { ViewMoreDetailComponent } from '../common/view-more-detail/view-more-detail.component';
import { ViewDetailModule } from '../common/view-more-detail/view-more-detail.module';

import { CorrCommonModule } from '../../../common/common.module';
import { CorrSetupModule } from './../../../setup/setup.module';
import { CustomDateFormatService } from '../../../common/directives/custom-date-format.service';
import { MatControlsModule } from './../../../../ngModules/mat-controls/mat-controls.module';
import { SiteLookupComponent } from '../../../security/components/site/site-lookup/site-lookup.component';

import { DistributionRoutingModule } from './distribution-routing.module';

import { DistributionDetailContainerComponent } from './distribution-detail-container/distribution-detail-container.component';
import { DistributionDetailComponent } from './distribution-detail/distribution-detail.component';
import { DistributionGridComponent } from './distribution-grid/distribution-grid.component';
import { DistributionComponent } from './distribution/distribution.component';
import { DistributionDetailLookupComponent } from './distribution-detail/distribution-detail-lookup/distribution-detail-lookup.component';
import { DealCommonComponent } from '../common/deal-common.component';
import { DistributionLookupComponent } from './distribution-lookup/distribution-lookup.component';
import { DistributionAmendmentModule } from '../distribution-amendment/distribution-amendment.module';

@NgModule({
  declarations: [
    DistributionComponent,
    DistributionGridComponent,
    DistributionDetailComponent,
    DistributionDetailContainerComponent,
    DistributionDetailLookupComponent,
    DistributionLookupComponent
  ],
  // entryComponents: [ViewMoreDetailComponent],
  imports: [
    /**** Angular ******/
    CommonModule,
    FormsModule,
    ReactiveFormsModule,
    MatIconModule,
    /**** Third Party Controls ******/
    DevExtremeModule,
    MatControlsModule,
    DistributionRoutingModule,
    /**** CorrTec ******/
    CorrCommonModule,
    DistributionAmendmentModule,
    OperationCommonModule,
    CorrSetupModule
  ],
  entryComponents: [
    DistributionDetailLookupComponent,
    DistributionLookupComponent
  ],
  exports: [
    DistributionComponent,
    DistributionGridComponent,
    DistributionDetailComponent,
    DistributionDetailContainerComponent
  ],
  providers: [CustomDateFormatService, DealCommonComponent]
})
export class DistributionModule {}
