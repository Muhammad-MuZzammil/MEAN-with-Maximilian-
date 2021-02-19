import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { DevExtremeModule } from 'devextreme-angular';
import { CorrCommonModule } from '../../../../common/common.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { ChangePasswordComponent } from './change-password/change-password.component';
import { ChangePasswordDetailComponent } from './change-password-detail/change-password-detail.component';
import { ChangePasswordRoutingModule } from './ChangePassword-routing.module';

@NgModule({
  declarations: [ChangePasswordComponent, ChangePasswordDetailComponent],
  imports: [
    /**** Angular ******/
    CommonModule,
    FormsModule,
    ReactiveFormsModule,

    /**** Third Party Controls ******/
    DevExtremeModule,

    /**** CorrTec ******/
    CorrCommonModule,
    ChangePasswordRoutingModule
  ],
  exports: [ChangePasswordComponent, ChangePasswordDetailComponent]
})
export class ChangePasswordModule {}
