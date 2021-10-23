import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { PortfoliocapsComponent } from './portfoliocaps/portfoliocaps.component';
import { AuthGuard } from 'app/guards/auth.guard';
import { PortfoliocapsGridComponent } from './portfoliocaps-grid/portfoliocaps-grid.component';
import { PortfoliocapsDetailContainerComponent } from './portfoliocaps-detail-container/portfoliocaps-detail-container.component';

import { CanDeactivateGuard } from 'app/guards/can-deactivate.guard';
import { CblimitDetailComponent } from '../cblimit/cblimit-detail/cblimit-detail.component';
import { ConditionsComponent } from 'app/modules/businesspolicy/components/conditions/conditions/conditions.component';
import { SetupLogComponent } from 'app/modules/setup/components/log/setup-log/setup-log.component';
import { PortfoliocapsDetailComponent } from './portfolio-detail/portfoliocaps-detail.component';

const Routes: Routes = [
  {
    path: 'portfoliolimit',
    component: PortfoliocapsComponent,
    canActivate: [AuthGuard],
    children: [
      {
        path: '',
        pathMatch: 'full',
        component: PortfoliocapsGridComponent
      },
      {
        path: ':id',
        component: PortfoliocapsDetailContainerComponent,
        canActivateChild: [AuthGuard],
        children: [
          {
            path: '',
            pathMatch: 'full',
            component: PortfoliocapsDetailComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          {
            path: 'portfoliocondition',
            component: ConditionsComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          {
            path: 'log',
            //  data: {breadcrumb: corrLocalize('logCap')},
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
export class PortfoliocapsRountingModule {}
