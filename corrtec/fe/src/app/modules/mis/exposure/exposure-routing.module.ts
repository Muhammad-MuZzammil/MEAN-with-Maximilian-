import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Routes, RouterModule } from '@angular/router';
import { AuthGuard } from 'app/guards/auth.guard';
import { ExposureMisComponent } from './exposure-mis/exposure-mis.component';
import { RegionWiseBankExposureReportComponent } from './region-wise-bank-exposure-report/region-wise-bank-exposure-report.component';

const Routes: Routes = [
  {
    path: 'Exposure',
    component: ExposureMisComponent,
    canActivate: [AuthGuard],
    children: [
      {
        path: 'RegionWiseBankExposureReport',
        pathMatch: 'full',
        component: RegionWiseBankExposureReportComponent
      }
    ]
  }
];

@NgModule({
  imports: [RouterModule.forChild(Routes)],
  exports: [RouterModule]
})
export class ExposureRoutingModule {}
