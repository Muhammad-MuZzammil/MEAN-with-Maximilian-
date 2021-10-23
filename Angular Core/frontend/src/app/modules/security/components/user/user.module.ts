import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { DevExtremeModule } from 'devextreme-angular';
import { CorrCommonModule } from '../../../common/common.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { UserComponent } from './user/user.component';
import { UserGridComponent } from './user-grid/user-grid.component';
import { UserDetailComponent } from './user-detail/user-detail.component';
import { UserDetailContainerComponent } from './user-detail-container/user-detail-container.component';
import { UserRoutingModule } from './user-routing.module';
import { UserLookupComponent } from './user-lookup/user-lookup.component';
import { UserGroupListComponent } from '../user-group/user-group-list/user-group-list.component';
import { UserAssociatedGroupDetailComponent } from './user-associated-group-detail/user-associated-group-detail.component';
import { UserGroupModule } from '../user-group/user-group.module';
import { MatControlsModule } from 'app/ngModules/mat-controls/mat-controls.module';
import { ChangePasswordComponent } from './ChangePassword/change-password/change-password.component';
import { ChangePasswordDetailComponent } from './ChangePassword/change-password-detail/change-password-detail.component';
import { ChangePinComponent } from './ChangePin/change-pin/change-pin.component';
import { ChangePinDetailComponent } from './ChangePin/change-pin-detail/change-pin-detail.component';
import { ChangePasswordModule } from './ChangePassword/ChangePassword.module';

@NgModule({
  declarations: [
    UserComponent,
    UserGridComponent,
    UserDetailComponent,
    UserDetailContainerComponent,
    UserLookupComponent,
    UserAssociatedGroupDetailComponent

    // UCRListComponent,
    // UCRLookupComponent,
  ],
  entryComponents: [UserLookupComponent, UserAssociatedGroupDetailComponent],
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
    UserRoutingModule,
    UserGroupModule,
    ChangePasswordModule
  ],
  exports: [
    UserComponent,
    UserGridComponent,
    UserDetailComponent,
    UserDetailContainerComponent
    // UCRListComponent,
    // UCRLookupComponent,
  ]
})
export class UserModule {}
