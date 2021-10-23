import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Routes, RouterModule } from '@angular/router';
import { AuthGuard } from 'app/guards/auth.guard';
import { DistributionMisComponent } from './distribution-mis/distribution-mis.component';
import { DistributionMisDetailComponent } from './distribution-mis-detail/distribution-mis-detail.component';

const Routes: Routes = [
  {
    path: 'distMis',
    component: DistributionMisComponent,
    canActivate: [AuthGuard],
    children: [
      {
        path: 'DistributionDetail',
        pathMatch: 'full',
        component: DistributionMisDetailComponent
      }
    ]
  }
];

@NgModule({
  imports: [RouterModule.forChild(Routes)],
  exports: [RouterModule]
})
export class DistributionMisRoutingModule {}
