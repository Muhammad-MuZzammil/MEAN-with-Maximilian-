import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { AuthGuard } from 'app/guards/auth.guard';
import { CanDeactivateGuard } from '../../../../guards/can-deactivate.guard';
import { SetupLogComponent } from '../log/setup-log/setup-log.component';
import { StandardCommentComponent } from './standard-comment/standard-comment.component';
import { StandardCommentGridComponent } from './standard-comment-grid/standard-comment-grid.component';
import { StandardCommentDetailContainerComponent } from './standard-comment-detail-container/standard-comment-detail-container.component';
import { StandardCommentDetailComponent } from './standard-comment-detail/standard-comment-detail.component';
import { formatMessage } from 'devextreme/localization';

const Routes: Routes = [
  {
    path: 'standardcomment',
    // data: {breadcrumb: corrLocalize('standardcommentCap')},
    component: StandardCommentComponent,
    canActivate: [AuthGuard],
    children: [
      {
        path: '',
        pathMatch: 'full',
        component: StandardCommentGridComponent
      },
      {
        path: ':id',
        component: StandardCommentDetailContainerComponent,
        canActivateChild: [AuthGuard],
        children: [
          {
            path: '',
            pathMatch: 'full',
            //    data: {breadcrumb: corrLocalize('detailCap')},
            component: StandardCommentDetailComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          {
            path: 'standardcomment',
            pathMatch: 'full',
            //    data: {breadcrumb: corrLocalize('detailCap')},
            component: StandardCommentDetailComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          {
            path: 'log',
            //   data: {breadcrumb: corrLocalize('logCap')},
            component: SetupLogComponent
          }
        ]
      }
    ]
  }
];

@NgModule({
  imports: [RouterModule.forChild(Routes)],
  exports: [RouterModule]
})
export class StandardCommentRoutingModule {}

function corrLocalize(key): any {
  return formatMessage(key, '');
}
