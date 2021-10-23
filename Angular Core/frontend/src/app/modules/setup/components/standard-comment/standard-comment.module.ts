import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { DevExtremeModule } from 'devextreme-angular';
import { CorrCommonModule } from '../../../common/common.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { StandardCommentComponent } from './standard-comment/standard-comment.component';
import { StandardCommentGridComponent } from './standard-comment-grid/standard-comment-grid.component';
import { StandardCommentDetailComponent } from './standard-comment-detail/standard-comment-detail.component';
import { StandardCommentDetailContainerComponent } from './standard-comment-detail-container/standard-comment-detail-container.component';
import { StandardCommentRoutingModule } from './standard-comment-routing.module';
import { MatControlsModule } from 'app/ngModules/mat-controls/mat-controls.module';

@NgModule({
  declarations: [
    StandardCommentComponent,
    StandardCommentGridComponent,
    StandardCommentDetailComponent,
    StandardCommentDetailContainerComponent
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
    StandardCommentRoutingModule
  ],
  exports: [
    StandardCommentComponent,
    StandardCommentGridComponent,
    StandardCommentDetailComponent,
    StandardCommentDetailContainerComponent
    // LgdListComponent,
    // LgdLookupComponent,
  ]
})
export class StandardCommentModule {}
