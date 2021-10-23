import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { CorrCommonModule } from '../common/common.module';
import { DevExtremeModule } from '../../ngModules/devextreme/devextreme.module';
import { BusinessPolicyRoutingModule } from './businesspolicy-routing.module';
import { SystemModule } from './components/system/system.module';
import { LimittypeModule } from './components/limittype/limittype.module';
import { CorrSetupModule } from '../setup/setup.module';
import { MatControlsModule } from 'app/ngModules/mat-controls/mat-controls.module';
import { ActortypeModule } from './components/actortype/actor.module';
import { DealtypeModule } from './components/dealtype/dealtype.module';
import { DealActorModule } from './components/deal-actor/deal-actor.module';
import { LimitCategoryModule } from './components/limit-category/limit-category.module';
import { LimitEntityModule } from './components/limit-entity/limit-entity.module';
import { SystemParametersModule } from './components/system-parameters/system-parameters.module';
import { LimitHierarchyModule } from './components/limit-hierarchy/limit-hierarchy.module';
import { DCRICRRuleModule } from './components/dcricr-rule/dcricr-rule.module';
import { LimitParametersModule } from './components/limit-parameters/limit-parameters.module';
import { CorrOperationsModule } from '../operations/operations.module';
import { ConditionsComponent } from './components/conditions/conditions/conditions.component';
import { ConditionsModule } from './components/conditions/conditions.module';
import { IncidentalDealIndicatorModule } from './components/IncidentalDealIndicator/incidental-deal-indicator.module';

@NgModule({
  declarations: [],
  entryComponents: [],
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
    BusinessPolicyRoutingModule,
    CorrSetupModule,
    LimittypeModule,
    SystemModule,
    ActortypeModule,
    DealtypeModule,
    DealActorModule,
    LimitCategoryModule,
    LimitEntityModule,
    LimitHierarchyModule,
    SystemParametersModule,
    LimitParametersModule,
    DCRICRRuleModule,
    ConditionsModule,
    IncidentalDealIndicatorModule
  ],
  providers: []
})
export class CorrBusinessPolicyModule {}
