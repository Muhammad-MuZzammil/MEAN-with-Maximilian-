import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { DevExtremeModule } from 'devextreme-angular';
import { CorrCommonModule } from '../../../common/common.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';

import {  DcricrRuleDetailComponent } from './dcricr-rule-detail/dcricr-rule-detail.component';
import {  DcricrRuleDetailContainerComponent } from './dcricr-rule-detail-container/dcricr-rule-detail-container.component';
import {  DcricrRuleGridComponent } from './dcricr-rule-grid/dcricr-rule-grid.component';
import {  DcricrRuleRoutingModule } from './dcricr-rule-routing.module';
import { MatControlsModule } from 'app/ngModules/mat-controls/mat-controls.module';
import {  DcricrRuleComponent } from './dcricr-rule/dcricr-rule.component';

@NgModule({
  declarations: [
     DcricrRuleComponent,
     DcricrRuleDetailComponent,
     DcricrRuleDetailContainerComponent,
     DcricrRuleGridComponent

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
     DcricrRuleRoutingModule
  ],
  exports: [
     DcricrRuleDetailComponent,
     DcricrRuleDetailContainerComponent,
     DcricrRuleGridComponent
  ]
})
export class DCRICRRuleModule {}
