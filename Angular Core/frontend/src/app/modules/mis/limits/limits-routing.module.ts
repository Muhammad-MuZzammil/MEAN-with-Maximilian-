import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Routes, RouterModule } from '@angular/router';
import { AuthGuard } from 'app/guards/auth.guard';
import { LimitsMisComponent } from './limits-mis/limits-mis.component';
import { ReconciliationReportDetailComponent } from './reconciliation-report-detail/reconciliation-report-detail.component';
import { PermanentMisComponent } from './permanent-limits/permanent-mis/permanent-mis.component';
import { CustomerLimitsComponent } from './permanent-limits/customer-limits/customer-limits.component';

const Routes: Routes = [
  {
    path: 'limitsMis',
    component: LimitsMisComponent,
    canActivate: [AuthGuard],
    children: [
      {
        path: 'ReconciliationReport',
        pathMatch: 'full',
        component: ReconciliationReportDetailComponent
      },
      {
        path: 'customerlimit',
        pathMatch: 'full',
        component: CustomerLimitsComponent
      }
    ]
  }
];

@NgModule({
  imports: [RouterModule.forChild(Routes)],
  exports: [RouterModule]
})
export class LimitsRoutingModule {}
