import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { MatIconModule } from '@angular/material/icon';
import { DevExtremeModule } from 'devextreme-angular';
import { MatControlsModule } from 'app/ngModules/mat-controls/mat-controls.module';
import { CorrCommonModule } from 'app/modules/common/common.module';
import { CorrSetupModule } from 'app/modules/setup/setup.module';
import { OperationCommonModule } from '../common/operation-common.module';
import { MessageInboxComponent } from './message-inbox/message-inbox.component';
import { MessageInboxGridComponent } from './message-inbox-grid/message-inbox-grid.component';
import { MessageInboxRoutingModule } from './message-inbox-routing.module';
import { MessageInboxLookupComponent } from './message-inbox-lookup/message-inbox-lookup.component';

@NgModule({
  declarations: [
    MessageInboxComponent,
    MessageInboxGridComponent,
    MessageInboxLookupComponent
  ],
  entryComponents: [MessageInboxLookupComponent],
  imports: [
    /**** Angular ******/
    CommonModule,
    FormsModule,
    ReactiveFormsModule,
    MatIconModule,

    /**** Third Party Controls ******/
    DevExtremeModule,
    MatControlsModule,

    /**** CorrTec ******/
    CorrCommonModule,
    CorrSetupModule,
    OperationCommonModule,
    MessageInboxRoutingModule
  ],
  exports: [MessageInboxComponent, MessageInboxGridComponent]
})
export class MessageInboxModule {}
