import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { DevExtremeModule } from 'devextreme-angular';
import { CorrCommonModule } from '../../../common/common.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { UserGroupRoutingModule } from './user-group-routing.module';
import { UserGroupComponent } from './user-group/user-group.component';
import { UserGroupGridComponent } from './user-group-grid/user-group-grid.component';
import { UserGroupDetailContainerComponent } from './user-group-detail-container/user-group-detail-container.component';
import { UserGroupDetailComponent } from './user-group-detail/user-group-detail.component';
import { UserGroupListComponent } from './user-group-list/user-group-list.component';
import { UserGroupLookupComponent } from './user-group-lookup/user-group-lookup.component';
import { GroupPrivilegeListComponent } from '../group-privilege/group-privilege-list/group-privilege-list.component';
import { MatControlsModule } from 'app/ngModules/mat-controls/mat-controls.module';

@NgModule({
  declarations: [
    UserGroupComponent,
    UserGroupGridComponent,
    UserGroupDetailContainerComponent,
    UserGroupDetailComponent,
    UserGroupListComponent,
    UserGroupLookupComponent,

    GroupPrivilegeListComponent
  ],
  entryComponents: [UserGroupLookupComponent],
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
    UserGroupRoutingModule
  ],
  exports: [
    UserGroupComponent,
    UserGroupGridComponent,
    UserGroupDetailContainerComponent,
    UserGroupDetailComponent,
    UserGroupListComponent,
    UserGroupLookupComponent,

    GroupPrivilegeListComponent
  ]
})
export class UserGroupModule {}
