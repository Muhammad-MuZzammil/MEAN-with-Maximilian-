import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ConditionsComponent } from './conditions/conditions.component';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { DevExtremeModule } from 'devextreme-angular';
import { MatControlsModule } from 'app/ngModules/mat-controls/mat-controls.module';
import { CorrCommonModule } from 'app/modules/common/common.module';
import { DxDataGridModule, DxDataGridComponent } from 'devextreme-angular';
//import { CreateConditionsComponent } from './createConditions/create-conditions/create-conditions.component';
import { CreateConditionsContainerComponent } from './createConditions/create-conditions-container/create-conditions-container.component';
import { FieldNameLookupComponent } from './field-name-lookup/field-name-lookup.component';
import { ConditionsAsLookupComponent } from './conditions-as-lookup/conditions-as-lookup.component';
@NgModule({
  declarations: [
    ConditionsComponent,
    // CreateConditionsComponent,
    CreateConditionsContainerComponent,
    FieldNameLookupComponent,
    ConditionsAsLookupComponent
  ],
  imports: [
    CommonModule,

    FormsModule,
    ReactiveFormsModule,
    /**** Third Party Controls ******/
    DevExtremeModule,
    MatControlsModule,
    CorrCommonModule,

    DxDataGridModule
    //DxDataGridComponent
  ],
  entryComponents: [
    CreateConditionsContainerComponent,
    FieldNameLookupComponent,
    ConditionsAsLookupComponent
  ]
})
export class ConditionsModule {}
