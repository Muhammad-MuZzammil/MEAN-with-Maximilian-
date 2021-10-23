import { MatControlsModule } from './../../ngModules/mat-controls/mat-controls.module';
import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { CorrCommonModule } from '../common/common.module';
import { DevExtremeModule } from '../../ngModules/devextreme/devextreme.module';
import { SecurityRoutingModule } from './security-routing.module';

import { SiteModule } from './components/site/site.module';
import { CorrSetupModule } from '../setup/setup.module';
import { UserModule } from './components/user/user.module';
import { UserGroupModule } from './components/user-group/user-group.module';
import { PolicyModule } from './components/policy/policy.module';
//import { MatControlsModule } from 'app/ngModules/mat-controls/mat-controls.module';
import { CorrOperationsModule } from '../operations/operations.module';

@NgModule({
  declarations: [],
  entryComponents: [],
  exports: [],
  imports: [
    /**** Angular ******/
    CommonModule,
    FormsModule,
    ReactiveFormsModule,

    /**** Third Party Controls ******/
    DevExtremeModule,
    MatControlsModule,

    /**** CorrTec ******/
    CorrCommonModule,
    SecurityRoutingModule,

    UserGroupModule,
    UserModule,

    SiteModule,
    PolicyModule,
    CorrSetupModule
  ],
  providers: []
})
export class CorrSecurityModule {}
