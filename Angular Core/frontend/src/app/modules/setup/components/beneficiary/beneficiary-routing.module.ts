import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { BeneficiaryComponent } from './beneficiary/beneficiary.component';
import { AuthGuard } from 'app/guards/auth.guard';
import { BeneficiaryGridComponent } from './beneficiary-grid/beneficiary-grid.component';
import { BeneficiaryDetailContainerComponent } from './beneficiary-detail-container/beneficiary-detail-container.component';
import { BeneficiaryDetailComponent } from './beneficiary-detail/beneficiary-detail.component';
import { CanDeactivateGuard } from 'app/guards/can-deactivate.guard';
import { SetupLogComponent } from '../log/setup-log/setup-log.component';
import { formatMessage } from 'devextreme/localization';

const Routes: Routes = [
  {
    path: 'beneficiary',
    //data: {breadcrumb: corrLocalize('beneficiaryCap')},
    component: BeneficiaryComponent,
    canActivate: [AuthGuard],
    children: [
      {
        path: '',
        pathMatch: 'full',
        component: BeneficiaryGridComponent
      },
      {
        path: ':id',
        component: BeneficiaryDetailContainerComponent,
        canActivateChild: [AuthGuard],
        children: [
          {
            path: '',
            pathMatch: 'full',
            //  data: {breadcrumb: corrLocalize('detailCap')},
            component: BeneficiaryDetailComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          {
            path: 'beneficiary',
            pathMatch: 'full',
            //  data: {breadcrumb: corrLocalize('detailCap')},
            component: BeneficiaryDetailComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          {
            path: 'log',
            //   data: {breadcrumb: corrLocalize('logCap')},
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
export class BeneficiaryRoutingModule {}

function corrLocalize(key): any {
  return formatMessage(key, '');
}
