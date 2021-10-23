import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ViewMoreBeneficiaryComponent } from './view-more-beneficiary.component';
import { DevExtremeModule } from 'devextreme-angular';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';

@NgModule({
  declarations: [ViewMoreBeneficiaryComponent],
  entryComponents: [ViewMoreBeneficiaryComponent],
  imports: [CommonModule, DevExtremeModule, FormsModule, ReactiveFormsModule],
  exports: [ViewMoreBeneficiaryComponent]
})
export class ViewMoreBeneficiaryModule {}
