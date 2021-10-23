import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { DevExtremeModule } from 'devextreme-angular';
import { CorrCommonModule } from '../../../common/common.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { StandardRestrictionComponent } from './standard-restriction/standard-restriction.component';
import { StandardRestrictionGridComponent } from './standard-restriction-grid/standard-restriction-grid.component';
import { StandardRestrictionDetailComponent } from './standard-restriction-detail/standard-restriction-detail.component';
import { StandardRestrictionDetailContainerComponent } from './standard-restriction-detail-container/standard-restriction-detail-container.component';
import { StandardRestrictionRoutingModule } from './standard-restriction-routing.module';
import { MatControlsModule } from 'app/ngModules/mat-controls/mat-controls.module';

@NgModule({
  declarations: [
    StandardRestrictionComponent,
    StandardRestrictionGridComponent,
    StandardRestrictionDetailComponent,
    StandardRestrictionDetailContainerComponent
    // LgdListComponent,
    // LgdLookupComponent,
  ],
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
    StandardRestrictionRoutingModule
  ],
  exports: [
    StandardRestrictionComponent,
    StandardRestrictionGridComponent,
    StandardRestrictionDetailComponent,
    StandardRestrictionDetailContainerComponent
    // LgdListComponent,
    // LgdLookupComponent,
  ]
})
export class StandardRestrictionModule {}
