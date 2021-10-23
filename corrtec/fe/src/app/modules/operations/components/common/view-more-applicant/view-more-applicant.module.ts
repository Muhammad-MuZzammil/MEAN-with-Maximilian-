import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ViewMoreApplicantComponent } from './view-more-applicant.component';
import { DevExtremeModule } from 'devextreme-angular';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';

@NgModule({
  declarations: [ViewMoreApplicantComponent],
  entryComponents: [ViewMoreApplicantComponent],
  imports: [CommonModule, DevExtremeModule, FormsModule, ReactiveFormsModule],
  exports: [ViewMoreApplicantComponent]
})
export class ViewMoreApplicantModule {}
