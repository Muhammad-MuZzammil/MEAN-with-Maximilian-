import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { AuthGuard } from 'app/guards/auth.guard';
import { CanDeactivateGuard } from '../../../../guards/can-deactivate.guard';

import { formatMessage } from 'devextreme/localization';

import { MessageInboxComponent } from './message-inbox/message-inbox.component';
import { MessageInboxGridComponent } from './message-inbox-grid/message-inbox-grid.component';

const Routes: Routes = [
  {
    path: 'messages',
    component: MessageInboxComponent,
    canActivate: [AuthGuard],
    children: [
      {
        path: '',
        pathMatch: 'full',
        component: MessageInboxGridComponent
      }
      //   {
      //     path: ':id',
      //     component: TransactionDetailContainerComponent,
      //     canActivateChild: [AuthGuard],
      //     children: [
      //       {
      //         path: '',
      //         component: TransactionDetailComponent,
      //         canDeactivate: [CanDeactivateGuard]
      //       },
      //       {
      //         path: 'transaction',
      //         component: TransactionDetailComponent,
      //         canDeactivate: [CanDeactivateGuard]
      //       },
      //       {
      //         path: 'document',
      //         component: FileUploadComponent,
      //         canDeactivate: [CanDeactivateGuard]
      //       },
    ]
  }
];

@NgModule({
  imports: [RouterModule.forChild(Routes)],
  exports: [RouterModule]
})
export class MessageInboxRoutingModule {}

function corrLocalize(key): any {
  return formatMessage(key, '');
}
