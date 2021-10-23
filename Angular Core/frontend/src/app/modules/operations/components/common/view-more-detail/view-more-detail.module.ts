import { FormGroup, FormsModule, ReactiveFormsModule } from '@angular/forms';
import { DevExtremeModule } from 'devextreme-angular';
import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ViewMoreDetailComponent } from 'app/modules/operations/components/common/view-more-detail/view-more-detail.component';
@NgModule({
  declarations: [ViewMoreDetailComponent],
  entryComponents: [ViewMoreDetailComponent],
  imports: [CommonModule, DevExtremeModule, FormsModule, ReactiveFormsModule],
  exports: [ViewMoreDetailComponent]
})
export class ViewDetailModule {}
