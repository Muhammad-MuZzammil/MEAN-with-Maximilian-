import { NgModule } from '@angular/core';
import { CommonModule, DatePipe } from '@angular/common';
import { ReactiveFormsModule, FormsModule } from '@angular/forms';

import { DevExtremeModule } from 'devextreme-angular';

import { ConditionsModule } from 'app/modules/businesspolicy/components/conditions/conditions.module';

import { CorrCommonModule } from '../../../common/common.module';
import { CurrencyDirectiveFunctions } from '../../../common/directives/currency-directive-functions';
import { CustomDateFormatService } from '../../../common/directives/custom-date-format.service';
import { MatControlsModule } from '../../../../ngModules/mat-controls/mat-controls.module';

import { AutoapprovalRoutingModule } from './autoapproval-routing.module';

import { AutoapprovalDetailContainerComponent } from './autoapproval-detail-container/autoapproval-detail-container.component';
import { AutoapprovalDetailComponent } from './autoapproval-detail/autoapproval-detail.component';
import { AutoapprovalGridComponent } from './autoapproval-grid/autoapproval-grid.component';
import { AutoapprovalComponent } from './autoapproval/autoapproval.component';
import { RoutineListComponent } from './routine/routine-list/routine-list.component';
import { RoutineLookupComponent } from './routine/routine-lookup/routine-lookup.component';

@NgModule({
  declarations: [
    AutoapprovalComponent,
    AutoapprovalDetailComponent,
    AutoapprovalDetailContainerComponent,
    AutoapprovalGridComponent,
    RoutineListComponent,
    RoutineLookupComponent
  ],
  entryComponents: [RoutineLookupComponent],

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
    ConditionsModule,
    AutoapprovalRoutingModule
  ],
  exports: [
    AutoapprovalComponent,
    AutoapprovalDetailComponent,
    AutoapprovalDetailContainerComponent,
    AutoapprovalGridComponent,
    RoutineListComponent,
    RoutineLookupComponent
  ],
  providers: [DatePipe]
})
export class AutoapprovalModule {}
