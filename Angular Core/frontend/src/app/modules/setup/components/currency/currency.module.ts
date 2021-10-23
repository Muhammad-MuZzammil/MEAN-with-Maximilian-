import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { DevExtremeModule } from 'devextreme-angular';
import { CorrCommonModule } from '../../../common/common.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { CurrencyGridComponent } from './currency-grid/currency-grid.component';
import { CurrencyDetailComponent } from './currency-detail/currency-detail.component';
import { CurrencyDetailContainerComponent } from './currency-detail-container/currency-detail-container.component';
import { CurrencyRoutingModule } from './currency-routing.module';
import { CurrencyListComponent } from './currency-list/currency-list.component';
import { CurrencyLookupComponent } from './currency-lookup/currency-lookup.component';
import { CurrencyComponent } from './currency/currency.component';
import { MatControlsModule } from 'app/ngModules/mat-controls/mat-controls.module';
import { CurrencyMaskModule } from 'ng2-currency-mask';
import { CurrencyDirective } from 'app/modules/common/directives/currency-directive.directive';
// import {
//   CurrencyMaskConfig,
//   CURRENCY_MASK_CONFIG
// } from 'ng2-currency-mask/src/currency-mask.config';

// export const CustomCurrencyMaskConfig: CurrencyMaskConfig = {
//   align: 'right',
//   allowNegative: true,
//   decimal: '.',
//   precision: 2,
//   prefix: '',
//   suffix: '',
//   thousands: ','
// };
@NgModule({
  declarations: [
    CurrencyComponent,
    CurrencyGridComponent,
    CurrencyDetailComponent,
    CurrencyDetailContainerComponent,
    CurrencyListComponent,
    CurrencyLookupComponent
    //CurrencyDirective
  ],
  entryComponents: [CurrencyLookupComponent],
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
    CurrencyRoutingModule
  ],
  // providers: [
  //   { provide: CURRENCY_MASK_CONFIG, useValue: CustomCurrencyMaskConfig }
  // ],
  exports: [
    CurrencyComponent,
    CurrencyGridComponent,
    CurrencyDetailComponent,
    CurrencyDetailContainerComponent,
    CurrencyListComponent,
    CurrencyLookupComponent
  ]
})
export class CurrencyModule {}
