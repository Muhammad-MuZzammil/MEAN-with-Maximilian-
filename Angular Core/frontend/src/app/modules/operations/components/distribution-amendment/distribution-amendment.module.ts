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

import { DistributionAmendmentRoutingModule } from './distribution-amendment-routing.module';
import { DealCommonComponent } from '../common/deal-common.component';
import { DistribtionAmendmentComponent } from './distribtion-amendment/distribtion-amendment.component';
import { DistribtionAmendmentGridComponent } from './distribtion-amendment-grid/distribtion-amendment-grid.component';
import { DistribtionAmendmentDetailComponent } from './distribtion-amendment-detail/distribtion-amendment-detail.component';
import { DistribtionAmendmentDetailContainerComponent } from './distribtion-amendment-detail-container/distribtion-amendment-detail-container.component';
import { DistributionAmendmentDetailLookupComponent } from './distribution-amendment-detail-lookup/distribution-amendment-detail-lookup.component';
import { DistributionAmendmentEffectsLookupComponent } from './distribution-amendment-effects-lookup/distribution-amendment-effects-lookup.component';

@NgModule({
  declarations: [
    DistribtionAmendmentComponent,
    DistribtionAmendmentGridComponent,
    DistribtionAmendmentDetailComponent,
    DistribtionAmendmentDetailContainerComponent,
    DistributionAmendmentDetailLookupComponent,
    DistributionAmendmentEffectsLookupComponent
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
    DistributionAmendmentRoutingModule,
    /**** CorrTec ******/
    CorrCommonModule,
    OperationCommonModule,
    CorrSetupModule
  ],
  entryComponents: [
    DistributionAmendmentDetailLookupComponent,
    DistributionAmendmentEffectsLookupComponent
  ],
  exports: [
    DistribtionAmendmentComponent,
    DistribtionAmendmentGridComponent,
    DistribtionAmendmentDetailComponent,
    DistribtionAmendmentDetailContainerComponent,
    DistributionAmendmentEffectsLookupComponent
  ],
  providers: [CustomDateFormatService, DealCommonComponent]
})
export class DistributionAmendmentModule {}
