import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { AuthGuard } from 'app/guards/auth.guard';
import { CanDeactivateGuard } from '../../../../guards/can-deactivate.guard';
import { SetupLogComponent } from '../../../setup/components/log/setup-log/setup-log.component';
import { formatMessage } from 'devextreme/localization';
import { DcricrRuleComponent } from './dcricr-rule/dcricr-rule.component';
import { DcricrRuleDetailContainerComponent } from './dcricr-rule-detail-container/dcricr-rule-detail-container.component';
import { DcricrRuleDetailComponent } from './dcricr-rule-detail/dcricr-rule-detail.component';
import { DcricrRuleGridComponent } from './dcricr-rule-grid/dcricr-rule-grid.component';

const Routes: Routes = [
  {
    path: 'dcricrrule',
   // data: { breadcrumb: 'dealactor' },
    component: DcricrRuleComponent,
    canActivate: [AuthGuard],
    children: [
      {
        path: '',
        pathMatch: 'full',
        component: DcricrRuleGridComponent
      },
      {
        path: ':id',
        component: DcricrRuleDetailContainerComponent,
        canActivateChild: [AuthGuard],
        children: [
          {
            path: '',
            pathMatch: 'full',
           // data: { breadcrumb: corrLocalize('detail') },
            component: DcricrRuleDetailComponent,
            canDeactivate: [CanDeactivateGuard]
          }
          // ,
          // {
          //   path: 'log',
          //   data: { breadcrumb: corrLocalize('log') },
          //   component: SetupLogComponent
          // }
        ]
      }
    ]
  }
];

@NgModule({
  imports: [RouterModule.forChild(Routes)],
  exports: [RouterModule]
})
export class DcricrRuleRoutingModule {}

function corrLocalize(key): any {
  return formatMessage(key, '');
}
