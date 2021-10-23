import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';

import { formatMessage } from 'devextreme/localization';

import { SetupLogComponent } from '../log/setup-log/setup-log.component';
import { AuthGuard } from '../../../../guards/auth.guard';
import { CanDeactivateGuard } from '../../../../guards/can-deactivate.guard';
import { MessageWorkflowComponent } from './message-workflow/message-workflow.component';
import { MessageWorkflowGridComponent } from './message-workflow-grid/message-workflow-grid.component';
import { MessageWorkflowDetailContainerComponent } from './message-workflow-detail-container/message-workflow-detail-container.component';
import { MessageWorkflowDetailComponent } from './message-workflow-detail/message-workflow-detail.component';
import { TodoListComponent } from './todo-list/todo-list.component';
import { EmailRecipientComponent } from './email-recipient/email-recipient.component';

const Routes: Routes = [
  {
    path: 'messageworkflow',
    // data: {breadcrumb: corrLocalize("applicantCap")},
    component: MessageWorkflowComponent,
    canActivate: [AuthGuard],
    children: [
      {
        path: '',
        pathMatch: 'full',
        component: MessageWorkflowGridComponent
      },
      {
        path: ':id',
        component: MessageWorkflowDetailContainerComponent,
        canActivateChild: [AuthGuard],
        children: [
          {
            path: '',
            pathMatch: 'full',
            //    data: {breadcrumb: corrLocalize("detailCap")},
            component: MessageWorkflowDetailComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          {
            path: 'messageworkflow',
            pathMatch: 'full',
            //    data: {breadcrumb: corrLocalize("detailCap")},
            component: MessageWorkflowDetailComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          {
            path: 'todoRecipient',
            // pathMatch: 'full',
            component: TodoListComponent
            // canDeactivate: [CanDeactivateGuard]
          },
          {
            path: 'emailRecipient',
            // pathMatch: 'full',
            component: EmailRecipientComponent
            // canDeactivate: [CanDeactivateGuard]
          },

          {
            path: 'log',
            //  data: {breadcrumb: corrLocalize("logCap")},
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
export class MessageworkflowRoutingModule {}
function corrLocalize(key): any {
  return formatMessage(key, '');
}
