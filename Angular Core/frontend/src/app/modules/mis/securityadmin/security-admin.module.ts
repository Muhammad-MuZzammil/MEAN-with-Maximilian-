import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { SecurityAdminComponent } from './security-admin/security-admin.component';
import { SecurityAdminFilterComponent } from './security-admin-filter/security-admin-filter.component';
import { SecurityAdminRoutingModule } from './security-admin-routing.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { DevExtremeModule } from 'devextreme-angular';
import { MatControlsModule } from 'app/ngModules/mat-controls/mat-controls.module';
import { CorrCommonModule } from 'app/modules/common/common.module';

@NgModule({
  declarations: [SecurityAdminComponent, SecurityAdminFilterComponent],
  imports: [
    CommonModule,
    SecurityAdminRoutingModule,
    FormsModule,
    ReactiveFormsModule,

    /**** Third Party Controls ******/
    DevExtremeModule,
    MatControlsModule,
    /**** CorrTec ******/
    CorrCommonModule
  ]
})
export class SecurityAdminModule {}
