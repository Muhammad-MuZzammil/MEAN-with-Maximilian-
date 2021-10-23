import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { AuthGuard } from 'app/guards/auth.guard';
import { CanDeactivateGuard } from '../../../../guards/can-deactivate.guard';
import { SetupLogComponent } from '../../../setup/components/log/setup-log/setup-log.component';
import { LimittypeComponent } from './limittype/limittype.component';
import { LimittypeGridComponent } from './limittype-grid/limittype-grid.component';
import { LimittypeDetailContainerComponent } from './limittype-detail-container/limittype-detail-container.component';
import { LimittypeDetailComponent } from './limittype-detail/limittype-detail.component';
import { formatMessage } from 'devextreme/localization';

const Routes: Routes = [
  {
    path: 'limittype',
   // data: { breadcrumb: corrLocalize('limittypeCap') },
    component: LimittypeComponent,
    canActivate: [AuthGuard],
    children: [
      {
        path: '',
        pathMatch: 'full',
        component: LimittypeGridComponent
      },
      {
        path: ':id',
        component: LimittypeDetailContainerComponent,
        canActivateChild: [AuthGuard],
        children: [
          {
            path: '',
            pathMatch: 'full',
           // data: { breadcrumb: corrLocalize('detailCap') },
            component: LimittypeDetailComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          {
            path: 'log',
          //  data: { breadcrumb: corrLocalize('logCap') },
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
export class LimittypeRoutingModule {}

function corrLocalize(key): any {
  return formatMessage(key, '');
}
