import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { DevExtremeModule } from 'devextreme-angular';
import { CorrCommonModule } from '../../../common/common.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';

import { MatControlsModule } from 'app/ngModules/mat-controls/mat-controls.module';
import { CurrencyMaskModule } from 'ng2-currency-mask';
import { FailedEmailInboxComponent } from './failed-email-inbox/failed-email-inbox.component';
import { FailedEmailInboxGridComponent } from './failed-email-inbox-grid/failed-email-inbox-grid.component';
import { FailedEmailInboxRoutingModule } from './failed-email-inbox-routing.module';
import { FailedEmailInboxLookupComponent } from './failed-email-inbox-lookup/failed-email-inbox-lookup.component';

@NgModule({
  declarations: [
    FailedEmailInboxComponent,
    FailedEmailInboxGridComponent,
    FailedEmailInboxLookupComponent
  ],
  entryComponents: [FailedEmailInboxLookupComponent],
  imports: [
    /**** Angular ******/
    CommonModule,
    CorrCommonModule,
    FormsModule,
    ReactiveFormsModule,
    // CurrencyMaskModule,
    CurrencyMaskModule,
    /**** Third Party Controls ******/
    DevExtremeModule,
    MatControlsModule,

    /**** CorrTec ******/
    CorrCommonModule,
    FailedEmailInboxRoutingModule
  ],
  // providers: [
  //   { provide: CURRENCY_MASK_CONFIG, useValue: CustomCurrencyMaskConfig }
  // ],
  exports: [FailedEmailInboxComponent, FailedEmailInboxGridComponent]
})
export class FailedEmailInboxModule {}
