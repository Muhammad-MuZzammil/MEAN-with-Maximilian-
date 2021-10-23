import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { DevExtremeModule } from 'devextreme-angular';
import { CorrCommonModule } from '../../../common/common.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { MessageWorkflowComponent } from './message-workflow/message-workflow.component';
import { MessageWorkflowDetailComponent } from './message-workflow-detail/message-workflow-detail.component';
import { MessageWorkflowDetailContainerComponent } from './message-workflow-detail-container/message-workflow-detail-container.component';
import { MessageWorkflowGridComponent } from './message-workflow-grid/message-workflow-grid.component';
import { MessageworkflowRoutingModule } from './message-workflow-routing.module';
import { MatControlsModule } from 'app/ngModules/mat-controls/mat-controls.module';
import { DealActionLookupComponent } from './deal-action-lookup/deal-action-lookup.component';
import { MessagetokenLookupComponent } from './messagetoken-lookup/messagetoken-lookup.component';
import { TodoListComponent } from './todo-list/todo-list.component';
import { GroupLookupComponent } from './group-lookup/group-lookup.component';
import { EmailRecipientComponent } from './email-recipient/email-recipient.component';
import { UserLookupComponent } from './user-lookup/user-lookup.component';

@NgModule({
  declarations: [
    MessageWorkflowComponent,
    MessageWorkflowDetailComponent,
    MessageWorkflowDetailContainerComponent,
    MessageWorkflowGridComponent,
    DealActionLookupComponent,
    MessagetokenLookupComponent,
    TodoListComponent,
    GroupLookupComponent,
    EmailRecipientComponent,
    UserLookupComponent
  ],

  entryComponents: [
    DealActionLookupComponent,
    MessagetokenLookupComponent,
    GroupLookupComponent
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
    MessageworkflowRoutingModule
  ],
  exports: [
    MessageWorkflowComponent,
    MessageWorkflowDetailComponent,
    MessageWorkflowDetailContainerComponent,
    MessageWorkflowGridComponent,
    DealActionLookupComponent,
    MessagetokenLookupComponent,
    GroupLookupComponent
  ]
})
export class MessageworkflowModule {}
