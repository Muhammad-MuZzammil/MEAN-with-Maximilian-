import { PaymentsEffectLookupComponent } from './payments-effect-lookup.component';
import { NgModule } from '@angular/core';
import { DevExtremeModule } from 'devextreme-angular';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';

@NgModule({
  declarations: [PaymentsEffectLookupComponent],
  entryComponents: [PaymentsEffectLookupComponent],
  imports: [CommonModule, DevExtremeModule, FormsModule, ReactiveFormsModule],
  exports: [PaymentsEffectLookupComponent]
})
export class PaymentsEffectLookupModdule {}
