import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { TransactionAllDetailComponent } from './transaction-all-detail/transaction-all-detail.component';
import { TrxPbRoutingModule } from './trx-routing.module';
import { TrxPbComponent } from './trx/trx.component';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { DevExtremeModule } from 'devextreme-angular';
import { MatControlsModule } from 'app/ngModules/mat-controls/mat-controls.module';
import { CorrCommonModule } from 'app/modules/common/common.module';

@NgModule({
  declarations: [TrxPbComponent, TransactionAllDetailComponent],
  imports: [
    CommonModule,
    TrxPbRoutingModule,

    FormsModule,
    ReactiveFormsModule,

    /**** Third Party Controls ******/
    DevExtremeModule,
    MatControlsModule,
    /**** CorrTec ******/
    CorrCommonModule
  ]
})
export class TrxPbModule {}
