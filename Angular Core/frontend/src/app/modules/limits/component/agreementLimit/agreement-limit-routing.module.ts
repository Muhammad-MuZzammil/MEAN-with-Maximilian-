import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { SetupLogComponent } from 'app/modules/setup/components/log/setup-log/setup-log.component';
import { AgreementLimitComponent } from './agreement-limit/agreement-limit.component';
import { AuthGuard } from 'app/guards/auth.guard';
import { AgreementLimitGridComponent } from './agreement-limit-grid/agreement-limit-grid.component';
import { AgreementLimitContainerComponent } from './agreement-limit-container/agreement-limit-container.component';
import { AgreementLimitDetailComponent } from './agreement-limit-detail/agreement-limit-detail.component';
import { CanDeactivateGuard } from 'app/guards/can-deactivate.guard';
import { Routes, RouterModule } from '@angular/router';
import { ExternalLimitComponent } from './externalLimit/external-limit/external-limit.component';
import { InternalLimitComponent } from './internalLimit/internal-limit/internal-limit.component';

const Routes: Routes = [
  {
    path: 'agreementlimit',
    component: AgreementLimitComponent,
    canActivate: [AuthGuard],
    children: [
      {
        path: '',
        pathMatch: 'full',
        component: AgreementLimitGridComponent
      },
      {
        path: ':id',
        component: AgreementLimitContainerComponent,
        canActivateChild: [AuthGuard],
        children: [
          {
            path: '',
            pathMatch: 'full',
            component: AgreementLimitDetailComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          {
            path: 'externallimit',
            pathMatch: 'full',
            component: ExternalLimitComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          {
            path: 'internallimit',
            pathMatch: 'full',
            component: InternalLimitComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          {
            path: 'log',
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
export class AgreementLimitRoutingModule {}
